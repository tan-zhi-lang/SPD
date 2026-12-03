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
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.NPC;
import com.shatteredpixel.shatteredpixeldungeon.effects.DarkBlock;
import com.shatteredpixel.shatteredpixeldungeon.effects.EmoIcon;
import com.shatteredpixel.shatteredpixeldungeon.effects.Flare;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;
import com.shatteredpixel.shatteredpixeldungeon.effects.GlowBlock;
import com.shatteredpixel.shatteredpixeldungeon.effects.IceBlock;
import com.shatteredpixel.shatteredpixeldungeon.effects.ShieldHalo;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.范围圈;
import com.shatteredpixel.shatteredpixeldungeon.effects.Splash;
import com.shatteredpixel.shatteredpixeldungeon.effects.TorchHalo;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.FlameParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.SnowParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.火毒粒子;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.灵焰粒子;
import com.shatteredpixel.shatteredpixeldungeon.effects.红温;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.ui.CharHealthIndicator;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.glwrap.Matrix;
import com.watabou.glwrap.Vertexbuffer;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Game;
import com.watabou.noosa.MovieClip;
import com.watabou.noosa.NoosaScript;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.noosa.tweeners.AlphaTweener;
import com.watabou.noosa.tweeners.PosTweener;
import com.watabou.noosa.tweeners.Tweener;
import com.watabou.utils.Callback;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

import java.nio.Buffer;
import java.util.HashSet;

public class CharSprite extends MovieClip implements Tweener.Listener, MovieClip.Listener {
	
	// Color constants for floating text
	public static final int 默认白= 0xFFFFFF;
	public static final int POSITIVE = 0x00FF00;
	public static final int NEGATIVE = 0xFF0000;
	public static final int WARNING  = 0xFF8800;
	public static final int NEUTRAL  = 0xFFFF00;
	public static final int 增强绿= 0x00FF00;
	public static final int 削弱红= 0xFF4444;
	public static final int 警告橙= 0xFF8800;
	public static final int 魔法紫= 0x8800FF;
	public static final int 蓝色= 0x3399FF;
	public static final int 黑色= 0x000000;
	public static final int 中性黄= 0xFFFF00;

	public static final float DEFAULT_MOVE_INTERVAL = 0.1f;
	private static float moveInterval = DEFAULT_MOVE_INTERVAL;
	private static final float FLASH_INTERVAL	= 0.05f;

	//the amount the sprite is raised from flat when viewed in a raised perspective
	protected float perspectiveRaise    = 6 / 16f; //6 pixels

	//the width and height of the shadow are a percentage of sprite size
	//offset is the number of pixels the shadow is moved down or up (handy for some animations)
	protected boolean renderShadow  = false;
	protected float shadowWidth     = 1.2f;
	protected float shadowHeight    = 0.25f;
	protected float shadowOffset    = 0.25f;

	public boolean visibleOutOfFFOV = false;

	//描边效果开关，默认false（需要时置true即可生效）
	public boolean 描边 = true;
	//描边颜色，默认黑色=原效果；link(Char)时取自 ch.描边颜色
	public int 描边颜色 = 0x000000;
	//真描边层：仅绘制本体轮廓外的像素，不重复、不覆盖本体
	private final 真描边 描边层 = new 真描边();

	//食尸鬼系(食尸鬼/绿尸寒)倒地动画的多态入口，子类可覆写；默认无效果
	public void crumple() {
		//do nothing by default
	}

	public enum State {
		BURNING,
		火毒,
		灵焰,
		LEVITATING, INVISIBLE, PARALYSED,
		FROZEN,
		ILLUMINATED,
		燥热,
		CHILLED,
		DARKENED, MARKED, HEALING,
		SHIELDED,
		领域,
		范围,
		HEARTS, GLOWING, AURA
	}
	int color;
	int range;
	public void 领域(int color){
		this.color=color;
		this.range=-1;
		add(CharSprite.State.领域);
	}
	public void 领域(int color,int range){
		this.color=color;
		this.range=range;
		add(CharSprite.State.领域);
	}
	int 范围颜色;
	float 范围半径;
	//范围：只画外围边界圈，不填充、不与其他范围叠加色层（同精灵重复调用会替换旧圈）
	public void 范围(int color){
		this.范围颜色=color;
		this.范围半径=-1;
		add(CharSprite.State.范围);
	}
	public void 范围(int color,int range){
		this.范围颜色=color;
		this.范围半径=range;
		add(CharSprite.State.范围);
	}
	protected Animation idle;
	protected Animation run;
	protected Animation attack;
	protected Animation operate;
	protected Animation zap;
	protected Animation die;
	
	protected Callback animCallback;
	
	protected PosTweener motion;
	
	protected Emitter burning;
	protected Emitter 火毒;
	protected Emitter 灵焰;
	protected Emitter chilled;
	protected Emitter marked;
	protected Emitter levitation;
	protected Emitter healing;
	protected Emitter hearts;
	
	protected IceBlock iceBlock;
	protected 红温 红温;
	protected DarkBlock darkBlock;
	protected GlowBlock glowBlock;
	protected TorchHalo light;
	protected ShieldHalo shield;
	protected ShieldHalo 领域光环;
	protected 范围圈 范围边界;
	public AlphaTweener invisible;
	protected Flare aura;
	
	protected EmoIcon emo;
	protected CharHealthIndicator health;

	private Tweener jumpTweener;
	private Callback jumpCallback;

	protected float flashTime = 0;
	
	protected boolean sleeping = false;

	public Char ch;

	//used to prevent the actor associated with this sprite from acting until movement completes
	public volatile boolean isMoving = false;
	
	public CharSprite() {
		super();
		listener = this;
	}
	
	@Override
	public void play(Animation anim) {
		//某些NPC sprite未定义attack动画，anim为null时直接跳过，防止NPE
		if (anim == null) return;
		//Shouldn't interrupt the dieing animation
		if (curAnim == null || curAnim != die) {
			if(SPDSettings.加快()>1) {
				if (anim == idle||anim == run) {

				} else if(anim == attack||anim == zap){
					anim.delay = 1f / SPDSettings.加快();
				}else {
					anim.delay = 1f / SPDSettings.加快();
				}
			}
			if (anim == attack||anim == zap) {
				if(Dungeon.符文("太玄经")){
					if(anim == attack||anim == zap){
						anim.delay=1f/1000;
					}
				}else
				anim.完事延迟 = 1/30f;//打击手感/攻击后摇
			}
			if(SPDSettings.战斗快速()&&
			   Dungeon.hero()&&ch!=null&&ch!=Dungeon.hero&&ch.distance(Dungeon.hero)>Dungeon.hero.攻击范围()){
				if (anim == idle||anim == run) {

				}else
					anim.delay=1f/1000;
			}
            super.play(anim);
		}
	}
	
	//intended to be used for placing a character in the game world
	public void link( Char ch ) {
		linkVisuals( ch );
		
		this.ch = ch;
		ch.sprite = this;
		描边颜色 = ch.描边颜色;

		place( ch.pos );
		turnTo( ch.pos, Random.Int( Dungeon.level.length() ) );
		renderShadow = true;
		
		if (ch != Dungeon.hero) {
			if (health == null) {
				health = new CharHealthIndicator(ch);
			} else {
				health.target(ch);
			}
		}

		ch.updateSpriteState();
	}

	@Override
	public void destroy() {
		super.destroy();
		描边层.destroy();
		if (ch != null && ch.sprite == this){
			ch.sprite = null;
		}
	}

	//used for just updating a sprite based on a given character, not linking them or placing in the game
	public void linkVisuals( Char ch ){
		//do nothing by default
	}
	
	public PointF worldToCamera( int cell ) {
		
		final int csize = DungeonTilemap.SIZE;
		
		return new PointF(
			PixelScene.align(Camera.main, ((cell % Dungeon.level.width()) + 0.5f) * csize - width() * 0.5f),
			PixelScene.align(Camera.main, ((cell / Dungeon.level.width()) + 1.0f) * csize - height() - csize * perspectiveRaise)
		);
	}
	
	public void place( int cell ) {
		point( worldToCamera( cell ) );
	}

	public void 绿说(String text) {
		showStatus(0x00FF00,text);
	}
	public void 白说(String text) {
		showStatus(0x00FF00,text);
	}
	public void 红说(String text) {
		showStatus(0xFF4444,text);
	}
	public void 橙说(String text) {
		showStatus(0xFF8800,text);
	}
	public void 黄说(String text) {
		showStatus(0xFFFF00,text);
	}
	public void 蓝说(String text) {
		showStatus(0x3399FF,text);
	}
	public void 粉说(String text) {
		showStatus(0xFF4488,text);
	}
	public void 紫说(String text) {
		showStatus(0x8800FF,text);
	}
	public void 灰说(String text) {
		showStatus(0x999999,text);
	}
	public void 黑说(String text) {
		showStatus(0x000000,text);
	}
	public void 棕说(String text) {
		showStatus(0x8F4E35,text);
	}
	public void 青说(String text) {
		showStatus(0xb2f2ff,text);
	}
	public void 靛说(String text) {
		showStatus(0x2c0d49,text);
	}
	public void showStatus( int color, String text, Object... args ) {
		showStatusWithIcon(color, text, FloatingText.NO_ICON, args);
	}

	public void showStatusWithIcon( int color, int text, int icon, Object... args ){
		showStatusWithIcon(color,text+"",icon,args);
	}
	public void showStatusWithIcon( int color, float text, int icon, Object... args ){
		showStatusWithIcon(color,text+"",icon,args);
	}
	public void showStatusWithIcon( int color, String text, int icon, Object... args ) {
		if (visible) {
			if (args.length > 0) {
				text = Messages.format( text, args );
			}
			float x = destinationCenter().x;
			float y = destinationCenter().y - height()/2f;
			int pos = DungeonTilemap.worldToTile(x, y + height(), Dungeon.level.width());
			if (ch != null) {
				FloatingText.show( x, y, pos, text, color, icon, true );
			} else {
				FloatingText.show( x, y, -1, text, color, icon, true );
			}
		}
	}
	
	public void idle() {
		play(idle);
	}
	
	public void move( int from, int to ) {
		turnTo( from , to );

		play( run );
		
		motion = new PosTweener( this, worldToCamera( to ), moveInterval );
		motion.listener = this;
		parent.add( motion );

		isMoving = true;
		
		if (visible && Dungeon.level.water[from] && ch != null && !ch.flying) {
			GameScene.ripple( from );
		}

	}
	
	public static void setMoveInterval( float interval){
		moveInterval = interval;
	}
	
	//returns where the center of this sprite will be after it completes any motion in progress
	public PointF destinationCenter(){
		PosTweener motion = this.motion;
		if (motion != null && motion.elapsed >= 0){
			return new PointF(motion.end.x + width()/2f, motion.end.y + height()/2f);
		} else {
			return center();
		}
	}
	
	public void interruptMotion() {
		if (motion != null) {
			motion.stop(false);
		}
	}
	
	public void attack( int cell ) {
		attack( cell, null );
	}
	
	public synchronized void attack( int cell, Callback callback ) {
		animCallback = callback;
		turnTo( ch.pos, cell );
		play( attack );
	}

	public void operate() {
		operate( ch.pos, null );
	}
	public void operate( int cell ) {
		operate( cell, null );
	}
	public void operate(Callback callback) {
		operate( ch.pos, callback );
	}

	public synchronized void operate( int cell, Callback callback ) {
		animCallback = callback;
		turnTo( ch.pos, cell );
		play( operate );
	}
	
	public void zap( int cell ) {
		zap( cell, null );
	}
	
	public synchronized void zap( int cell, Callback callback ) {
		animCallback = callback;
		turnTo( ch.pos, cell );
		play( zap );
		ch.sprite.滑稽();
	}
	
	public void turnTo( int from, int to ) {
		int fx = from % Dungeon.level.width();
		int tx = to % Dungeon.level.width();
		if (tx > fx) {
			flipHorizontal = false;
		} else if (tx < fx) {
			flipHorizontal = true;
		}
	}

	public void jump( int from, int to, Callback callback ) {
		float distance = Math.max( 1f, Dungeon.level.trueDistance( from, to ));
		jump( from, to, distance * 2, distance * 0.1f, callback );
	}

	public void jump( int from, int to, float height, float duration,  Callback callback ) {
		jumpCallback = callback;

		jumpTweener = new JumpTweener( this, worldToCamera( to ), height, duration );
		jumpTweener.listener = this;
		parent.add( jumpTweener );

		turnTo( from, to );
	}

	public void die() {
		sleeping = false;
		processStateRemoval( State.PARALYSED );
		play( die );

		hideEmo();
		
		if (health != null){
			health.killAndErase();
		}
	}
	public void 速度die() {
		sleeping = false;
		processStateRemoval( State.PARALYSED );
//		play( die );

		hideEmo();

		if (health != null){
			health.killAndErase();
		}

		//不播死亡动画也必须移除贴图，否则尸体会永久留在场景里
		if (parent != null){
			parent.add( new AlphaTweener( this, 0, 3f ) {
				@Override
				protected void onComplete() {
					CharSprite.this.killAndErase();
				}
			} );
		}
	}

	public Emitter emitter() {
		Emitter emitter = GameScene.emitter();
		if (emitter != null) emitter.pos( this );
		return emitter;
	}
	
	public Emitter centerEmitter() {
		Emitter emitter = GameScene.emitter();
		if (emitter != null) emitter.pos( center() );
		return emitter;
	}
	
	public Emitter bottomEmitter() {
		Emitter emitter = GameScene.emitter();
		if (emitter != null) emitter.pos( x, y + height, width, 0 );
		return emitter;
	}

	public void burst( final int color) {
		if (visible) {
			Splash.at( center(), color, 4 );
		}
	}
	public void burst( final int color, int n ) {
		if (visible) {
			Splash.at( center(), color, n );
		}
	}

	public void bloodBurstA( PointF from, float damage ) {
		if (visible) {
			PointF c = center();
			int n = (int)Math.min( 9 * Math.sqrt( (double)damage / ch.HT ), 9 );
			Splash.at( c, PointF.angle( from, c ), 3.1415926f / 2, blood(), n );
		}
	}

	public int blood() {
		return 0xFFBB0000;
	}
	
	public void flash() {
		ra = ba = ga = 1f;
		flashTime = FLASH_INTERVAL;
	}

	private final HashSet<State> stateAdditions = new HashSet<>();

	public void add( State state ) {
		//instant as it just changes an animation property that will get read later
		if (state == State.PARALYSED){
			paused = true;
		} else {
			synchronized (State.class) {
				stateRemovals.remove(state);
				stateAdditions.add(state);
			}
		}
	}

	private int auraColor = 0;
	private int auraRays = 0;

	//Aura needs color and ray count data too
	public void aura( int color, int nRays ){
		add(State.AURA);
		auraColor = color;
		auraRays = nRays;
	}

	protected synchronized void processStateAddition( State state ) {
		switch (state) {
			case BURNING:
				if (burning != null) burning.on = false;
				burning = emitter();
				burning.pour(FlameParticle.FACTORY, 0.06f);
				if (visible) {
					Sample.INSTANCE.play(Assets.Sounds.BURNING);
				}
				break;
			case 火毒:
				if (火毒 != null) 火毒.on = false;
				火毒 = emitter();
				火毒.pour(火毒粒子.FACTORY,0.06f);
				if (visible) {
					Sample.INSTANCE.play(Assets.Sounds.BURNING);
				}
				break;
			case 灵焰:
				if (灵焰 != null) 灵焰.on = false;
				灵焰 = emitter();
				灵焰.pour(灵焰粒子.FACTORY,0.06f);
				if (visible) {
					Sample.INSTANCE.play(Assets.Sounds.BURNING);
				}
				break;
			case LEVITATING:
				if (levitation != null) levitation.on = false;
				levitation = emitter();
				levitation.pour(Speck.factory(Speck.JET), 0.02f);
				break;
			case INVISIBLE:
				if (invisible != null) invisible.killAndErase();
				if(ch instanceof Hero)
					invisible = new AlphaTweener(this, 0.4f, 0.4f);
				else if(ch instanceof NPC)
					invisible = new AlphaTweener(this, 0.4f, 0.4f);
				else
					invisible = new AlphaTweener(this, 0, 0);
				if (parent != null) {
					parent.add(invisible);
				} else{
					if(ch instanceof Hero)
						alpha(0.4f);
					else if(ch instanceof NPC)
						alpha(0.4f);
					else
						alpha(0f);
				}
				break;
			case PARALYSED:
				paused = true;
				break;
			case FROZEN:
				if (iceBlock != null) iceBlock.killAndErase();
				iceBlock = IceBlock.freeze(this);
				break;
			case ILLUMINATED:
				if (light != null) light.putOut();
				GameScene.effect(light = new TorchHalo(this));
				break;
			case 燥热:
				if (红温 != null) 红温.killAndErase();
				红温 = 红温.freeze(this);
				break;
			case CHILLED:
				if (chilled != null) chilled.on = false;
				chilled = emitter();
				chilled.pour(SnowParticle.FACTORY, 0.1f);
				break;
			case DARKENED:
				if (darkBlock != null) darkBlock.killAndErase();
				darkBlock = DarkBlock.darken(this);
				break;
			case MARKED:
				if (marked != null) marked.on = false;
				marked = emitter();
				marked.pour(ShadowParticle.UP, 0.1f);
				break;
			case HEALING:
				if (healing != null) healing.on = false;
				healing = emitter();
				healing.pour(Speck.factory(Speck.HEALING), 0.5f);
				break;
			case SHIELDED:
				if (shield != null) shield.killAndErase();
				GameScene.effect(shield = new ShieldHalo(this));
				break;
			case 领域:
				if (领域光环 != null) 领域光环.killAndErase();

				if(range==-1)
				GameScene.effect(领域光环 = new ShieldHalo(this,color));
				else
				GameScene.effect(领域光环 = new ShieldHalo(this,color,range));
				break;
			case 范围:
				if (范围边界 != null) 范围边界.killAndErase();

				GameScene.effect(范围边界 = new 范围圈(this, 范围颜色, 范围半径));
				break;
			case HEARTS:
				if (hearts != null) hearts.on = false;
				hearts = emitter();
				hearts.pour(Speck.factory(Speck.HEART), 0.5f);
				break;
			case GLOWING:
				if (glowBlock != null) glowBlock.killAndErase();
				glowBlock = GlowBlock.lighten(this);
				break;
			case AURA:
				if (aura != null)   aura.killAndErase();
				float size = Math.max(width(), height());
				size = Math.max(size+4, 16);
				aura = new Flare(auraRays, size);
				aura.angularSpeed = 90;
				aura.color(auraColor, true);
				aura.visible = visible;

				if (parent != null) {
					aura.show(this, 0);
				}
				break;
		}
	}

	private final HashSet<State> stateRemovals = new HashSet<>();

	public void remove( State state ) {
		//instant as it just changes an animation property that will get read later
		if (state == State.PARALYSED){
			paused = false;
		} else {
			synchronized (State.class) {
				stateAdditions.remove(state);
				stateRemovals.add(state);
			}
		}
	}

	public void clearAura(){
		remove(State.AURA);
	}

	protected synchronized void processStateRemoval( State state ) {
		switch (state) {
			case BURNING:
				if (burning != null) {
					burning.on = false;
					burning = null;
				}
				break;
			case 火毒:
				if (火毒 != null) {
					火毒.on = false;
					火毒 = null;
				}
				break;
			case 灵焰:
				if (灵焰 != null) {
					灵焰.on = false;
					灵焰 = null;
				}
				break;
			case LEVITATING:
				if (levitation != null) {
					levitation.on = false;
					levitation = null;
				}
				break;
			case INVISIBLE:
				if (invisible != null) {
					invisible.killAndErase();
					invisible = null;
				}
				alpha(1f);
				break;
			case PARALYSED:
				paused = false;
				break;
			case FROZEN:
				if (iceBlock != null) {
					iceBlock.melt();
					iceBlock = null;
				}
				break;
			case ILLUMINATED:
				if (light != null) {
					light.putOut();
					light = null;
				}
				break;
			case 燥热:
				if (红温 != null) {
					红温.melt();
					红温 = null;
				}
				break;
			case CHILLED:
				if (chilled != null) {
					chilled.on = false;
					chilled = null;
				}
				break;
			case DARKENED:
				if (darkBlock != null) {
					darkBlock.lighten();
					darkBlock = null;
				}
				break;
			case MARKED:
				if (marked != null) {
					marked.on = false;
					marked = null;
				}
				break;
			case HEALING:
				if (healing != null) {
					healing.on = false;
					healing = null;
				}
				break;
			case SHIELDED:
				if (shield != null) {
					shield.putOut();
				}
				break;
			case 领域:
				if (领域光环 != null) {
					领域光环.putOut();
				}
				break;
			case 范围:
				if (范围边界 != null) {
					范围边界.putOut();
				}
				break;
			case HEARTS:
				if (hearts != null) {
					hearts.on = false;
					hearts = null;
				}
				break;
			case GLOWING:
				if (glowBlock != null){
					glowBlock.darken();
					glowBlock = null;
				}
				break;
			case AURA:
				if (aura != null){
					aura.killAndErase();
					aura = null;
				}
				break;
		}
	}
	
	@Override
	public void update() {
		if (paused && ch != null && curAnim != null && !curAnim.looped && !finished){
			listener.onComplete(curAnim);
			finished = true;
		}

		if(ch!=null){
			scale.x=ch.大小();
			scale.y=ch.大小();
			if(ch.折叠屏)scale.y=0.1f;
		}
		super.update();
		
		if (flashTime > 0 && (flashTime -= Game.elapsed) <= 0) {
			resetColor();
		}

		synchronized (State.class) {
			for (State s : stateAdditions) {
				processStateAddition(s);
			}
			stateAdditions.clear();
			for (State s : stateRemovals) {
				processStateRemoval(s);
			}
			stateRemovals.clear();
		}

		if (burning != null) {
			burning.visible = visible;
		}
		if (火毒 != null) {
			火毒.visible = visible;
		}
		if (灵焰 != null) {
			灵焰.visible = visible;
		}
		if (levitation != null) {
			levitation.visible = visible;
		}
		if (iceBlock != null) {
			iceBlock.visible = visible;
		}
		if (light != null) {
			light.visible = visible;
		}
		if (chilled != null) {
			chilled.visible = visible;
		}
		if (darkBlock != null) {
			darkBlock.visible = visible;
		}
		if (marked != null) {
			marked.visible = visible;
		}
		if (healing != null) {
			healing.visible = visible;
		}
		if (hearts != null) {
			hearts.visible = visible;
		}
		//shield fx updates its own visibility
		if (aura != null) {
			if (aura.parent == null) {
				aura.show(this, 0);
			}
			aura.visible = visible;
			aura.point(center());
		}
		if (glowBlock != null){
			glowBlock.visible =visible;
		}

		if (sleeping) {
			showSleep();
		}
		synchronized (EmoIcon.class) {
			if (emo != null && emo.alive) {
				emo.visible = visible;
			}
		}
	}
	
	@Override
	public void resetColor() {
		super.resetColor();
		if (invisible != null){
			alpha(0.4f);
		}
	}
	
	public void showSleep() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.Sleep)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.Sleep(this);
				emo.visible = visible;
			}
		}
		idle();
	}
	
	public void hideSleep() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.Sleep) {
				emo.killAndErase();
				emo = null;
			}
		}
	}
	
	public void showAlert() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			||invisible!=null)return;
			if (!(emo instanceof EmoIcon.Alert)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.Alert(this);
				emo.visible = visible;
			}
		}
	}
	
	public void hideAlert() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.Alert) {
				emo.killAndErase();
				emo = null;
			}
		}
	}

	public void showLost() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.Lost)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.Lost(this);
				emo.visible = visible;
			}
		}
	}

	public void hideLost() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.Lost) {
				emo.killAndErase();
				emo = null;
			}
		}
	}


	public void showInvestigate() {
		synchronized (EmoIcon.class) {
			if (!(emo instanceof EmoIcon.Investigate)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.Investigate(this);
				emo.visible = visible;
			}
		}
	}

	public void hideInvestigate() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.Investigate) {
				emo.killAndErase();
				emo = null;
			}
		}
	}
	public void 无语() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.无语)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.无语(this);
				emo.visible = visible;
			}
		}
	}

	public void 无语x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.无语) {
				emo.killAndErase();
				emo = null;
			}
		}
	}

	public void 扣6() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.扣6)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.扣6(this);
				emo.visible = visible;
			}
		}
	}

	public void 扣6x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.扣6) {
				emo.killAndErase();
				emo = null;
			}
		}
	}

	public void 愤怒() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.愤怒)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.愤怒(this);
				emo.visible = visible;
			}
		}
	}

	public void 愤怒x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.愤怒) {
				emo.killAndErase();
				emo = null;
			}
		}
	}

	public void 爱心() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.爱心)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.爱心(this);
				emo.visible = visible;
			}
		}
	}

	public void 爱心x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.爱心) {
				emo.killAndErase();
				emo = null;
			}
		}
	}

	public void 礼物() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.礼物)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.礼物(this);
				emo.visible = visible;
			}
		}
	}

	public void 礼物x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.礼物) {
				emo.killAndErase();
				emo = null;
			}
		}
	}


	public void 微笑() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.微笑)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.微笑(this);
				emo.visible = visible;
			}
		}
	}

	public void 微笑x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.微笑) {
				emo.killAndErase();
				emo = null;
			}
		}
	}
	public void 滑稽() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.滑稽)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.滑稽(this);
				emo.visible = visible;
			}
		}
	}

	public void 滑稽x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.滑稽) {
				emo.killAndErase();
				emo = null;
			}
		}
	}


	public void 歪嘴() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.歪嘴)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.歪嘴(this);
				emo.visible = visible;
			}
		}
	}

	public void 歪嘴x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.歪嘴) {
				emo.killAndErase();
				emo = null;
			}
		}
	}
	public void 吃瓜() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.吃瓜)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.吃瓜(this);
				emo.visible = visible;
			}
		}
	}

	public void 吃瓜x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.吃瓜) {
				emo.killAndErase();
				emo = null;
			}
		}
	}

	public void 哭泣() {
		if(Dungeon.更改玩法(更改玩法.塔防地牢))return;
		synchronized (EmoIcon.class) {
			if((ch!=null&&ch.hasbuff(Invisibility.class))
			   ||invisible!=null)return;
			if (!(emo instanceof EmoIcon.哭泣)) {
				if (emo != null) {
					emo.killAndErase();
				}
				emo = new EmoIcon.哭泣(this);
				emo.visible = visible;
			}
		}
	}

	public void 哭泣x() {
		synchronized (EmoIcon.class) {
			if (emo instanceof EmoIcon.哭泣) {
				emo.killAndErase();
				emo = null;
			}
		}
	}

	public void hideEmo(){
		synchronized (EmoIcon.class) {
			if (emo != null) {
				emo.killAndErase();
				emo = null;
			}
		}
	}
	
	@Override
	public void kill() {
		super.kill();
		
		hideEmo();
		
		for( State s : State.values()){
			processStateRemoval(s);
		}
		
		if (health != null){
			health.killAndErase();
		}
	}

	private float[] shadowMatrix = new float[16];

	@Override
	protected void updateMatrix() {
		super.updateMatrix();
		Matrix.copy(matrix, shadowMatrix);
		Matrix.translate(shadowMatrix,
				(width * (1f - shadowWidth)) / 2f,
				(height * (1f - shadowHeight)) + shadowOffset);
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
	public void onComplete( Tweener tweener ) {
		if (tweener == jumpTweener) {

			if (visible && Dungeon.level.water[ch.pos] && !ch.flying) {
				GameScene.ripple( ch.pos );
			}
			if (jumpCallback != null) {
				jumpCallback.call();
			}
			GameScene.sortMobSprites();

		} else if (tweener == motion) {

			synchronized (this) {
				isMoving = false;

				motion.killAndErase();
				motion = null;
				if (ch != null) ch.onMotionComplete();

				GameScene.sortMobSprites();
				notifyAll();
			}

		}
	}

	@Override
	public synchronized void onComplete( Animation anim ) {
		
		if (animCallback != null) {
			Callback executing = animCallback;
			animCallback = null;
			executing.call();
		} else {
			
			if (anim == attack) {
				
				idle();
				ch.onAttackComplete();
				
			} else if (anim == operate) {
				
				idle();
				ch.onOperateComplete();
				
			}
			
		}
	}

	private static class JumpTweener extends Tweener {

		public CharSprite visual;

		public PointF start;
		public PointF end;

		public float height;

		public JumpTweener( CharSprite visual, PointF pos, float height, float time ) {
			super( visual, time );

			this.visual = visual;
			start = visual.point();
			end = pos;

			this.height = height;
		}

		@Override
		protected void updateValues( float progress ) {
			float hVal = -height * 4 * progress * (1 - progress);
			visual.point( PointF.inter( start, end, progress ).offset( 0, hVal ) );
			visual.shadowOffset = 0.25f - hVal*0.8f;
		}
	}
}
