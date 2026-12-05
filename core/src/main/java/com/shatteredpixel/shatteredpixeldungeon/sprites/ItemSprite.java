/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Flare;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.gltextures.SmartTexture;
import com.watabou.gltextures.TextureCache;
import com.watabou.glwrap.Matrix;
import com.watabou.glwrap.Vertexbuffer;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.Visual;
import com.watabou.noosa.MovieClip;
import com.watabou.noosa.NoosaScript;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.PointF;
import com.watabou.utils.ColorMath;
import com.watabou.utils.Random;

import java.nio.Buffer;

public class ItemSprite extends MovieClip {

	public static final int SIZE	= 16;
	
	private static final float DROP_INTERVAL = 0.4f;
	
	public Heap heap;
	
	private Glowing glowing;
	private Flare flare;
	private Item 物品;
	//FIXME: a lot of this emitter functionality isn't very well implemented.
	//right now I want to ship 0.3.0, but should refactor in the future.
	protected Emitter emitter;
	private float phase;
	private boolean glowUp;
	
	private float dropInterval;

	//the amount the sprite is raised from flat when viewed in a raised perspective
	protected float perspectiveRaise    = 5 / 16f; //5 pixels

	//the width and height of the shadow are a percentage of sprite size
	//offset is the number of pixels the shadow is moved down or up (handy for some animations)
	protected boolean renderShadow  = false;
	protected float shadowWidth     = 1f;
	protected float shadowHeight    = 0.25f;
	protected float shadowOffset    = 0.5f;

	//描边开关，默认开启
	public boolean outline = true;
	//描边颜色（RGB），默认黑色
	public int 描边色 = 0x000000;
	//描边层：只绘制本体轮廓外的像素，不重复、不覆盖本体
	private final 贴图描边 描边层 = new 贴图描边();
	
	public ItemSprite() {
		this( ItemSpriteSheet.SOMETHING, null );
	}
	
	public ItemSprite( Heap heap ){
		super(Assets.Sprites.ITEMS);
		view( heap );
	}
	
	public ItemSprite( Item item ) {
		super(Assets.Sprites.ITEMS);
		view( item );
	}
	
	public ItemSprite( int image ){
		this( image, null );
	}
	
	public ItemSprite( int image, Glowing glowing ) {
		super( Assets.Sprites.ITEMS );
		
		view(image, glowing);
	}
	
	public void link() {
		link(heap);
	}
	
	public void link( Heap heap ) {
		this.heap = heap;
		view(heap);
		renderShadow = true;
		visible = heap.seen;
		place(heap.pos);
	}
	
	@Override
	public void revive() {
		super.revive();
		
		speed.set( 0 );
		acc.set( 0 );
		dropInterval = 0;
		
		heap = null;
		if (emitter != null) {
			emitter.killAndErase();
			emitter = null;
		}
	}

	@Override
	public void copy(Image other) {
		super.copy(other);

		if (other instanceof ItemSprite && ((ItemSprite) other).glowing != null){
			glow(((ItemSprite) other).glowing);
		}

	}

	public void visible(boolean value){
		this.visible = value;
		if (emitter != null && !visible){
			emitter.killAndErase();
			emitter = null;
		}
	}
	
	public PointF worldToCamera( int cell ) {
		final int csize = DungeonTilemap.SIZE;
		
		return new PointF(
				PixelScene.align(Camera.main, ((cell % Dungeon.level.width()) + 0.5f) * csize - width() * 0.5f),
				PixelScene.align(Camera.main, ((cell / Dungeon.level.width()) + 1.0f) * csize - height() - csize * perspectiveRaise)
		);
	}
	
	public void place( int p ) {
		if (Dungeon.level != null) {
			point(worldToCamera(p));
			shadowOffset = 0.5f;
		}
	}
	
	public void drop() {

		if (heap.isEmpty()) {
			return;
		} else if (heap.size() == 1){
			// normally this would happen for any heap, however this is not applied to heaps greater than 1 in size
			// in order to preserve an amusing visual bug/feature that used to trigger for heaps with size > 1
			// where as long as the player continually taps, the heap sails up into the air.
			place(heap.pos);
		}
			
		dropInterval = DROP_INTERVAL;
		
		speed.set( 0, -100 );
		acc.set(0, -speed.y / DROP_INTERVAL * 2);
		
		if (heap != null && heap.seen && heap.peek() instanceof Gold) {
			CellEmitter.center( heap.pos ).burst( Speck.factory( Speck.COIN ), 5 );
			Sample.INSTANCE.play( Assets.Sounds.GOLD, 1, 1, Random.Float( 0.9f, 1.1f ) );
		}
	}
	
	public void drop( int from ) {

		if (heap.pos == from) {
			drop();
		} else {
			
			float px = x;
			float py = y;
			drop();
			
			place(from);
	
			speed.offset((px - x) / DROP_INTERVAL, (py - y) / DROP_INTERVAL);
		}
	}

	public ItemSprite view( Item item ){
		Glowing g = item.第二光晕();
		if (g == null) g = item.glowing();
		view(item.image(), g);
		物品 = item;
		Emitter emitter = item.emitter();
		if (emitter != null && parent != null) {
			emitter.pos( this );
			parent.add( emitter );
			this.emitter = emitter;
		}
		return this;
	}
	
	public ItemSprite view( Heap heap ){
		if (heap.size() <= 0 || heap.items == null){
			return view( 0, null );
		}

		switch (heap.type) {
			case HEAP: case FOR_SALE:
				view( heap.peek() ); break;
			case CHEST:
				view( ItemSpriteSheet.CHEST, null ); break;
			case LOCKED_CHEST:
				view( ItemSpriteSheet.LOCKED_CHEST, null ); break;
			case CRYSTAL_CHEST:
				view( ItemSpriteSheet.CRYSTAL_CHEST, null ); break;
			case TOMB:
				view( ItemSpriteSheet.TOMB, null ); break;
			case SKELETON:
				view( ItemSpriteSheet.BONES, null ); break;
			case REMAINS:
				view( ItemSpriteSheet.REMAINS, null ); break;
			default:
				view( 0, null );
		}

		alpha( heap.hidden ? 0.1f : 1f);

		return this;
	}
	
	public ItemSprite view( int image, Glowing glowing ) {
		if (this.emitter != null) this.emitter.killAndErase();
		emitter = null;
		物品 = null;
		frame( image );
		glow( glowing );
		return this;
	}

	public void frame( int image ){
		frame( ItemSpriteSheet.film.get( image ));

		float height = ItemSpriteSheet.film.height( image );
		//adds extra raise to very short items, so they are visible
		if (height < 8f){
			perspectiveRaise =  (5 + 8 - height) / 16f;
		}
	}
	
	public synchronized void glow( Glowing glowing ){
		this.glowing = glowing;
		if (glowing == null){
			resetColor();
			if (flare != null){
				flare.killAndErase();
				flare = null;
			}
		} else if (flare != null){
			flare.color(glowing.color, true);
		}
	}

	private void 同步光爆(){
		if (parent == null) return;
		if (flare == null){
			flare = new Flare(6, SIZE);
			flare.color(0xFFFFFF, true);
			flare.angularSpeed = 90;
		}
		if (flare.parent != parent){
			if (flare.parent != null){
				flare.parent.erase(flare);
			}
			parent.addToBack(flare);
		}
		flare.point(center());
		flare.visible = visible;

		if (物品 != null && 物品.有光效()){
			if (物品.彩光()){
				彩虹流光(flare, 0.6f);
			} else {
				单色流光(flare, 物品);
			}
		} else if (glowing != null){
			flare.color(glowing.color, true);
		}
	}

	public static void 单色流光(Visual v, Item it){
		float p = (Game.timeTotal % 2f) / 2f;
		float t = 0.5f - 0.5f * (float)Math.cos( p * Math.PI * 2 );
		if (it.白光())      { v.rm = v.gm = v.bm = 1f;   v.ra = v.ga = v.ba = 0.6f * t; }
		else if (it.黑光()) { v.rm = v.gm = v.bm = 1f - 0.5f * t; v.ra = v.ga = v.ba = 0f; }
		else if (it.黄光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0.6f * t; v.ga = 0.6f * t; v.ba = 0f; }
		else if (it.青光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0f;   v.ga = 0.6f * t; v.ba = 0.6f * t; }
		else if (it.紫光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0.6f * t; v.ga = 0f;   v.ba = 0.6f * t; }
		else if (it.红光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0.6f * t; v.ga = 0f;   v.ba = 0f; }
		else if (it.绿光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0f;   v.ga = 0.6f * t; v.ba = 0f; }
		else if (it.蓝光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0f;   v.ga = 0f;   v.ba = 0.6f * t; }
		else if (it.橙光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0.6f * t; v.ga = 0.3f * t; v.ba = 0f; }
		else if (it.棕光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0.45f * t; v.ga = 0.25f * t; v.ba = 0.1f * t; }
		else if (it.粉光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0.6f * t; v.ga = 0.2f * t; v.ba = 0.45f * t; }
		else if (it.靛光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0.25f * t; v.ga = 0.1f * t; v.ba = 0.5f * t; }
		else if (it.血金光()){ 血金随机( v ); }
		else if (it.金光()) { v.rm = v.gm = v.bm = 1f;   v.ra = 0.6f * t; v.ga = 0.6f * t; v.ba = 0.3f * t; }
		else if (it.暗金光()){ v.rm = v.gm = v.bm = 0.85f; v.ra = 0.35f * t; v.ga = 0.3f * t; v.ba = 0.1f * t; }
		else if (it.白金光()){v.rm =v.gm =v.bm = 1f;v.ra =0.3f*t;v.ga =0.6f*t;v.ba =0.45f*t; }
		else if (it.黑金光()){ v.rm = v.gm = v.bm = 0.85f; v.ra = 0.35f * t; v.ga = 0.3f * t; v.ba = 0.1f * t; }
		else if (it.血光()) { v.rm = v.gm = v.bm = 0.8f; v.ra = 0.35f * t; v.ga = 0f;   v.ba = 0f; }
	}

	public static void 彩虹流光(Visual v, float 强度){
		int c = ColorMath.彩虹( Game.timeTotal / 2f );
		v.rm = v.gm = v.bm = 1f;
		v.ra = ((c >> 16) & 0xFF) / 255f * 强度;
		v.ga = ((c >> 8) & 0xFF) / 255f * 强度;
		v.ba = (c & 0xFF) / 255f * 强度;
	}

	private static float 血金计时 = 0f;
	private static boolean 血金红 = false;
	private static void 血金随机( Visual v ){
		血金计时 -= Game.elapsed;
		if (血金计时 <= 0f){
			血金计时 = 0.25f;
			血金红 = Random.Float() < 0.5f;
		}
		v.rm = v.gm = v.bm = 1f;
		if (血金红) { v.ra = 0.6f; v.ga = 0f; v.ba = 0f; }
		else       { v.ra = v.ga = v.ba = 0.6f; }
	}

	@Override
	public void kill() {
		super.kill();
		if (flare != null){
			flare.killAndErase();
			flare = null;
		}
		if (emitter != null) {
			emitter.on = false;
			emitter.autoKill = true;
		}
		emitter = null;
	}

	@Override
	public void destroy() {
		super.destroy();
		描边层.销毁();
	}

	private float[] shadowMatrix = new float[16];

	@Override
	protected void updateMatrix() {
		super.updateMatrix();
		Matrix.copy(matrix, shadowMatrix);
		Matrix.translate(shadowMatrix,
				(width() * (1f - shadowWidth)) / 2f,
				(height() * (1f - shadowHeight)) + shadowOffset);
		Matrix.scale(shadowMatrix, shadowWidth, shadowHeight);
	}

	@Override
	public void draw() {
		if (texture == null || (!dirty && buffer == null))
			return;

		//描边画在本体之前，只占用轮廓外那一圈像素
		if (outline) {
			描边层.颜色 = 描边色;
			描边层.同步( this, frame );
			updateMatrix();
			描边层.绘制( this, camera(), matrix );
		}

		if (renderShadow) {
			if (dirty) {
				((Buffer)verticesBuffer).position(0);
				verticesBuffer.put(vertices);
				if (buffer == null)
					buffer = new Vertexbuffer(verticesBuffer);
				else
					buffer.updateVertices(verticesBuffer);
				dirty = false;
			}

			NoosaScript script = NoosaScript.get();

			texture.bind();

			script.camera(camera());

			updateMatrix();

			script.uModel.valueM4(shadowMatrix);
			script.lighting(
					0, 0, 0, am * .6f,
					0, 0, 0, aa * .6f);

			script.drawQuad(buffer);
		}

		super.draw();

	}

	@Override
	public synchronized void update() {
		super.update();

		visible = (heap == null || heap.seen);

		if (emitter != null){
			emitter.visible = visible;
		}

		if (dropInterval > 0){
			shadowOffset -= speed.y * Game.elapsed * 0.8f;

			if ((dropInterval -= Game.elapsed) <= 0){

				speed.set(0);
				acc.set(0);
				shadowOffset = 0.25f;
				place(heap.pos);

				if (visible) {

					if (Dungeon.level.water[heap.pos]) {
						GameScene.ripple(heap.pos);
					}

					if (Dungeon.level.water[heap.pos]) {
						Sample.INSTANCE.play( Assets.Sounds.WATER, 0.8f, Random.Float( 1f, 1.45f ) );
					} else if (Dungeon.level.map[heap.pos] == Terrain.REGION_DECO) {
						if (Dungeon.区域() == Dungeon.区域_城市){
							Sample.INSTANCE.play( Assets.Sounds.地毯, 1, Random.Float( 0.96f, 1.05f ) );
						}
					} else if (Dungeon.level.map[heap.pos] == Terrain.EMPTY_SP) {
						if (Dungeon.区域() == Dungeon.区域_大厅){
							Sample.INSTANCE.play( Assets.Sounds.瓷砖, 0.8f, Random.Float( 1.16f, 1.25f ) );
						} else if (Dungeon.区域() == Dungeon.区域_城市){
							Sample.INSTANCE.play( Assets.Sounds.瓷砖, 0.8f, Random.Float( 1.16f, 1.25f ) );
						} else if (Dungeon.区域() == Dungeon.区域_矿洞){
							Sample.INSTANCE.play( Assets.Sounds.金属板, 0.8f, Random.Float( 1.16f, 1.25f ) );
						} else if (Dungeon.区域() == Dungeon.区域_监狱){
							Sample.INSTANCE.play( Assets.Sounds.金属网, 0.8f, Random.Float( 1.16f, 1.25f ) );
						} else {
							Sample.INSTANCE.play( Assets.Sounds.STURDY, 0.8f, Random.Float( 1.16f, 1.25f ) );
						}
					} else if (Dungeon.level.map[heap.pos] == Terrain.GRASS
							|| Dungeon.level.map[heap.pos] == Terrain.EMBERS
							|| Dungeon.level.map[heap.pos] == Terrain.FURROWED_GRASS){
						Sample.INSTANCE.play( Assets.Sounds.GRASS, 0.8f, Random.Float( 1.16f, 1.25f ) );
					} else if (Dungeon.level.map[heap.pos] == Terrain.HIGH_GRASS) {
						Sample.INSTANCE.play( Assets.Sounds.STEP, 0.8f, Random.Float( 1.16f, 1.25f ) );
					} else {
						Sample.INSTANCE.play( Assets.Sounds.STEP, 0.8f, Random.Float( 1.16f, 1.25f ));
					}
				}
			}
		}

		if (visible && glowing != null) {
			if (glowUp && (phase += Game.elapsed) > glowing.period) {
				
				glowUp = false;
				phase = glowing.period;
				
			} else if (!glowUp && (phase -= Game.elapsed) < 0) {
				
				glowUp = true;
				phase = 0;
				
			}
			
			float value = phase / glowing.period * 0.6f;
			
			rm = gm = bm = 1 - value;
			ra = glowing.red * value;
			ga = glowing.green * value;
			ba = glowing.blue * value;
		}

		if (visible && (glowing != null || (物品 != null && 物品.有光效()))) {
			if (物品 != null){
				if (物品.彩光()){
					彩虹流光(this, 0.6f);
				} else {
					单色流光(this, 物品);
				}
			}
			同步光爆();
		} else if (flare != null){
			flare.visible = false;
		}
	}

	public static int pick( int index, int x, int y ) {
		SmartTexture tx = TextureCache.get( Assets.Sprites.ITEMS );
		int rows = tx.width / SIZE;
		int row = index / rows;
		int col = index % rows;
		return tx.getPixel( col * SIZE + x, row * SIZE + y );
	}
	
	public static class Glowing {
		
		public int color;
		public float red;
		public float green;
		public float blue;
		public float period;
		
		public Glowing( int color ) {
			this( color, 1f );
		}
		
		public Glowing( int color, float period ) {

			this.color = color;

			red = (color >> 16) / 255f;
			green = ((color >> 8) & 0xFF) / 255f;
			blue = (color & 0xFF) / 255f;
			
			this.period = period;
		}
	}
}
