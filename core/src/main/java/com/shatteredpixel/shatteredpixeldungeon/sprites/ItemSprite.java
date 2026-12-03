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
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.子弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.枪支子弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.枪械;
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
import com.watabou.noosa.MovieClip;
import com.watabou.noosa.NoosaScript;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

import java.nio.Buffer;

public class ItemSprite extends MovieClip {

	public static final int SIZE	= 16;
	
	private static final float DROP_INTERVAL = 0.4f;
	
	public Heap heap;
	
	private Glowing glowing;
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

	//描边效果开关，默认false（需要时置true即可生效）
	public boolean 描边 = true;
	//描边颜色，默认黑色=原效果；view(Item)时取自 item.描边颜色
	public int 描边颜色 = 0x000000;
	//真描边层：仅绘制本体轮廓外的像素，不重复、不覆盖本体
	private final 真描边 描边层 = new 真描边();
	
	public ItemSprite() {
		this(ItemSpriteSheet.ITEM,null);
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
		if (other instanceof ItemSprite){
			描边颜色 = ((ItemSprite) other).描边颜色;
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
		//origin 在中心的缩放精灵（maximage/右上角）：扣除 origin*(1-scale) 偏移，使视觉中心对齐格心
		float ox = origin.x * (1f - scale.x);
		float oy = origin.y * (1f - scale.y);

		return new PointF(
				PixelScene.align(Camera.main, ((cell % Dungeon.level.width()) + 0.5f) * csize - width() * 0.5f - ox),
				PixelScene.align(Camera.main, ((cell / Dungeon.level.width()) + 1.0f) * csize - height() - csize * perspectiveRaise - oy)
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
		drop(from,1);
	}
	public void drop( int from ,float yx) {

		if (heap.pos == from) {
			drop();
		} else {
			
			float px = x;
			float py = y*yx;
			drop();
			
			place(from);
	
			speed.offset((px - x) / DROP_INTERVAL, (py - y) / DROP_INTERVAL);
		}
	}

	public ItemSprite view( Item item ){
		ItemSprite.Glowing g=item.glowing2();
		if(g==null)g=item.glowing();

		if (item.maximage != -1) {
			viewMax( item.maximage, g );
		} else {
			view(item.image(), g);
		}
		描边颜色 = item.描边颜色;

		//右上角标记：贴图绕中心旋转45°（横条向左上，竖条向右上）
		if (item.横条右上角) {
			origin.set( width/2f, height/2f );
			angle = -45;
		} else if (item.竖条右上角) {
			origin.set( width/2f, height/2f );
			angle = 45;
		} else {
			angle = 0;
		}

		Emitter emitter = item.emitter();
		if (emitter != null && parent != null) {
			emitter.pos( this );
			parent.add( emitter );
			this.emitter = emitter;
		}
		return this;
	}
	//itemSprite、heap IconTitle ChangeButton 改动界面.showChangeInfo
	//maximage物品：切换到 32x32 MAXITEMS 贴图，帧取自 物品表.maxitem.film，按宽高自动缩放（中心原点）
	public ItemSprite viewMax( int maximage, Glowing glowing ) {
		if (this.emitter != null) this.emitter.killAndErase();
		emitter = null;
		texture( Assets.Sprites.MAXITEMS );
		frame( ItemSpriteSheet.maxitem.film.get( maximage ) );
		float ms = Math.min( 1f, 16f / Math.max(width, height) );
		origin.set( width/2f, height/2f );
		scale.set( ms );
		glow( glowing );
		描边颜色 = 0x000000;
		return this;
	}
	
	public ItemSprite view( Heap heap ){
		if (heap.size() <= 0 || heap.items == null){
			return view( 0, null );
		}

		switch (heap.type) {
			case HEAP: case FOR_SALE:
				view( heap.peek() );
				//地面弹体缩小：与 MissileSprite.弹道姿态 同规则
				Item 顶 = heap.peek();
				//堆顶物品自带描边颜色时跟随（view(Item)已同步，此处显式兜底）
				描边颜色 = 顶.描边颜色;
				float 缩小 = 1;
				if (顶 instanceof 枪支子弹||
					顶 instanceof 枪械.发射物 发射贴图&&
					发射贴图.子弹 instanceof 枪支子弹)
					缩小/=1.5f;
				if (顶 instanceof 子弹||
					顶 instanceof 枪械.发射物 发射贴图2&&
					发射贴图2.子弹 instanceof 子弹)
					缩小/=1.5f;
				if (缩小 < 1){
					//右上角物品保持中心 origin（旋转锚点），其余归零；居中由 worldToCamera 按 origin*(1-scale) 修正
					if (!顶.横条右上角 && !顶.竖条右上角) origin.set(0,0);
					scale.set( scale.x * 缩小 );
				}
				break;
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
		if (heap.hidden){
			alpha( heap.hidden ? 0.15f : 1f);
		}

		return this;
	}


	public ItemSprite view( int image, Glowing glowing ) {
		if (this.emitter != null) this.emitter.killAndErase();
		emitter = null;
		angle = 0;
		//复位为 16x16 普通物品贴图（防止同实例此前走过 viewMax 后贴图仍指向 MAXITEMS 导致错乱）
		texture( Assets.Sprites.ITEMS );
		scale.set( 1f );
		frame( image );
		glow( glowing );
		描边颜色 = 0x000000;
		return this;
	}

	public void frame( int image ){
		frame( ItemSpriteSheet.film.get( image ));

		float height = ItemSpriteSheet.film.height( image );
		//adds extra raise to very short items, so they are visible
		perspectiveRaise = 5 / 16f;
		if (height < 8f){
			perspectiveRaise =  (5 + 8 - height) / 16f;
		}
	}
	
	public synchronized void glow( Glowing glowing ){
		this.glowing = glowing;
		if (glowing == null) resetColor();
	}

	@Override
	public void kill() {
		super.kill();
		if (emitter != null) {
			emitter.on = false;
			emitter.autoKill = true;
		}
		emitter = null;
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

		//真描边：按当前帧生成轮廓贴图，绘制本体覆盖之外的轮廓像素
		if (描边) {
			描边层.颜色 = 描边颜色;
			描边层.同步( this, frame );
			updateMatrix();
			描边层.绘制( this, NoosaScript.get(), camera(), matrix );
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
	public void destroy() {
		super.destroy();
		描边层.destroy();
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
						if(Dungeon.区域()==4){
							Sample.INSTANCE.play(Assets.Sounds.地毯, 1, Random.Float(0.96f, 1.05f));
						}
					} else if (Dungeon.level.map[heap.pos] == Terrain.EMPTY_SP) {

						if(Dungeon.区域()==5){
							Sample.INSTANCE.play(Assets.Sounds.瓷砖, 0.8f, Random.Float( 1.16f, 1.25f ) );
						}else if(Dungeon.区域()==4){
							Sample.INSTANCE.play(Assets.Sounds.瓷砖, 0.8f, Random.Float( 1.16f, 1.25f ) );
						}else if(Dungeon.区域()==3){
							Sample.INSTANCE.play(Assets.Sounds.金属板,0.8f,Random.Float(1.16f,1.25f));
						}else if(Dungeon.区域()==2){
							Sample.INSTANCE.play(Assets.Sounds.金属网,0.8f,Random.Float(1.16f,1.25f));
						}else
							Sample.INSTANCE.play(Assets.Sounds.STURDY, 0.8f, Random.Float( 1.16f, 1.25f ) );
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

		//发光物品：地上的堆也呈流光（叠加发光，不遮盖原图案），彩光 2 秒一循环
		if (visible&& heap != null&&
			(
					heap.type==Heap.Type.HEAP||
					heap.type==Heap.Type.FOR_SALE||
					heap.type==Heap.Type.CRYSTAL_CHEST
			)&&heap.size()>0&&heap.peek()!=null) {
			Item it = heap.peek();
			if (it.彩光()) {
				int c = com.watabou.utils.ColorMath.rainbow( Game.timeTotal / 2f );
				rm = gm = bm = 1f;
				ra = ((c >> 16) & 0xFF) / 255f * 0.6f;
				ga = ((c >> 8) & 0xFF) / 255f * 0.6f;
				ba = (c & 0xFF) / 255f * 0.6f;
			} else {
				单色流光( this, it );
			}
		}
	}

	//单色流光：按物品的 X光 标志给视觉元素叠加对应色光（黑光为压暗），无标志则不改动
	//亮度按呼吸曲线 2 秒一循环，与彩光节奏一致
	public static void 单色流光( com.watabou.noosa.Visual v, Item it ) {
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

	//血金光：红/白随机闪烁，每 0.25 秒换一次
	private static float 血金计时 = 0f;
	private static boolean 血金红 = false;
	private static void 血金随机( com.watabou.noosa.Visual v ) {
		血金计时 -= Game.elapsed;
		if (血金计时 <= 0f) {
			血金计时 = 0.25f;
			血金红 = Random.Float() < 0.5f;
		}
		v.rm = v.gm = v.bm = 1f;
		if (血金红) { v.ra = 0.6f; v.ga = 0f; v.ba = 0f; }
		else       { v.ra = v.ga = v.ba = 0.6f; }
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
