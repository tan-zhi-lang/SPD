package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Dread;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Sleep;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vertigo;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.NPC;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.noosa.Game;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.PathFinder;

import java.util.HashSet;
import java.util.function.Consumer;

public class 塔防阵法 extends NPC{
	{


		alignment = Alignment.ALLY;

		properties.add(Property.IMMOVABLE);
		properties.add(Property.INORGANIC);

		HP=HT=1;//[PLACEHOLDER] 结晶基础血量，防止被怪一刀秒，待playtest验证

		state = WANDERING;
	}
	public int 消除分裂=0;
	public int 消除分裂(Char enemy){
		return 消除分裂();
	}
	public int 消除分裂(){
		return 消除分裂;
	}
	public int 伤害=0;
	public int 伤害(Char enemy){
		int x=伤害();
		return x;
	}
	public int 伤害(){
		return 伤害+(暴击计数>=暴击次数()?暴击():0);
	}
	public int 弹射=0;
	public int 弹射(){
		return 弹射;
	}
	public int 弹射范围=0;
	public int 弹射范围(){
		return 弹射范围;
	}
	public int 暴击=0;
	public int 暴击计数=0;
	public int 暴击次数=0;
	public int 暴击(){
		return 暴击;
	}
	public void 暴击时(Char enemy){

	}
	public int 暴击次数(){
		return 暴击次数;
	}
	public static boolean 塔防放置(int p){
		if(Dungeon.level.heaps.get(p)!=null)return false;
		if(Dungeon.相对层数()==5)
			return Dungeon.level.map[p]==Terrain.EMPTY||
				   Dungeon.level.map[p]==Terrain.PEDESTAL||
				   Dungeon.level.map[p]==Terrain.GRASS||
				   Dungeon.level.map[p]==Terrain.EMBERS||
				   Dungeon.level.map[p]==Terrain.EMPTY_DECO||
				   Dungeon.level.map[p]==Terrain.EMPTY_SP;

		if(Dungeon.相对层数()==4)
			return Dungeon.level.map[p]==Terrain.EMPTY||
				   Dungeon.level.map[p]==Terrain.GRASS||
				   Dungeon.level.map[p]==Terrain.EMBERS||
				   Dungeon.level.map[p]==Terrain.EMPTY_DECO;

		if(Dungeon.相对层数()==3)
			return Dungeon.level.map[p]==Terrain.EMPTY_SP;

		if(Dungeon.相对层数()==2)
			return Dungeon.level.map[p]==Terrain.EMPTY||
				   Dungeon.level.map[p]==Terrain.GRASS||
				   Dungeon.level.map[p]==Terrain.EMBERS||
				   Dungeon.level.map[p]==Terrain.EMPTY_SP;

		if(Dungeon.相对层数()==1)
			return Dungeon.level.map[p]==Terrain.EMPTY||
			Dungeon.level.map[p]==Terrain.EMPTY_DECO||
				   Dungeon.level.map[p]==Terrain.GRASS||
				   Dungeon.level.map[p]==Terrain.EMBERS||
				   Dungeon.level.map[p]==Terrain.EMPTY_SP;

		return Dungeon.level.map[p]==Terrain.EMPTY||
			   Dungeon.level.map[p]==Terrain.EMPTY_DECO||
			   Dungeon.level.map[p]==Terrain.GRASS||
			   Dungeon.level.map[p]==Terrain.EMBERS||
			   Dungeon.level.map[p]==Terrain.EMPTY_SP;
	}

	@Override
	public boolean canAttack(Char enemy) {
		return distance(enemy)<=视野范围();
	}

	//弹射：命中主目标后，向相邻敌人链式弹射；每个敌人只吃一次伤害，最多弹射()次
	@SuppressWarnings("NewApi")
	public void 弹射攻击(Char 首目标,Consumer<Char> 伤害方式){
		暴击计数++;
		if(暴击计数>=暴击次数()){
			暴击计数=0;
			暴击时(首目标);
		}

		HashSet<Char> 已命中 = new HashSet<>();
		已命中.add(首目标);
		伤害方式.accept(首目标);
		Char 当前 = 首目标;
		int t=0;
		for(int i = 0; i < t; i++){
			Char 下一个 = null;
			for(int n : 范围内(弹射范围())){
				Char c = Actor.findChar(当前.pos + n);
				if(c != null &&c.distance(this)<视野范围()&& c.alignment == Char.Alignment.ENEMY && !已命中.contains(c)){
					下一个 = c;
					break;
				}
			}
			if(下一个 == null) break;
			已命中.add(下一个);
			伤害方式.accept(下一个);
			当前 = 下一个;
		}
	}

	public int energy= 0;

	//选敌优先级：0=离Hero最近(默认) 1=层级最高 2=移速最高 3=入口最近(仅狙击/大炮阵法)
	public int 优先级=0;
	public String 优先级名(){
		switch(优先级){
			case 1: return "最强史莱姆";
			case 2: return "跑得快";
			case 3: return "入口最近";
			default: return "英雄最近";
		}
	}

	//自定义选敌：只在视野内的塔防史莱姆中挑，按优先级比较，平手取离Hero更近的
	@Override
	protected Char chooseEnemy(){
		HashSet<Char> enemies=new HashSet<>();
		for(Mob mob: Dungeon.level.mobs){
			if(mob instanceof 塔防史莱姆&&mob.alignment==Alignment.ENEMY&&fieldOfView[mob.pos]&&mob.invisible<=0){
				enemies.add(mob);
			}
		}
		if(enemies.isEmpty())return null;


		Char best=null;
		for(Char curr: enemies){
			if(best==null){
				best=curr;
				continue;
			}
			塔防史莱姆 s=(塔防史莱姆)curr,b=(塔防史莱姆)best;
			if(优先级==1){
				if(s.RED()>b.RED()||
				   (s.RED()==b.RED()&&离hero更近(curr,best))) best=curr;
			}else if(优先级==2){
				if(s.speed()>b.speed()||
				   (s.speed()==b.speed()&&离hero更近(curr,best)))best=curr;
			}else if(优先级==3){
				if(离入口更近(curr,best))best=curr;
			}else{
				if(离hero更近(curr,best))best=curr;
			}
		}
		return best;
	}

	private boolean 离hero更近(Char a,Char b){
		return Dungeon.level.trueDistance(a.pos,Dungeon.hero.pos)<Dungeon.level.trueDistance(b.pos,Dungeon.hero.pos);
	}

	private boolean 离入口更近(Char a,Char b){
		return Dungeon.level.trueDistance(a.pos,Dungeon.level.exit())<Dungeon.level.trueDistance(b.pos,Dungeon.level.exit());
	}

	public int 升级1(){
		return 路线回收[1][a];
	}
	public int 升级2(){
		return 路线回收[2][b];
	}
	public int 升级3(){
		return 路线回收[3][c];
	}
	public int[][] 路线回收 = new int[][] {
				{0,0,0,0,0},

				{140,200,320,450,630},//[PLACEHOLDER] 4/5级费用待调
				{140,200,320,450,630},
				{100,190,450,630,900},
	};
	public int 回收energy(){
		int e=energy;
		if(a>=1) e+=路线回收[1][0];
		if(a>=2) e+=路线回收[1][1];
		if(a>=3) e+=路线回收[1][2];
		if(a>=4) e+=路线回收[1][3];
		if(a>=5) e+=路线回收[1][4];

		if(b>=1) e+=路线回收[2][0];
		if(b>=2) e+=路线回收[2][1];
		if(b>=3) e+=路线回收[2][2];
		if(b>=4) e+=路线回收[2][3];
		if(b>=5) e+=路线回收[2][4];

		if(c>=1) e+=路线回收[3][0];
		if(c>=2) e+=路线回收[3][1];
		if(c>=3) e+=路线回收[3][2];
		if(c>=4) e+=路线回收[3][3];
		if(c>=5) e+=路线回收[3][4];
		return Math.round(e*0.7f);
	}
	@Override
	protected boolean getCloser(int target) {
		return false;
	}

	@Override
	protected boolean getFurther(int target) {
		return false;
	}
	@Override
	public boolean canInteract(Char c) {
		return true;
	}

	//范围圈显示计时：interact 画圈后每回合+1，满3回合移除（不复用Char.变脸，避免与父类计数冲突）
	public int 范围计时=0;

	@Override
	public void 每回合(){
		super.每回合();
		if(sprite!=null&&++范围计时>=3){
			范围计时=0;
			sprite.remove(CharSprite.State.范围);
		}
	}
	@Override
	public boolean interact( Char c) {
		sprite.范围(0x5b5b5b,视野范围());
		范围计时=0;
		if(a>=5)
		sprite.aura( 0xFFFF44, 5 );
		if(b>=5)
		sprite.aura( 0x3399FF, 5 );
		if(this.c>=5)
		sprite.aura( 0xFF4488, 5 );
		if (c != Dungeon.hero){
			return true;
		}
		Game.runOnRenderThread(new Callback() {
			@Override
			public void call() {
				GameScene.show(new Wnd阵法交互(塔防阵法.this));
			}
		});
		return true;
	}

	{
		immunities.add(Sleep.class);
		immunities.add(Terror.class);
		immunities.add(Dread.class);
		immunities.add(Vertigo.class);
		immunities.add(AllyBuff.class);
	}

	public int[] 攻击范围内(){
		switch(视野范围()){
			default: return PathFinder.NEIGHBOURS4;
			case 1: return PathFinder.NEIGHBOURS8;
			case 2: return PathFinder.范围2;
			case 3: return PathFinder.范围3;
			case 4: return PathFinder.范围4;
			case 5: return PathFinder.范围5;
			case 6: return PathFinder.范围6;
		}
	}
	public int[] 范围内(int range){
		switch(range){
			default:
			case 0: return PathFinder.NEIGHBOURS4;
			case 1: return PathFinder.NEIGHBOURS8;
			case 2: return PathFinder.范围2;
			case 3: return PathFinder.范围3;
			case 4: return PathFinder.范围4;
			case 5: return PathFinder.范围5;
			case 6: return PathFinder.范围6;
			case 7: return PathFinder.范围7;
			case 8: return PathFinder.范围8;
		}
	}
	@Override
	public String description(){
		String s=Messages.get(this,"desc",
							   kw2(attackDelay()),
							  视野范围(),

							   kw2(伤害()),
							   kw2(消除分裂()),

							   kw2(弹射()),

							   kw2(弹射范围())
							  );
		s+="\n\n已升级路线:"+a+"-"+b+"-"+c;
		return s;
	}
	public void 升级时(){

	}
	public void upgrade(){
		if (sprite != null){
			if(sprite instanceof 阵法动画)((阵法动画)sprite).updateTier(tier());

			sprite.place(pos);
		}

	}

	public void onZapComplete(){}

	public int a= 0;
	public int b= 0;
	public int c= 0;
	public String a1(){
		return Messages.get(this,"a"+(a+1));
	}
	public String b2(){
		return Messages.get(this,"b"+(b+1));
	}
	public String c3(){
		return Messages.get(this,"c"+(c+1));
	}
	public int tier(){
		int tier= 1;
		if(a>=3) tier=2;
		if(b>=3) tier=3;
		if(c>=3) tier=4;
		return tier;
	}


	private static final String 路线1x= "路线1";
	private static final String 路线2x= "路线2";
	private static final String 路线3x= "路线3";
	private static final String 优先级x= "优先级";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(路线1x,a);
		bundle.put(路线2x,b);
		bundle.put(路线3x,c);
		bundle.put(优先级x,优先级);

	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		a= bundle.getInt(路线1x);
		b= bundle.getInt(路线2x);
		c= bundle.getInt(路线3x);
		优先级= bundle.getInt(优先级x);
	}
}
