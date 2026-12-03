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

package com.shatteredpixel.shatteredpixeldungeon.ui;

import static com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene.uiCamera;
import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;
import static com.shatteredpixel.shatteredpixeldungeon.算法.日期;

import com.badlogic.gdx.Gdx;
import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.watabou.noosa.audio.Sample;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDAction;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Regeneration;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.effects.CircleArc;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.Holiday;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndHero;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndKeyBindings;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.input.GameAction;
import com.watabou.noosa.BitmapText;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.NinePatch;
import com.watabou.noosa.RenderedText;
import com.watabou.noosa.particles.Emitter;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.ColorMath;
import com.watabou.utils.GameMath;
import com.watabou.utils.PointF;

public class StatusPane extends Component {

	private NinePatch bg;
	private Image avatar;
	private Button heroInfo;
	public static float talentBlink;
	private float warning;

	public static final float FLASH_RATE = (float)(Math.PI*2.5f); //1.5 blinks per second
	//闪烁
	private int lastTier = 0;

	private static final int 状态图标尺寸 = 10;
	private static final int 状态图标间距 = 0;

	//potentially extends the hero portrait space to avoid some cutouts
	public static float heroPaneExtraWidth = 0;
	private NinePatch heroPaneCutout;
	private Image hpCutout;
	private Image Barrier;
	private Image 血条;
	private BitmapText 血条文本;
	
	private Image 法力条框;
	private Image 法力条;
	private BitmapText 法力条文本;
	private Image 绿条框;
	private Image 绿条;
	private BitmapText 绿条文本;
	private Button heroInfoOnBar;

	private Image exp;
	private Image 红条阈值15;
	private Image 红条阈值40;
	private Image 红条阈值50;
	private Image 红条阈值60;
	private Image 蓝条阈值60;
	private Image 绿条阈值150;
	private Image 绿条阈值300;
	private Image 绿条阈值450;
	private Image 绿条饥饿区;
	private Image 绿条饱腹区;
	private BitmapText expText;
	private BitmapText date;
	private BitmapText fps;
	private RenderedText 区域;
	private BitmapText time;
	private RenderedText day;

	private int lastLvl = -1;

	private BitmapText level;

	private BuffIndicator buffs;
	private Compass compass;

	private BusyIndicator busy;
	
	private RenderedText busytime;
	private CircleArc counter;

	private boolean 横屏;

	public StatusPane( boolean 横屏){
		super();

		String asset=switch(Holiday.getCurrentHoliday()){
			case NONE-> SPDSettings.透明界面()?Assets.Interfaces.STATUS透明:Assets.Interfaces.STATUS;
			default-> SPDSettings.透明界面()?Assets.Interfaces.STATUS透明:Assets.Interfaces.STATUS;
			case 愚人节-> Assets.Interfaces.STATUS愚人;
//			case 春节-> Assets.Interfaces.STATUS春节;
//			case 圣诞节-> Assets.Interfaces.STATUS圣诞;
			
		};

		this.横屏 = 横屏;
		
		bg = new NinePatch( asset, 0, 0, 128, 38, 85, 0, 45, 0 );
		add( bg );

		heroPaneCutout = new NinePatch(asset, 0, 0, 5, 36, 4, 0, 0, 0);
		heroPaneCutout.visible = false;
		add(heroPaneCutout);

		hpCutout = new Image(asset, 90, 0, 12, 9);
		hpCutout.visible = false;
		add(hpCutout);

		heroInfo = new Button(){
			@Override
			protected void onPointerDown() {
				Sample.INSTANCE.play( Assets.Sounds.CLICK );
				bg.brightness(1.2f);
				heroPaneCutout.brightness(1.2f);
			}

			@Override
			protected void onPointerUp() {
				bg.resetColor();
				heroPaneCutout.resetColor();
			}

			@Override
			protected void onClick () {
				Camera.main.panTo( Dungeon.hero.sprite.center(), 5f );
				GameScene.show( new WndHero() );
			}
			
			@Override
			public GameAction keyAction() {
				return SPDAction.HERO_INFO;
			}

			@Override
			protected String hoverText() {
				return Messages.titleCase(Messages.get(WndKeyBindings.class, "hero_info"));
			}
		};
		add(heroInfo);

		avatar = HeroSprite.avatar( Dungeon.hero );
		add( avatar );

		talentBlink = 0;

		compass = new Compass( Statistics.amuletObtained ? Dungeon.level.entrance() : Dungeon.level.exit() );
		add( compass );
		
		血条 = new Image(asset, 0, 42, 50, 4);
		add(血条);

		Barrier = new Image(asset, 0, 54, 50, 4);
		add(Barrier);



		血条文本 = new BitmapText(PixelScene.pixelFont);
		血条文本.alpha(0.6f);
		add(血条文本);
		
		法力条= new Image(asset,0,46,50,4);
		add(法力条);
		法力条框= new Image(asset,0,58,53,8);
		addToBack(法力条框);
		
		法力条文本= new BitmapText(PixelScene.pixelFont);
		法力条文本.alpha(0.6f);
		add(法力条文本);
		
		绿条 = new Image(asset, 0, 50, 50, 4);
		add(绿条);
		绿条框 = new Image(asset, 0, 58, 53, 8);
		addToBack(绿条框);

		绿条饥饿区 = new Image(asset, 0, 50, 17, 4);
		绿条饥饿区.tint(1,1,1,1);
		绿条饥饿区.alpha(0.25f);
		add(绿条饥饿区);

		绿条饱腹区 = new Image(asset, 33, 50, 17, 4);
		绿条饱腹区.tint(0,0,0,0);
		绿条饱腹区.alpha(0.3f);
		add(绿条饱腹区);

		绿条文本 = new BitmapText(PixelScene.pixelFont);
		绿条文本.alpha(0.6f);
		add(绿条文本);
		
		
		heroInfoOnBar = new Button(){
			@Override
			protected void onPointerDown() {
				Sample.INSTANCE.play( Assets.Sounds.CLICK );
				bg.brightness(1.2f);
				heroPaneCutout.brightness(1.2f);
			}

			@Override
			protected void onPointerUp() {
				bg.resetColor();
				heroPaneCutout.resetColor();
			}

			@Override
			protected void onClick () {
				Camera.main.panTo( Dungeon.hero.sprite.center(), 5f );
				GameScene.show( new WndHero() );
			}
		};
		add(heroInfoOnBar);

		exp = new Image(asset, 0, 38, 16, 4);
		add( exp );

		红条阈值15=new Image(asset,0,38,1,4);
		红条阈值40=new Image(asset,0,38,1,4);
		红条阈值50=new Image(asset,0,38,1,4);
		红条阈值60=new Image(asset,0,38,1,4);
		绿条阈值150=new Image(asset,0,38,1,4);
		绿条阈值300=new Image(asset,0,38,1,4);
		绿条阈值450=new Image(asset,0,38,1,4);

		红条阈值15.scale.set(new PointF(0.5f,1));
		红条阈值40.scale.set(new PointF(0.5f,1));
		红条阈值50.scale.set(new PointF(0.5f,1));
		红条阈值60.scale.set(new PointF(0.5f,1));
		绿条阈值150.scale.set(new PointF(0.5f,1));
		绿条阈值300.scale.set(new PointF(0.5f,1));
		绿条阈值450.scale.set(new PointF(0.5f,1));

		add(红条阈值15);
		add(红条阈值40);
		add(红条阈值50);
		add(红条阈值60);

		add(绿条阈值150);
		add(绿条阈值300);
		add(绿条阈值450);

		expText = new BitmapText(PixelScene.pixelFont);
		expText.hardlight( 0xFFFFAA );
		expText.alpha(0.6f);
		add(expText);
		date = new BitmapText( 日期(), PixelScene.pixelFont);
		add(date);
		fps = new BitmapText("FPS:"+Gdx.graphics.getFramesPerSecond(),PixelScene.pixelFont);
		add(fps);

		区域 = new RenderedText("第"+Dungeon.区域()+"区",32);
		add(区域);

		time = new BitmapText( Dungeon.地牢时间(), PixelScene.pixelFont);
		add(time);
		
		day = new RenderedText( "第"+Dungeon.地牢天数+"天",32);
//		add(day);

		level = new BitmapText( PixelScene.pixelFont);
		level.hardlight( 0xFFFFAA );
		add( level );

		buffs = new BuffIndicator( Dungeon.hero);
		buffs.图标尺寸 = 状态图标尺寸;
		buffs.图标间距 = 状态图标间距;
		add( buffs );

		busy = new BusyIndicator();
		add( busy );
		busytime = new RenderedText("回合差"+ kw2((1f - Actor.now()%1f)%1f)
				, 32);
		add(busytime);

		counter = new CircleArc(18, 4.25f);
		counter.color( 0xAAAAAA, true );
//		counter.color( 0x808080, true );
		counter.show(this, busy.center(), 0f);
	}
	float 文本大小=0.68f;//0.5
	@Override
	protected void layout() {

		height = 横屏 ? 39 : 35;

		bg.x = x + heroPaneExtraWidth;
		bg.y = y;
		bg.size( width, bg.height );

		avatar.x = bg.x - avatar.width / 2f + 15;
		avatar.y = bg.y - avatar.height / 2f + (横屏 ? 15 : 14);
		PixelScene.align(avatar);
		
		heroInfo.setRect( x, y, 30, 横屏 ? 40 : 35 );

		compass.x = avatar.x + avatar.width / 2f - compass.origin.x;
		compass.y = avatar.y + avatar.height / 2f - compass.origin.y;
		PixelScene.align(compass);
		
			exp.x = x+2;
			exp.y = y+30;
		float 阈值=0.5f;
		血条.x  = Barrier.x = x + 30;
		红条阈值15.x=血条.x+15*阈值;
		红条阈值40.x=血条.x+40*阈值;
		红条阈值50.x=血条.x+50*阈值;
		红条阈值60.x=血条.x+60*阈值;
		红条阈值15.y =红条阈值40.y =红条阈值50.y =红条阈值60.y
				=血条.y = Barrier.y  = y+2;

		血条文本.scale.set(PixelScene.align(文本大小));
		血条文本.x = 血条.x + 1;
		血条文本.y = 血条.y + (血条.height - (血条文本.baseLine()+ 血条文本.scale.y))/2f;
		血条文本.y -= 0.001f; //prefer to be slightly higher
		PixelScene.align(血条文本);
		法力条框.x= 血条.x-1;
		法力条框.y= 血条.y+ 法力条.height()+1;
		法力条.x= 血条.x;
		法力条.y  = 血条.y + 法力条.height()+2;
		
		法力条文本.scale.set(PixelScene.align(文本大小));
		法力条文本.x = 法力条.x + 1;
		法力条文本.y = 法力条.y + (法力条.height - (法力条文本.baseLine()+ 法力条文本.scale.y))/2f;
		法力条文本.y -= 0.001f; //prefer to be slightly higher
		PixelScene.align(法力条文本);

		if(Dungeon.更改玩法(更改玩法.简单模式)||Dungeon.更改玩法(更改玩法.塔防地牢)){
			法力条.alpha0();
			法力条文本.alpha0();
			法力条框.alpha0();
		}
		
		绿条框.x=法力条框.x;
		绿条框.y=法力条框.y-2+绿条框.height();
		绿条.x=法力条.x;

		float 最大饱食=Hunger.饱食上限();
		float 绿条宽度=100f*阈值;
		绿条阈值150.x=绿条.x+绿条宽度*150f/最大饱食;
		绿条阈值300.x=绿条.x+绿条宽度*300f/最大饱食;
		绿条阈值450.x=绿条.x+绿条宽度*450f/最大饱食;
		绿条饥饿区.x=绿条.x;
		绿条饥饿区.scale.set(new PointF(绿条宽度*Hunger.饥饿线/最大饱食/17f,1));
		绿条饱腹区.x=绿条.x+绿条宽度*Hunger.饱腹线/最大饱食;
		绿条饱腹区.scale.set(new PointF(绿条宽度*(最大饱食-Hunger.饱腹线)/最大饱食/17f,1));
		绿条阈值150.y=绿条阈值300.y=绿条阈值450.y=
		绿条饥饿区.y=绿条饱腹区.y=绿条.y=法力条.y+绿条.height()+2;

		绿条文本.scale.set(PixelScene.align(文本大小));
		绿条文本.x=绿条.x+1;
		绿条文本.y=绿条.y+(绿条.height-(绿条文本.baseLine()+绿条文本.scale.y))/2f;
		绿条文本.y-=0.001f; //prefer to be slightly higher
		PixelScene.align(绿条文本);
		红条阈值15.alpha0();
		红条阈值40.alpha0();
		红条阈值50.alpha0();
		红条阈值60.alpha0();
		if(Dungeon.更改玩法(更改玩法.简单模式)||Dungeon.更改玩法(更改玩法.塔防地牢)||Dungeon.hero.heroClass(HeroClass.机器)){
			绿条阈值150.alpha0();
			绿条阈值300.alpha0();
			绿条阈值450.alpha0();
			绿条饥饿区.alpha0();
			绿条饱腹区.alpha0();
			绿条.alpha0();
			绿条文本.alpha0();
			绿条框.alpha0();
		}

		Barrier.alpha0();
		heroInfoOnBar.setRect(heroInfo.right(), y, 50, 9);
			
		expText.scale.set(PixelScene.align(文本大小));
		expText.x = exp.x + 1;
		expText.y = exp.y + (exp.height - (expText.baseLine()+expText.scale.y))/2f;
		expText.y -= 0.001f; //prefer to be slightly higher
		PixelScene.align(expText);



		date.scale.set(PixelScene.align(0.67f));
		date.measure();
		PixelScene.align(date);

		fps.scale.set(PixelScene.align(0.67f));
		fps.measure();
		PixelScene.align(fps);

		区域.scale.set(0.165f);
		区域.measure();
		PixelScene.align(区域);

		time.scale.set(PixelScene.align(0.75f));
		time.measure();
		PixelScene.align(time);
		
		day.scale.set(0.165f);
		day.measure();
		PixelScene.align(day);
		
		buffs.setRect( x + 31+3+1, y + 7+9+ 绿条.height(), 50, 状态图标尺寸 );
		
		busy.x = x + 1;
		busy.y = y + 37;
		
		busytime.scale.set(0.135f);
		busytime.measure();
		PixelScene.align(busytime);
		
		
		counter.point(busy.center());
	}
	
	private static final int[] warningColors = new int[]{0x660000, 0xCC0000, 0x660000};

	private float oldHP = 0;
	private float old绿 = 0;
	private float old法力 = 0;

	@SuppressWarnings("DefaultLocale")
	@Override
	public void update() {
		super.update();

		float health = Dungeon.hero.HP;
		float max = Dungeon.hero.HT;
		float hunger = 0;
		if(Dungeon.hero.hasbuff(Hunger.class))
			hunger=Dungeon.hero.buff(Hunger.class).hunger();
		float maxhunger= Hunger.饱食上限();


		float hungerDelay = Dungeon.hero.buff(Hunger.class).饥饿速度();

		float shield = Dungeon.hero.shielding();

		float 护甲 = Dungeon.hero.护甲;
		float 最大护甲 = Dungeon.hero.最大护甲;

		float 恢复速度=0;
		//+40%即2->2.8，50->35
		if(Dungeon.hero.isAlive())恢复速度=Dungeon.hero.护甲恢复();

		if(!Dungeon.hero.isAlive()){
			绿条阈值150.alpha0();
			绿条阈值300.alpha0();
			绿条饥饿区.alpha0();
			绿条饱腹区.alpha0();
		}

		if (!Dungeon.hero.isAlive()) {
			avatar.tint(0x000000, 0.5f);
		} else if ((health/max) < 0.334f) {
			warning += Game.elapsed * 5f *(0.4f - (health/max));
			warning %= 1f;
			avatar.tint(ColorMath.interpolate(warning, warningColors), 0.5f );
		} else if (talentBlink > 0.33f){ //stops early so it doesn't end in the middle of a blink
			talentBlink -= Game.elapsed;
			avatar.tint(1, 1, 0, (float)Math.abs(Math.cos(talentBlink*FLASH_RATE))/2f);
		} else {
			avatar.resetColor();
		}
		
		if (oldHP ==0)
			oldHP = health;
		if (old绿 ==0)
			old绿 = hunger;
		if (old法力 ==0)
			old法力 = 护甲;

		//缓冲：数值变化时缓慢跟随（掉血和回血都缓冲）
		float k = (float)Math.pow( Dungeon.缓冲(), Game.elapsed );
		oldHP = health + (oldHP - health) * k;
		old绿 = hunger + (old绿 - hunger) * k;
		old法力 = 护甲 + (old法力 - 护甲) * k;

		血条.scale.x = Math.max( 0, Math.min( 1, oldHP / max ) );
		绿条.scale.x = Math.max( 0, Math.min( 1, old绿 / Hunger.饱食上限() ) );
		法力条.scale.x = 最大护甲 > 0 ? Math.max( 0, Math.min( 1, old法力 / 最大护甲 ) ) : 0;
		Barrier.scale.x = 0;
		
		float 血量变化=0;
		if(Dungeon.hero.hasbuff(Hunger.class)){
			if(Dungeon.hero.buff(Hunger.class).isStarving()){
				血量变化-=Dungeon.hero.buff(Hunger.class).饥饿伤害();
			}else if(!Dungeon.hero.满血()&&Dungeon.hero.hasbuff(Regeneration.class)){
				血量变化+=Dungeon.hero.buff(Regeneration.class).再生生命();
			}
		}

		if(Dungeon.更改玩法(更改玩法.塔防地牢)||Dungeon.hero.heroClass(HeroClass.机器)){
			血条文本.text(kw2(health)+"/"+kw2(max));
		}else {
			if(血量变化>0){
				血条文本.text(kw2(health)+"+"+kw2(血量变化)+"/"+kw2(max));
			}else if(血量变化==0){
				血条文本.text(kw2(health)+"/"+kw2(max));
			}else if(血量变化<0){
				血条文本.text(kw2(health)+kw2(血量变化)+"/"+kw2(max));
			}else
				血条文本.text(kw2(health)+"/"+kw2(max));
		}
//		if(health/max>0.6f)
//			血条文本.color(0xFFFF44);
//		if(health/max<0.4f)
//			血条文本.color(0xFF8800);
//		if(health/max<0.15f)
//			血条文本.color(0xFF4444);

		法力条文本.text(kw2(护甲)+(护甲<最大护甲&&恢复速度>0?
															("+"+kw2(恢复速度)
		):"")+"/"+kw2(最大护甲));
		绿条文本.text(kw2(hunger)+
					  (hunger>0&&hungerDelay>0?kw2(-hungerDelay):"") + "/" + kw2(maxhunger));
	
		exp.scale.x = (17 / exp.width) * Dungeon.hero.经验/Dungeon.hero.升级所需();
		expText.text(Dungeon.hero.经验+"/"+Dungeon.hero.升级所需());

		date.text(日期());
		date.measure();
		date.x = uiCamera.width-MenuPane.WIDTH + 30.5f - date.width();
		date.y = y + 16.5f + date.height();


		fps.text("FPS:" + Gdx.graphics.getFramesPerSecond());
		fps.measure();
		fps.x = uiCamera.width-MenuPane.WIDTH + 22.5f - fps.width() / 2f;
		fps.y = y + 22 + fps.height();

		区域.text("第"+Dungeon.区域()+"区");
		区域.measure();
		区域.x = fps.x+7f-区域.width()/2f;
		区域.y = y + 30 + 区域.height();

		time.text(Dungeon.地牢时间());
		time.measure();
		time.x = x + 25.5f - time.width() / 2f;
		time.y = y + 35 + time.height();

		day.text("第"+Dungeon.地牢天数+"天");
		day.measure();
		day.x = counter.x-3;
		day.y = counter.y+counter.height() + day.height()*2f+2;

		busytime.text("回合差"+kw2((1f - Actor.now()%1f)%1f));
		busytime.measure();
		busytime.x = counter.x-5f;
		busytime.y = counter.y+counter.height()-busytime.height()*2+5;
		
		if (Dungeon.hero.lvl != lastLvl) {

			if (lastLvl != -1) {
				showStarParticles();
			}

			lastLvl = Dungeon.hero.lvl;
			
			level.text( Integer.toString( lastLvl ) );
			level.measure();
			level.x = x + 25.5f - level.width() / 2f;
			level.y = y + 31 - level.baseLine() / 2f;
			
			PixelScene.align(level);
		}

		int tier = Dungeon.hero.tier();
		if (tier != lastTier) {
			lastTier = tier;
			avatar.copy( HeroSprite.avatar( Dungeon.hero ) );
		}

		counter.setSweep((1f - Actor.now()%1f)%1f);
	}

	public void updateAvatar(){
		avatar.copy( HeroSprite.avatar( Dungeon.hero ) );
	}

	public void alpha( float value ){
		value = GameMath.gate(0, value, 1f);
		bg.alpha(value);
		heroPaneCutout.alpha(value);
		hpCutout.alpha(value);
		avatar.alpha(value);
		Barrier.alpha(value);
		血条.alpha(value);
		血条文本.alpha(0.6f*value);
		绿条.alpha(value);
		绿条框.alpha(value);
		绿条文本.alpha(0.6f*value);
		法力条.alpha(value);
		法力条框.alpha(value);
		法力条文本.alpha(0.6f*value);
		exp.alpha(value);
		if (expText != null) expText.alpha(0.6f*value);
		level.alpha(value);
		compass.alpha(value);
		busy.alpha(value);
		counter.alpha(value);
		
	}

	public void showStarParticles(){
		Emitter emitter = (Emitter)recycle( Emitter.class );
		emitter.revive();
		emitter.pos( avatar.center() );
		emitter.burst( Speck.factory( Speck.STAR ), 12 );
	}

}
