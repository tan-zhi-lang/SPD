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

package com.shatteredpixel.shatteredpixeldungeon;

import static com.shatteredpixel.shatteredpixeldungeon.items.Item.updateQuickslot;

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AscensionChallenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Awareness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Dread;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Levitation;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MindVision;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.RevealedArea;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.huntress.SpiritHawk;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Necromancer;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Wraith;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Blacksmith;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Ghost;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Imp;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Wandmaker;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.传送阵眼;
import com.shatteredpixel.shatteredpixeldungeon.actors.虚空角色;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;
import com.shatteredpixel.shatteredpixeldungeon.items.EnergyCrystal;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.仓鼠之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.府备之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.优惠卡;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.圣金之沙;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.皇室佩剑;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.未来空间器;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯秘卷;
import com.shatteredpixel.shatteredpixeldungeon.journal.Journal;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.CavesBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.CavesLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.CityBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.CityLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.DeadEndLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.HallsBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.HallsLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.LastLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.MiningLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.PrisonBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.PrisonLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.RegularLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.SewerBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.SewerLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.secret.SecretRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.SpecialRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.下水道1;
import com.shatteredpixel.shatteredpixeldungeon.levels.地狱1;
import com.shatteredpixel.shatteredpixeldungeon.levels.洞穴1;
import com.shatteredpixel.shatteredpixeldungeon.levels.监狱1;
import com.shatteredpixel.shatteredpixeldungeon.levels.矮人城1;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Toolbar;
import com.shatteredpixel.shatteredpixeldungeon.utils.DungeonSeed;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndResurrect;
import com.watabou.noosa.Game;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.BArray;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.FileUtils;
import com.watabou.utils.GameMath;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;
import com.watabou.utils.SparseArray;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.TimeZone;

public class Dungeon {

	public static float 缓冲(){
		float 缓冲 =0.15f;
		if(SPDSettings.缓冲()==2)缓冲=0.015f;
		if(SPDSettings.缓冲()==3)缓冲=0;
		return 缓冲;
	}

	//enum of items which have limited spawns, records how many have spawned
	//could all be their own separate numbers, but this allows iterating, much nicer for bundling/initializing.
	public static enum LimitedDrops {
		//limited world drops
		生命水晶,
		活力水晶,

		丛林玫瑰,
		生命果,
		神盾果,

		坠牢之星,
		奥术水晶,

		STRENGTH_POTIONS,
		UPGRADE_SCROLLS,
		ARCANE_STYLI,
		ENCH_STONE,
		INT_STONE,
		TRINKET_CATA,
		TRINKET_CATA2,
		LAB_ROOM, //actually a room, but logic is the same

		//Health potion sources
		//enemies
		SWARM_HP,
		NECRO_HP,
		BAT_HP,
		WARLOCK_HP,
		//Demon spawners are already limited in their spawnrate, no need to limit their health drops
		//alchemy
		COOKING_HP,
		BLANDFRUIT_SEED,

		//Other limited enemy drops
		SLIME_WEP,
		SKELE_WEP,
		THEIF_MISC,
		GUARD_ARM,
		SHAMAN_WAND,
		DM200_EQUIP,
		GOLEM_EQUIP,

		//containers
		VELVET_POUCH,
		杂物袋,
		SCROLL_HOLDER,
		POTION_BANDOLIER,
		MAGICAL_HOLSTER,

		//lore documents
		LORE_SEWERS,
		LORE_PRISON,
		LORE_CAVES,
		LORE_CITY,
		LORE_HALLS,
		JANE_PAGE;

		public int count = 0;

		//for items which can only be dropped once, should directly access count otherwise.
		public boolean dropped(){
			return count != 0;
		}
		public void drop(){
			count = 1;
		}

		public static void reset(){
			for (LimitedDrops lim : values()){
				lim.count = 0;
			}
		}

		public static void store( Bundle bundle ){
			for (LimitedDrops lim : values()){
				bundle.put(lim.name(), lim.count);
			}
		}

		public static void restore( Bundle bundle ){
			for (LimitedDrops lim : values()){
				if (bundle.contains(lim.name())){
					lim.count = bundle.getInt(lim.name());
				} else {
					lim.count = 0;
				}
				
			}
		}

	}

	public static float 地牢时间;
	public static int 地牢寿命;
	public static int 地牢天数;
	public static float 叠钢=0;
	public static int 英雄强度=5;
	public static int 怪物强度=2;
	public static boolean 老鼠蝙蝠=false;
	public static boolean 跟随强度=false;
	public static boolean 成长属性=false;
	
	public static int 敌人生命=1;
	public static int 怪物数量=1;
	public static int 刷怪速度=1;
	public static int 变异概率=1;
	public static int 物品数量=1;
	public static int 房间数量=1;
	public static float mobsToChampion;

	public static Hero hero;
	public static Level level;

	public static QuickSlot quickslot = new QuickSlot();
	
	public static int depth;
	//determines path the hero is on. Current uses:
	// 0 is the default path
	// 1 is for quest sub-floors
	public static int branch;

	//keeps track of what levels the game should try to load instead of creating fresh
	public static ArrayList<Integer> generatedLevels = new ArrayList<>();

	public static float 打折=1;
	public static int gold=0;
	public static int energy=0;
	public static float gold(int x){
		return gold(x,-1);
	}
	public static float gold(int x,int pos){
		Sample.INSTANCE.play(Assets.Sounds.GOLD,1,1,Random.Float(0.9f,1.1f));
		if(x>0){

			x+=皇室佩剑.亏损();

//			x/=3;
			x*=优惠卡.获取();

			if(hero())
			x*=1+hero.pointsInTalent(Talent.贪婪获取,0.33f);

			if(hero())
			x*=1+hero.pointsInTalent(Talent.来世金币,0.75f);

			energy +=Math.round(圣金之沙.减少()*x);

			if(符文("货币互通"))
				energy+=x;

			gold+=x;
			if(符文("应急储蓄"))hero.回血(x);
		}
		if(x<0){
			gold+=x;
		}
		if(hero()&&hero.heroClass(HeroClass.来世))
			Rankings.INSTANCE.来世金币=gold;

		Statistics.goldCollected += x;
		if(hero()&&x>SPDSettings.获取显示()){
			if(pos==-1)
				GameScene.pickUp(new Gold(), hero.pos);
			else
				GameScene.pickUp(new Gold(),pos);

			updateQuickslot();

			if(hero()&&hero.sprite!=null&&x>1)
				hero.sprite.showStatusWithIcon(CharSprite.中性黄,Integer.toString(x),FloatingText.GOLD);
		}

		return gold;
	}

	public static float energy(int x){
		return energy(x,-1);
	}
	public static float energy(int x,int pos){
		//[调试]定位+3来源：小额外加时打印调用者，查完删除
//		if(x>0&&x<=50)GLog.橙("[调试]energy+"+x+" 来自:"+new Throwable().getStackTrace()[1]);
		Sample.INSTANCE.play( Assets.Sounds.ITEM );
		if(x>0){

			if(hero()&&hero.subClass(HeroSubClass.魔法灵枢))
				x*=1.5f+hero.pointsInTalent(Talent.高额炼化,0.5f);
			
			if(hero())
			x*=1+hero.pointsInTalent(Talent.来世能量,0.5f);

			if(hero())
				x*=1+hero.pointsInTalent(Talent.贪婪获取,0.33f);

			gold+=Math.round(圣金之沙.获得()*x);

			if(符文("货币互通"))
				gold+=x;

			energy+=x;
		}
		if(x<0){
			if(符文("智慧的宠爱"))x*=12;
			energy+=x;

			if(hero()&&hero.天赋(Talent.能量守恒))
				energy(Math.round(-x*hero.pointsInTalent(Talent.能量守恒,0.125f)));
		}
		if(hero()&&hero.heroClass(HeroClass.来世))
			Rankings.INSTANCE.来世能量=energy;

		Statistics.energyc += x;
		if(hero()&&x>SPDSettings.获取显示()){
			if(pos==-1)
				GameScene.pickUp(new EnergyCrystal(),hero.pos);
			else
				GameScene.pickUp(new EnergyCrystal(),pos);

			updateQuickslot();

			if(hero()&&hero.sprite!=null)
				hero.sprite.showStatusWithIcon(0x44CCFF,Integer.toString(x),FloatingText.ENERGY);
		}
		return energy;
	}
	
	public static HashSet<Integer> chapters;

	public static SparseArray<ArrayList<Item>> droppedItems;

	//first variable is only assigned when game is started, second is updated every time game is saved
	public static int initialVersion;
	public static int version;

	public static boolean daily;
	public static boolean dailyReplay;
	public static String customSeedText = "";
	public static long seed;
	public static long lastPlayed;

	//we initialize the seed separately so that things like interlevelscene can access it early
	public static void initSeed(){
		if (daily) {
			//Ensures that daily seeds are not in the range of user-enterable seeds
			seed = SPDSettings.lastDaily() + DungeonSeed.TOTAL_SEEDS;
			DateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT);
			format.setTimeZone(TimeZone.getTimeZone("UTC"));
			customSeedText = format.format(new Date(SPDSettings.lastDaily()));
		} else if (!SPDSettings.customSeed().isEmpty()){
			customSeedText = SPDSettings.customSeed();
			if(算法.物品()!=null
			   ||算法.isDebug()
			   ||算法.彩蛋()
			   ||算法.海克斯()){
				customSeedText = "";
				seed = DungeonSeed.randomSeed();
			}else{
				seed = DungeonSeed.convertFromText(customSeedText);
			}
		} else {
			customSeedText = "";
			seed = DungeonSeed.randomSeed();
		}
	}
	
	public static void init() {

		initialVersion = version = Game.versionCode;
		挑战表 = SPDSettings.challenges();
		高玩禁止表 = SPDSettings.高玩禁止();
		简易轻松表 = SPDSettings.简易轻松();
		系统挂来表 = SPDSettings.系统挂来();
		更改玩法表 = SPDSettings.更改玩法();
		地牢时间= 时间(9);
		地牢寿命= 0;
		地牢天数= 1;
		老鼠蝙蝠= false;

		mobsToChampion = 1;

		Actor.clear();
		Actor.resetNextID();

		//offset seed slightly to avoid output patterns
		Random.pushGenerator( seed+1 );

		Scroll.initLabels();
		Potion.initColors();
		Ring.initGems();

		SpecialRoom.initForRun();
		SecretRoom.initForRun();

		Generator.fullReset();

		Random.resetGenerators();
		
		Statistics.reset();
		Notes.reset();

		//新开局也从全局文件载入空间物品（跨存档互通）
		未来空间器.loadGlobal();

		quickslot.reset();
		QuickSlotButton.reset();
		Toolbar.swappedQuickslots = false;
		
		depth = 1;

		String seed = SPDSettings.customSeed();
		// 判断是否以数字开头且包含"调试"，避免非目标字符串出错
		if (seed.matches("\\d+调试")) {
			// 提取开头的数字并转为int
			depth = Integer.parseInt(seed.replaceAll("调试", ""));
		}

		branch = 0;
		generatedLevels.clear();
		
		gold=0;
		energy=0;


		if(算法.isDebug()){
			gold(500);
			energy(500);
		}

		droppedItems = new SparseArray<>();

		LimitedDrops.reset();
		
		chapters = new HashSet<>();
		
		Ghost.Quest.reset();
		Wandmaker.Quest.reset();
		Blacksmith.Quest.reset();
		Imp.Quest.reset();

		hero = new Hero();
		hero.live();
		hero.名字=SPDSettings.重命名英雄();
		
		Badges.reset();
		GamesInProgress.selectedClass.initHero( hero );


	}

	public static int 背包格子() {
		int x=10;
		if(hero())
		x+=仓鼠之戒.格子(hero);

		if(符文("背包砸死他"))x-=20;
		if(符文("虚空袋"))x+=20;
		if(符文("随身仓库"))x+=60;
		if(符文("囤囤鼠神召唤"))x+=100;

		if(简易轻松(简易轻松.大背包)) x+=20;
		return x;
	}

	public static boolean[] 更改玩法表 = new boolean[11];
	public static boolean[] 系统挂来表 = new boolean[11];
	public static boolean[] 简易轻松表 = new boolean[10];
	public static boolean[] 高玩禁止表 = new boolean[10];
	public static boolean[] 挑战表 = new boolean[10];


	public static boolean isChallenged( int mask ) {
		if(mask==0)return false;
		return 挑战表[mask];
	}
	public static boolean 高玩禁止(int mask) {
		if(mask==0)return false;
		return 高玩禁止表[mask];
	}
	public static boolean 简易轻松(int mask) {
		if(mask==0)return false;
		return 简易轻松表[mask];
	}
	public static boolean 系统挂来(int mask) {
		if(mask==0)return false;
		return 系统挂来表[mask];
	}
	public static boolean 更改玩法(int mask) {
		if(mask==0)return false;
		return 更改玩法表[mask];
	}
	public static boolean 真晚上() {

		if(Dungeon.地牢时间>=时间(22)||Dungeon.地牢时间<=时间(6))
			return true;
		return false;
	}
	public static boolean 真白天() {
		return !真晚上();
	}
	public static boolean 白天() {
		if(Dungeon.地牢时间>时间(6)||Dungeon.地牢时间<时间(18))
			return true;
		return false;
	}
	public static boolean 黄昏() {
		if(Dungeon.地牢时间>时间(18)||Dungeon.地牢时间<时间(24))
			return true;
		return false;
	}
	public static boolean 夜晚() {
		if(Dungeon.地牢时间>时间(0)||Dungeon.地牢时间<时间(6))
			return true;
		return false;
	}
	public static int 时间(float 时间) {
		float x=60;
		if(符文("勤劳的一天"))x/=6f;
		return Math.round(时间*x);
	}
	public static String 地牢时间() {
		int 小时=0;
		int 分钟=0;
		float 时间=地牢时间;
		boolean 时间计算=true;
		while(时间计算){
			if(时间>=时间(1)){//100
				时间-=时间(1);//100
				小时++;
				分钟=0;
				if(小时>=24){
					小时=0;
				}
			}else{
				分钟=Math.round(时间);///1.6666f
				时间计算=false;
			}
		}
		if(小时<=9){
			return "0"+小时+":"+(分钟<10?"0":分钟);
		}
		return 小时+":"+(分钟<10?"0"+分钟:分钟);
	}

	public static float 难度魔法(Char c){
		float x=1;
//		x-=0.15f;//0.33f
		return x;
	}
	public static float 综合属性(Char c){
		float x=1;
		if(c!=null){
			if(c instanceof Necromancer.NecroSkeleton) x-=0.2f;
			if(成长属性)x+=相对层数()*0.08f;
			if(符文("这不合理"))
				if(c.老鬼()||c.小老鬼())x*=3f;
				else x*=0.3f;

			if(符文("Boss阴到没边但是我能回档"))
				if(c.老鬼()||c.小老鬼())x*=8;

			if(符文("太合理了"))
				if(c.老鬼()||c.小老鬼())x*=0.2f;
				else x*=2;

			if(Dungeon.hero())
			x*=府备之戒.综合属性(Dungeon.hero);

			if(c.hasbuff(Corruption.class))x*=c.buff(Corruption.class).综合属性;

			if(Dungeon.更改玩法(更改玩法.规则怪谈)){
				x*=1+gold/100f;
				if(c instanceof Wraith)x*=1+区域()/2f;
			}
		}
		return x;
	}
	public static float 难度生命护甲(){
		float x=switch(英雄强度){
			case 1 -> 5;
			case 2 -> 3;
			case 3 -> 2;
			case 4 -> 1.5f;
			case 5 -> 1f;
			case 6 -> 0.75f;
			case 7 -> 0.5f;
			case 8 -> 0.33f;
			case 9 -> 0.2f;
			default -> 1;
		};

		return x;
	}

	public static float 难度生命(Char c){
		float x=switch(怪物强度){
			case 1 -> 0.67f;
			case 2 -> 1f;
			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  1f+(怪物强度-2)*0.5f;
			default -> 1;
		};
//		x+=0.25f;
		if(更改玩法(更改玩法.循环周目)&&循环()>0){
			x+=15+(循环()-1 )*5;
		}

		if(更改玩法(更改玩法.生化模式)) x+=8;

		x*=1+叠钢;
		x*=AscensionChallenge.statModifier(c);

		if(c!=null)
		for (ChampionEnemy buff : c.buffs(ChampionEnemy.class)){
				x*=buff.HT();
		}

		x*=综合属性(c);
		x*=敌人生命;
		if(符文("打野"))x*=3;
		if(符文("战斗久"))x*=2;
		if(符文("来互秒"))x/=5;
		if(符文("不耐揍的敌人"))x*=0.9f;
		if(Dungeon.更改玩法(更改玩法.规则怪谈)){
			if(c instanceof Wraith)x*=1+区域()/2f;
		}
		if(跟随强度&&hero()&&hero.HT>125) x*=hero.HT/125f;
		return x;
	}
	public static float 难度攻击(Char c,float x){
		return 难度攻击(c)*x;
	}
	public static float 难度攻击魔法(Char c,float x){
		return 难度攻击(c)*x*难度魔法(c);
	}
	public static float 难度魔法(Char c,float x){
		return 难度魔法(c)*x;
	}
	public static float 难度攻击(Char c){
		float x=switch(怪物强度){
			case 1 -> 0.67f;
			case 2 -> 1f;
			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  1f+(怪物强度-2)*0.125f;
			default -> 1;
		};
//		x+=0.25f;
		if(更改玩法(更改玩法.循环周目)&&循环()>0){
			x+=10+(循环()-1 )*1.67;
		}

		if(c!=null)
		for (ChampionEnemy buff : c.buffs(ChampionEnemy.class)){
			x*=buff.DamageFactor();
		}

		x*=综合属性(c);
		if(符文("战斗久"))x/=2;
		if(符文("来互秒"))x*=3;
		x*=AscensionChallenge.statModifier(c);
		if(跟随强度&&hero()&&hero.drRoll()>50) x*=x*=hero.attackProc(null,hero.drRoll()/50f);
		return x;
	}
	public static float 难度防御(Char c){
		float x=switch(怪物强度){
			case 1 -> 0.67f;
			case 2 -> 1f;
			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  1f+(怪物强度-2)*0.125f;
			default -> 1;
		};
//		x+=0.5f;
		if(更改玩法(更改玩法.循环周目)&&循环()>0){
			x+=5+(循环()-1 )*0.84;
		}

		x*=AscensionChallenge.statModifier(c);
		x*=综合属性(c);
		if(跟随强度&&hero()&&hero.drRoll()>70f) x*=hero.防御时(null,hero.max()/70f);
		return x;
	}
	public static float 难度命中(Char c){
		float x=switch(怪物强度){
			case 1 -> 0.67f;
			case 2 -> 1f;
			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  1f+(怪物强度-2)*0.125f;
			default -> 1;
		};
		if(更改玩法(更改玩法.循环周目)&&循环()>0){
			x+=4.5f+(循环()-1 )*0.75f;
		}
		x*=综合属性(c);
		if(AscensionChallenge.statModifier(c)>1)
			x *= 1+AscensionChallenge.statModifier(c)*0.75f;

		if(跟随强度&&hero()&&hero.attackSkill(null)>30f) x*=hero.attackSkill(null)/30f;
		return x;
	}
	public static float 难度闪避(Char c){
		float x=switch(怪物强度){
			case 1 -> 0.67f;
			case 2 -> 1f;
			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  1f+(怪物强度-2)*0.125f;
			default -> 1;
		};
		if(更改玩法(更改玩法.循环周目)&&循环()>0){
			x+=4.5f+(循环()-1 )*0.75f;
		}
		x*=综合属性(c);
		x*=AscensionChallenge.statModifier(c);
		if(跟随强度&&hero()&&hero.attackSkill(null)>35) x*=hero.attackSkill(null)/35f;
		return x;
	}
	public static float 难度攻速(Char c){
		float x=1;
		if(跟随强度&&hero()&&hero.attackDelay()<1) x =1f/(hero.attackDelay());
		x*=综合属性(c);
		return x;
//		if(更改玩法(更改玩法设置.刷子地牢)&&循环()>0){
//			x+=4.5f+(循环()-1 )*0.75f;
//		}
//		return switch(难度){
//			case 1 -> 0.67f+x;
//			case 2 -> 1f+x;
//			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  1f+(难度-2)*0.125f+x;
//			default -> 1+x;
//		};
	}
	public static float 难度移速(Char c){
		float x=1;
		if(跟随强度&&hero())x*=hero.speed();
		x*=综合属性(c);
		return x;
//		if(更改玩法(更改玩法设置.刷子地牢)&&循环()>0){
//			x+=4.5f+(循环()-1 )*0.75f;
//		}
//		return switch(难度){
//			case 1 -> 0.67f+x;
//			case 2 -> 1f+x;
//			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  1f+(难度-2)*0.125f+x;
//			default -> 1+x;
//		};
	}
	public static float 难度经验(Char c){
		float x=1;
		x*=AscensionChallenge.statModifier(c);
		return switch(怪物强度){
			case 1 -> 1.5f*x;
			case 2 -> 1f*x;
			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  0.5f+(怪物强度-2)*0.5f*x;
			default -> 1*x;
		};
	}
	public static float 难度掉率(Char c){
		float x=1;
		
		return switch(怪物强度){
			case 1-> 1.5f*x;
			case 2-> 1*x;
			case 3,4,5,6,7,8,9,10,11,12,13,14,15,16->  0.5f+(怪物强度-2)*0.5f*x;
			default -> 1*x;
		};
	}
	public static String 英雄强度名称(){
		return 英雄强度名称(英雄强度);
	}
	public static String 英雄强度名称(int 难度){
		return switch(难度){
			case 1->"爽玩";
			case 2->"游览";
			case 3->"简单";
			case 4->"轻易";

			case 5->"正常";

			case 6->"冒险";
			case 7->"困难";
			case 8->"炼狱";
			case 9->"折磨";
			default -> "";
		};
	}
	public static String 怪物强度名称(){
		return 怪物强度名称(怪物强度);
	}
	public static String 怪物强度名称(int 难度){
		return switch(难度){
			case 1->" ++ 简单 ++ ";
			case 2->"普通";
			case 3->"_困难_";
			case 4->"^^史诗^^";
			case 5->"==传奇==";
			case 6->"==神话==";
			case 7->"**神话I**";
			case 8->"**神话II**";
			case 9->"**神话III**";
			case 10->"##神话IV##";
			case 11->"##神话V##";
			case 12->"--神话VI--";
			case 13->"--神话VII--";
			case 14->"--神话VIII--";
			case 15->",,神话IX,,";
			case 16->",,神话X,,";
			default -> "";
		};
	}
	public static boolean levelHasBeenGenerated(int depth, int branch){
		return generatedLevels.contains(depth + 1000*branch);
	}
	
	public static Level newLevel() {
		
		Dungeon.level = null;
		Actor.clear();
		
		Level level;
		if (branch == 0) {
			if(更改玩法(更改玩法.塔防地牢)){
				switch (Dungeon.相对层数()){
					case 1:
						level=new 下水道1();
						break;
					case 2:
						level=new 监狱1();
						break;
					case 3:
						level=new 洞穴1();
						break;
					case 4:
						level=new 矮人城1();
						break;
					case 5:
						level=new 地狱1();
						break;
					case 6:
						level=new LastLevel();
					default:
						level=new LastLevel();
//						level=new DeadEndLevel();
				}
			}else{
					switch(相对层数()){
						case 1:
						case 2:
						case 3:
						case 4:
							level=new SewerLevel();
							break;
						case 5:
							level=new SewerBossLevel();
							break;
						case 6:
						case 7:
						case 8:
						case 9:
							level=new PrisonLevel();
							break;
						case 10:
							level=new PrisonBossLevel();
							break;
						case 11:
						case 12:
						case 13:
						case 14:
							level=new CavesLevel();
							break;
						case 15:
							level=new CavesBossLevel();
							break;
						case 16:
						case 17:
						case 18:
						case 19:
							level=new CityLevel();
							break;
						case 20:
							level=new CityBossLevel();
							break;
						case 21:
						case 22:
						case 23:
						case 24:
							level=new HallsLevel();
							break;
						case 25:
							level=new HallsBossLevel();
							break;
						case 26:
							level=new LastLevel();
							break;
						default:
							level=new DeadEndLevel();
				}
				if(depth>1000)
					level=new LastLevel();
			}
		} else if (branch == 1) {
			switch (depth) {
				case 11:
				case 12:
				case 13:
				case 14:
					level = new MiningLevel();
					break;
				
				case 16:
				case 17:
				case 18:
				case 19:
					level = new VaultLevel();
					break;
				default:
					level = new DeadEndLevel();
			}
		}else {
			level = new DeadEndLevel();
		}
		
		//dead end levels (and vault levels for now!) get cleared, don't count as generated
		if (!(level instanceof DeadEndLevel)){
			//this assumes that we will never have a depth value outside the range 0 to 999
			// or -500 to 499, etc.
			if (!generatedLevels.contains(depth + 1000*branch)) {
				generatedLevels.add(depth + 1000 * branch);
			}

			if (depth > Statistics.deepestFloor && branch == 0) {
				Statistics.deepestFloor = depth;

				if (Dungeon.hero != null && Dungeon.hero.isAlive()) {


					if(Dungeon.系统挂来(系统挂来.海克斯乱斗)){
						if(Dungeon.相对层数()==1||
						   Dungeon.相对层数()==6||
						   Dungeon.相对层数()==11||
						   Dungeon.相对层数()==16||
						   Dungeon.相对层数()==21) {//1/7/13/19
							new 海克斯秘卷().collect();
						}
					}

					if(符文("步步高升"))
						new ScrollOfUpgrade().collect();

				}
				if (Statistics.qualifiedForNoKilling) {
					Statistics.completedWithNoKilling = true;
				} else {
					Statistics.completedWithNoKilling = false;
				}
			}
		}

		Statistics.qualifiedForBossRemainsBadge = false;
		
		level.create();
		
		if (branch == 0) Statistics.qualifiedForNoKilling = !bossLevel();
		Statistics.qualifiedForBossChallengeBadge = false;
		
		return level;
	}
	
	public static void resetLevel() {
		
		Actor.clear();
		
		level.reset();
		switchLevel( level, level.entrance() );
	}

	public static long seedCurDepth(){
		return seedForDepth(depth, branch);
	}

	public static long seedForDepth(int depth, int branch){
		int lookAhead = depth;
		lookAhead += 30*branch; //Assumes depth is always 1-30, and branch is always 0 or higher

		Random.pushGenerator( seed );

			for (int i = 0; i < lookAhead; i ++) {
				Random.Long(); //we don't care about these values, just need to go through them
			}
			long result = Random.Long();

		Random.popGenerator();
		return result;
	}
	
	public static boolean shopOnLevel() {
		if(相对层数()<3)return false;
		if(相对层数()==3)return true;
		if(区域()==5)return false;
		return 区域层数(1);
	}
	
	public static boolean bossLevel() {
		return 相对层数()%5==0;
	}
	
	public static boolean bossLevel( int depth ) {
		return depth%5==0;
	}

	//value used for scaling of damage values and other effects.
	//is usually the dungeon depth, but can be set to 26 when ascending
	public static int 真层数(){
		return Dungeon.depth;
	}
	public static int 真层数(float x){
		return Math.round(真层数()*x);
	}
	//value used for scaling of damage values and other effects.
	//is usually the dungeon depth, but can be set to 26 when ascending
	public static int scalingDepth(){
		if (Dungeon.hero != null && Dungeon.hero.buff(AscensionChallenge.class) != null){
			return 26;
		} else {
			return depth;
		}
	}

	public static boolean interfloorTeleportAllowed(){
		if (Dungeon.level.locked
				|| Dungeon.level instanceof MiningLevel
			|| Dungeon.level instanceof VaultLevel
				|| Dungeon.level instanceof LastLevel
//				|| Dungeon.bossLevel(Dungeon.depth-1)
				|| Dungeon.bossLevel(Dungeon.相对层数())
//				|| Dungeon.bossLevel(Dungeon.depth+1)
		){
			return false;
		}
		return true;
	}
	
	public static void switchLevel( final Level level, int pos ) {

		//Position of -2 specifically means trying to place the hero the exit
		if (pos == 2){
			LevelTransition t = level.getTransition(LevelTransition.Type.REGULAR_EXIT);
			if (t != null) pos = t.cell();
		}
		if (pos == -2){
			LevelTransition t = level.getTransition(LevelTransition.Type.REGULAR_ENTRANCE);
			if (t != null) pos = t.cell();
		}
		if ((Dungeon.相对层数()==13||Dungeon.相对层数()==18)&&pos == 0){
			for(Mob m : level.mobs){
				if(m instanceof 传送阵眼){
					int count = 0;
					do {

						if (++count > 30) {
							pos=m.pos;
						}

						pos = m.pos+Random.Int(PathFinder.NEIGHBOURS8.length);

					} while (!level.passable[pos]
							 || (Char.hasProp(Dungeon.hero, Char.Property.LARGE) && !level.openSpace[pos])
							 || Actor.findChar( pos ) != null);

				}

				if(pos!=0)
					break;
			}

		}

		//Place hero at the entrance if they are out of the map (often used for pos = -1)
		// or if they are in invalid terrain terrain (except in the mining level, where that happens normally)
		if (pos < 0 || pos >= level.length() || level.invalidHeroPos(pos)){
			pos = level.getTransition(null).cell();
		}
		
		PathFinder.setMapSize(level.width(), level.height());
		
		Dungeon.level = level;
		hero.pos = pos;

		if (hero.buff(AscensionChallenge.class) != null){
			hero.buff(AscensionChallenge.class).onLevelSwitch();
		}

		Mob.restoreAllies( level, pos );

		Actor.init();

		level.addRespawner();
		
		for(Mob m : level.mobs){
			if (m.pos == hero.pos && !Char.hasProp(m, Char.Property.IMMOVABLE)){
				//displace mob
				for(int i : PathFinder.NEIGHBOURS8){
					if (Actor.findChar(m.pos+i) == null && level.passable[m.pos + i]){
						hero.pos += i;
						break;
					}
				}
			}
		}
		if(!hero.subClass(HeroSubClass.猫头鹰))
		hero.viewDistance = level.视野范围;

		hero.curAction = hero.lastAction = null;

		observe();
		try {
			saveAll();
		} catch (IOException e) {
			ShatteredPixelDungeon.reportException(e);
			/*This only catches IO errors. Yes, this means things can go wrong, and they can go wrong catastrophically.
			But when they do the user will get a nice 'report this issue' dialogue, and I can fix the bug.*/
		}
	}

	public static void dropToChasm( Item item ) {
		int depth = Dungeon.depth + 1;
		ArrayList<Item> dropped = Dungeon.droppedItems.get( depth );
		if (dropped == null) {
			Dungeon.droppedItems.put( depth, dropped = new ArrayList<>() );
		}
		dropped.add( item );
	}

	public static boolean 潜力药剂掉落() {
		//2 POS each floor set
		int 每层数量=2;
		int posLeftThisSet = 每层数量 - (LimitedDrops.STRENGTH_POTIONS.count - (depth / 5) * 每层数量);
		if (posLeftThisSet <= 0) return false;

		int floorThisSet = (depth % 5);

		//pos drops every two floors, (numbers 1-2, and 3-4) with a 50% chance for the earlier one each time.
		int targetPOSLeft = 2 - floorThisSet/2;
		if (floorThisSet % 2 == 1 && Random.Int(2) == 0) targetPOSLeft --;

		if (targetPOSLeft < posLeftThisSet) return true;
		else return false;

	}
	
	public static boolean 升级卷轴掉落() {
		int souLeftThisSet;
		//3 SOU each floor set
		int 每层数量=2;
		souLeftThisSet=每层数量-(LimitedDrops.UPGRADE_SCROLLS.count-(depth/5)*每层数量);

		if(每层数量==3){
			if(souLeftThisSet<=0)
				return false;

			int floorThisSet=(depth%5);
			//chance is floors left / scrolls left
			return Random.Int(5-floorThisSet)<souLeftThisSet;
		}
		if (souLeftThisSet <= 0) return false;

		int floorThisSet = (depth % 5);

		//pos drops every two floors, (numbers 1-2, and 3-4) with a 50% chance for the earlier one each time.
		int targetPOSLeft = 2 - floorThisSet/2;
		if (floorThisSet % 2 == 1 && Random.Int(2) == 0) targetPOSLeft --;

		if (targetPOSLeft < souLeftThisSet) return true;
		else return false;
	}
	public static boolean asNeeded() {
		//1 AS each floor set
		int asLeftThisSet = 1 - (LimitedDrops.ARCANE_STYLI.count - (depth / 5));
		if (asLeftThisSet <= 0) return false;

		int floorThisSet = (depth % 5);
		//chance is floors left / scrolls left
		return Random.Int(5 - floorThisSet) < asLeftThisSet;
	}

	public static boolean 附魔符石掉落(){
		//1 enchantment stone, spawns on chapter 2 or 3
		if (!LimitedDrops.ENCH_STONE.dropped()){
			int region = 1+depth/5;
			if (region > 1){
				int floorsVisited = depth - 5;
				if (floorsVisited > 4) floorsVisited--; //skip floor 10
				return Random.Int(9-floorsVisited) == 0; //1/8 chance each floor
			}
		}
		return false;
	}

	public static boolean intStoneNeeded(){
		//one stone on floors 1-3
		return depth < 5 && !LimitedDrops.INT_STONE.dropped() && Random.Int(4-depth) == 0;
	}

	public static boolean trinketCataNeeded(){
		//one trinket catalyst on floors 1-3
		return depth < 5 && !LimitedDrops.TRINKET_CATA.dropped() && Random.Int(4-depth) == 0;
	}
	public static boolean trinketCataNeeded2(){
		//one trinket catalyst on floors 1-3
		return depth>10&&depth < 15 && !LimitedDrops.TRINKET_CATA2.dropped() && Random.Int(14-depth) == 0;
	}

	public static boolean labRoomNeeded(){
		//one laboratory each floor set, in floor 3 or 4, 1/2 chance each floor
		int region = 1+depth/5;
		if (region > LimitedDrops.LAB_ROOM.count){
			int floorThisRegion = depth%5;
			if (floorThisRegion >= 4 || (floorThisRegion == 3 && Random.Int(2) == 0)){
				return true;
			}
		}
		return false;
	}

	private static final String INIT_VER	= "init_ver";
	public  static final String VERSION		= "version";
	private static final String SEED		= "seed";
	private static final String CUSTOM_SEED	= "custom_seed";
	private static final String DAILY	    = "daily";
	private static final String DAILY_REPLAY= "daily_replay";
	private static final String LAST_PLAYED = "last_played";
	private static final String CHALLENGES	= "challenges";
	private static final String 高玩禁用x= "高玩禁用";
	private static final String 简易轻松x= "简易轻松";
	private static final String 系统挂来x= "系统挂来";
	private static final String 更改玩法x= "更改玩法";
	private static final String 英雄强度x= "英雄强度";
	private static final String 怪物强度x= "怪物强度";
	private static final String 叠钢x	= "叠钢";
	private static final String 地牢时间x= "地牢时间";
	private static final String 地牢寿命x= "地牢寿命";
	private static final String 地牢天数x= "地牢天数";
	private static final String 老鼠蝙蝠x= "老鼠蝙蝠";
	private static final String 跟随强度x= "跟随强度";
	private static final String 成长属性x= "成长属性";
	
	private static final String 敌人生命x= "敌人生命";
	private static final String 怪物数量x= "怪物数量";
	private static final String 刷怪速度x= "刷怪速度";
	private static final String 变异概率x= "变异概率";
	private static final String 物品数量x= "物品数量";
	private static final String 房间数量x= "房间数量";

	private static final String MOBS_TO_CHAMPION	= "mobs_to_champion";
	private static final String HERO		= "hero";
	private static final String DEPTH		= "depth";
	private static final String BRANCH		= "branch";
	private static final String GENERATED_LEVELS    = "generated_levels";
	private static final String 打折x		= "打折";
	private static final String GOLD		= "gold";
	private static final String ENERGY		= "energy";
	private static final String DROPPED     = "dropped%d";
	private static final String QUICKSLOT_STORE = "quickslot_store";
	private static final String PORTED      = "ported%d";
	private static final String LEVEL		= "level";
	private static final String LIMDROPS    = "limited_drops";
	private static final String CHAPTERS	= "chapters";
	private static final String QUESTS		= "quests";
	private static final String BADGES		= "badges";
	
	public static void saveGame( int save ) {
		try {
			Bundle bundle = new Bundle();

			bundle.put( INIT_VER, initialVersion );
			bundle.put( VERSION, version = Game.versionCode );
			bundle.put( SEED, seed );
			bundle.put( CUSTOM_SEED, customSeedText );
			bundle.put( DAILY, daily );
			bundle.put( DAILY_REPLAY, dailyReplay );
			bundle.put( LAST_PLAYED, lastPlayed = Game.realTime);
					Bundle 挑战b = new Bundle();
		for (int idx : Challenges.MASKS) 挑战b.put(Integer.toString(idx), 挑战表[idx]);
		bundle.put( CHALLENGES, 挑战b );
			Bundle 高玩禁止b = new Bundle();
			for (int idx : 高玩禁止.MASKS) 高玩禁止b.put(Integer.toString(idx), 高玩禁止表[idx]);
			bundle.put(高玩禁用x, 高玩禁止b);
			Bundle 简易轻松b = new Bundle();
			for (int idx : 简易轻松.MASKS) 简易轻松b.put(Integer.toString(idx), 简易轻松表[idx]);
			bundle.put(简易轻松x, 简易轻松b);
			Bundle 系统挂来b = new Bundle();
			for (int idx : 系统挂来.MASKS) 系统挂来b.put(Integer.toString(idx), 系统挂来表[idx]);
			bundle.put(系统挂来x, 系统挂来b);
			Bundle 更改玩法b = new Bundle();
			for (int idx : 更改玩法.MASKS) 更改玩法b.put(Integer.toString(idx), 更改玩法表[idx]);
			bundle.put(更改玩法x, 更改玩法b);
			bundle.put(英雄强度x,英雄强度);
			bundle.put(怪物强度x,怪物强度);
			bundle.put( 叠钢x, 叠钢 );
			bundle.put(地牢时间x,地牢时间);
			bundle.put(地牢寿命x,地牢寿命);
			bundle.put(地牢天数x,地牢天数);
			bundle.put(老鼠蝙蝠x,老鼠蝙蝠);
			bundle.put(跟随强度x,跟随强度);
			bundle.put(成长属性x,成长属性);
			
			bundle.put(敌人生命x,敌人生命);
			bundle.put(怪物数量x,怪物数量);
			bundle.put(刷怪速度x,刷怪速度);
			bundle.put(变异概率x,变异概率);

			bundle.put( MOBS_TO_CHAMPION, mobsToChampion );
			bundle.put( HERO, hero );
			bundle.put( DEPTH, depth );
			bundle.put( BRANCH, branch );

			bundle.put( 打折x, 打折 );
			bundle.put( GOLD, gold );
			bundle.put( ENERGY, energy );

			for (int d : droppedItems.keyArray()) {
				bundle.put(Messages.format(DROPPED, d), droppedItems.get(d));
			}

			bundle.put( QUICKSLOT_STORE, quickslot );

			Bundle limDrops = new Bundle();
			LimitedDrops.store( limDrops );
			bundle.put ( LIMDROPS, limDrops );
			
			int count = 0;
			int ids[] = new int[chapters.size()];
			for (Integer id : chapters) {
				ids[count++] = id;
			}
			bundle.put( CHAPTERS, ids );
			
			Bundle quests = new Bundle();
			Ghost		.Quest.storeInBundle( quests );
			Wandmaker	.Quest.storeInBundle( quests );
			Blacksmith	.Quest.storeInBundle( quests );
			Imp			.Quest.storeInBundle( quests );
			bundle.put( QUESTS, quests );
			
			SpecialRoom.storeRoomsInBundle( bundle );
			SecretRoom.storeRoomsInBundle( bundle );
			
			Statistics.storeInBundle( bundle );
			Notes.storeInBundle( bundle );
			Generator.storeInBundle( bundle );

			int[] bundleArr = new int[generatedLevels.size()];
			for (int i = 0; i < generatedLevels.size(); i++){
				bundleArr[i] = generatedLevels.get(i);
			}
			bundle.put( GENERATED_LEVELS, bundleArr);
			
			Scroll.save( bundle );
			Potion.save( bundle );
			Ring.save( bundle );

			Actor.storeNextID( bundle );
			
			Bundle badges = new Bundle();
			Badges.saveLocal( badges );
			bundle.put( BADGES, badges );
			
			//空间内物品写入全局文件（跨存档互通，各存档不再各自携带副本）
			未来空间器.saveGlobal();

			FileUtils.bundleToFile( GamesInProgress.gameFile(save), bundle);
			
		} catch (IOException e) {
			GamesInProgress.setUnknown( save );
			ShatteredPixelDungeon.reportException(e);
		}
	}
	
	public static void saveLevel( int save ) throws IOException {
		Bundle bundle = new Bundle();
		bundle.put( LEVEL, level );
		
		FileUtils.bundleToFile(GamesInProgress.depthFile( save, depth, branch ), bundle);
	}
	
	public static void 保存游戏(){//真保存游戏
		try {
			Dungeon.saveAll();
			Badges.saveGlobal();
			Journal.saveGlobal();
		} catch (
				IOException e) {//保存游戏
		}
	}
	public static void saveAll() throws IOException {
		if (hero != null && (hero.isAlive() || WndResurrect.instance != null)) {
			
			Actor.fixTime();
			updateLevelExplored();
			saveGame( GamesInProgress.curSlot );
			saveLevel( GamesInProgress.curSlot );

			GamesInProgress.set( GamesInProgress.curSlot );

		}
	}
	
	public static void loadGame( int save ) throws IOException {
		loadGame( save, true );
	}
	
	public static void loadGame( int save, boolean fullLoad ) throws IOException {
		
		Bundle bundle = FileUtils.bundleFromFile( GamesInProgress.gameFile( save ) );

		//加载全局空间物品（跨存档互通，防止静态残留/复制）
		未来空间器.loadGlobal();

		initialVersion = bundle.getInt( INIT_VER );
		version = bundle.getInt( VERSION );

		seed = bundle.contains( SEED ) ? bundle.getLong( SEED ) : DungeonSeed.randomSeed();
		customSeedText = bundle.getString( CUSTOM_SEED );
		daily = bundle.getBoolean( DAILY );
		dailyReplay = bundle.getBoolean( DAILY_REPLAY );

		Actor.clear();
		Actor.restoreNextID( bundle );

		quickslot.reset();
		QuickSlotButton.reset();
		Toolbar.swappedQuickslots = false;

		if (bundle.contains(CHALLENGES)){
			Bundle 挑战b = bundle.getBundle(CHALLENGES);
			for (String k : 挑战b.getKeys()) 挑战表[Integer.parseInt(k)] = 挑战b.getBoolean(k);
		}
		if (bundle.contains(高玩禁用x)){
			Bundle 高玩禁止b = bundle.getBundle(高玩禁用x);
			for (String k : 高玩禁止b.getKeys()) 高玩禁止表[Integer.parseInt(k)] = 高玩禁止b.getBoolean(k);
		}
		if (bundle.contains(简易轻松x)){
			Bundle 简易轻松b = bundle.getBundle(简易轻松x);
			for (String k : 简易轻松b.getKeys()) 简易轻松表[Integer.parseInt(k)] = 简易轻松b.getBoolean(k);
		}
		if (bundle.contains(系统挂来x)){
			Bundle 系统挂来b = bundle.getBundle(系统挂来x);
			for (String k : 系统挂来b.getKeys()) 系统挂来表[Integer.parseInt(k)] = 系统挂来b.getBoolean(k);
		}
		if (bundle.contains(更改玩法x)){
			Bundle 更改玩法b = bundle.getBundle(更改玩法x);
			for (String k : 更改玩法b.getKeys()) 更改玩法表[Integer.parseInt(k)] = 更改玩法b.getBoolean(k);
		}
		Dungeon.英雄强度= bundle.getInt(英雄强度x);
		Dungeon.怪物强度= bundle.getInt(怪物强度x);
		Dungeon.叠钢 = bundle.getFloat( 叠钢x );
		Dungeon.地牢时间= bundle.getFloat(地牢时间x);
		Dungeon.地牢寿命= bundle.getInt(地牢寿命x);
		Dungeon.地牢天数= bundle.getInt(地牢天数x);
		Dungeon.老鼠蝙蝠= bundle.getBoolean(老鼠蝙蝠x);
		Dungeon.跟随强度= bundle.getBoolean(跟随强度x);
		Dungeon.成长属性= bundle.getBoolean(成长属性x);
		
		Dungeon.敌人生命= bundle.getInt(敌人生命x);
		Dungeon.怪物数量= bundle.getInt(怪物数量x);
		Dungeon.刷怪速度= bundle.getInt(刷怪速度x);
		Dungeon.变异概率= bundle.getInt(变异概率x);
		Dungeon.物品数量= bundle.getInt(物品数量x);
		Dungeon.房间数量= bundle.getInt(房间数量x);

		Dungeon.mobsToChampion = bundle.getFloat( MOBS_TO_CHAMPION );
		
		Dungeon.level = null;
		Dungeon.depth = -1;
		
		Scroll.restore( bundle );
		Potion.restore( bundle );
		Ring.restore( bundle );

		QuickSlot storedQuickslot = (QuickSlot) bundle.get( QUICKSLOT_STORE );
		if (storedQuickslot != null) {
			quickslot = storedQuickslot;
		} else {
			quickslot.restorePlaceholders( bundle ); //旧存档：走占位符恢复
		}
		
		if (fullLoad) {
			
			LimitedDrops.restore( bundle.getBundle(LIMDROPS) );

			chapters = new HashSet<>();
			int ids[] = bundle.getIntArray( CHAPTERS );
			if (ids != null) {
				for (int id : ids) {
					chapters.add( id );
				}
			}
			
			Bundle quests = bundle.getBundle( QUESTS );
			if (!quests.isNull()) {
				Ghost.Quest.restoreFromBundle( quests );
				Wandmaker.Quest.restoreFromBundle( quests );
				Blacksmith.Quest.restoreFromBundle( quests );
				Imp.Quest.restoreFromBundle( quests );
			} else {
				Ghost.Quest.reset();
				Wandmaker.Quest.reset();
				Blacksmith.Quest.reset();
				Imp.Quest.reset();
			}
			
			SpecialRoom.restoreRoomsFromBundle(bundle);
			SecretRoom.restoreRoomsFromBundle(bundle);

			generatedLevels.clear();
			for (int i : bundle.getIntArray(GENERATED_LEVELS)){
				generatedLevels.add(i);
			}

			droppedItems = new SparseArray<>();
			for (int i=1; i <= 26; i++) {

				//dropped items
				ArrayList<Item> items = new ArrayList<>();
				if (bundle.contains(Messages.format( DROPPED, i )))
					for (Bundlable b : bundle.getCollection( Messages.format( DROPPED, i ) ) ) {
						items.add( (Item)b );
					}
				if (!items.isEmpty()) {
					droppedItems.put( i, items );
				}

			}
		}
		
		Bundle badges = bundle.getBundle(BADGES);
		if (!badges.isNull()) {
			Badges.loadLocal( badges );
		} else {
			Badges.reset();
		}
		
		Notes.restoreFromBundle( bundle );
		
		hero = null;
		hero = (Hero)bundle.get( HERO );
		
		depth = bundle.getInt( DEPTH );
		branch = bundle.getInt( BRANCH );

		打折 = bundle.getFloat( 打折x );
		gold = bundle.getInt( GOLD );
		energy = bundle.getInt( ENERGY );

		Statistics.restoreFromBundle( bundle );
		Generator.restoreFromBundle( bundle );

	}
	
	public static Level loadLevel( int save ) throws IOException {
		
		Dungeon.level = null;
		Actor.clear();

		Bundle bundle = FileUtils.bundleFromFile( GamesInProgress.depthFile( save, depth, branch ));

		Level level = (Level)bundle.get( LEVEL );

		if (level == null){
			throw new IOException();
		} else {
			return level;
		}
	}
	
	public static void deleteGame( int save, boolean deleteLevels ) {

		if (deleteLevels) {
			String folder = GamesInProgress.gameFolder(save);
			for (String file : FileUtils.filesInDir(folder)){
				if (file.contains("depth")){
					FileUtils.deleteFile(folder + "/" + file);
				}
			}
		}

		FileUtils.overwriteFile(GamesInProgress.gameFile(save), 1);

		GamesInProgress.delete( save );
	}

	//时间回溯：把当前存档文件夹（game.dat + 各层depth文件）快照到存档文件夹的子目录（默认 回溯）
	//路径走 GameFolder + FileUtils，跨 Desktop / Android；Android 上位于 Context.getFilesDir()/slotN/回溯/
	public static void 备份回溯存档(){
		备份回溯存档("回溯");
	}

	public static void 备份回溯存档(String 快照名){
		try {
			int slot = GamesInProgress.curSlot;
			if (slot <= 0 || hero == null || !hero.isAlive()) return;

			String folder = GamesInProgress.gameFolder(slot);
			String back = folder + "/" + 快照名;

			//清掉旧快照，避免残留过期的 depth 文件
			FileUtils.deleteDir(back);

			//复制存档文件夹内所有文件到 快照
			for (String f : FileUtils.filesInDir(folder)) {
				if (f.equals("回溯") || f.equals("回档")) continue;
				byte[] data = FileUtils.getFileHandle(folder + "/" + f).readBytes();
				FileUtils.getFileHandle(back + "/" + f).writeBytes(data, false);
			}

			//快照不完整（game.dat 缺失）则不留脏快照
			if (!FileUtils.fileExists(back + "/game.dat")) {
				FileUtils.deleteDir(back);
				return;
			}

			//元数据：记录快照对应的层数，以及来世的金币/能量
			Bundle meta = new Bundle();
			meta.put("depth", depth);
			meta.put("来世金币", Rankings.INSTANCE.来世金币);
			meta.put("来世能量", Rankings.INSTANCE.来世能量);
			FileUtils.bundleToFile(back + "/meta.dat", meta);

			//未来空间器是全局文件，不在本层快照范围内，单独复制进去
			未来空间器.备份空间快照(back);

		} catch (Exception e) {
			ShatteredPixelDungeon.reportException(e);
		}
	}

	//读取快照的元数据（层数），快照不完整（缺 game.dat）视为无效并清除，返回null
	public static Bundle 回溯元数据(){
		return 回溯元数据("回溯");
	}

	public static Bundle 回溯元数据(String 快照名){
		try {
			String folder = GamesInProgress.gameFolder(GamesInProgress.curSlot);
			String back = folder + "/" + 快照名;
			if (!FileUtils.dirExists(back)) return null;
			if (!FileUtils.fileExists(back + "/game.dat")) {
				//旧版本残留的无效快照（只有 meta.dat），清除
				FileUtils.deleteDir(back);
				return null;
			}
			return FileUtils.bundleFromFile(back + "/meta.dat");
		} catch (Exception e) {
			return null;
		}
	}

	//把快照文件覆盖回存档文件夹，成功返回true
	public static boolean 恢复回溯存档(){
		return 恢复回溯存档("回溯");
	}

	public static boolean 恢复回溯存档(String 快照名){
		try {
			int slot = GamesInProgress.curSlot;
			String folder = GamesInProgress.gameFolder(slot);
			String back = folder + "/" + 快照名;
			if (!FileUtils.dirExists(back)) return false;
			//快照必须含 game.dat，否则不动现有文件夹
			if (!FileUtils.fileExists(back + "/game.dat")) return false;

			//清空当前（死亡后残缺的）存档文件夹
			for (String f : FileUtils.filesInDir(folder)) {
				if (f.equals("回溯") || f.equals("回档")) continue;
				FileUtils.deleteFile(folder + "/" + f);
			}
			//复制快照内容回去（meta.dat、未来空间器.dat 除外）
			for (String f : FileUtils.filesInDir(back)) {
				if (f.equals("meta.dat") || f.equals("未来空间器.dat")) continue;
				byte[] data = FileUtils.getFileHandle(back + "/" + f).readBytes();
				FileUtils.getFileHandle(folder + "/" + f).writeBytes(data, false);
			}

			//回档来世全局状态：金币/能量回到快照值
			try {
				Bundle meta = FileUtils.bundleFromFile(back + "/meta.dat");
				if (meta.contains("来世金币")) Rankings.INSTANCE.来世金币 = meta.getInt("来世金币");
				if (meta.contains("来世能量")) Rankings.INSTANCE.来世能量 = meta.getInt("来世能量");
				Rankings.INSTANCE.save();
			} catch (Exception ignored) {}
			//未来空间器全局文件回到快照值
			未来空间器.恢复空间快照(back);

			return FileUtils.fileExists(GamesInProgress.gameFile(slot));
		} catch (Exception e) {
			ShatteredPixelDungeon.reportException(e);
			return false;
		}
	}
	
	public static void preview( GamesInProgress.Info info, Bundle bundle ) {
		info.depth = bundle.getInt( DEPTH );
		info.version = bundle.getInt( VERSION );
		if (bundle.contains(CHALLENGES)){
			Bundle 挑战b = bundle.getBundle(CHALLENGES);
			info.challenges = new boolean[Challenges.MAX_CHALS+1];
			for (String k : 挑战b.getKeys()) info.challenges[Integer.parseInt(k)] = 挑战b.getBoolean(k);
		}
		if (bundle.contains(高玩禁用x)){
			Bundle 高玩禁止b = bundle.getBundle(高玩禁用x);
			info.高玩禁用 = new boolean[高玩禁止.MAX_CHALS+1];
			for (String k : 高玩禁止b.getKeys()) info.高玩禁用[Integer.parseInt(k)] = 高玩禁止b.getBoolean(k);
		}
		if (bundle.contains(简易轻松x)){
			Bundle 简易轻松b = bundle.getBundle(简易轻松x);
			info.简易轻松 = new boolean[简易轻松.MAX_CHALS+1];
			for (String k : 简易轻松b.getKeys()) info.简易轻松[Integer.parseInt(k)] = 简易轻松b.getBoolean(k);
		}
		if (bundle.contains(系统挂来x)){
			Bundle 系统挂来b = bundle.getBundle(系统挂来x);
			info.系统挂来 = new boolean[系统挂来.MAX_CHALS+1];
			for (String k : 系统挂来b.getKeys()) info.系统挂来[Integer.parseInt(k)] = 系统挂来b.getBoolean(k);
		}
		if (bundle.contains(更改玩法x)){
			Bundle 更改玩法b = bundle.getBundle(更改玩法x);
			info.更改玩法 = new boolean[更改玩法.MAX_CHALS+1];
			for (String k : 更改玩法b.getKeys()) info.更改玩法[Integer.parseInt(k)] = 更改玩法b.getBoolean(k);
		}
		info.英雄强度 = bundle.getInt(英雄强度x);
		info.怪物强度= bundle.getInt(怪物强度x);
		info.seed = bundle.getLong( SEED );
		info.customSeed = bundle.getString( CUSTOM_SEED );
		info.daily = bundle.getBoolean( DAILY );
		info.dailyReplay = bundle.getBoolean( DAILY_REPLAY );
		info.lastPlayed = bundle.getLong( LAST_PLAYED );

		Hero.preview( info, bundle.getBundle( HERO ) );
		Statistics.preview( info, bundle );
	}
	
	public static void fail( Object cause ) {
		if (WndResurrect.instance == null) {
			updateLevelExplored();
			Statistics.gameWon = false;
			Rankings.INSTANCE.submit( false, cause );
		}
	}
	
	public static void win( Object cause ) {

		updateLevelExplored();
		Statistics.gameWon = true;

		hero.belongings.identify();

		Rankings.INSTANCE.submit( true, cause );
	}

	public static void updateLevelExplored(){
		if (branch == 0 && level instanceof RegularLevel && !Dungeon.bossLevel()){
			Statistics.floorsExplored.put( depth, level.levelExplorePercent(depth));
		}
	}

	//default to recomputing based on max hero vision, in case vision just shrank/grew
	public static void observe(){
		int dist = Math.min(8,Dungeon.hero.视野范围());
		observe( dist+1);
	}
	
	public static void observe( int dist ) {

		if (level == null) {
			return;
		}
		
		level.updateFieldOfView(hero, level.heroFOV);

		//透视眼/塔防地牢：全图标记visited并整张重绘雾，绕过dist矩形限制
		if (Dungeon.系统挂来(系统挂来.透视眼)||Dungeon.更改玩法(更改玩法.塔防地牢)){
			for (int i = 0; i < level.length(); i++) {
				if (level.heroFOV[i]) level.visited[i] = true;
			}
			GameScene.updateFog();
			return;
		}

		int x = hero.pos % level.width();
		int y = hero.pos / level.width();

		//left, right, top, bottom
		int l = Math.max( 0, x - dist );
		int r = Math.min( x + dist, level.width() - 1 );
		int t = Math.max( 0, y - dist );
		int b = Math.min( y + dist, level.height() - 1 );

		//虚空角色视野区域也纳入本次雾重绘/visited标记范围
		//（视野合并已在Level.updateFieldOfView源头完成）
		for (虚空角色 v : 虚空角色.实例列表()){
			if (v.pos == -1 || v.pos >= level.length()) continue;
			int vx = v.pos % level.width();
			int vy = v.pos / level.width();
			l = Math.min( l, Math.max( 0, vx - v.视野范围 ) );
			r = Math.max( r, Math.min( vx + v.视野范围, level.width() - 1 ) );
			t = Math.min( t, Math.max( 0, vy - v.视野范围 ) );
			b = Math.max( b, Math.min( vy + v.视野范围, level.height() - 1 ) );
		}
	
		int width = r - l + 1;
		int height = b - t + 1;
		
		int pos = l + t * level.width();
	
		for (int i = t; i <= b; i++) {
			BArray.or( level.visited, level.heroFOV, pos, width, level.visited );
			pos+=level.width();
		}

		//always visit adjacent tiles, even if they aren't seen
		for (int i : PathFinder.NEIGHBOURS9){
			level.visited[hero.pos+i] = true;
		}
	
		GameScene.updateFog(l, t, width, height);

		if (hero.buff(MindVision.class) != null){
			for (Mob m : level.mobs.toArray(new Mob[0])){
				if (m instanceof Mimic && m.alignment == Char.Alignment.NEUTRAL && ((Mimic) m).stealthy()){
					continue;
				}
				if (Char.hasProp(m, Char.Property.OBJECT)){
					continue;
				}
				if(m.hasbuff(Invisibility.class)){//感知看到隐形敌人
					Invisibility.dispel(m);
					m.remove(m.buff(Levitation.class));
				}

				BArray.or( level.visited, level.heroFOV, m.pos - 1 - level.width(), 3, level.visited );
				BArray.or( level.visited, level.heroFOV, m.pos - 1, 3, level.visited );
				BArray.or( level.visited, level.heroFOV, m.pos - 1 + level.width(), 3, level.visited );
				//updates adjacent cells too
				GameScene.updateFog(m.pos, 2);
			}
		}

		if (hero.buff(Awareness.class) != null){
			for (Heap h : level.heaps.valueList()){
				BArray.or( level.visited, level.heroFOV, h.pos - 1 - level.width(), 3, level.visited );
				BArray.or( level.visited, level.heroFOV, h.pos - 1, 3, level.visited );
				BArray.or( level.visited, level.heroFOV, h.pos - 1 + level.width(), 3, level.visited );
				GameScene.updateFog(h.pos, 2);
			}
		}

		for (TalismanOfForesight.CharAwareness c : hero.buffs(TalismanOfForesight.CharAwareness.class)){
			Char ch = (Char) Actor.findById(c.charID);
			if (ch == null || !ch.isAlive() || Char.hasProp(ch, Char.Property.OBJECT)) continue;
			BArray.or( level.visited, level.heroFOV, ch.pos - 1 - level.width(), 3, level.visited );
			BArray.or( level.visited, level.heroFOV, ch.pos - 1, 3, level.visited );
			BArray.or( level.visited, level.heroFOV, ch.pos - 1 + level.width(), 3, level.visited );
			GameScene.updateFog(ch.pos, 2);
		}

		for (TalismanOfForesight.HeapAwareness h : hero.buffs(TalismanOfForesight.HeapAwareness.class)){
			if (Dungeon.depth != h.depth || Dungeon.branch != h.branch) continue;
			BArray.or( level.visited, level.heroFOV, h.pos - 1 - level.width(), 3, level.visited );
			BArray.or( level.visited, level.heroFOV, h.pos - 1, 3, level.visited );
			BArray.or( level.visited, level.heroFOV, h.pos - 1 + level.width(), 3, level.visited );
			GameScene.updateFog(h.pos, 2);
		}

		for (RevealedArea a : hero.buffs(RevealedArea.class)){
//			if (Dungeon.depth != a.depth || Dungeon.branch != a.branch) continue;
//			BArray.or( level.visited, level.heroFOV, a.pos - 1 - level.width(), 2+Dungeon.hero.天赋点数(Talent.SEER_SHOT), level.visited );
//			BArray.or( level.visited, level.heroFOV, a.pos - 1, 2+Dungeon.hero.天赋点数(Talent.SEER_SHOT), level.visited );
//			BArray.or( level.visited, level.heroFOV, a.pos - 1 + level.width(), 2+Dungeon.hero.天赋点数(Talent.SEER_SHOT), level.visited );
//			GameScene.updateFog(a.pos, 1+Dungeon.hero.天赋点数(Talent.SEER_SHOT));
		}

		for (Char ch : Actor.chars()){
			if (ch instanceof WandOfWarding.Ward
					|| ch instanceof WandOfRegrowth.Lotus
					|| ch instanceof SpiritHawk.HawkAlly){
				x = ch.pos % level.width();
				y = ch.pos / level.width();

				//left, right, top, bottom
				dist = ch.viewDistance+1;
				l = Math.max( 0, x - dist );
				r = Math.min( x + dist, level.width() - 1 );
				t = Math.max( 0, y - dist );
				b = Math.min( y + dist, level.height() - 1 );

				width = r - l + 1;
				height = b - t + 1;

				pos = l + t * level.width();

				for (int i = t; i <= b; i++) {
					BArray.or( level.visited, level.heroFOV, pos, width, level.visited );
					pos+=level.width();
				}
				GameScene.updateFog(ch.pos, dist);
			}
		}

		GameScene.afterObserve();
	}

	//we store this to avoid having to re-allocate the array with each pathfind
	private static boolean[] passable;

	private static void setupPassable(){
		if (passable == null || passable.length != Dungeon.level.length())
			passable = new boolean[Dungeon.level.length()];
		else
			BArray.setFalse(passable);
	}

	public static boolean[] findPassable(Char ch, boolean[] pass, boolean[] vis, boolean chars){
		return findPassable(ch, pass, vis, chars, chars);
	}

	public static boolean[] findPassable(Char ch, boolean[] pass, boolean[] vis, boolean chars, boolean considerLarge){
		setupPassable();
		if (ch.flying || ch.buff( Amok.class ) != null) {
			BArray.or( pass, Dungeon.level.avoid, passable );
		} else {
			System.arraycopy( pass, 0, passable, 0, Dungeon.level.length() );
		}

		if (considerLarge && Char.hasProp(ch, Char.Property.LARGE)){
			BArray.and( passable, Dungeon.level.openSpace, passable );
		}

		ch.modifyPassable(passable);

		if (chars) {
			for (Char c : Actor.chars()) {
				if (vis[c.pos]) {
					passable[c.pos] = false;
				}
			}
		}

		return passable;
	}

	public static PathFinder.Path findPath(Char ch, int to, boolean[] pass, boolean[] vis, boolean chars) {

		return PathFinder.find( ch.pos, to, findPassable(ch, pass, vis, chars) );

	}
	
	public static int findStep(Char ch, int to, boolean[] pass, boolean[] visible, boolean chars ) {

		if (Dungeon.level.adjacent(ch.pos,to)) {
			return Actor.findChar( to ) == null && pass[to] ? to : -1;
		}

		return PathFinder.getStep( ch.pos, to, findPassable(ch, pass, visible, chars) );

	}

	public static int flee( Char ch, int from, boolean[] pass, boolean[] visible, boolean chars ) {
		boolean[] passable = findPassable(ch, pass, visible, false, true);
		passable[ch.pos] = true;

		//chars affected by terror have a shorter lookahead and can't approach the fear source
		boolean canApproachFromPos = ch.buff(Terror.class) == null && ch.buff(Dread.class) == null;
		int step = PathFinder.getStepBack( ch.pos, from, canApproachFromPos ? 8 : 4, passable, canApproachFromPos );

		//only consider chars impassable if our retreat step runs into them
		while (step != -1 && Actor.findChar(step) != null && chars){
			passable[step] = false;
			step = PathFinder.getStepBack( ch.pos, from, canApproachFromPos ? 8 : 4, passable, canApproachFromPos );
		}
		return step;

	}
	public static boolean 符文(String s){
		return hero!=null&&hero.符文(s);
	}
	public static boolean hero(){
		return hero!=null;
	}
	public static int 相对层数(float x){
		return Math.round(相对层数()*x);
	}
	public static int 相对层数(){
		int d=depth;
		if(更改玩法(更改玩法.循环周目)&&d>25){
			d=((d - 1) % 25) + 1;
		}
		return d;
	}
	public static int 区域(float x){
		return Math.round(区域()*x);
	}
	public static int 区域(){
		return (相对层数() - 1) / 5 + 1;
	}
	public static int 循环(){
		return (Dungeon.depth-1)/25-(符文("越级挑战")?1:0);
	}
	public static boolean 偶数层(){
		return Dungeon.depth%2==0;
	}
	public static boolean 区域层数(int x){//1~4
		return 相对层数()%5==x;
	}
	public static boolean 跟随强度(boolean b){
		跟随强度=b;
		return b;
	}
	public static boolean 成长属性(boolean b){
		成长属性=b;
		return b;
	}
	public static int 英雄强度(int i){
		i=GameMath.gate(1,i,9);
		英雄强度=i;
		return i;
	}
	public static int 怪物强度(int i){
		i=GameMath.gate(1,i,16);
		怪物强度=i;
		return i;
	}
	public static int 敌人生命(int i){
		i=GameMath.gate(1,i,10);
		敌人生命=i;
		return i;
	}
	public static int 怪物数量(int i){
		i=GameMath.gate(1,i,10);
		怪物数量=i;
		return i;
	}
	public static int 刷怪速度(int i){
		i=GameMath.gate(1,i,10);
		刷怪速度=i;
		return i;
	}
	public static int 变异概率(int i){
		i=GameMath.gate(1,i,10);
		变异概率=i;
		return i;
	}
	public static int 物品数量(int i){
		i=GameMath.gate(1,i,5);
		物品数量=i;
		return i;
	}
	public static int 房间数量(int i){
		i=GameMath.gate(1,i,3);
		房间数量=i;
		return i;
	}
}
