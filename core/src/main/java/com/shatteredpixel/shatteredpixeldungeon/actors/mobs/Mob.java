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

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Adrenaline;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ArtifactRecharge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AscensionChallenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.击杀累计;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.机体解构层数;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.罪恶快感;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Dread;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MindVision;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Recharging;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Sleep;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SwarmIntelTracker;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.怒气;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barrier;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.生化特性;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.虚空裂隙;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.虚空裂隙冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.魔法箭矢冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.黑暗收割冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.战斗状态;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.连杀状态;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SoulMark;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MonkEnergy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Preparation;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.ArmorAbility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.Feint;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.ClericSpell;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.巫术;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.忍术;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.法术;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.道术;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.DirectableAlly;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.NPC;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.冰霜阵法;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Surprise;
import com.shatteredpixel.shatteredpixeldungeon.effects.Wound;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Dewdrop;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MasterThievesArmband;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.干枯玫瑰;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.噩梦粮食;
import com.shatteredpixel.shatteredpixeldungeon.items.food.纯净粮食;
import com.shatteredpixel.shatteredpixeldungeon.items.food.蓝蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.蜂蜜;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.杀戮之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.魔攻之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfChallenge;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfSirensSong;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRecharging;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.Runestone;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAggression;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ExoticCrystals;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.幸运硬币;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.投机之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.断骨法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.断魂佛珠;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.狂妄皇冠;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.真正护符;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.耐力叶子;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.血腥生肉;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.锁精环;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.骸骨左轮;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.黑桃印记;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Blooming;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Lucky;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.魔法箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.日炎链刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.猪鲨链球;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.种子弯刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.草剃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.蘑菇长矛;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.蜜剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.金纹拐;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.饮血之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.属性锻造器;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.干枯花瓣;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯秘卷;
import com.shatteredpixel.shatteredpixeldungeon.journal.Bestiary;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.utils.游戏日志;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.简易轻松;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.tweeners.AlphaTweener;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;
import com.watabou.utils.PathFinder;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

public abstract class Mob extends Char{

	{
		actPriority=MOB_PRIO;

		alignment=Alignment.ENEMY;
	}

	public AiState SLEEPING=new Sleeping();
	public AiState HUNTING=new Hunting();
	public AiState INVESTIGATING= new Investigating();
	public AiState WANDERING=new Wandering();
	public AiState FLEEING=new Fleeing();
	public AiState PASSIVE=new Passive();
	public AiState state=SLEEPING;

	public Class<? extends CharSprite> spriteClass;

	public int target=-1;
	public void target(int target){
		this.target=target;
	}

	public void enemy(Char enemy){
		this.enemy=enemy;
	}
	public int defenseSkill=0;

	public int EXP=0;
	public int maxLvl=EXP==0?
			25:
			Hero.最大等级;

	public Char enemy;
	protected int enemyID=-1; //used for save/restore
	protected boolean enemySeen;
	protected boolean alerted=false;

	protected static final float TIME_TO_WAKE_UP=1f;

	protected boolean firstAdded=true;

	public void 更新生命() {
		HT=HT;
	}
	protected void onAdd(){
		if(firstAdded){
			//modify health for ascension challenge if applicable, only on first add
			float percent=HP/(float)HT;
			if(!老鬼()){//老鬼因为机制问题，所以不好做增加生命
				HT=HT*Dungeon.难度生命(this);
				HP=HT*percent;
			}
			firstAdded=false;
		}
	}

	private static final String STATE="state";
	private static final String SEEN="seen";
	private static final String VIEWDISTANCE="viewDistance";
	private static final String TARGET="target";
	private static final String MAX_LVL="max_lvl";

	private static final String ENEMY_ID="enemy_id";

	private static final String SWARM_TIME = "swarm_time";

	//for stealth gameplay
	private static final String USING_STEALTH = "using_stealth";
	private static final String INVEST_TURNS = "invest_turns";
	private static final String WANDER_POSITIONS = "wander_positions";
	private static final String WANDER_POS_IDX = "wander_pos_idx";
	@Override
	public void storeInBundle(Bundle bundle){

		super.storeInBundle(bundle);

		if (state == SLEEPING) {
			bundle.put( STATE, Sleeping.TAG );
		} else if (state == WANDERING) {
			bundle.put( STATE, Wandering.TAG );
		} else if (state == INVESTIGATING) {
			bundle.put( STATE, Investigating.TAG );
		} else if (state == HUNTING) {
			bundle.put( STATE, Hunting.TAG );
		} else if (state == FLEEING) {
			bundle.put( STATE, Fleeing.TAG );
		} else if (state == PASSIVE) {
			bundle.put( STATE, Passive.TAG );
		}
		bundle.put(SEEN,enemySeen);
		bundle.put(VIEWDISTANCE,viewDistance);
		bundle.put(TARGET,target);
		bundle.put(MAX_LVL,maxLvl);

		if(enemy!=null){
			bundle.put(ENEMY_ID,enemy.id());
		}

		bundle.put(SWARM_TIME, timeSeenAt);

		bundle.put( USING_STEALTH, usingStealthGamePlay );
		if (usingStealthGamePlay){
			bundle.put(INVEST_TURNS, investigatingTurns);
			if (wanderPositions != null) {
				bundle.put(WANDER_POSITIONS, wanderPositions);
				bundle.put(WANDER_POS_IDX, wanderPosIdx);
			}
		}

		bundle.put(SWARM_TIME, timeSeenAt);

		bundle.put( USING_STEALTH, usingStealthGamePlay );
		if (usingStealthGamePlay){
			bundle.put(INVEST_TURNS, investigatingTurns);
			if (wanderPositions != null) {
				bundle.put(WANDER_POSITIONS, wanderPositions);
				bundle.put(WANDER_POS_IDX, wanderPosIdx);
			}
		}
	}

	@Override
	public void restoreFromBundle(Bundle bundle){

		super.restoreFromBundle(bundle);

		if (bundle.getBoolean(USING_STEALTH)) {
			activateSteathGameplayBehaviour();

			investigatingTurns = bundle.getInt(INVEST_TURNS);
			if (bundle.contains(WANDER_POSITIONS)) {
				wanderPositions = bundle.getIntArray(WANDER_POSITIONS);
				wanderPosIdx = bundle.getInt(WANDER_POS_IDX);
			}
		}

		if (bundle.getBoolean(USING_STEALTH)) {
			activateSteathGameplayBehaviour();

			investigatingTurns = bundle.getInt(INVEST_TURNS);
			if (bundle.contains(WANDER_POSITIONS)) {
				wanderPositions = bundle.getIntArray(WANDER_POSITIONS);
				wanderPosIdx = bundle.getInt(WANDER_POS_IDX);
			}
		}

		String state = bundle.getString( STATE );
		if (state.equals( Sleeping.TAG )) {
			this.state = SLEEPING;
		} else if (state.equals( Wandering.TAG )) {
			this.state = WANDERING;
		} else if (state.equals( Investigating.TAG )) {
			this.state = INVESTIGATING;
		} else if (state.equals( Hunting.TAG )) {
			this.state = HUNTING;
		} else if (state.equals( Fleeing.TAG )) {
			this.state = FLEEING;
		} else if (state.equals( Passive.TAG )) {
			this.state = PASSIVE;
		}

		enemySeen=bundle.getBoolean(SEEN);

		viewDistance=bundle.getInt(VIEWDISTANCE);
		target=bundle.getInt(TARGET);

		maxLvl = bundle.getInt(MAX_LVL);


		if(bundle.contains(ENEMY_ID)){
			enemyID=bundle.getInt(ENEMY_ID);
		}

		timeSeenAt = bundle.getFloat( SWARM_TIME );

		//no need to actually save this, must be false
		firstAdded=false;
	}

	//mobs need to remember their targets after every actor is added
	public void restoreEnemy(){
		if (enemyID != -1 && enemy == null) enemy = (Char)Actor.findById(enemyID);
	}

	public CharSprite sprite(){
		return Reflection.newInstance(spriteClass);
	}

	@Override
	public float 大小(){
		float 大小=super.大小();
		if(Dungeon.符文("缩小射线")&&hasbuff(战斗状态.class)){
			大小-=0.15;
		}
		if(
				this instanceof RotHeart||
				this instanceof YogDzewa||
				this instanceof DM300||
		   this instanceof Elemental.NewbornFireElemental)大小+=0.15f;
		if(Dungeon.符文("仆从大师")&&alignment==Alignment.ALLY)大小+=.4f;
		return 大小;
	}
	@Override
	public void 每回合(){
		super.每回合();

		if(黑桃印记.概率()>0&&nobuff(Charm.class))
			sprite.add(CharSprite.State.DARKENED);

		if(alignment==Alignment.ENEMY){
			if(Dungeon.符文("烈士墓")&&相邻坟墓()){
				damage(HT(0.3f));
			}
			if(Dungeon.符文("木之虚幻")&&在草丛()){
				Dungeon.hero.attackProc(this,1);
			}
			if(Dungeon.符文("水之虚幻")&&在水中()){
				Dungeon.hero.attackProc(this,1);
			}
			if(Dungeon.符文("水鬼")&&在水中()){
				damage(HT(0.1f));
			}
			if(Dungeon.hero()&&Dungeon.hero.belongings.weapon(猪鲨链球.class)){

				Heap heap=Dungeon.level.heaps.get(pos);
				if(heap!=null&&heap.type==Heap.Type.HEAP){
					Item item=heap.peek();
					if(item instanceof Dewdrop){
						new Bomb().heroexplode(pos);
						Sample.INSTANCE.play(Assets.Sounds.泡泡);
					}
				}
			}
			if(Dungeon.符文("攻击物是水滴")){

				Heap heap=Dungeon.level.heaps.get(pos);
				if(heap!=null&&heap.type==Heap.Type.HEAP){
					Item item=heap.peek();
					if(item instanceof Dewdrop){
						damage(HT(0.45f));
					}
				}
			}
			if(Dungeon.符文("黑洞")){
				damage(HT(0.05f));
			}
			if(Dungeon.符文("黑洞")){
				for(int i: PathFinder.NEIGHBOURS8){
					if(Dungeon.level.在坟墓(pos+i))
						damage(HT(0.3f));
				}
			}
			if(Dungeon.符文("我让你跑")){
				if(speed()>Dungeon.hero.speed())
					damage(Dungeon.hero.max(),Dungeon.hero);
			}
		}
	}
	@Override
	protected boolean act(){

		super.act();

		boolean justAlerted=alerted;
		alerted=false;

		if(justAlerted){
			sprite.showAlert();

		}
		if(paralysed>0){
			enemySeen=false;

			processSwarmIntel(false);
			if(this instanceof 冰霜阵法){
				spend(attackDelay());
			}else{
				spend(TICK);
			}
			return true;
		}

		if(buff(Terror.class)!=null||buff(Dread.class)!=null){
			state=FLEEING;
		}

		enemy=chooseEnemy();

		boolean enemyInFOV=enemy!=null&&enemy.isAlive()&&fieldOfView[enemy.pos]&&enemy.invisible<=0;

		//prevents action, but still updates enemy seen status
		if(buff(Feint.AfterImage.FeintConfusion.class)!=null){
			enemySeen=enemyInFOV;

			spend(TICK);
			return true;
		}

		AiState curState = state;
		boolean result=state.act(enemyInFOV,justAlerted);

		//if we just swapped into hunting, this gets processed again
		processSwarmIntel(enemyInFOV && state == curState);



		return result;
	}

	private float timeSeenAt = Float.MAX_VALUE;

	protected void processSwarmIntel( boolean enemyInFOV ){
		if (alignment == Alignment.ENEMY && state == HUNTING
			&& Dungeon.isChallenged(Challenges.SWARM_INTELLIGENCE)
			&& enemyInFOV && enemy != null && enemy.alignment == Alignment.ALLY) {

			if (timeSeenAt >= now()){
				timeSeenAt = now()-1; //starts at 2
			}

			int range = swarmAlertRange();
			for (Mob mob : Dungeon.level.mobs) {
				if (mob.alignment == Alignment.ENEMY
					&& mob.paralysed <= 0
						&& Dungeon.level.distance(pos, mob.pos) <= range
					&& mob.state != mob.HUNTING) {
					mob.beckon(enemy.pos);
				}
			}
			Buff.affect( Dungeon.hero, SwarmIntelTracker.class);
		} else {
			timeSeenAt = Float.MAX_VALUE;
		}
		}

	public int swarmAlertRange(){
		int range = 2*(int)Math.max(now() - timeSeenAt, 0);
		return (int)GameMath.gate(0, range, 12);
	}

	@Override
	public void fixTime(float decrement) {
		if (swarmAlertRange() > 0){
			timeSeenAt -= decrement;
		}
		super.fixTime(decrement);
	}

	//FIXME this is sort of a band-aid correction for allies needing more intelligent behaviour
	protected boolean intelligentAlly=false;

	protected Char chooseEnemy(){

		Dread dread=buff(Dread.class);
		if(dread!=null){
			Char source=(Char)Actor.findById(dread.object);
			if(source!=null){
				return source;
			}
		}

		Terror terror=buff(Terror.class);
		if(terror!=null){
			Char source=(Char)Actor.findById(terror.object);
			if(source!=null){
				return source;
			}
		}

		//if we are an alert enemy, auto-hunt a target that is affected by aggression, even another enemy
		if((alignment==Alignment.ENEMY||buff(Amok.class)!=null)&&state!=PASSIVE&&state!=SLEEPING){
			if(enemy!=null&&enemy.buff(StoneOfAggression.Aggression.class)!=null){
				state=HUNTING;
				return enemy;
			}
			for(Char ch: Actor.chars()){
				if(ch!=this&&fieldOfView[ch.pos]&&ch.buff(StoneOfAggression.Aggression.class)!=null){
					state=HUNTING;
					return ch;
				}
			}
		}

		//find a new enemy if..
		boolean newEnemy=false;
		//we have no enemy, or the current one is dead/missing
		if(enemy==null||!enemy.isAlive()||!Actor.chars().contains(enemy)||state==WANDERING){
			newEnemy=true;
			//We are amoked and current enemy is the hero
		}else
			if(buff(Amok.class)!=null&&enemy==Dungeon.hero){
				newEnemy=true;
				//We are charmed and current enemy is what charmed us
			}else
				if(buff(Charm.class)!=null&&buff(Charm.class).object==enemy.id()){
					newEnemy=true;
				}

		//additionally, if we are an ally, find a new enemy if...
		if(!newEnemy&&alignment==Alignment.ALLY){
			//current enemy is also an ally
			if(enemy.alignment==Alignment.ALLY){
				newEnemy=true;
				//current enemy is invulnerable
			} else if (enemy.isInvulnerable(getClass())){
					newEnemy=true;
				}
			}

			if(newEnemy){

				HashSet<Char> enemies=new HashSet<>();

				//if we are amoked...
				if(buff(Amok.class)!=null){
					//try to find an enemy mob to attack first.
					for(Mob mob: Dungeon.level.mobs)
						if(mob.alignment==Alignment.ENEMY&&mob!=this&&fieldOfView[mob.pos]&&mob.invisible<=0){
							enemies.add(mob);
						}

					if(enemies.isEmpty()){
						//try to find ally mobs to attack second.
						for(Mob mob: Dungeon.level.mobs)
							if(mob.alignment==Alignment.ALLY&&mob!=this&&fieldOfView[mob.pos]&&mob.invisible<=0){
								enemies.add(mob);
							}

						if(enemies.isEmpty()){
							//try to find the hero third
							if(fieldOfView[Dungeon.hero.pos]&&Dungeon.hero.invisible<=0){
								enemies.add(Dungeon.hero);
							}
						}
					}

					//if we are an ally...
				}else
					if(alignment==Alignment.ALLY){
						//look for hostile mobs to attack
						for(Mob mob: Dungeon.level.mobs)
							if(mob.alignment==Alignment.ENEMY&&fieldOfView[mob.pos]&&mob.invisible<=0&&!mob.isInvulnerable(getClass()))
								//do not target passive mobs
								//intelligent allies also don't target mobs which are wandering or asleep
								if(mob.state!=mob.PASSIVE&&(!intelligentAlly||(mob.state!=mob.SLEEPING&&mob.state!=mob.WANDERING))){
									enemies.add(mob);
								}

						//if we are an enemy...
					}else
						if(alignment==Alignment.ENEMY){
							//look for ally mobs to attack
							for(Mob mob: Dungeon.level.mobs)
								if(mob.alignment==Alignment.ALLY&&fieldOfView[mob.pos]&&mob.invisible<=0) {
									enemies.add(mob);
								}

							//and look for the hero
							if(fieldOfView[Dungeon.hero.pos]&&Dungeon.hero.invisible<=0){
								enemies.add(Dungeon.hero);
							}

						}

				//do not target anything that's charming us
				Charm charm=buff(Charm.class);
				if(charm!=null){
					Char source=(Char)Actor.findById(charm.object);
					if(source!=null&&enemies.contains(source)&&enemies.size()>1){
						enemies.remove(source);
					}
				}

				//neutral characters in particular do not choose enemies.
				if(enemies.isEmpty()){
					return null;
				}else{
					//go after the closest potential enemy, preferring enemies that can be reached/attacked, and the hero if two are equidistant
					PathFinder.buildDistanceMap(pos,Dungeon.findPassable(this,Dungeon.level.passable,fieldOfView,true));
					Char closest=null;
					int closestDist=Integer.MAX_VALUE;

					for(Char curr: enemies){
						int currDist=Integer.MAX_VALUE;
						//we aren't trying to move into the target, just toward them
						for(int i: PathFinder.NEIGHBOURS8){
							if(PathFinder.distance[curr.pos+i]<currDist){
								currDist=PathFinder.distance[curr.pos+i];
							}
						}
						if(closest==null){
							closest=curr;
							closestDist=currDist;
						}else
							if(canAttack(closest)&&!canAttack(curr)){
								continue;
							}else
								if((canAttack(curr)&&!canAttack(closest))||(currDist<closestDist)){
									closest=curr;
								}else
									if(curr==Dungeon.hero&&(currDist==closestDist)||(canAttack(curr)&&canAttack(closest))){
										closest=curr;
									}
					}
					//if we were going to target the hero, but an afterimage exists, target that instead
					if(closest==Dungeon.hero){
						for(Char ch: enemies){
							if(ch instanceof Feint.AfterImage){
								closest=ch;
								break;
							}
						}
					}

					return closest;
			}

			}else
				return enemy;
	}

	@Override
	public boolean add(Buff buff){
		if(super.add(buff)){
			if(buff instanceof Amok||buff instanceof AllyBuff){
				state=HUNTING;
			} else if (buff instanceof Terror || buff instanceof Dread) {
					state=FLEEING;
			} else if (buff instanceof Sleep) {
						state=SLEEPING;
						postpone(Sleep.SWS);
					}
			return true;
		}
		return false;
	}

	@Override
	public boolean remove(Buff buff){
		if(super.remove(buff)){
			if(state==FLEEING&&((buff instanceof Terror&&buff(Dread.class)==null)||(buff instanceof Dread&&buff(Terror.class)==null))){
				if(enemySeen){
					sprite.showStatus(CharSprite.警告橙,Messages.get(this,"rage"));
					state=HUNTING;
				}else{
					state=WANDERING;
				}
			}
			return true;
		}
		return false;
	}

	protected boolean canAttack(Char enemy){
		if(distance(enemy)<=攻击范围()){
//		if(Dungeon.level.相邻(pos,enemy.pos)){
			return true;
		}
		for(ChampionEnemy buff: buffs(ChampionEnemy.class)){
			if(buff.canAttackWithExtraReach(enemy)){
				return true;
			}
		}
		return false;
	}
	@Override
	public boolean cellIsPathable( int cell ){
		if (!Dungeon.level.passable[cell]){
			if (flying || buff(Amok.class) != null){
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
		if (Actor.findChar(cell) != null){
			return false;
		}

		return true;
	}

	//寻路时是否把其他角色占位视为障碍；塔防地牢下史莱姆可互相重叠，由子类覆写为false
	protected boolean 寻路避让角色(){
		return true;
	}

	protected boolean getCloser(int target){

		if (rooted || target == pos || !Dungeon.level.insideMap(target)) {
			return false;
		}

		int step=-1;

		if(Dungeon.level.adjacent(pos,target)){

			path=null;

			if(cellIsPathable(target)){
				step=target;
			}

		}else{

			boolean newPath=false;
			float longFactor=state==WANDERING?
					2f:
					1.33f;
			//scrap the current path if it's empty, no longer connects to the current location
			//or if it's quite inefficient and checking again may result in a much better path
			//mobs are much more tolerant of inefficient paths if wandering
			if (path == null || path.isEmpty()
					|| !Dungeon.level.adjacent(pos, path.getFirst())
					|| path.size() > longFactor*Dungeon.level.distance(pos, target))
				newPath=true;
			else if (path.getLast() != target) {
					//if the new target is adjacent to the end of the path, adjust for that
					//rather than scrapping the whole path.
					if(Dungeon.level.adjacent(target,path.getLast())){
						int last=path.removeLast();

						if(path.isEmpty()){

							//shorten for a closer one
							if(Dungeon.level.adjacent(target,pos)){
								path.add(target);
								//extend the path for a further target
							}else{
								path.add(last);
								path.add(target);
							}

						}else{
							//if the new target is simply 1 earlier in the path shorten the path
							if(path.getLast()==target){

								//if the new target is closer/same, need to modify end of path
						} else if (Dungeon.level.adjacent(target, path.getLast())) {
									path.add(target);

									//if the new target is further away, need to extend the path
								}else{
									path.add(last);
									path.add(target);
								}
							}

					}else{
						newPath=true;
					}

				}

			//checks if the next cell along the current path can be stepped into
			if(!newPath){
				int nextCell=path.removeFirst();
				if(!cellIsPathable(nextCell)){

					newPath=true;
					//If the next cell on the path can't be moved into, see if there is another cell that could replace it
					if(!path.isEmpty()){
						for(int i: PathFinder.NEIGHBOURS8){
							if(Dungeon.level.adjacent(pos,nextCell+i)&&Dungeon.level.adjacent(nextCell+i,path.getFirst())){
								if(cellIsPathable(nextCell+i)){
									path.addFirst(nextCell+i);
									newPath=false;
									break;
								}
							}
						}
					}
				}else{
					path.addFirst(nextCell);
				}
			}

			//generate a new path
			if(newPath){
				//If we aren't hunting, always take a full path
				PathFinder.Path full=Dungeon.findPath(this,target,Dungeon.level.passable,fieldOfView,寻路避让角色());
				if (state != HUNTING && state != INVESTIGATING){
					path=full;
				}else{
					//otherwise, check if other characters are forcing us to take a very slow route
					// and don't try to go around them yet in response, basically assume their blockage is temporary
					PathFinder.Path ignoreChars=Dungeon.findPath(this,target,Dungeon.level.passable,fieldOfView,false);
					if(ignoreChars!=null&&(full==null||full.size()>2*ignoreChars.size())){
						//check if first cell of shorter path is valid. If it is, use new shorter path. Otherwise do nothing and wait.
						path=ignoreChars;
						if(!cellIsPathable(ignoreChars.getFirst())){
							return false;
						}
					}else{
						path=full;
					}
				}
			}

			if(path!=null){
				step=path.removeFirst();
			}else{
				return false;
			}
		}
		if(step!=-1){
			move(step);
			return true;
		}else{
			return false;
		}
	}

	protected boolean getFurther(int target){
		if(rooted||target==pos){
			return false;
		}

		int step=Dungeon.flee(this,target,Dungeon.level.passable,fieldOfView,true);
		if(step!=-1){
			move(step);
			return true;
		}else{
			return false;
		}
	}

	CharSprite movementShadow;
	AlphaTweener shadowFade;

	@Override
	public void move(int step, boolean travelling) {
		int from = pos;
		super.move(step, travelling);
		if (usingStealthGamePlay
				&& travelling
				&& sprite != null
				&& !sprite.visible
				&& Dungeon.level.distance(pos, Dungeon.hero.pos) <= 6){
			if (!Dungeon.level.visited[pos] && !Dungeon.level.mapped[pos]){
				//also reveal this cell in the fog of war if it's within a 6 tile path
				PathFinder.buildDistanceMap(Dungeon.hero.pos, Dungeon.level.passable, 6);
				if (PathFinder.distance[pos] != Integer.MAX_VALUE) {
					Dungeon.level.visited[pos] = true;
					GameScene.updateFog(pos, 1);
				}
			}
			//if we don't have a shadow, or it was removed from the scene (e.g. from scene reset)
			if (movementShadow == null || movementShadow.parent == null){
				movementShadow = sprite();
				sprite.parent.add(movementShadow);
			}
			movementShadow.point(DungeonTilemap.raisedTileCenterToWorld(from));
			movementShadow.x -= movementShadow.width()/2f;
			movementShadow.y -= movementShadow.height()/2f;
			movementShadow.move(from, pos);
			movementShadow.alpha(sprite.alpha());
			if (shadowFade == null){
				shadowFade = new AlphaTweener( movementShadow, 0, 1 ) {
					@Override
					protected void updateValues(float progress) {
						if (sprite.visible){
							elapsed = progress = 1;
						}
						progress = (float)Math.pow(progress, 2); //alpha fades slowly then quickly
						super.updateValues(progress);
					}

					@Override
					protected void onComplete() {
						shadowFade = null;
					}
				};
				sprite.parent.add(shadowFade);
			} else {
				shadowFade.elapsed = 0;
			}
		}
	}

	@Override
	public void updateSpriteState(){
		super.updateSpriteState();
		if(Dungeon.hero.buff(TimekeepersHourglass.timeFreeze.class)!=null||Dungeon.hero.buff(Swiftthistle.TimeBubble.class)!=null){
			sprite.add(CharSprite.State.PARALYSED);
		}
	}

	@Override
	public float attackDelay(){
		float delay=super.attackDelay();

		if(buff(Adrenaline.class)!=null){
			delay/=1.5f;
		}
		if(Dungeon.符文("溜冰"))delay*=3f;
		if(Dungeon.符文("芝诺龟")&&NEIGHBOURS8(Dungeon.hero))delay*=4;
		if(Dungeon.符文("装备:冰霜之心")&&Dungeon.hero!=null&&distance(Dungeon.hero)<=5)delay/=0.7f;
		delay/=Dungeon.难度攻速(this);
		return GameMath.gate(算法.小数值,delay,算法.大数值);
	}

	protected boolean doAttack(Char enemy){

		if(sprite!=null&&(sprite.visible||enemy.sprite.visible)){
			sprite.attack(enemy.pos);
			return false;

		}else{
			attack(enemy);
			Invisibility.dispel(this);
			spend(attackDelay());
			return true;
		}
	}

	@Override
	public void onAttackComplete(){
		attack(enemy);
		Invisibility.dispel(this);
		spend(attackDelay());
		super.onAttackComplete();
	}

	@Override
	public int defenseSkill(Char enemy){

		if(!surprisedBy(enemy)&&paralysed==0&&!(alignment==Alignment.ALLY&&enemy==Dungeon.hero)){
			return this.defenseSkill;
		}else{
			return 0;
		}
	}

	@Override
	public float attackProc(Char enemy,float damage){

		if(Dungeon.符文("你才是老鬼")&&enemy instanceof Hero){
			damage+=enemy.HT(0.01f);
		}
		if(Dungeon.更改玩法(更改玩法.生化模式)&&enemy!=null&&enemy.isAlive())enemy.damage(enemy.HT(0.15f));


		if(Dungeon.符文("来吧老弟")){
			damage*=1.08f;
		}
		damage*=真正护符.增加();
		if(Dungeon.符文("仆从大师")&&alignment==Alignment.ALLY)damage*=1.4f;
		if(Dungeon.符文("威慑纪元"))damage*=1.15f;
		if(Dungeon.符文("缩小射线")){
			damage*=大小;
		}
		if(豺狼())
		Sample.INSTANCE.play(Assets.Sounds.狗叫);
		return super.attackProc(enemy,damage);
	}

	@Override
	public float 防御时(Char enemy,float damage){
		if(enemy!=null){
			if(Dungeon.更改玩法(更改玩法.生化模式)){
				生化特性 layer = Buff.affect(this,生化特性.class);
				//CrystalSpire 等 add(Buff)==false 的 boss 会让施加返回游离实例，避免对 null 读 count
				if(layer != null)
					layer.set(1);
			}
		}
		if(enemy instanceof Hero h&&!enemySeen){//防止惊醒距离被打不惊醒
			enemySeen=true;
			notice();
			state=HUNTING;
			target=h.pos;
		}
		if(enemy instanceof Hero&&((Hero)enemy).belongings.投掷物品() instanceof Weapon){
			Statistics.thrownAttacks++;
			Badges.validateHuntressUnlock();
		}

		if(enemy!=null&&surprisedBy(enemy)){
			Statistics.sneakAttacks++;
			Badges.validateRogueUnlock();

			Sample.INSTANCE.play(Assets.Sounds.攻击锤);


			if(enemy.buff(Preparation.class)!=null){
				Wound.hit(this);
			}else{
				Surprise.hit(this);
			}
		}

		//if attacked by something else than current target, and that thing is closer, switch targets
		//or if attacked by target, simply update target position
		if(enemy!=null&&state!=FLEEING){
			//塔防地牢：只有英雄的伤害能吸引塔防怪，其他来源不吸引
			if(Dungeon.更改玩法(更改玩法.塔防地牢)
			   &&!(enemy instanceof Hero)){
				//不吸引，不记录仇恨
			}else
			if(state!=HUNTING){
				aggro(enemy);
				target=enemy.pos;
			}else{
				recentlyAttackedBy.add(enemy);
			}
		}

		if(enemy!=null&&buff(SoulMark.class)!=null){
			if(enemy!=Dungeon.hero&&Dungeon.hero.天赋(Talent.SOUL_SIPHON)){
				Dungeon.hero.回血(damage*Dungeon.hero.pointsInTalent(Talent.SOUL_EATER,0.13f)*Dungeon.hero.pointsInTalent(Talent.SOUL_SIPHON,0.13f));
				Buff.affect(Dungeon.hero,Hunger.class).吃饭(damage*0.15f*Dungeon.hero.pointsInTalent(Talent.SOUL_SIPHON,0.13f));
			}else{
				Dungeon.hero.回血(damage*Dungeon.hero.pointsInTalent(Talent.SOUL_EATER,0.13f));
				Buff.affect(Dungeon.hero,Hunger.class).吃饭(damage*0.15f);
			}
		}
		if(Dungeon.符文("仆从大师")&&alignment==Alignment.ALLY)damage*=0.6f;

		if(机械())
		Sample.INSTANCE.play(Assets.Sounds.金属受伤);

		return super.防御时(enemy,damage);
	}

	@Override
	public float speed(){
		float x=1;
		if(Dungeon.更改玩法(更改玩法.生化模式)){
			x+=0.35f;
			if(hasbuff(生化特性.class))x*=(float)Math.pow(0.65f,buff(生化特性.class).count);
		}
		x*=Dungeon.难度移速(this);
		if(Dungeon.符文("你才是老鬼"))x*=3f;
		if(Dungeon.符文("溜冰"))x/=3f;
		if(Dungeon.符文("芝诺龟")&&NEIGHBOURS8(Dungeon.hero))x/=4f;
//		if((enemy!=null&&
//			(水平移动(enemy.pos)||
//		垂直移动(enemy.pos)
//			))||(
//				水平移动(target)||
//				垂直移动(target)
//		)||水平移动||垂直移动){
//			x*=2;
//		}
		x=super.speed()*AscensionChallenge.enemySpeedModifier(this)*x;

		return GameMath.gate(算法.小数值,x,算法.大数值);
	}

	public final boolean surprisedBy(Char enemy){
		return surprisedBy(enemy,true);
	}

	public boolean surprisedBy(Char enemy,boolean attacking){
		return enemy==Dungeon.hero&&
			   (enemy.invisible>0||!enemySeen||
				(fieldOfView!=null&&fieldOfView.length==Dungeon.level.length()
				 &&!fieldOfView[enemy.pos]))&&(!attacking||enemy.canSurpriseAttack());
	}

	//whether the hero should interact with the mob (true) or attack it (false)
	public boolean heroShouldInteract(){
		return alignment!=Alignment.ENEMY&&buff(Amok.class)==null;
	}

	public void aggro(Char ch){
		enemy=ch;
		if(state!=PASSIVE){
			state=HUNTING;
		}
	}

	public void clearEnemy(){
		enemy=null;
		enemySeen=false;
		if(state==HUNTING){
			state=WANDERING;
		}
	}

	public boolean isTargeting(Char ch){
		return enemy==ch;
	}

	@Override
	public float 吸血(){
		float x= super.吸血();
		if(Dungeon.符文("你才是老鬼"))x+=0.25f;
		return x;
	}

	@Override
	public void damage(float dmg,Object 来源){
		if(!isInvulnerable(来源.getClass())){
			if(state==SLEEPING){
				state=WANDERING;
			}
			if(!enemySeen){
				//受伤且没见过敌人时，正确分配流浪目标，避免原地等待
//				if(来源 instanceof Char c&&c.pos!=pos)target=c.pos;
				if(target==-1&&Dungeon.level!=null)target=Dungeon.level.randomDestination(this);
			}


			if(来源==Dungeon.hero||
			   来源 instanceof Artifact||
			   来源 instanceof Wand||
			   来源 instanceof Weapon||

			   来源 instanceof Weapon.Enchantment||
			   来源 instanceof Armor.Glyph||

			   来源 instanceof Dungeon||
			   来源 instanceof Buff||
			   来源 instanceof Bomb||
			   (来源 instanceof Mob m&&m.alignment==Alignment.ALLY)){

				if(Dungeon.hero()){
					if(Dungeon.hero.全能吸血()>0){

						if(Dungeon.符文("猛攻")||Dungeon.符文("不全能吸血")){

						}else{
							float 全能吸血=Dungeon.hero.全能吸血();
							if((老鬼()||小老鬼())&&Dungeon.符文("暗裔恶魔"))全能吸血+=0.15f;


							Dungeon.hero.回血(dmg*全能吸血);
						}
					}

				}
			}
			if(!(来源 instanceof Corruption)&&state!=FLEEING){
				if(state!=HUNTING){
					alerted=true;
					//assume the hero is hitting us in these common cases
					if(来源 instanceof 魔攻之戒||来源 instanceof Wand||来源 instanceof 法术||来源 instanceof ClericSpell||来源 instanceof 巫术||来源 instanceof 道术||来源 instanceof 忍术||来源 instanceof ArmorAbility){
						aggro(Dungeon.hero);
						target=Dungeon.hero.pos;
					}
				}else{
					if(来源 instanceof 魔攻之戒||来源 instanceof Wand||来源 instanceof 法术||来源 instanceof ClericSpell||来源 instanceof 巫术||来源 instanceof 道术||来源 instanceof 忍术||来源 instanceof ArmorAbility){
						recentlyAttackedBy.add(Dungeon.hero);
					}
				}
			}
		}

		if(来源!=Frost.class&&在水中()){
			if(Dungeon.hero.天赋(Talent.元素掌控))
				算法.修复效果(()->{
					Buff.affect(this,Frost.class,Dungeon.hero.pointsInTalent(Talent.元素掌控));
				});
		}
		if(Dungeon.符文("魔法箭矢")&&nobuff(魔法箭矢冷却.class))
			Dungeon.hero.扔出(pos,new 魔法箭矢(),()->{
				if (isAlive())
					damage(HT(Math.min(0.09f,0.015f*distance(Dungeon.hero))));
					Buff.affect(this,魔法箭矢冷却.class,2);
			});

		if(Dungeon.符文("虚空裂隙")&&Dungeon.hero.视野范围(this)&&nobuff(虚空裂隙冷却.class)){
			Buff.affect(this,虚空裂隙.class,6);

			Mob m2=null;
			for(Mob m:Dungeon.hero.getVisibleEnemies()){
				if(m instanceof Mob&&m!=this&&m.hasbuff(虚空裂隙.class)&&m.nobuff(虚空裂隙冷却.class)&&m.alignment!=Alignment.ALLY){
					m2=m;
					break;
				}
			}
			if(m2!=null){
				Buff.detach(m2,虚空裂隙.class);
				Buff.detach(this,虚空裂隙.class);

				m2.damage(10*(Dungeon.hero.魔力()+Dungeon.hero.穿甲()+Dungeon.hero.法穿())*(1+Dungeon.hero.护甲穿透()+Dungeon.hero.法术穿透()));
				damage(10*(Dungeon.hero.魔力()+Dungeon.hero.穿甲()+Dungeon.hero.法穿())*(1+Dungeon.hero.护甲穿透()+Dungeon.hero.法术穿透()));

				Buff.affect(m2,虚空裂隙冷却.class,3);
				Buff.affect(this,虚空裂隙冷却.class,3);
			}
		}
		if(Dungeon.hero()&&Dungeon.hero.天赋(Talent.机体解构)){
			机体解构层数 layer = Buff.affect(this,机体解构层数.class);
			//CrystalSpire 等 add(Buff)==false 的 boss 会让施加返回游离实例，避免对 null 读 count
			if(layer != null){
				layer.set(1);
				dmg*=1+layer.count*Dungeon.hero.pointsInTalent(Talent.机体解构,0.03f);
			}
		}
		if(Dungeon.符文("收集者")&&HP<=HT(0.05f))
			Buff.affect(this, Grim.GrimTracker.class).maxChance = 100f;

		if(Dungeon.符文("你肩上的恶魔"))dmg*=1.25f;
		super.damage(dmg,来源);
	}


	@Override
	public void destroy(){

		super.destroy();

		Dungeon.level.mobs.remove(this);

		if(Dungeon.hero.buff(MindVision.class)!=null){
			Dungeon.observe();
			GameScene.updateFog(pos,2);
		}

		if(Dungeon.hero.isAlive()){

			if(alignment==Alignment.ENEMY){
				Statistics.enemiesSlain++;
				Badges.validateMonstersSlain();
				Statistics.qualifiedForNoKilling=false;
				Bestiary.setSeen(getClass());
				Bestiary.countEncounter(getClass());

				AscensionChallenge.processEnemyKill(this);

				int exp=0;
				if(Dungeon.更改玩法(更改玩法.循环周目)){
					exp=EXP;
				}else{
					exp=Dungeon.hero.lvl<=maxLvl?
							EXP:
							0;
				}

				//during ascent, under-levelled enemies grant 10 xp each until level 30
				// after this enemy kills which reduce the amulet curse still grant 10 effective xp
				// for the purposes of on-exp effects, see AscensionChallenge.processEnemyKill
				if(Dungeon.hero.buff(AscensionChallenge.class)!=null&&exp==0&&maxLvl>0&&EXP>0&&Dungeon.hero.lvl<Hero.最大等级){
					exp=Math.round(10*spawningWeight());
				}


				if(!Dungeon.更改玩法(更改玩法.塔防地牢)){
					float x=1*Dungeon.难度经验(this);

					x+=Dungeon.hero.pointsInTalent(Talent.生死磨练,0.5f);
					if(Dungeon.符文("彼岸"))x++;

					Dungeon.hero.earnExp(Math.round(exp*x),getClass());
				}


				if(Dungeon.hero.subClass==HeroSubClass.内力武者){
					Buff.affect(Dungeon.hero,MonkEnergy.class).gainEnergy(this);
				}
			}
		}
	}
	public int 击杀效果(Object 来源){
		int 次数=1;
		if(Dungeon.符文("鞭尸"))
			次数+=4;
		if(Dungeon.符文("暴杀"))
			次数+=Dungeon.hero.暴击率()*2;
		if(Dungeon.符文("死歌"))
			次数+=Dungeon.hero.魔力()*0.035f;
		if(Dungeon.符文("击杀击杀"))次数++;

		if(Dungeon.符文("你只是失去了生命")){
			if(算法.概率学(1/3f))
				次数*=3;
			else 次数=0;
		}

		if(来源!=null)
			击杀效果(来源,次数);

		return 次数;
	}
	public int 击杀效果(Object 来源 ,int 次数){

		if(次数>0&&来源!=null)
		for(int x=1;x<=次数;x++)
			死亡效果(来源);

		return 次数;
	}
	public void 死亡效果(Object 来源){

		游戏日志.记录行为("击杀",name());
		if(来源==Chasm.class){
			//50% chance to round up, 50% to round down
			if(EXP%2==1){
				EXP+=Random.Int(2);
			}
			EXP/=2;
		}
		rollToDropLoot();


		if(防刷()){

		}else{
			if(来源==Dungeon.hero||
			   来源 instanceof Artifact||
			   来源 instanceof Wand||
			   来源 instanceof Weapon||
			   来源 instanceof Weapon.Enchantment||
			   来源 instanceof Armor.Glyph||
			   来源 instanceof Dungeon||
			   来源 instanceof Buff||
			   来源 instanceof Trap||
			   来源 instanceof Bomb||
			   (来源 instanceof Mob m&&m.alignment==Alignment.ALLY)
			){

				if(!isAlive()){
					if(Dungeon.hero.subClass(HeroSubClass.戏命师))
						new Bomb.ConjuredBomb().heroexplode(pos);

					if(来源==Dungeon.hero){

						if(Dungeon.hero.belongings.weapon(草剃.class)){
							for(int n: PathFinder.NEIGHBOURS8){
								Blooming.plantGrass(pos+n);
							}
						}
						if(!isImmune(Bleeding.class)&&Dungeon.hero.belongings.weapon(饮血之剑.class)){
							Dungeon.hero.吸血成长+=0.05f/100f;
						}
						if(Dungeon.hero.belongings.weapon(日炎链刃.class)){
							new Bomb.ConjuredBomb().heroexplode(pos);
						}

						if(Dungeon.hero.belongings.weapon(种子弯刀.class)&&Random.Int(1)==0){
							Dungeon.level.drop(Generator.randomUsingDefaults(Generator.Category.SEED),pos).sprite().drop();
						}
						if(Dungeon.hero.belongings.weapon(蘑菇长矛.class)){
							Dungeon.level.drop(new 蓝蘑菇(),pos).sprite().drop();

						}
						if(Dungeon.hero.belongings.weapon(猪鲨链球.class)){
							Dungeon.level.dropRandomCell(new Dewdrop(), pos);

						}
						if(Dungeon.hero.belongings.weapon(金纹拐.class)){
							Dungeon.gold(new Gold().random().quantity(),pos);
						}
						if(Dungeon.hero.belongings.weapon(蜜剑.class)){
							Dungeon.level.drop(new 蜂蜜(),pos).sprite().drop();
						}
					}
					if(断魂佛珠.回血()>0&&恶魔亡灵())
						Dungeon.hero.回血(断魂佛珠.回血());
					if(Dungeon.符文("坦克引擎"))
						Dungeon.hero.坦克引擎+=强度();
					if(Dungeon.符文("缩小引擎"))
						Dungeon.hero.缩小引擎+=强度();
					if(Dungeon.hero.subClass(HeroSubClass.狂战士)){
						算法.修复效果(()->{
							Buff.affect(Dungeon.hero,怒气.class).damage2();
						});
					}
					if(Dungeon.符文("夜狩")){
						算法.修复效果(()->{
							Buff.prolong(Dungeon.hero,Invisibility.class,Invisibility.DURATION);
						});
					}

					if(!Dungeon.hero.击杀表.contains(getClass()))
					Dungeon.hero.击杀表.add(getClass());
					Dungeon.hero.击杀特效();

					if(Dungeon.简易轻松(简易轻松.击杀掉升级)&&算法.概率学(EXP)){
						Dungeon.level.drop(new ScrollOfUpgrade(),pos).sprite().drop();
					}
					if(血腥生肉.概率()>0&&Random.Int(血腥生肉.概率()-1)==0){
						Dungeon.level.drop(new MysteryMeat(),pos).sprite().drop();
					}

//					if(Dungeon.hero.天赋(Talent.SEER_SHOT)){
//						虚空角色 v = new 虚空角色().无贴图();
//						v.视野范围=Dungeon.hero.;
//						if(v.可用位置(pos)){
//							v.pos=pos;
//							GameScene.add(v);
//						}
//					}
					if(恶魔亡灵()&&Dungeon.hero.heroClass(HeroClass.道士)){
						Dungeon.hero.回血(Dungeon.hero.HT(0.04f));
						if(算法.概率学(1/8f*(1+Dungeon.hero.pointsInTalent(Talent.残魂侵蚀,0.5f)))){
							if(Dungeon.hero.天赋概率(Talent.残魂侵蚀,25)){
								Dungeon.level.drop(new 纯净粮食(),pos).sprite().drop();
							}else{
								Dungeon.level.drop(new 噩梦粮食(),pos).sprite().drop();
							}
						}
					}
					if(海妖()&&Dungeon.hero.天赋(Talent.捕鱼达人)){
						Dungeon.level.drop(new MysteryMeat().quantity(Dungeon.hero.pointsInTalent(Talent.捕鱼达人,2)),pos).sprite().drop();
					}

					if((this instanceof Rat||this instanceof TransmogRat)&&Dungeon.hero.subClass(HeroSubClass.巫咒王鼠)){
						if(Random.Int(0,1)==0||Dungeon.hero.职业精通()){
							Dungeon.level.drop(new MysteryMeat(),pos).sprite().drop();
						}
					}

					if(Dungeon.hero.天赋概率(Talent.盗墓大师,25)){
						Dungeon.level.drop(Generator.random(),pos).type=Heap.Type.TOMB;
					}

					if(恶魔亡灵()&&Dungeon.hero.天赋(Talent.渡魂灵猫)){
						Dungeon.hero.回血(Dungeon.hero.HT(Dungeon.hero.pointsInTalent(Talent.渡魂灵猫,0.025f)));
					}

					if(Dungeon.hero.heroClass(HeroClass.镜魔)&&Dungeon.hero.buff(Talent.LethalMomentumTracker.class)==null){
						Buff.affect(Dungeon.hero,Talent.LethalMomentumTracker.class,0f);
					}
					if(骸骨左轮.伤害()>0){
						Dungeon.hero.回血(HT(骸骨左轮.伤害())*3);
					}
					if(断骨法杖.增加()>0){
						Dungeon.hero.belongings.charge(断骨法杖.增加());
						ScrollOfRecharging.charge(Dungeon.hero);
						Sample.INSTANCE.play(Assets.Sounds.CHARGEUP);
					}
					if(Dungeon.hero.subClass(HeroSubClass.灵魂武者)){
						Dungeon.hero.strength+=0.1f+(Dungeon.hero.职业精通()?
														 0.1f:
														 0);
					}

					if(投机之剑.增加()>0&&Dungeon.hero.投机之剑>0){
						Dungeon.gold(Dungeon.hero.投机之剑,pos);
					}
					Buff.affect(Dungeon.hero,击杀累计.class).set(1);
					if(Dungeon.符文("地狱诅咒")){
						Dungeon.hero.魔力+=0.25f;
						Dungeon.hero.防御成长+=0.25f;
					}
					if(Dungeon.符文("哎哟我的硬币"))
						Dungeon.level.dropRandomCell(new Gold(15),pos);

					if(Dungeon.hero.belongings.hasItem(干枯玫瑰.class)
					   &&Dungeon.hero.belongings.getItem(干枯玫瑰.class).isEquipped(Dungeon.hero)
					   &&Random.Int(100)<=强度())
						Dungeon.level.drop(new 干枯花瓣(),pos).sprite.drop();
					if(Dungeon.符文("万魂幡力"))Dungeon.hero.魔力+=0.5f;
					if(Dungeon.符文("牙仙子")){
						Dungeon.hero.穿甲成长+=0.5f;
						Dungeon.hero.法穿成长+=0.5f;
					}
					if(Dungeon.符文("怪物猎人")){
						Dungeon.hero.攻速成长+=0.005f;
						Dungeon.hero.移速成长+=0.005f;
					}

					if(this instanceof Succubus){
						if(锁精环.strength()>0)Dungeon.hero.生命成长+=锁精环.生命();
					}
					if(Dungeon.符文("命运之武器")&&Dungeon.hero.belongings.weapon1()!=null&&算法.概率学(1/6f)){
						Dungeon.hero.belongings.weapon1().升级();
					}
					if(Dungeon.符文("命运之防具")&&Dungeon.hero.belongings.armor1()!=null&&算法.概率学(1/6f)){
						Dungeon.hero.belongings.armor1().升级();
					}
					if(Dungeon.符文("命运之手套")&&Dungeon.hero.belongings.手套1()!=null&&算法.概率学(1/3f)){
						Dungeon.hero.belongings.手套1().升级();
					}
					if(第x次防御==1&&杀戮之戒.属性倍(Dungeon.hero)>0){
						float x=杀戮之戒.属性倍(Dungeon.hero);

						Dungeon.hero.生命成长+=x*HT;

						Dungeon.hero.攻击成长+=x*max();
						Dungeon.hero.防御成长+=x*drRoll();

						Dungeon.hero.攻速成长+=x*1f/attackDelay();
						Dungeon.hero.移速成长+=x*speed();

						Dungeon.hero.暴率成长+=x*暴击率();
						Dungeon.hero.暴伤成长+=x*暴击伤害();

						Dungeon.hero.命中成长+=x*attackSkill(Dungeon.hero);
						Dungeon.hero.闪避成长+=x*defenseSkill(Dungeon.hero);
					}

					if(Dungeon.符文("脆皮秒了")&&第x次防御<=1){

						回百分比血(0.15f);
						回百分比护甲(0.15f);
						Dungeon.hero.buff(Hunger.class).吃饭(Hunger.STARVING*0.15f);
					}
					if (Dungeon.符文("铁男单挑竞技场")&&buff(ScrollOfChallenge.ChallengeArena.class)!=null){
						Dungeon.hero.生命成长+=HT(0.1f);
						Dungeon.hero.攻击成长+=max()/10f;
						Dungeon.hero.防御成长+=drRoll()/10f;
						Dungeon.hero.命中成长+=attackSkill(null)/10f;
						Dungeon.hero.闪避成长+=defenseSkill(null)/10f;
						Dungeon.hero.攻速成长+=1f/attackdelay/10f;
						Dungeon.hero.移速成长+=speed()/10f;
					}
					if(Dungeon.符文("灵魂熔炉")){
						Dungeon.hero.生命成长+=5;
					}
					if(Dungeon.符文("溶烛化紫")){
						Dungeon.hero.攻速成长+=0.015f;
					}
					if(Dungeon.符文("狂食鸦群")){
						Dungeon.hero.生命成长+=15;
					}
					if(Dungeon.符文("太阳神")&&Random.Int(2)==0){
						Dungeon.hero.火把神++;
					}
					if(Dungeon.符文("嘟嘟哒嘟嘟哒")){
						Sample.INSTANCE.play(Assets.Sounds.嘟嘟哒);

						if(this instanceof Skeleton){
							Dungeon.level.drop(new ScrollOfSirensSong().quantity(2),pos).sprite.drop();
						}
					}
					if(Dungeon.符文("吃虫饱兰博")&&this instanceof 水蛭){
						Dungeon.hero.生命成长+=20;
					}
					if(Dungeon.符文("我是色批")&&this instanceof Succubus){
						Dungeon.hero.strength+=10;
					}
					if(Dungeon.符文("裁决使")){
						Weapon.chargeWeapons(10);
						Recharging.chargeWands(10);
						ArtifactRecharge.chargeArtifacts(Dungeon.hero,100);
					}

					if(Dungeon.符文("气功")){
						Weapon.chargeWeapons(10);
						Recharging.chargeWands(10);
						ArtifactRecharge.chargeArtifacts(Dungeon.hero,100);
					}


					if(Dungeon.符文("起源:进食")){
						Dungeon.hero.攻击成长+=max()*0.03f;
						Dungeon.hero.生命成长+=HT*0.03f;
					}
					if(Dungeon.符文("属性叠属性叠")&&算法.概率学(1/6f)){
						new 属性锻造器().collect();
					}
					if(Dungeon.符文("海克斯获取:掉落")&&算法.概率学(1/20f))
						new 海克斯秘卷(true).collect();

					if(Dungeon.符文("心灵净化")){
						for(int n: PathFinder.NEIGHBOURS8){
							Char c=Actor.findChar(pos+n);
							if(c!=null&&c.alignment!=Alignment.ALLY){
								c.damage(c.生命(0.25f),Dungeon.hero);
							}
						}
					}

					if(Dungeon.hero.种族天赋.equals("恶魔")){
						Dungeon.hero.攻击成长+=0.1f;
						Dungeon.hero.生命成长+=0.2f;
					}

					if(Dungeon.符文("鬼脑"))Dungeon.hero.攻击成长+=max()/10f;
					if(Dungeon.符文("凯旋")){
						Dungeon.gold(new Gold().random().quantity()/3,pos);
						Dungeon.hero.回已损失血(0.1f);
					}


					if(Dungeon.符文("升级狂妄皇冠")&&hasbuff(狂妄皇冠.class)&&hasbuff(连杀状态.class))Dungeon.hero.回已损失血(0.2f);
					if(Dungeon.符文("吞噬细胞")&&HT<=Dungeon.hero.HP) Dungeon.hero.生命成长+=0.03f*HT;
					if(Dungeon.符文("罪恶快感"))Buff.affect(Dungeon.hero,罪恶快感.class).set(1);
					if(Dungeon.符文("你肩上的恶魔"))
						Dungeon.level.drop(new PotionOfHealing(),pos).sprite.drop();

					if(Dungeon.符文("击杀获得护盾"))
						Buff.affect(Dungeon.hero, Barrier.class).设置(Dungeon.hero.HT(0.15f));

					if(Dungeon.符文("食以民为天"))Dungeon.hero.buff(Hunger.class).吃饭(HT);
					if(Dungeon.符文("超凡邪恶")){
						Dungeon.hero.魔力+=0.05f;

					}
					if(Dungeon.符文("死亡复活")){
						Dungeon.hero.die(null);
					}

					Dungeon.hero.回百分比血(Dungeon.hero.pointsInTalent(Talent.久经沙场,0.015f));

					//击杀瞬移
					//					Buff.施加(Dungeon.hero, GreaterHaste.class).set(Dungeon.hero.天赋点数(Talent.LETHAL_HASTE));

					if(Dungeon.hero.isAlive())Dungeon.hero.更新数据();
				}
			}
		}
	}
	@Override
	public void die(Object 来源){

		if(alignment==Alignment.ENEMY){
			if(buff(Trap.HazardAssistTracker.class)!=null){
				Statistics.hazardAssistedKills++;
				Badges.validateHazardAssists();
			}

			击杀效果(来源);

			if(Dungeon.hero.hasbuff(连杀状态.class)){
				float x=1+Dungeon.hero.buff(连杀状态.class).count;
				Buff.刷新(Dungeon.hero,连杀状态.class,10+Dungeon.hero.暴刹*10).set(x);
			}else
				Buff.刷新(Dungeon.hero,连杀状态.class,10+Dungeon.hero.暴刹*10).set(1);

			if(Dungeon.符文("黑暗收割")){
				Buff.detach(Dungeon.hero,黑暗收割冷却.class);
			}
			if(Dungeon.hero.天赋(Talent.曲境折迁)){
				Dungeon.hero.空间传送(pos);
			}
		}

			boolean soulMarked=buff(SoulMark.class)!=null;

			if(!(this instanceof Wraith)&&soulMarked&&Random.Float()<(Dungeon.hero.pointsInTalent(Talent.NECROMANCERS_MINIONS,0.13f))){
				Wraith w=Wraith.spawnAt(pos,Wraith.class);
				if(w!=null){
					Buff.affect(w,Corruption.class);
					if(Dungeon.level.heroFOV[pos]){
						CellEmitter.get(pos).burst(ShadowParticle.CURSE,6);
						Sample.INSTANCE.play(Assets.Sounds.CURSED);
					}
				}
			}

			if(Dungeon.hero.isAlive()&&!Dungeon.level.heroFOV[pos]){
				GLog.白(Messages.get(this,"died"));
			}

			super.die(来源);
		if(!isAlive()){
			if(豺狼())
				Sample.INSTANCE.play(Assets.Sounds.狗慘叫);

			if(史莱姆)
			Sample.INSTANCE.play(Assets.Sounds.史莱姆);
		}
	}

	public float lootChance(){
		if(Dungeon.简易轻松(简易轻松.击杀掉落)){
			return 1;
		}
		float lootChance=this.lootChance;

		float dropBonus=RingOfWealth.dropChanceMultiplier(Dungeon.hero);

		Talent.BountyHunterTracker bhTracker=Dungeon.hero.buff(Talent.BountyHunterTracker.class);
		if(bhTracker!=null){
			Preparation prep=Dungeon.hero.buff(Preparation.class);
			if(prep!=null){
				// 2/4/8/16% per prep level, multiplied by talent points
				float bhBonus=Dungeon.hero.pointsInTalent(Talent.BOUNTY_HUNTER,0.1f)*prep.attackLevel();
				dropBonus+=bhBonus;
			}
		}

		dropBonus+=ShardOfOblivion.lootChanceMultiplier()-1f;

		if(Dungeon.符文("升级破碎像素地牢")){
			lootChance*=4;
		}
		if(Dungeon.hero()){
			lootChance*=Dungeon.hero.幸运值();
		}
		dropBonus*=Dungeon.难度掉率(this);
		if(Dungeon.符文("大赦天下")&&(Dungeon.区域层数(2)||Dungeon.区域层数(4)))dropBonus*=10;

		if(Dungeon.更改玩法(更改玩法.简单模式))dropBonus*=10;
		return lootChance*dropBonus;
	}

	public void rollToDropLoot(){
		if(Dungeon.更改玩法(更改玩法.循环周目)){

		}else{
			if(Dungeon.hero.lvl>maxLvl+2){
				return;
			}
		}

			MasterThievesArmband.StolenTracker stolen=buff(MasterThievesArmband.StolenTracker.class);
			if(stolen==null||!stolen.itemWasStolen()){
				Item loot=createLoot();
				float 几率=1;
				if(loot!=null){
					if(loot.stackable){
						int x=loot.quantity()+幸运硬币.增加();
						if(loot instanceof MysteryMeat){
							if(Dungeon.hero.heroClass(HeroClass.HUNTRESS))x++;
						}
						if(Dungeon.符文("加倍")){
							x*=2;
							Sample.INSTANCE.play(Assets.Sounds.加倍);
						}
						if(Dungeon.符文("超级加倍")){
							x*=4;
							Sample.INSTANCE.play(Assets.Sounds.超级加倍);
						}
						loot.quantity(x);
						几率*=幸运硬币.减少();
					}
					if(Dungeon.符文("绝对爆率")||Random.Float()<lootChance()*几率){
						Dungeon.level.drop(loot,pos).sprite().drop();
					}
				}
			}
			//ring of wealth logic
			if(RingOfWealth.getBuffedBonus(Dungeon.hero,RingOfWealth.Wealth.class)>0){
				int rolls=1;
				if(properties().contains(Property.BOSS)){
					rolls=15;
				}else{
					if(properties().contains(Property.MINIBOSS)){
						rolls=5;
					}
				}

				rolls=Math.max(1,Math.round(lootChance()*rolls));//T

				ArrayList<Item> bonus=RingOfWealth.tryForBonusDrop(Dungeon.hero,rolls);
				if(bonus!=null&&!bonus.isEmpty()){
					for(Item b: bonus)
						Dungeon.level.drop(b,pos).sprite().drop();
					RingOfWealth.showFlareForBonusDrop(sprite);
				}
			}

			//lucky enchant logic
			if(buff(Lucky.LuckProc.class)!=null){
				Dungeon.level.drop(buff(Lucky.LuckProc.class).genLoot(),pos).sprite().drop();
				Lucky.showFlare(sprite);
			}

	}

	public Object loot=null;
	public float lootChance=1;//0

	@SuppressWarnings("unchecked")
	public Item createLoot(){
		Item item;
		if(loot instanceof Generator.Category){

			item=Generator.randomUsingDefaults((Generator.Category)loot);

		}else{
			if(loot instanceof Class<?>){

				if(ExoticPotion.regToExo.containsKey(loot)){
					if(Random.Float()<ExoticCrystals.consumableExoticChance()){
						return Generator.random(ExoticPotion.regToExo.get(loot));
					}
				}else{
					if(ExoticScroll.regToExo.containsKey(loot)){
						if(Random.Float()<ExoticCrystals.consumableExoticChance()){
							return Generator.random(ExoticScroll.regToExo.get(loot));
						}
					}
				}

				item=Generator.random((Class<? extends Item>)loot);

			}else{

				item=(Item)loot;

			}
		}
		return item;
	}

	//how many mobs this one should count as when determining spawning totals
	public float spawningWeight(){
		return 1;
	}

	public boolean reset(){
		return false;
	}

	public void beckon(int cell){

		notice();

		if(state!=HUNTING&&state!=FLEEING){
			state=WANDERING;
		}
		target=cell;
	}

	public String description(){
		return Messages.get(this,"desc");
	}
	@Override
	public float 暴击率(){
		float 暴击率=super.暴击率();
		暴击率+=0.02f*Dungeon.区域();
		return 暴击率;
	}

	@Override
	public float 暴击伤害(){
		float 暴击伤害 =super.暴击伤害();
		if(Dungeon.hero()){
			if(alignment==Alignment.ENEMY){
				暴击伤害-=Dungeon.hero.pointsInTalent(Talent.武装部位,0.15f);
				if (Dungeon.hero.heroClass(HeroClass.狼卜))暴击伤害+=0.3f;
				暴击伤害*= 耐力叶子.暴击();
			}
		}
		return 暴击伤害;
	}

	public String info(){
		String desc=description();

		for(Buff b: buffs(ChampionEnemy.class)){
			desc+="\n\n_"+Messages.titleCase(b.name())+"_\n"+b.desc();
		}

		return desc;
	}

	//怪物窗口元信息：使用备注+属性+战斗数据+战利品（独立于info()显示）
	public String 详细信息(){
		String desc="";

		Notes.CustomRecord note = Notes.findCustomRecord(this);
		if (note != null){
			desc+="\n\n"+Messages.get(this,"custom_note_type",note.title().replace('_','ˍ'),note.desc().replace('_','ˍ'));
		}
		boolean b=true;
		if(this instanceof NPC){
			b=false;
		}
		if(this instanceof Mimic m&&m.alignment==Char.Alignment.ENEMY&&m.state!=PASSIVE){
			b=false;
		}
		if(SPDSettings.隐藏细节())
			b=false;

		if(b){
			desc+="\n\n";

			String 属性="";
			if(!无机物()&&!闪电()&&!恶魔亡灵()&&!火焰()&&!冰霜()){
				属性+="生物 ";
			}

			if(老鬼()){
				属性+="老鬼(大部分击杀效果不能触发) ";
			}
			if(小老鬼()){
				属性+="小老鬼(大部分击杀效果不能触发) ";
			}
			if(老鬼傀儡()){
				属性+="老鬼傀儡(大部分击杀效果不能触发) ";
			}
			if(傀儡()){
				属性+="傀儡(大部分击杀效果不能触发) ";
			}
			if(低活动度生物()){
				属性+="低活动度生物 ";
			}

			if(恶魔()){
				属性+="##恶魔## ";
			}
			if(亡灵()){
				属性+="－－亡灵－－ ";
			}

			if(庞大()){
				属性+="庞大 ";
			}
			if(无机物()){
				属性+="无机物 ";
			}
			if(海妖()){
				属性+="!!海妖!! ";
			}
			if(树妖()){
				属性+="＋＋植物＋＋ ";
			}
			if(穴居()){
				属性+="穴居 ";
			}
			if(昆虫()){
				属性+="昆虫 ";
			}
			if(动物()){
				属性+="动物 ";
			}
			if(酸性()){
				属性+="＋＋酸性＋＋ ";
			}
			if(冰霜()){
				属性+="@@寒冰@@ ";
			}
			if(火焰()){
				属性+="==火焰== ";
			}
			if(闪电()){
				属性+="_闪电_ ";
			}
			if(静物()){
				属性+="静物 ";
			}

			String 阵容="";
			if(alignment==Alignment.ALLY){
				阵容="盟友";
			}
			if(alignment==Alignment.ENEMY){
				阵容="敌人";
			}
			if(alignment==Alignment.NEUTRAL){
				阵容="中立";
			}
			desc+="属性:"+属性+"(阵容"+阵容+")\n\n";

				desc+="**攻击范围**/_视野范围_:"+攻击范围()+"/"+视野范围()+"\n";
			desc+="_暴击率/暴击伤害_:"+kw2(暴击率()*100)+"/"+kw2(暴击伤害()*100)+"%";

				desc+="\n\n";
				desc+="==攻击=="+"/"+"＋＋防御＋＋"+kw2(min()*Dungeon.难度攻击(this))+"~"+kw2(max()*Dungeon.难度攻击(this));
				desc+="/"+kw2(最小防御()*Dungeon.难度防御(this))+"~"+kw2(drRoll()*Dungeon.难度防御(this));
				desc+="\n##元素抗性/魔抗##:"+Math.round(100*(1-(RingOfElements.抗性(this))))+"%/"
					  +kw2(最小魔抗())+"~"+kw2(最大魔抗());

				desc+="\n\n";
				desc+="**命中**"+"/"+"##闪避##:"+kw2(最小命中(null)*Dungeon.难度命中(this))+"~"
					  +kw2(attackSkill(null)*Dungeon.难度命中(this));
				desc+="/"+kw2(最小闪避(null)*Dungeon.难度闪避(this))+"~"
					  +kw2(defenseSkill(null)*Dungeon.难度闪避(this));

				desc+="\n攻速/移速:"+kw2(1f/attackDelay())+"/"+kw2(speed());//(水平移动||垂直移动)?移速()/2f:

			desc+="\n\n";
			if(Dungeon.hero()&&Dungeon.hero.lvl>(maxLvl+2)||
			   Dungeon.更改玩法(更改玩法.循环周目)){

				desc+="\n英雄>_"+(maxLvl+2)+"级_击杀此，";

				desc+="获得_"+Math.round(EXP*Dungeon.难度经验(this))+"经验_";


				String 战利品="";
				if(loot instanceof Item i){
					战利品=i.name();
				}
				if(loot instanceof Generator.Category l){
					if(Generator.randomUsingDefaults(l) instanceof Weapon){
						战利品="随机武器";
					}
					if(Generator.randomUsingDefaults(l) instanceof Wand){
						战利品="随机法杖";
					}
					if(Generator.randomUsingDefaults(l) instanceof Ring){
						战利品="随机戒指";
					}
					if(Generator.randomUsingDefaults(l) instanceof Artifact){
						战利品="随机神器";
					}
					if(Generator.randomUsingDefaults(l) instanceof Food){
						战利品="随机食物";
					}
					if(Generator.randomUsingDefaults(l) instanceof Plant.Seed){
						战利品="随机种子";
					}
					if(Generator.randomUsingDefaults(l) instanceof Runestone){
						战利品="随机符石";
					}
					if(Generator.randomUsingDefaults(l) instanceof Scroll){
						战利品="随机卷轴";
					}
					if(Generator.randomUsingDefaults(l) instanceof Potion){
						战利品="随机药剂";
					}
				}
				if(!战利品.equals("")){
					desc+="，_"+kw2(lootChance()*Dungeon.难度掉率(this)*100)+"%_概率掉落"+"_"+战利品+"_";
				}else desc+="。";
			}
		}

		//去掉块首空行，作为独立文本块显示
		while (desc.startsWith("\n")) desc = desc.substring(1);
		return desc;
	}

	@Override
	public float 最大魔抗(){
		float x=super.最小魔抗();
		if(Dungeon.符文("劣变"))x-=第x次防御*15;

		if(Dungeon.符文("混沌"))
			x-=Dungeon.hero.drRoll()*0.5f;
		return x;
	}
	public void notice(){
		if(sprite!=null)
		sprite.showAlert();
	}

	public void yell(String str){
		GLog.newLine();
		sprite.绿说(str);//说话修改
		GLog.红("%s: \"%s\" ",Messages.titleCase(name()),str);
	}

	//some mobs have an associated landmark entry, which is added when the hero sees them
	//mobs may also remove this landmark in some cases, such as when a quest is complete or they die
	public Notes.Landmark landmark(){
		return null;
	}

	public interface AiState{
		boolean act(boolean enemyInFOV,boolean justAlerted);
	}

	protected class Sleeping implements AiState{

		public static final String TAG="SLEEPING";

		@Override
		public boolean act(boolean enemyInFOV,boolean justAlerted){

			//debuffs cause mobs to wake as well
			for(Buff b: buffs()){
				if(b.type==Buff.buffType.NEGATIVE){
					awaken(enemyInFOV);
					if(state==SLEEPING){
						spend(TICK); //wait if we can't wake up for some reason
					}
					return true;
				}
			}

			//can be awoken by the least stealthy hostile present, not necessarily just our target
			if(enemyInFOV||(enemy!=null&&enemy.invisible>0)){

				float highestChance=Float.POSITIVE_INFINITY;
				Char closestHostile=null;

				for(Char ch: Actor.chars()){
					if(fieldOfView[ch.pos]&&ch.invisible==0&&ch.alignment!=alignment&&ch.alignment!=Alignment.NEUTRAL){
						float bestChance=detectionChance(ch);

							//silent steps rogue talent, which also applies to rogue's shadow clone
							if(ch instanceof Hero hero){//||ch instanceof ShadowClone.ShadowAlly
								int x=hero.惊醒距离();
								if(distance(ch)>=x){
									bestChance=Float.POSITIVE_INFINITY;
								}
							}
							//flying characters are naturally stealthy
							if(ch.flying&&distance(ch)>=2){
								bestChance=Float.POSITIVE_INFINITY;
							}
							if(bestChance<highestChance){
								highestChance=bestChance;
								closestHostile=ch;
							}

					}
				}

					if (closestHostile != null && Random.Float() < detectionChance(closestHostile)) {
						awaken(enemyInFOV);
						if (state == SLEEPING){
							spend(TICK); //wait if we can't wake up for some reason
						}
						return true;
					}
			}

			enemySeen = false;
			processSwarmIntel(false);
			spend( TICK );

			return true;
		}

		//chance is 1 in (distance + stealth)
		protected float detectionChance( Char enemy ){
			return 1 / (distance(enemy)+enemy.stealth());
		}

		protected void awaken( boolean enemyInFOV ){
			if (enemyInFOV) {
				enemySeen = true;
				notice();
				state = HUNTING;
				target = enemy.pos;
			} else {
				notice();
				state = WANDERING;
				target = Dungeon.level.randomDestination( Mob.this );
			}

			spend(TIME_TO_WAKE_UP);
		}
		}

	protected class Wandering implements AiState{

		public static final String TAG="WANDERING";

		@Override
		public boolean act(boolean enemyInFOV,boolean justAlerted){
			if (enemyInFOV && (justAlerted || Random.Float() < detectionChance(enemy))) {

				return noticeEnemy();

			}else{

				return continueWandering();

			}
		}

		//chance is 1 in (distance/2 + stealth)
		protected float detectionChance( Char enemy ){
			return 1 / (distance(enemy)/2f+enemy.stealth());
		}

		protected boolean noticeEnemy(){
			enemySeen=true;

			notice();
			alerted=true;
			state=HUNTING;
			target=enemy.pos;


			return true;
		}

		protected boolean continueWandering(){
			enemySeen=false;
			int oldPos=pos;
			if(target!=-1&&getCloser(target)){
				spend(1/speed());
				return moveSprite(oldPos,pos);
			}else{
				target=randomDestination();
				spend(TICK);
			}

			return true;
		}

		protected int randomDestination(){
			return Dungeon.level.randomDestination(Mob.this);
		}

	}

	//we keep a list of characters we were recently hit by, so we can switch targets if needed
	protected ArrayList<Char> recentlyAttackedBy=new ArrayList<>();

	protected class Hunting implements AiState{

		public static final String TAG="HUNTING";

		@Override
		public boolean act(boolean enemyInFOV,boolean justAlerted){
			enemySeen=enemyInFOV;
			if(enemyInFOV&&!isCharmedBy(enemy)&&canAttack(enemy)){

				recentlyAttackedBy.clear();
				target=enemy.pos;
				return doAttack(enemy);

			}else{

				//if we cannot attack our target, but were hit by something else that
				// is visible and attackable or closer, swap targets
				if(handleRecentAttackers()){
					return act(true,justAlerted);
				}

				if(enemyInFOV){
					target=enemy.pos;
				} else if (enemy == null) {
						sprite.showLost();
						state=WANDERING;
						target=((Mob.Wandering)WANDERING).randomDestination();
						spend(TICK);
						return true;
					}

				int oldPos=pos;
				if(target!=-1&&getCloser(target)){

					spend(1/speed());
					return moveSprite(oldPos,pos);

				}else{


					return handleUnreachableTarget(enemyInFOV,justAlerted);
				}
			}
		}

		protected boolean handleRecentAttackers(){
			boolean swapped=false;
			if(!recentlyAttackedBy.isEmpty()){
				for(Char ch: recentlyAttackedBy){
					if(ch!=null&&ch.isActive()&&Actor.chars().contains(ch)&&alignment!=ch.alignment&&fieldOfView[ch.pos]&&ch.invisible==0&&!isCharmedBy(ch)){
						if(canAttack(ch)||enemy==null||Dungeon.level.distance(pos,ch.pos)<Dungeon.level.distance(pos,enemy.pos)){
							enemy=ch;
							target=ch.pos;
							swapped=true;
						}
					}
				}
				recentlyAttackedBy.clear();
			}
			return swapped;
		}

		//prevents rare infinite loop cases
		protected boolean recursing=false;

		//Try to switch targets to another enemy that is closer or reachable
		//unless we have already done that and still can't move toward them, then move on.
		protected boolean handleUnreachableTarget(boolean enemyInFOV,boolean justAlerted){

			if(!recursing){
				Char oldEnemy=enemy;
				enemy=null;
				enemy=chooseEnemy();
				if(enemy!=null&&enemy!=oldEnemy){
					sprite.吃瓜();
					recursing=true;
					boolean result=act(enemyInFOV,justAlerted);
					recursing=false;
					return result;
				}
			}

			spend(TICK);
			if(!enemyInFOV){
				sprite.showLost();
				state=WANDERING;
				target=((Mob.Wandering)WANDERING).randomDestination();
			}
			return true;
		}
	}

	//essentially a more aggressive version of wandering, where target pos is updated like hunting
	//not currently used directly by mobs outside of the vault, which also add more behaviour here
	protected class Investigating extends Wandering {

		public static final String TAG	= "INVESTIGATING";

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			if (enemyInFOV){
				target = enemy.pos;
			} else {
				//we lose our target BEFORE reaching their last known position
				if (Dungeon.level.distance(pos,target)<=1){
					sprite.showLost();
					state = WANDERING;
					target = ((Mob.Wandering)WANDERING).randomDestination();
					spend( TICK );
					return true;
				}
			}
			return super.act(enemyInFOV, justAlerted);
		}

		//same detection chance as wandering

	}

	protected class Fleeing implements AiState{

		public static final String TAG="FLEEING";

		@Override
		public boolean act(boolean enemyInFOV,boolean justAlerted){
			enemySeen=enemyInFOV;
			//triggers escape logic when 0-dist rolls a 6 or greater.
			if(enemy==null||!enemyInFOV&&1+Random.Int(Dungeon.level.distance(pos,target))>=6){
				escaped();
				if(state!=FLEEING){
					spend(TICK);
					return true;
				}

				//if enemy isn't in FOV, keep running from their previous position.
			}else{
				if(enemyInFOV){
					target=enemy.pos;
				}
			}

			int oldPos=pos;
			if(target!=-1&&getFurther(target)){

				spend(1/speed());
				return moveSprite(oldPos,pos);

			}else{

				spend(TICK);
				nowhereToRun();

				return true;
			}
		}

		protected void escaped(){
			//does nothing by default, some enemies have special logic for this
		}

		//enemies will turn and fight if they have nowhere to run and aren't affect by terror
		protected void nowhereToRun(){
			if(buff(Terror.class)==null&&buff(Dread.class)==null){
				if(enemySeen){
					sprite.showStatus(CharSprite.警告橙,Messages.get(Mob.class,"rage"));
					sprite.愤怒();//逃不掉了！
					state=HUNTING;
				}else{
					state=WANDERING;
				}
			}
		}
	}

	protected class Passive implements AiState{

		public static final String TAG="PASSIVE";

		@Override
		public boolean act(boolean enemyInFOV,boolean justAlerted){
			enemySeen=enemyInFOV;
			spend(TICK);
			return true;
		}
	}


	// *** Alternative investigating, wandering, and sleeping behaviour for stealth gameplay ***
	// Currently exclusively used in the dwarven vault

	//swaps AI logic for stealth gameplay.
	// This is persisted over save/load, mobs with custom AI logic may need to override this
	public void activateSteathGameplayBehaviour(){
		if (!usingStealthGamePlay) {
			usingStealthGamePlay = true;
			AiState oldInvestigate = INVESTIGATING;
			INVESTIGATING = new StealthGameplayInvestigating();
			if (state == oldInvestigate) {
				state = INVESTIGATING;
			}

			AiState oldWander = WANDERING;
			WANDERING = new StealthGameplayWandering();
			if (state == oldWander) {
				state = WANDERING;
			}

			AiState oldSleep = SLEEPING;
			SLEEPING = new StealthGameplaySleeping();
			if (state == oldSleep){
				state = SLEEPING;
			}
		}
	}

	private boolean usingStealthGamePlay;

	//detection chance is lower on the first turn of investigating
	private int investigatingTurns;

	protected class StealthGameplayInvestigating extends Investigating {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			if (enemyInFOV){
				investigatingTurns++;
			} else {
				investigatingTurns = 0;
			}
			return super.act(enemyInFOV, justAlerted);
		}

		@Override
		//chance is 1 in (distance/2 + stealth) at base (classic wandering), but reduced if enemy was only just seen
		protected float detectionChance( Char enemy ){
			float chance = 1 / (distance(enemy)/2f+enemy.stealth());
			if (investigatingTurns == 1 && chance <= 1){
				chance -= 0.33f;
			}
			return chance;
		}
	}

	public void setupStealthGameplayWanderPositions(int[] wanderPositions, int startingIdx){
		this.wanderPositions = wanderPositions;
		wanderPosIdx = startingIdx;
	}

	//in stealth gameplay mobs wander to more consistent pre-determined locations
	private int wanderPosIdx = 0;
	private int[] wanderPositions;

	protected class StealthGameplayWandering extends Wandering {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			return super.act(enemyInFOV, justAlerted);
		}

		@Override
		protected float detectionChance( Char enemy ){
			//defaults to 1 in (distance + stealth) (classic sleeping detection)
			if (!Dungeon.level.adjacent(pos, previousPos)){
				return 1 / (distance( enemy ) + enemy.stealth());
			}

			float movementDir = PointF.angle(Dungeon.level.cellToPoint(previousPos), Dungeon.level.cellToPoint(pos))/PointF.G2R;;
			float enemyDir = PointF.angle(Dungeon.level.cellToPoint(pos), Dungeon.level.cellToPoint(enemy.pos))/PointF.G2R;
			//classic wandering detection if enemy is touching a 75 degree cone of vision and within 6 tiles
			if (Math.abs(enemyDir - movementDir) <= 37.5f && Dungeon.level.distance(pos, enemy.pos) <= 6){
				return 1 / (distance( enemy ) / 2f + enemy.stealth());
			//classic sleeping (i.e. default) detection if enemy is touching a 150 degree vision cone
			} else if (Math.abs(enemyDir - movementDir) <= 75f){
				return 1 / (distance( enemy ) + enemy.stealth());
			//otherwise uses very low chance detection (1/8 at 2 tiles, 0% at 3+)
			} else {
				float chance = 1 / (float)Math.pow((distance( enemy ) + enemy.stealth()), 3);
				if (chance < 0.1f){
					return 0;
				} else {
					return chance;
				}
			}
		}

		@Override
		protected boolean noticeEnemy() {
			super.noticeEnemy();
			alerted = false;
			state = INVESTIGATING;
			investigatingTurns = 0;
			sprite.showInvestigate();
			spend(TICK);
			//hero must know if they are detected
			if (!Dungeon.level.heroFOV[pos]){
				Buff.affect(Dungeon.hero, TalismanOfForesight.CharAwareness.class, 1f).charID = id();
			}
			return true;
		}

		@Override
		protected int randomDestination() {
			//stay still by default if given no other wandering behaviour
			if (wanderPositions == null){
				wanderPositions = new int[1];
				wanderPositions[0] = pos;
			}

			int wanderPos = wanderPositions[wanderPosIdx];
			if (wanderPos == pos) {
				if (wanderPositions.length > 1) {
					wanderPosIdx++;
					if (wanderPosIdx == wanderPositions.length) {
						wanderPosIdx = 0;
					}
					wanderPos = wanderPositions[wanderPosIdx];
				} else {
					//reset this, representing the mob looking around in place
					previousPos = pos;
					sprite.idle();
				}
			}
			return wanderPos;
		}
	}

	protected class StealthGameplaySleeping extends Sleeping {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			//stay still by default if given no other wandering behaviour
			if (wanderPositions == null){
				wanderPositions = new int[1];
				wanderPositions[0] = pos;
			}
			return super.act(enemyInFOV, justAlerted);
		}

		protected void awaken(boolean enemyInFOV) {
			super.awaken(enemyInFOV);
			if (state == HUNTING){
				alerted = false;
				state = INVESTIGATING;
				investigatingTurns = 0;
				sprite.showInvestigate();
				//hero must know if they are detected
				if (!Dungeon.level.heroFOV[pos]){
					Buff.affect(Dungeon.hero, TalismanOfForesight.CharAwareness.class, 1f).charID = id();
				}
			}
		}

		//chance is 1 in (distance + stealth)^2
		//set to 0 if below 10% (usually happens at 4+ distance)
		@Override
		protected float detectionChance( Char enemy ){
			float chance = 1 / (float)Math.pow((distance( enemy ) + enemy.stealth()), 2);
			if (chance < 0.1f){
				return 0;
			} else {
				return chance;
			}
		}
	}


	private static ArrayList<Mob> heldAllies=new ArrayList<>();

	public static void holdAllies(Level level){
		holdAllies(level,Dungeon.hero.pos);
	}

	public static void holdAllies(Level level,int holdFromPos){
		heldAllies.clear();
		for(Mob mob: level.mobs.toArray(new Mob[0])){
			//preserve directable allies or empowered intelligent allies no matter where they are
			if (mob instanceof DirectableAlly
				|| (mob.intelligentAlly)) {
				if(mob instanceof DirectableAlly){
					((DirectableAlly)mob).clearDefensingPos();
				}
				level.mobs.remove(mob);
				heldAllies.add(mob);

				//preserve other intelligent allies if they are near the hero
			} else if (mob.alignment == Alignment.ALLY
					&& mob.intelligentAlly
					&& Dungeon.level.distance(holdFromPos, mob.pos) <= 5){
					level.mobs.remove(mob);
					heldAllies.add(mob);
				}
			}
		}

	public static void restoreAllies(Level level,int pos){
		restoreAllies(level,pos,-1);
	}

	public static void restoreAllies(Level level,int pos,int gravitatePos){
		if(!heldAllies.isEmpty()){

			ArrayList<Integer> candidatePositions=new ArrayList<>();
			for(int i: PathFinder.NEIGHBOURS8){
				if(!Dungeon.level.solid[i+pos]&&!Dungeon.level.avoid[i+pos]&&level.findMob(i+pos)==null){
					candidatePositions.add(i+pos);
				}
			}

			//gravitate pos sets a preferred location for allies to be closer to
			if(gravitatePos==-1){
				Collections.shuffle(candidatePositions);
			}else{
				Collections.sort(candidatePositions,new Comparator<Integer>(){
					@Override
					public int compare(Integer t1,Integer t2){
						return Dungeon.level.distance(gravitatePos,t1)-Dungeon.level.distance(gravitatePos,t2);
					}
				});
			}

		}
		heldAllies.clear();
	}

	public static void clearHeldAllies(){
		heldAllies.clear();
	}
}

