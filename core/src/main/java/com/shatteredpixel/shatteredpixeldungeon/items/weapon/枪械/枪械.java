
package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.PinCushion;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Splash;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.BlastParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.FlameParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.SmokeParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.AquaBrew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfStormClouds;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径2子弹;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.真ConeAOE;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.OptionSlider;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;

import java.util.ArrayList;

public abstract class 枪械 extends Weapon{
	public static final String AC_SHOOT		= "SHOOT";
	public static final String AC_换弹		= "换弹";
	
	{
		伤害=0.6f;
	}
	public float 枪伤= 1.5f;
	public float 换弹回合= 4;
	public boolean 无限子弹 = false;
	public boolean 掉落子弹 = false;
	public boolean 爆炸效果 = false;
	public boolean 箭矢发射 = false;
	public boolean 开火效果 = true;
	public boolean 霰弹效果 = false;
	public boolean 三连发切换 = false;
	public boolean 点射t三连发f = true;
	public float 穿甲= 0;
	public Item 子弹 = new 口径2子弹();
	//弹药表：换弹时装入的实际弹药，每发一项；射击从表内消耗，发射物贴图取自对应弹药；弹量=表长
	public ArrayList<Item> 弹药表 = new ArrayList<>();
	//初始弹药：新枪仅首次用到时装满默认子弹（延迟执行，保证子类的子弹类型已就位），此后表空须真实换弹
	private boolean 初始未填 = true;
	private void 确保初始弹药(){
		if(初始未填&&!无限子弹){
			初始未填 = false;
			if(子弹 instanceof Gold){

			}else
			if(弹药表.isEmpty()&&子弹!=null){
				for(int x=1;x<=maxCharges;x++){
					Item 单发 = 默认单发();
					if(单发!=null)弹药表.add(单发);
				}
			}
		}
	}
	private Item 默认单发(){
		try {
			Item 单发 = 子弹.getClass().getDeclaredConstructor().newInstance();
			if(子弹 instanceof Plant.Seed) 单发=Generator.randomSeed();
			单发.数量1();
			return 单发;
		} catch (Exception e) {
			return null;
		}
	}
	public int 发射次数 = 1;
	public int 发射次数(){
		int 发射次数=this.发射次数;
		return 发射次数*(点射t三连发f?1:3);
	}
	public float 射速 = 1;
	public float 精度 = 1;
	public int image2 = 0;
	public int maximage2 = -1;
	public String 换弹声音 = Assets.Sounds.换弹;
	public String hitSound2 = Assets.Sounds.P250;
	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions(hero);
		actions.add(AC_SHOOT);
		if(!无限子弹)
		actions.add(AC_换弹);

		if(箭矢发射)
			actions.add(AC_弓力);

		if(三连发切换)
			actions.add(AC_三连发);

		return actions;
	}	@Override
	public String defaultAction() {
		if(!弹药表.isEmpty()||无限子弹)
		return AC_SHOOT;

		return AC_换弹;
	}
	@Override
	public String status() {
		if (!无限子弹) {
			确保初始弹药();
			//余量优先显示弹药表，表空时回退背包同类弹药数（兼容未装弹/旧存档）
			int 背包=0;

			if(isIdentified()&&Dungeon.hero()){
				背包=Dungeon.hero.belongings.get弹药数量(子弹.getClass());
				if(子弹 instanceof Gold){
					背包=Dungeon.gold;
				}
			}
			return 弹药表.size() + "/" + (背包==0?maxCharges:背包);
		} else {
			return null;
		}
	}
	public int 弓力 = 2;

	private static final int WIDTH_P	    = 122;
	private static final float GAP          = 1;
	private static final int BTN_HEIGHT	    = 16;
	protected static final String AC_弓力 = "弓力";
	protected static final String AC_三连发 = "三连发";
	@Override
	public void execute(Hero hero, String action) {
		super.execute(hero, action);
		curUser = hero;
		curItem = this;

		if (action.equals(AC_换弹)) {
			换弹();
			return;
		}
		if (action.equals(AC_弓力)) {

			ShatteredPixelDungeon.scene().addToFront(new Window(){
				OptionSlider 弓力托条;
				RenderedTextBlock 弓力str;

				{


					弓力托条 = new OptionSlider("弓力",
											"0.5","2",1,3) {
						@Override
						protected void onChange() {
							弓力=getSelectedValue();
						}
					};
					弓力托条.setSelectedValue(弓力);
					add(弓力托条);

					弓力str = PixelScene.renderTextBlock("弓力越大伤害越大，但是攻速越慢",5);
					弓力str.hardlight(0x888888);
					add(弓力str);

					//layout

					resize(WIDTH_P, 0);

					弓力托条.setRect(0,  GAP, width, BTN_HEIGHT);

					弓力str.maxWidth(width);
					弓力str.setPos(0, 弓力托条.bottom()+1);

					resize(WIDTH_P, (int) 弓力str.bottom());
				}
			});
		}
		if (action.equals(AC_三连发)) {

			ShatteredPixelDungeon.scene().addToFront(new Window(){
				RedButton 切换按钮;
				RenderedTextBlock 三连发str;

				{
					切换按钮 = new RedButton(点射t三连发f?"当前：点射":"当前：三连发"){
						@Override
						protected void onClick() {
							//点击反转点射/三连发
							点射t三连发f = !点射t三连发f;
							text.text(点射t三连发f?"当前：点射":"当前：三连发");
						}
					};
					add(切换按钮);

					三连发str = PixelScene.renderTextBlock("点击按钮切换点射/三连发",5);
					三连发str.hardlight(0x888888);
					add(三连发str);

					//layout

					resize(WIDTH_P, 0);

					切换按钮.setRect(0,  GAP, width, BTN_HEIGHT);

					三连发str.maxWidth(width);
					三连发str.setPos(0, 切换按钮.bottom()+1);

					resize(WIDTH_P, (int) 三连发str.bottom());
				}
			});
		}
		if (action.equals(AC_SHOOT)) {
			if(弹药表.isEmpty()&&!无限子弹){
				换弹();
				return;
			}
			GameScene.selectCell( shooter );
		}
	}

	public float 换弹回合(){
		return 换弹回合;
	}

	public void 无限换弹(){
		//调试/无限模式换弹也必须真装弹，否则弹夹永远为空、枪打不响
		while(弹药表.size()<maxCharges){
			Item 单发=默认单发();
			if(单发==null)break;
			弹药表.add(单发);
		}

		if(换弹声音!=null)
		Sample.INSTANCE.play( 换弹声音 );

		curUser.spend(换弹回合());

		curUser.busy();
		(curUser.sprite).operate();
		updateQuickslot();
	}
	public void 换弹(){
		if(算法.isDebug()||无限子弹){
			无限换弹();
			return;
		}
			Item 弹 = curUser.belongings.get弹药(子弹.getClass());
		if(子弹 instanceof Gold){
			弹=new Gold(Dungeon.gold);
		}
		if (弹 == null || 弹.quantity() <= 0) {
			if(子弹 instanceof Plant.Seed)
				GLog.n("你需要种子！");
			else
				GLog.n("你需要" + 子弹.name() + "！");
			return;
		}

		int 消耗 = maxCharges - 弹药表.size();
		if (消耗 <= 0) {
			if(换弹回合()>0)
			GLog.黄("弹夹已满！");
			return;
		}

		int 可用 = 弹.quantity();

		if(换弹回合()>0)
		GLog.黄("已装备弹药！");

		Item 装填;
		if (可用 <= 消耗) {
			if(子弹 instanceof Gold){
				Dungeon.gold(-可用);
			}else
				弹.detachAll(curUser.belongings.backpack);

			装填 = 弹;
		} else {
			//split出的堆已不在背包，背包内剩余 数量-消耗 发
			if(子弹 instanceof Gold){
				装填=弹.split(消耗);
				Dungeon.gold(-消耗);
			}else{
				装填=弹.split(消耗);
				装填.detachAll(curUser.belongings.backpack);
			}
		}
		//装入的弹药按发拆开进弹药表
		while (装填.quantity() > 1) 弹药表.add(装填.split(1));
		弹药表.add(装填);


		if(换弹声音!=null)
		Sample.INSTANCE.play(换弹声音);

		curUser.spend(换弹回合());
		curUser.busy();
		curUser.sprite.operate();

		updateQuickslot();
	}

	@Override
	public float 延迟(){
		return super.延迟()*弓力();
	}

	public float 枪伤(){
		return augment.damageFactor(枪伤)*弓力();
	}
	public float 精度(){
		return augment.accuracyFactor(精度);
	}
	public float 射速(){
		float 射速=this.射速;
		if(射速>1){
			for(int x=1;x<=this.射速;x++)
				射速-=0.8f;
		}
		return 发射次数()*(射速)/augment.delayFactor(1);
	}

	public float 弓力(){
		if(弓力==1)
		return 0.5f;
		if(弓力==2)
		return 1;
		if(弓力==3)
		return 2;

		return 1;
	}

	public float 最小枪械攻击() {
		return 最小枪械攻击(强化等级());
	}
	public float 最小枪械攻击(int lvl) {
		float dmg =最小+(tier()+lvl)*投掷()*伤害()*枪伤();
		return Math.max(0, Math.round(dmg));
	}
	
	public float 最大枪械攻击() {
		return 最大枪械攻击(强化等级());
	}
	public float 最大枪械攻击(int lvl) {
		float dmg =最大+(5*(tier()+1) +lvl*(tier()+1))*投掷()*伤害()*枪伤();
		return Math.max(0, Math.round(dmg));
	}

	@Override
	public String desc() {
		return super.desc()+"\n"+Messages.get(this, "descq",
											  kw2(精度()),
							kw2(射速()),
							kw2(穿甲),
							kw2(换弹回合()),
								kw2(最小枪械攻击()),
									kw2(最大枪械攻击()))+st();
	}
	public String st() {
		if(Messages.get(this, "st").equals(""))return "";
		return "\n\n"+Messages.get(this, "st");
	}
	public int maxCharges = initialCharges();
	public int initialCharges() {
		return 1;
	}
	protected int chargesPerCast() {
		return 点射t三连发f?1:3;
	}
	public Item knockArrow(){
		确保初始弹药();
		if(!弹药表.isEmpty())return new 发射物(弹药表.get(0));
		return new 发射物(枪().子弹);
	}

	/**
	 * Mob 端射击表现：枪口焰 + 子弹弹道（贴图取当发弹药），弹道到达后播命中特效并回调结算
	 */
	public void Mob射击( Char 射手, int 目标格, Callback 命中时 ) {
		Item 本发 = knockArrow();

		if (开火效果) {
			CellEmitter.get(射手.pos).burst(FlameParticle.FACTORY, 6);
		}

		射手.扔出(目标格, 本发, new Callback() {
			@Override
			public void call() {
				Mob命中特效(目标格);
				命中时.call();
			}
		});
	}

	/**
	 * Mob 端命中表现：参考 发射物.onThrow 的 枪支效果/其他效果
	 */
	public void Mob命中特效( int cell ) {
		if (this instanceof 火炮||
			this instanceof 左轮||
			this instanceof 沙鹰||
			this instanceof 枪98K||
			this instanceof AWM||
			this instanceof 霰弹枪) {
			PixelScene.shake(2, 0.5f);
		}

		if (爆炸效果) {
			for (int n : PathFinder.NEIGHBOURS9) {
				Splash.at(cell + n, 命中颜色(), 1);
				CellEmitter.get(cell + n).burst(FlameParticle.FACTORY, 4);
			}
			WandOfBlastWave.BlastWave.blast(cell);
			for (int n : PathFinder.NEIGHBOURS9) Dungeon.level.pressCell(cell + n);
			return;
		}

		Dungeon.level.pressCell(cell);

		Emitter.Factory factory = 命中粒子();
		if (factory != null) {
			if (开火效果) Sample.INSTANCE.play(Assets.Sounds.子弹落地, Random.Float(0.9f, 1.1f));
			Splash.at(cell, 命中颜色(), 1);
			CellEmitter.get(cell).burst(factory, 4);
		}
	}
	//射击后从弹药表消耗一发（与knockArrow取出的同一项）
	public void 消耗一发(int 消耗){
		for(int x=1;x<=消耗;x++){
			if(!弹药表.isEmpty())
				弹药表.remove(0);
		}
	}

	public 枪械 枪(){
		return this;
	}

	//CHARGES 仅用于兼容旧存档读取
	public static final String CHARGES          = "charges";

	private static final String 弓力x	= "弓力";
	private static final String 点射t三连发fx	= "点射t三连发f";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put( 弓力x, 弓力 );
		bundle.put( 点射t三连发fx, 点射t三连发f );
		bundle.put( 弹药表x, 弹药表 );
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		弓力 = bundle.getInt( 弓力x );
		点射t三连发f = bundle.getBoolean( 点射t三连发fx );
		弹药表.clear();
		for (Bundlable b : bundle.getCollection(弹药表x)) {
			弹药表.add((Item) b);
		}
		//旧存档：弹药表为空时按旧弹量补填默认子弹
		if(弹药表.isEmpty()&&!无限子弹&&子弹!=null){
			int 旧弹量 = bundle.getInt(CHARGES);
			for(int x=1;x<=旧弹量;x++){
				Item 单发 = 默认单发();
				if(单发!=null)弹药表.add(单发);
			}
		}
	}
	private static final String 弹药表x = "弹药表";
	private CellSelector.Listener shooter = new CellSelector.Listener() {
		@Override
		public void onSelect( Integer target ) {
			if (target != null) {
			float 散发=1-精度();
			if(Random.Float()<=散发){
				//do-while随机重试8向偏移，找到地图内的落点为止，找不到保持原目标
				int 原目标 = target;
				int 尝试 = 0;
				do{
					target = 原目标 + PathFinder.NEIGHBOURS8[Random.Int(PathFinder.NEIGHBOURS8.length)];
					尝试++;
				}while(!Dungeon.level.insideMap(target) && 尝试<8);
				if(!Dungeon.level.insideMap(target)) target = 原目标;
			}

				//先取出本发弹药再消耗，否则贴图和特殊投掷对应的是下一发
				Item 本发 = knockArrow();
				if(!枪().无限子弹){
					消耗一发(chargesPerCast());
				}

				if(枪().霰弹效果){
					Ballistica b = new Ballistica(curUser.pos,target,Ballistica.STOP_TARGET);
					真ConeAOE cone = new 真ConeAOE(b,45,枪().发射次数());

					for (Ballistica ray : cone.outerRays){

						int cell = ray.collisionPos;
						if(cell!=-1){
							knockArrow().cast(curUser, cell);

							if(枪().爆炸效果)
								new Bomb.ConjuredBomb().heroexplode(cell);
						}
					}
				}else{
					for(int x=1;x<=枪().发射次数();x++){

						Sample.INSTANCE.play(hitSound2, Random.Float(0.85f,1.15f));
						//多发时像霰弹枪一样带一点散布：首发打原目标，后续发随机偏移到目标相邻格
						int 发射目标 = target;
						float 散发2=1-精度();
						if(枪().发射次数()>1&&Random.Float()<=散发2){
							int 尝试=0;
							do{
								发射目标 = target + PathFinder.NEIGHBOURS8[Random.Int(PathFinder.NEIGHBOURS8.length)];
								尝试++;
							}while(!Dungeon.level.insideMap(发射目标) && 尝试<8);
							if(!Dungeon.level.insideMap(发射目标)) 发射目标 = target;
						}
						if(x==1)
							本发.cast(curUser, 发射目标);
						else
							knockArrow().cast(curUser, 发射目标);

						if(枪().爆炸效果)
							new Bomb.ConjuredBomb().heroexplode(发射目标);
					}

				}
			}

			if(枪().换弹回合()<=0)
				枪().换弹();
		}
		@Override
		public String prompt() {
			return Messages.get(枪(),"prompt");
		}
	};

	/**
	 * 获取投掷物的粒子发射器（开火视觉效果）。
	 * 默认：如果开火效果开启，返回火焰粒子；否则返回 null。
	 * 子类可重写此方法以提供独特的发射粒子效果。
	 */
	protected Emitter 发射粒子() {
		if(开火效果){
			Emitter e=new Emitter();
			e.pos(0,0);
			e.fillTarget=false;
			e.pour(FlameParticle.FACTORY,0.01f);
			return e;
		}
		return null;
	}

	/**
	 * 获取命中时的颜色。子类可重写。
	 * 默认返回橙色 0xFF8800（对应开火效果）。
	 */
	protected int 命中颜色() {
		return 0xFF8800;
	}

	/**
	 * 获取命中时的粒子工厂。子类可重写。
	 * 默认根据开火效果返回 FlameParticle 或 null。
	 */
	protected Emitter.Factory 命中粒子() {
		if(开火效果) return FlameParticle.FACTORY;
		return null;
	}



	public class 发射物 extends Weapon {

		public Item 子弹;

		{
			image = image2;
			maximage = maximage2;
		}
		@Override
		public void hitSound(float pitch){
			//到达音交给命中结算的 hitSound，避免枪声重叠播两遍走音
		}
		@Override
		public void MissSound(float pitch){
			//到达音交给命中结算的 hitSound，避免枪声重叠播两遍走音
		}
		@Override
		public float attackProc(Char attacker,Char defender,float damage){
			if(defender!=null)
			枪().attackProc(attacker,defender,damage);
			return super.attackProc(attacker,defender,damage);
		}
		public 发射物(Item 子弹){
			this.子弹=子弹;
			//发射物贴图直接取自该发弹药
			if(子弹!=null)image=子弹.image;
		}

		@Override
		public float 最小扔出伤害() {
			return 枪().最小枪械攻击();
		}

		@Override
		public float 最小扔出伤害(int lvl) {
			return 枪().最小枪械攻击(lvl);
		}

		@Override
		public float 最大扔出伤害() {
			return 枪().最大枪械攻击();
		}

		@Override
		public float 最大扔出伤害(int lvl) {
			return 枪().最大枪械攻击(lvl);

		}
		
		@Override
		public float delayFactor(Char user) {
			return 枪().delayFactor(user)/射速();
		}
		
		@Override
		public float accuracyFactor(Char owner, Char target) {
			return 枪().accuracyFactor(owner,target)*精度();
		}
		@Override
		public boolean hasEnchant(Class<? extends Enchantment> type, Char owner) {
			return 枪().hasEnchant(type,owner);
		}

		@Override
		public float 扔出伤害时(Char attacker, Char defender, float damage) {
			if(defender!=null)damage+=defender.drRoll()*穿甲;
			return 枪().扔出伤害时(attacker,defender,damage);
		}

		@Override
		public float strength(int lvl) {
			return 枪().strength();
		}
		@Override
		public Emitter emitter() {
			return 枪().发射粒子();
		}

		/**
		 * Cell 按压（爆炸效果会影响相邻格）
		 */
		private void 执行按压(int cell) {
			if (Dungeon.level != null && ShatteredPixelDungeon.scene() instanceof GameScene) {
				if(枪().爆炸效果){
					for(int n: PathFinder.NEIGHBOURS9) Dungeon.level.pressCell( cell+n );
				}else{
					Dungeon.level.pressCell( cell );
				}
			}

			if(枪().爆炸效果) {
				WandOfBlastWave.BlastWave.blast(cell);
			}
		}

		/**
		 * 火焰/爆炸命中视觉效果
		 */
		private void 枪支效果(int cell) {
			if(枪().爆炸效果){
				for(int n: PathFinder.NEIGHBOURS9){
					Splash.at(cell+n, 0xFF8800, 1);
					CellEmitter.get(cell+n).burst(FlameParticle.FACTORY, 4);
				}
			}else{
				Sample.INSTANCE.play(Assets.Sounds.子弹落地,Random.Float(0.9f,1.1f));
				Splash.at(cell, 0xFF8800, 1);
				CellEmitter.get(cell).burst(FlameParticle.FACTORY, 4);
			}

			Char enemy = Actor.findChar(cell);
			boolean 命中 = (enemy != null && enemy != curUser);

			if(!命中){
				if(Dungeon.level.heroFOV[cell]){
					if(枪().爆炸效果){
						for(int n: PathFinder.NEIGHBOURS9){
							CellEmitter.get(cell+n).burst(SmokeParticle.FACTORY, 4);
						}
					}else{
						CellEmitter.get(cell).burst(SmokeParticle.FACTORY, 4);
					}
				}
			}else{
				if(!curUser.shoot(enemy, this)){
					if(Dungeon.level.heroFOV[cell]){
						if(枪().爆炸效果){
							for(int n: PathFinder.NEIGHBOURS9){
								CellEmitter.get(cell+n).burst(BlastParticle.FACTORY, 4);
							}
						}else{
							CellEmitter.get(cell).burst(BlastParticle.FACTORY, 4);
						}
					}
				}
			}
		}

		/**
		 * 特殊弓类命中视觉效果（冰结/暗裔/自然/炼金）
		 * 通过子类重写 发射粒子() 和 命中颜色() 来统一处理
		 */
		private void 其他效果(int cell) {
			掉落逻辑(cell);
			if(!Dungeon.level.heroFOV[cell]) return;

			// 根据枪类型进行匹配，使用枪自身提供的颜色和粒子
			int color = 枪().命中颜色();
			Emitter.Factory factory = 枪().命中粒子();
			if(factory != null){
				Splash.at(cell, color, 1);
				CellEmitter.get(cell).burst(factory, 4);
			}
		}

		/**
		 * 投掷物掉落/粘箭逻辑
		 */
		private void 掉落逻辑(int cell) {
			if(枪().掉落子弹){
				Item item = 子弹!=null?子弹:枪().子弹;

				try {
					item = item.getClass().getDeclaredConstructor().newInstance();
				} catch (Exception ignored) {}

				Char enemy = Actor.findChar(cell);
				if(enemy == null || enemy == curUser){
					Dungeon.level.drop(item, cell).sprite.drop();
				}else{
					if(!curUser.shoot(enemy, this)){
						Dungeon.level.drop(item, cell).sprite().drop();
					}else{
						if(投掷粘() && enemy.isActive() && enemy.alignment != Char.Alignment.ALLY){
							PinCushion p = Buff.affect(enemy, PinCushion.class);
							if(p.target == enemy){
								p.stick(item);
								return;
							}
						}
						Dungeon.level.drop(item, cell).sprite().drop();
					}
				}
			}else{
				Char enemy = Actor.findChar(cell);
				if(enemy != null && enemy != curUser){
					curUser.shoot(enemy, this);
				}
			}
		}

		/**
		 * 弹药类型特殊投掷：炸弹原地爆炸，药剂原地碎裂。
		 * 返回 true 表示已按弹药自身行为处理，跳过普通子弹逻辑。
		 */
		private boolean 特殊投掷(int cell){
			if(子弹 instanceof Honeypot){
				((Honeypot)子弹).shatter(null,cell);
				return true;
			}
			if(子弹 instanceof Bomb){
				((Bomb)子弹).explode(cell);
				return true;
			}
			if(子弹 instanceof Potion){
				//aqua brew and storm clouds specifically don't press cells, so they can disarm traps
				if (!(((Potion)子弹) instanceof AquaBrew)&&!(((Potion)子弹) instanceof PotionOfStormClouds)){
					Dungeon.level.pressCell( cell );
				}
				((Potion)子弹).shatter(cell);
				return true;
			}
			return false;
		}

		@Override
		protected void onThrow( int cell ) {
			//炸弹、药剂等弹药触发自身扔出行为，不做普通子弹掉落/粘箭
			if(特殊投掷(cell))return;

			执行按压(cell);

			if(枪() instanceof 火炮||
			   枪() instanceof 左轮||
			   枪() instanceof 沙鹰||
			   枪() instanceof 枪98K||
			   枪() instanceof AWM||
			   枪() instanceof 霰弹枪){
				PixelScene.shake(2,0.5f);
			}

			if(枪().开火效果){
				枪支效果(cell);
			}else{
				其他效果(cell);
			}

		}
	}

}
