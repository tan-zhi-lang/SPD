package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.火毒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.每回合受伤;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.翻2倍移速1回合;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.连杀状态;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.额外受到2伤害;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.额外受到4伤害;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.冰霜阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.塔防阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.炸弹阵法;
import com.shatteredpixel.shatteredpixeldungeon.effects.Pushing;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.noosa.Game;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Iterator;

public class 塔防史莱姆 extends Mob{
	{
		defenseSkill = 0;
		HP=HT= 1;
		EXP=0;
		maxLvl= 0;
		loot=null;
		state = HUNTING;
		//刷怪表的static模板会在Dungeon.level为null时创建，这里兜底给个大视野即可
		viewDistance = 64;
	}

	public 塔防史莱姆(int 数量){
		this.死亡分裂数量=数量;
	}
	public int RED=1;
	public int RED(){
		int red=RED;
		if(Camouflage)red*=2;
		if(强化)red*=2;
		if(重生)red*=3;
		return red;
	}
	public int 死亡分裂数量=1;
	//当前实际层级类：降级态=层模板怪类，满层=自身类
	public Class<? extends 塔防史莱姆> 当前层级类(){
		return 当前层().getClass();
	}
	//层级判定：当前实际层级正好是指定层级类
	public boolean 是史莱姆(Class<? extends 塔防史莱姆> c){
		return 当前层级类()==c;
	}
	//子史莱姆表：降级层级表，怪掉层时原地换贴图变成对应层级的怪，不再分裂新怪（最前面=保底层）
	public 塔防史莱姆[] 死亡分裂表=null;

	//===== 层级状态：只有一个字段，两态 =====
	//null = 满层，怪就是自己；非null = 已降级，指向实际层级的模板怪（链可一直往下走）
	//所有"我现在是什么层"的读取一律走 当前层()，不要自己判 当前层级
	public 塔防史莱姆 当前层级=null;

	//当前实际层的模板怪：唯一的层级读取入口
	//兜底 当前层级==this 时按满层算（旧存档层模板存的是自身类），否则 speed() 等会自己递归自己
	public 塔防史莱姆 当前层(){
		return (当前层级==null||当前层级==this)?this:当前层级;
	}

	public boolean Camouflage=false;
	public 塔防史莱姆 Camouflage(){
		Camouflage=true;
		return this;
	}

	public float 强化耐久=3;
	public boolean 强化=false;
	public 塔防史莱姆 强化(){
		强化=true;
		return this;
	}

	private int 恢复计数=0;
	public boolean 重生=false;
	public 塔防史莱姆 重生(){
		重生=true;
		return this;
	}
	public int 重生回合=3;

	public 塔防史莱姆 最高层=this;

	//层级变化后同步贴图：参考阵法动画updateTier，史莱姆族直接原地换配色
	//换层同时同步speed为当前层级怪的移速
	public void 换贴图(){
		Class<? extends CharSprite> 目标=当前层().spriteClass;
		if(目标==null)return;
		spriteClass=目标;
		if(sprite instanceof SlimeSprite s&&SlimeSprite.tierOf(目标)>=0){
			s.updateTier(SlimeSprite.tierOf(目标));
		}else if(sprite!=null){
			sprite.killAndErase();
			sprite=null;
			if(Game.scene()!=null)GameScene.addSprite(this);
		}
	}

	//层级判定：按全局层级表(低→高)比序号，当前层序号>=目标序号即视为不低于目标，返回true
	//用法：怪.大于层级(S级史莱姆.class)——S级及以上(含SS/SSS等)返回true
	//起点取当前实际层级(降级后按层模板算)；任一方不在表内返回false
	public boolean 大于层级(Class<? extends 塔防史莱姆> 目标){
		int 自身序号=层级序号(当前层级类());
		int 目标序号=层级序号(目标);
		return 自身序号>=0&&目标序号>=0&&自身序号>=目标序号;
	}
	private int 层级序号(Class<?> c){
		塔防史莱姆[] 表=层级表;
		if(表==null)return -1;
		for(int i=0;i<表.length;i++)
			if(表[i].getClass()==c)return i;
		return -1;
	}

	//层级整体升降：当前层在层级表上移动change格，越界按最低/最高保底，返回是否真的换了层
	//例：表abcdefg，c调用层级改动(3)→f，层级改动(-2)→a；顶部再+或底部再-都停在边界
	//换层同步死亡分裂表/贴图/血量，套路与降级恢复一致；目标是自己类则回到满层
	public boolean 层级改动(int change){
		塔防史莱姆[] 表=层级表;
		if(表==null||表.length==0)return false;
		int 序号=层级序号(当前层级类());
		if(序号<0)return false;
		int 目标序号=Math.max(0,Math.min(表.length-1,序号+change));
		if(目标序号==序号)return false;
		塔防史莱姆 新层=表[目标序号];
		当前层级=新层.getClass()==getClass()?null:新层;
		死亡分裂表=新层.死亡分裂表;
		换贴图();
		HP=HT=层满血()*Dungeon.难度生命(this);
		return true;
	}

	//static：实例初始化块会在每个子类构造时递归new自身导致StackOverflow，改为类级共享
	//全局层级序列（低→高）：层级检测的基准链，最低能降到链头、最高能恢复到链尾
	//铅/紫 各自有 static 块用自己的链覆盖此字段（后加载者生效）
	public static 塔防史莱姆[] 层级表;

	static{
		层级表=new 塔防史莱姆[]{new 红史莱姆(),
				new 蓝史莱姆(),
				new 绿史莱姆(),
				new 黄史莱姆(),
				new 粉史莱姆(),
				new 黑史莱姆(),
				new 白史莱姆(),

				new 斑马史莱姆(),

				new 彩虹史莱姆(),
				new 陶瓷史莱姆(),
				new S级史莱姆(),
				new SS级史莱姆(),
				new SSS级史莱姆(),
				new 超级史莱姆(),
				new 究极史莱姆(),};
	}

	public 塔防史莱姆(){

	}

	//塔防怪不受英雄FOV限制，视野外也显示贴图（分裂/刷怪点常在视野外）
	@Override
	public CharSprite sprite() {
		CharSprite s = super.sprite();
		if (s != null) s.visibleOutOfFFOV = true;
		return s;
	}

	@Override
	public int attackSkill(Char target) {
		return Char.INFINITE;
	}


	@Override
	public float attackDelay(){
		return super.attackDelay();
	}

	@Override
	public void 每回合(){
		//恢复层：每恢复间隔回升一层，最高恢复到满层
		boolean 非满层=当前层()!=this;
		if(非满层&&!大于层级(S级史莱姆.class)){
			if(重生&&++恢复计数>=重生回合){
				恢复计数=0;
				当前层级=最高层;
				HP=HT=最高层.HT;
			}
		}else{
			恢复计数=0;
		}
		super.每回合();
	}

	@Override
	protected boolean act() {
		//真塔防怪：每回合强制锁定英雄当前位置，受伤/失去视野都不会中断追击
		if(Dungeon.hero!=null&&Dungeon.hero.isAlive()){
			enemy=Dungeon.hero;
			target=Dungeon.hero.pos;
			state=HUNTING;
		}
		return super.act();
	}

	//寻路目标永远是英雄，不被其他来源抢走
	@Override
	protected Char chooseEnemy(){
		return Dungeon.hero;
	}

	@Override
	public void damage(float dmg, Object 来源){
		Sample.INSTANCE.play(Assets.Sounds.史莱姆);
		if((是史莱姆(铅史莱姆.class)||是史莱姆(陶瓷史莱姆.class))&&dmg<=1)dmg=Math.max(0,--dmg);
		if(Camouflage&&Random.Int(0,1)==0)dmg=0;

		if(是史莱姆(黑史莱姆.class)&&来源 instanceof 炸弹阵法)dmg=0;
		if(hasbuff(额外受到2伤害.class)) dmg+=2;
		if(hasbuff(额外受到4伤害.class)) dmg+=4;

		if(dmg>0&&来源 instanceof 塔防阵法 t){
			if(强化&&强化耐久>0&&(是史莱姆(铅史莱姆.class)||是史莱姆(陶瓷史莱姆.class)||大于层级(S级史莱姆.class))){

				int 消耗 = Math.round(Math.min(强化耐久, 1 + t.伤害(enemy)));
				强化耐久 -= 消耗;

				// 每消耗1点强化耐久回1能量
				Dungeon.energy(消耗);

				if(来源 instanceof Char c)
				击杀刷新(c);

				dmg=0;

			}
		}
		super.damage(dmg,来源);

		aggro(Dungeon.hero);
		beckon(Dungeon.hero.pos);
	}
	public void 击杀刷新(Char c){

		for (Buff b : buffs()){
			if (b instanceof 每回合受伤
				||b instanceof 额外受到2伤害
				||b instanceof 额外受到4伤害
				||b instanceof Paralysis
				||b instanceof Chill
				||b instanceof Frost) {
				b.detach();
			}
		}
		if(c.hasbuff(连杀状态.class)){
			float x=1+c.buff(连杀状态.class).count;
			Buff.刷新(c,连杀状态.class,算法.最大数值).set(x);
		}else
			Buff.刷新(c,连杀状态.class,算法.最大数值).set(1);

	}
	@Override
	public void die(Object 来源){
		if(死亡分裂表!=null&&死亡分裂表.length>0){
			//总体数量>1：第一个(0下标)降级换贴图续命，剩余表项照旧分裂出新怪
			if(死亡分裂表总数()>1){
				if(来源 instanceof Char c)击杀刷新(c);
				Dungeon.energy(1);

				塔防史莱姆 下一=死亡分裂表[0];
				塔防史莱姆[] 旧表=死亡分裂表;
				当前层级=下一.getClass()==getClass()?null:下一;
				死亡分裂表=下一.死亡分裂表;
				换贴图();

				if(强化)
					强化耐久=强化耐久();

				HP=HT=层满血()*Dungeon.难度生命(this);

				//剩余表项（1下标起）分裂，pos被本体占着，子怪落周围格
				ArrayList<塔防史莱姆> 剩余=new ArrayList<>();
				for(int i=1;i<旧表.length;i++)剩余.add(旧表[i]);
				if(!剩余.isEmpty())Actor.add(new 分裂等待器(pos,尝试分裂(pos,剩余)));

				aggro(Dungeon.hero);
				beckon(Dungeon.hero.pos);
				return;
			}
			//总体数量==1：降级代替分裂，塔的致死一击破坏层，掉了层就换贴图续命
			if(来源 instanceof 塔防阵法 t){
				int 剩余=塔伤降级(t);
				if(剩余>0){
					Dungeon.energy(1);
					if(来源 instanceof Char c)
						击杀刷新(c);

					换贴图();

					if(强化)
						强化耐久=强化耐久();

					HP=HT=层满血()*Dungeon.难度生命(this);

					aggro(Dungeon.hero);
					beckon(Dungeon.hero.pos);
					return;
				}
			}
		}
		if(HT>0){
			if(来源 instanceof Char c)击杀刷新(c);
			Dungeon.energy(1);
		}
		super.die(来源);
	}

	//死后按怪种重置强化耐久：铅=3，陶瓷/S级以上=6（非强化怪耐久不参与消耗，重置无副作用）
	private int 强化耐久(){
		int x=0;
		if(强化&&是史莱姆(铅史莱姆.class))x=3;
		if(是史莱姆(陶瓷史莱姆.class)||大于层级(S级史莱姆.class))x=6;
		return x;
	}

	//沿降级链走：当前层先掉一层，塔伤打穿下一层级满血则继续掉，打不穿或链条到底即停
	//返回实际掉的层数，0=没降成；副作用：当前层级/死亡分裂表 已切换到目标层
	private int 塔伤降级(塔防阵法 t){
		int 伤害=t.伤害(this);
		int 消除=t.消除分裂(this);
		int 剩余=0;
		塔防史莱姆 下一=this;
		while(下一.死亡分裂表!=null&&下一.死亡分裂表.length>0){
			下一=下一.死亡分裂表[0];//读取下一个
			剩余++;
			if(消除>0&&伤害>=下一.HT*Dungeon.难度生命(this)){
				Dungeon.energy(1);
				击杀刷新(t);

				消除--;
				剩余--;
			}
		}
		if(剩余==0)return 0;

		当前层级=下一;
		死亡分裂表=下一.死亡分裂表;
		return 剩余;
	}

	public int 死亡分裂表总数(){
		if(死亡分裂表==null||死亡分裂表.length==0)return 0;
		int 总=0;
		for(塔防史莱姆 t: 死亡分裂表)总+=t.死亡分裂数量;
		return 总;
	}

	//当前层的满血：满层=自身HT，降级=当前层级怪HT
	private float 层满血(){
		return 当前层().HT;
	}

	//尝试从pos原位及周围分裂count个子史莱姆，优先原位，返回未分裂成功的剩余
	//表用ArrayList而非数组：数组没有remove，分裂成功后要把对应模板项从剩余中剔除
	//注意remove的是表项c（模板），clone是新new出来的实例，不在表里
	public ArrayList<塔防史莱姆> 尝试分裂(int pos, ArrayList<塔防史莱姆> 表){
		ArrayList<塔防史莱姆> 剩余=new ArrayList<>(表);
		int w = Dungeon.level.width();
		int px = pos % w;
		Iterator<塔防史莱姆> it=剩余.iterator();
		while(it.hasNext()){
			塔防史莱姆 c=it.next();
			塔防史莱姆 clone = split(c);
			if (clone == null) break;
			ArrayList<Integer> candidates = new ArrayList<>();
			//原位优先：父代死亡位置空出后子代直接顶上
			if (validSplitCell( pos )) candidates.add( pos );
			for (int n : PathFinder.NEIGHBOURS8) {
				int cell = pos + n;
				//排除跨行环绕（最左列向左、最右列向右会绕到地图另一侧）
				if (Math.abs(cell % w - px) > 1) continue;
				if (validSplitCell( cell )) {
					candidates.add( cell );
				}
			}
			if (candidates.isEmpty()) break;
			clone.pos = Random.element( candidates );
			clone.强化=强化;
			clone.强化耐久=强化耐久();
			clone.Camouflage=Camouflage;
			clone.重生=重生;
			it.remove();//分裂成功：从剩余中剔除该模板项
			GameScene.add(clone); //we add before assigning HP due to ascension
			clone.HP=clone.HT=clone.HT*Dungeon.难度生命(this);
			Buff.affect(clone,翻2倍移速1回合.class,1);
			if (clone.pos != pos) {
				Actor.add( new Pushing(clone,pos,clone.pos));
			}
			//兜底：贴图未创建则补建，否则强制刷新可见性
			if (clone.sprite == null) {
				GameScene.addSprite(clone);
			} else {
				clone.sprite.visible = clone.sprite.visibleOutOfFFOV || Dungeon.level.heroFOV[clone.pos];
			}
			Dungeon.level.occupyCell(clone);
			clone.aggro(Dungeon.hero);
			clone.beckon(Dungeon.hero.pos);
		}
		return 剩余;
	}

	//死亡后残留的分裂等待器，每回合重试，直到所有子史莱姆分裂成功
	//剩余流转：die()首次分裂失败的项存进 剩余 → act()只重试 剩余 → 成功一项剔除一项 → 空了才移除等待器
	//绝不能重新拿死亡分裂表整体分裂，否则已生成的子怪每回合重复刷
	private class 分裂等待器 extends Actor {
		private ArrayList<塔防史莱姆> 剩余;
		private int 源pos;
		private static final String P源pos = "源pos";
		private static final String P剩余 = "剩余";
		public 分裂等待器(){}
		public 分裂等待器( int 源pos, ArrayList<塔防史莱姆> 剩余 ){
			this.源pos = 源pos;
			this.剩余 = 剩余;
		}
		@Override
		protected boolean act() {
			if(剩余==null)剩余=new ArrayList<>();
			剩余 = 塔防史莱姆.this.尝试分裂(源pos,剩余);
			if (!剩余.isEmpty()) {
				spend(TICK);
				return true;
			}
			Actor.remove(this);
			return true;
		}
		@Override
		public void storeInBundle(Bundle bundle) {
			super.storeInBundle(bundle);

			bundle.put( P源pos, 源pos );
			//剩余按模板类名序列化：split()只取条目的Class生成子怪，模板其余字段不参与
			ArrayList<Class> 类表=new ArrayList<>();
			if(剩余!=null)for(塔防史莱姆 t:剩余)类表.add(t.getClass());
			bundle.put( P剩余, 类表.toArray(new Class[0]) );
		}
		@Override
		public void restoreFromBundle(Bundle bundle) {
			super.restoreFromBundle(bundle);

			源pos = bundle.getInt( P源pos );
			剩余=new ArrayList<>();
			Class<?>[] 类表=bundle.getClassArray( P剩余 );
			if(类表!=null){
				for(Class<?> c:类表){
					if(c==null)continue;
					try{
						剩余.add((塔防史莱姆)c.getDeclaredConstructor().newInstance());
					}catch(Exception e){
						//单项恢复失败直接丢弃，不让整个等待器崩掉
					}
				}
			}
		}
	}

	@Override
	protected boolean canAttack(Char enemy){
		if(enemy instanceof 塔防阵法)return false;
		return super.canAttack(enemy);
	}

	public static boolean 塔防通行(int p){
		if(Dungeon.相对层数()==5)
			return Dungeon.level.map[p]==Terrain.WATER;

		if(Dungeon.相对层数()==4)
			return Dungeon.level.map[p]==Terrain.EMPTY_SP;

		if(Dungeon.相对层数()==3)
			return Dungeon.level.map[p]==Terrain.EMPTY||
				   Dungeon.level.map[p]==Terrain.EMPTY_DECO||
				   Dungeon.level.map[p]==Terrain.GRASS;

		if(Dungeon.相对层数()==2)
			return Dungeon.level.map[p]==Terrain.EMPTY_DECO||
				   Dungeon.level.map[p]==Terrain.PEDESTAL;

		if(Dungeon.相对层数()==1)
			return Dungeon.level.map[p]==Terrain.WATER;

			return Dungeon.level.map[p]==Terrain.WATER;
	}
	private boolean validSplitCell( int cell ){
		//塔防地牢下允许落在同类史莱姆所在格（分裂子怪可与存活怪重叠）
		return cell >= 0
			   && cell < Dungeon.level.length()
			   &&!Dungeon.level.solid[cell]
			   && !(Actor.findChar( cell ) instanceof 塔防史莱姆 && Dungeon.更改玩法(更改玩法.塔防地牢))
			   &&塔防通行(cell)
			   &&(Dungeon.level.passable[cell] || Dungeon.level.avoid[cell])
			   &&(!properties().contains(Property.LARGE) || Dungeon.level.openSpace[cell]);
	}
	private int findSafeCell(){
		for (int c : PathFinder.NEIGHBOURS4){
			int cell = pos + c;
			if (cell >= 0 && cell < Dungeon.level.length()
				&& !Dungeon.level.solid[cell]
				&& Actor.findChar( cell ) == null){
				return cell;
			}
		}
		return -1;
	}

	//按当前层生成子怪：分裂出什么由 层下标() 那一条决定（满层=表尾）
	private 塔防史莱姆 split(塔防史莱姆 t) {
		塔防史莱姆 clone =t;
		try{
			clone=t.getClass().newInstance();
		}catch(Exception e){

		}
		if(clone!=null){
			//层级项自带的标记要一起传下去：超级→陶瓷(重生) 的 重生 就在这里，之前整条丢失
			clone.重生=重生;
			clone.重生回合=重生回合;
			clone.Camouflage=Camouflage;
			clone.强化=强化;
			clone.EXP=0;
			if(buff(Burning.class)!=null){
				Buff.affect(clone,Burning.class).reignite(clone);
			}
			if(buff(火毒.class)!=null){
				Buff.affect(clone,火毒.class).reignite(clone);
			}
			if(buff(Poison.class)!=null){
				Buff.affect(clone,Poison.class).set(2);
			}
			for(Buff b: buffs()){
				if(b.revivePersists){
					Buff.affect(clone,b.getClass());
				}
			}
		}
		return clone;
	}

	@Override
	public float speed(){
		//降级状态下移速直接用当前层级怪的speed()
		if(当前层()!=this)return 当前层().speed();
		float speed = super.speed();

		for(int n: PathFinder.范围6){
			if(Actor.findChar(pos+n) instanceof 冰霜阵法 b&&b.b>=3&&distance(b)<=b.viewDistance){
				if(b.b>=5){
					if(大于层级(S级史莱姆.class)){
						speed*=0.7f;
					}else
					speed*=0.4f;
				}else{

					if(是史莱姆(白史莱姆.class)||是史莱姆(铅史莱姆.class)||大于层级(S级史莱姆.class)){
						break;
					}else
						speed*=0.6f;
				}
				break;
			}
		}
		return speed;
	}

	@Override
	public float attackProc(Char enemy,float damage){
		return super.attackProc(enemy,damage);
	}

	@Override
	public float 最小防御(){
		return 0;
	}

	public float drRoll() {
		return 0;
	}
	@Override
	public boolean cellIsPathable( int cell ){
		if(!塔防通行(cell))return false;

		if (!Dungeon.level.passable[cell]){
			if (flying ||buff(Amok.class)!=null){
				if (!Dungeon.level.avoid[cell]){
					return false;
				}
			} else {
				return false;
			}
		}
		if (Char.hasProp(this, Char.Property.LARGE) && !Dungeon.level.openSpace[cell]){
			return false;
		}
		//塔防地牢下史莱姆可重叠：占用者是同类史莱姆则放行，英雄等其他角色仍拦
		Char 占用=Actor.findChar(cell);
		if (占用!=null&&!(占用 instanceof 塔防史莱姆&&Dungeon.更改玩法(更改玩法.塔防地牢))){
			return false;
		}
		return true;
	}

	//塔防地牢下寻路不把同类占位当障碍（不然互相堵路会绕远或卡住不动）
	@Override
	protected boolean 寻路避让角色(){
		return !Dungeon.更改玩法(更改玩法.塔防地牢);
	}

	@Override
	public boolean[] modifyPassable(boolean[] passable) {
		for (int i = 0; i < Dungeon.level.length(); i++) {
			if (!塔防通行(i)) passable[i] = false;
		}
		return passable;
	}

	public int energy=1;

	@Override
	public String name(){
		String s="";
		if(Camouflage)s+="迷彩";
		if(强化)s+="强化";
		if(重生)s+="重生";
		return s+super.name();
	}
	//特殊属性说明文本，供属性名/描述与波次提示共用
	public String 属性描述(){
		String s="";
		if(Camouflage)s+="受到的伤害时，50%概率伤害为0。";
		if(强化)s+="铅获得额外3生命，对陶瓷和S级以上则是6。";
		if(重生)s+="每3回合恢复1层级，S级以上无效。";
		return s;
	}
	public String description(){
		String s=属性描述();
		if(super.description().equals(""))s+="\n\n";
		return s+super.description();
	}

	private static final String 死亡分裂数量x= "死亡分裂数量";
	private static final String 迷彩x = "迷彩";
	private static final String 重生x = "重生";
	private static final String 重生回合x = "重生回合";
	private static final String 强化x = "强化";
	private static final String 强化耐久x = "强化耐久";
	private static final String 层模板x = "层模板";
	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(死亡分裂数量x,死亡分裂数量);
		//只有降级态才存层模板，满层不存（读档无此键=满层）
		if(当前层级!=null)bundle.put(层模板x,当前层级.getClass());

		bundle.put(迷彩x,Camouflage);
		bundle.put(重生x,重生);
		bundle.put(重生回合x,重生回合);

		bundle.put(强化x,强化);
		bundle.put(强化耐久x,强化耐久);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		死亡分裂数量=bundle.getInt(死亡分裂数量x);

		Camouflage=bundle.getBoolean(迷彩x);
		重生=bundle.getBoolean(重生x);
		重生回合=bundle.getInt(重生回合x);

		强化=bundle.getBoolean(强化x);
		强化耐久=bundle.getFloat(强化耐久x);

		//恢复降级状态：采用当时层怪的表并同步贴图
		//层模板=自身类说明是旧版满层怪写的档，按满层处理
		Class 名=bundle.getClass(层模板x);
		if(名!=null&&名!=getClass()){
			try{
				当前层级=(塔防史莱姆)名.newInstance();
				死亡分裂表=当前层级.死亡分裂表;
			}catch(Exception e){

			}
		}
		if(当前层级!=null)换贴图();

	}
}
