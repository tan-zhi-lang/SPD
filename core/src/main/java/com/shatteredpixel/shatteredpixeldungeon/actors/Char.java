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

package com.shatteredpixel.shatteredpixeldungeon.actors;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.ToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Adrenaline;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ArcaneArmor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ArtifactRecharge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barkskin;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bless;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corrosion;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.吸收痛苦;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.炼狱导管;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Cripple;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Daze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Doom;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Dread;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FlavourBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Fury;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hex;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invulnerability;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LifeLink;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LostInventory;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicalSleep;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Ooze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Recharging;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ShieldBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Slow;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SnipersMark;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Stamina;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vertigo;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vulnerable;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Weakness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FireImbue;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FrostImbue;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.火毒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.灵焰;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.燥热;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.守御灵光;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.法态穿透;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.延迟元素反应;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.必定命中;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.必定暴击;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.必定闪避;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.战斗状态;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.翻2倍移速1回合;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.被发现;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Haste;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MonkEnergy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Preparation;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.Challenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.尘遁;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Bee;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Brute;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.CrystalSpire;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.DwarfKing;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Gnoll;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollExile;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollGeomancer;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollGuard;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollSapper;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollTrickster;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Necromancer;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Shaman;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Tengu;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.MirrorImage;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.PrismaticImage;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.白猫;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.地狱猎犬;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.冰心;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.道袍;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfCleansing;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfShock;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.FerretTuft;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.投机之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.重力场球;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.黑桃印记;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLivingEarth;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Evan破碎之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Kinetic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Shocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.钻石镐;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Pickaxe;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.隐名刀;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Door;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.GnollRockfallTrap;
import com.shatteredpixel.shatteredpixeldungeon.messages.Languages;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Earthroot;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MissileSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MobSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.元素类型;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.BArray;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.PathFinder;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;

public abstract class Char extends Actor {
	
	public int pos = 0;
	
	public CharSprite sprite;

	public float HT=0;
	public float HP=0;
	public float 护甲=0;
	public float 最大护甲=0;
	public int x次必暴=0;
	public int 变脸=0;
	public int 未命中=0;

	public float 大小=1;
	public static int INFINITE_ACCURACY = 1_000_000;
	public boolean needsIncomingDOTUpdate = true;
	public boolean 折叠屏=false;
	//描边颜色，默认黑色（与原描边一致），每个角色可单独覆盖
	public int 描边颜色 = 0x000000;
	public boolean 首次死亡=true;
	public boolean 史莱姆=false;
	public int 第x次攻击=0;
	public int 第x次防御 =0;
	public int 第x次背袭 =0;
	public boolean 诡异 =false;
	public boolean 移速翻倍=false;
	public boolean 移速减半=false;

	public float 属性增幅(){
		float x=0.015f;
		return x;
	}
	protected float attackdelay= 1;
	protected float speed= 1;
	protected PathFinder.Path path;

	public int paralysed	    = 0;
	public boolean rooted		= false;
	public boolean flying		= false;
	public int invisible		= 0;

	public float 大小(){
		float 大小=this.大小;
		return 大小;
	}

	//these are relative to the hero
	public enum Alignment{
		ENEMY,
		NEUTRAL,
		ALLY
	}
	public Alignment alignment;
	
	public int viewDistance	= 8;
	
	public boolean[] fieldOfView = null;
	
	private LinkedHashSet<Buff> buffs = new LinkedHashSet<>();

	@Override
	public void 每回合(){
		if(++变脸>3&&sprite!=null){
			变脸=0;
			sprite.hideEmo();
			}

		super.每回合();
	}

	@Override
	protected boolean act() {


		if (fieldOfView == null || fieldOfView.length != Dungeon.level.length()){
			fieldOfView = new boolean[Dungeon.level.length()];
		}
		Dungeon.level.updateFieldOfView( this, fieldOfView );

		//throw any items that are on top of an immovable char
		if (properties().contains(Property.IMMOVABLE)){
			throwItems();
		}
		return false;
	}

	protected void throwItems(){
		Heap heap = Dungeon.level.heaps.get( pos );
		if (heap != null && heap.type == Heap.Type.HEAP
				&& !(heap.peek() instanceof Tengu.BombAbility.BombItem)
				&& !(heap.peek() instanceof Tengu.ShockerAbility.ShockerItem)) {
			ArrayList<Integer> candidates = new ArrayList<>();
			for (int n : PathFinder.NEIGHBOURS8){
				if (Dungeon.level.passable[pos+n]){
					candidates.add(pos+n);
				}
			}
			if (!candidates.isEmpty()){
				Dungeon.level.drop( heap.pickUp(), Random.element(candidates) ).sprite().drop( pos );
			}
		}
	}

	public String name(){
		return Messages.get(this, "name");
	}

	public boolean canInteract(Char c){
		if (c instanceof Hero hero&&c.alignment!=Alignment.ENEMY&&NEIGHBOURS8(c)){
			return true;
		}
		if (false&&c instanceof Hero hero
				&& alignment == Alignment.ALLY
				&& !hasProp(this, Property.IMMOVABLE)
				&&Dungeon.level.distance(pos,c.pos)<=2){//移形换位
			return true;
		}

			return false;
	}
	
	//swaps places by default
	public boolean interact(Char c){

		//don't allow char to swap onto hazard unless they're flying
		//you can swap onto a hazard though, as you're not the one instigating the swap
		if (!Dungeon.level.passable[pos] && !c.flying){
			return true;
		}

		//can't swap into a space without room
		if (properties().contains(Property.LARGE) && !Dungeon.level.openSpace[c.pos]
			|| c.properties().contains(Property.LARGE) && !Dungeon.level.openSpace[pos]){
			return true;
		}

		//we do a little raw position shuffling here so that the characters are never
		// on the same cell when logic such as occupyCell() is triggered
		int oldPos = pos;
		int newPos = c.pos;

		//can't swap or ally warp if either char is immovable
		if (hasProp(this, Property.IMMOVABLE) || hasProp(c, Property.IMMOVABLE)){
			return true;
		}

		//warp instantly with allies in this case
		if (c == Dungeon.hero && false){//移形换位
			PathFinder.buildDistanceMap(c.pos, BArray.or(Dungeon.level.passable, Dungeon.level.avoid, null));
			if (PathFinder.distance[pos] == Integer.MAX_VALUE){
				return true;
			}
			pos = newPos;
			c.pos = oldPos;
			ScrollOfTeleportation.appear(this, newPos);
			ScrollOfTeleportation.appear(c, oldPos);
			Dungeon.observe();
			GameScene.updateFog();
			return true;
		}

		//can't swap places if one char has restricted movement
		if (paralysed > 0 || c.paralysed > 0 || rooted || c.rooted
				|| buff(Vertigo.class) != null || c.buff(Vertigo.class) != null){
			return true;
		}

		c.pos = oldPos;
		moveSprite( oldPos, newPos );
		move( newPos );

		c.pos = newPos;
		c.sprite.move( newPos, oldPos );
		c.move( oldPos );
		
		c.spend( 1 / c.speed() );

		if (c == Dungeon.hero){
			Dungeon.hero.busy();
		}
		
		return true;
	}
	
	protected boolean moveSprite( int from, int to ) {
		
		if (sprite.isVisible() && sprite.parent != null && (Dungeon.level.heroFOV[from] || Dungeon.level.heroFOV[to])) {
			sprite.move( from, to );
			return true;
		} else {
			sprite.turnTo(from, to);
			sprite.place( to );
			return true;
		}
	}

	public void hitSound( float pitch ){
		Sample.INSTANCE.play(Assets.Sounds.HIT, 1, pitch);
	}

	public boolean blockSound( float pitch ) {
		return false;
	}
	
	protected static final String POS       = "pos";
	protected static final String PREV_POS  = "prev_pos";
	protected static final String TAG_HP    = "HP";
	protected static final String TAG_HT    = "HT";
	protected static final String 护甲x    = "护甲";
	protected static final String 最大护甲x    = "最大护甲";
	protected static final String BUFFS	    = "buffs";
	protected static final String x次必暴x 	    = "x次必暴";
	protected static final String 变脸x 	    = "变脸";
	protected static final String 未命中x 	    = "未命中";
	protected static final String 第x次攻击x 	    = "第x次攻击";
	protected static final String 第x次防御x 	    = "第x次防御";
	protected static final String 第x次背袭x 	    = "第x次背袭";
	protected static final String 诡异x 	    = "诡异";
	protected static final String 大小x 	    = "大小";
	protected static final String 折叠屏x 	    = "折叠屏";

	@Override
	public void storeInBundle( Bundle bundle ) {
		
		super.storeInBundle( bundle );
		
		bundle.put( POS, pos );
		bundle.put( PREV_POS, previousPos );
		bundle.put(TAG_HP,HP);
		bundle.put(TAG_HT,HT);
		bundle.put( 护甲x, 护甲);
		bundle.put( 最大护甲x, 最大护甲);
		bundle.put( BUFFS, buffs );
		bundle.put( x次必暴x, x次必暴);
		bundle.put( 变脸x, 变脸);
		bundle.put( 未命中x, 未命中);
		bundle.put( 第x次攻击x, 第x次攻击);
		bundle.put( 第x次防御x, 第x次防御);
		bundle.put( 第x次背袭x, 第x次背袭);
		bundle.put( 诡异x, 诡异);
		bundle.put( 大小x, 大小);
		bundle.put( 折叠屏x, 折叠屏);
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		
		super.restoreFromBundle( bundle );
		
		pos = bundle.getInt( POS );
		previousPos  = bundle.getInt( PREV_POS );
		HP= bundle.getFloat(TAG_HP);
		HT= bundle.getFloat(TAG_HT);
		护甲 = bundle.getFloat( 护甲x );
		最大护甲 = bundle.getFloat( 最大护甲x );
		x次必暴 = bundle.getInt( x次必暴x );
		变脸 = bundle.getInt( 变脸x );
		未命中 = bundle.getInt( 未命中x );
		第x次攻击 = bundle.getInt( 第x次攻击x );
		第x次防御 = bundle.getInt( 第x次防御x );
		第x次背袭 = bundle.getInt( 第x次背袭x );
		诡异 = bundle.getBoolean( 诡异x );
		大小 = bundle.getFloat( 大小x );
		折叠屏 = bundle.getBoolean( 折叠屏x );

		for (Bundlable b : bundle.getCollection( BUFFS )) {
			if (b != null) {
				((Buff)b).attachTo( this );
			}
		}
	}
	//used in various bits of gameplay logic to determine the direction of movement
	protected int previousPos = -1;


	final public boolean attack( Char enemy ){
		return attack(enemy, 1f, 0f, 1f);
	}

	public boolean attack(Char enemy,float dmgMulti){
		return attack(enemy,dmgMulti,0,1);
	}
	public boolean attack(Char enemy,float dmgMulti, float accMulti){
		return attack(enemy,dmgMulti,0,accMulti);
	}
	public boolean attack( Char enemy, float dmgMulti, float dmgBonus, float accMulti ) {

		if (enemy == null) return false;
		
		boolean visibleFight = Dungeon.level.heroFOV[pos] || Dungeon.level.heroFOV[enemy.pos];

		if (enemy.isInvulnerable(getClass())) {

			if (visibleFight) {
				enemy.sprite.showStatus(CharSprite.增强绿,Messages.get(this,"invulnerable"));

				Sample.INSTANCE.play(Assets.Sounds.攻击格挡,1f,Random.Float(0.96f,1.05f));
			}

			return false;

		} else if (hit( this, enemy, accMulti, false )) {
			float mind=enemy.最小防御();
			float maxd=enemy.drRoll();

			if(enemy instanceof Hero hero){
				//只取一次幸运值，避免"时来运转"符文的随机数在同一次判定中漂移
				float[] r=幸运修正区间(mind,maxd,hero.幸运值());
				mind=r[0];maxd=r[1];
			}

			float dr = Random.NormalFloat(mind, maxd);

			if(enemy instanceof Mob){
				dr*=Dungeon.难度防御(enemy);
				if(Dungeon.hero()){
					if(老鬼()){//老鬼因为机制问题，所以不好做增加生命
						dr*=1+(0.1f*Dungeon.难度生命(enemy));
					}
				}
				if(Dungeon.符文("三国杀:吕布"))dr/=2;
			}

			if (this instanceof Hero hero){
				if (hero.buff(MonkEnergy.MonkAbility.UnarmedAbilityTracker.class)!=null){
					dr *= 0.7f;
				}
			}

			//we use a float here briefly so that we don't have to constantly round while
			// potentially applying various multiplier effects
			float dmg;
			Preparation prep = buff(Preparation.class);
			if (prep != null){
				dmg = prep.damageRoll(this);
				if(enemy.isAlive())
					enemy.damage(dmg);
				dmg=0;
				if (this == Dungeon.hero && Dungeon.hero.hasTalent(Talent.BOUNTY_HUNTER)) {
					Buff.affect(Dungeon.hero, Talent.BountyHunterTracker.class, 0.0f);
				}
			} else {
				if(this instanceof Hero hero){
					dmg=hero.英雄伤害(min(),max());
				}else{
				float minda=min();
				float maxda=max();

				dmg=Random.NormalFloat(minda,maxda);
				dmg*=Dungeon.难度攻击(this);
			}
			}

			dmg = dmg*dmgMulti;


			if (buff( Fury.class ) != null) {
				dmg *= 1.5f;
			}
//			for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
//				dmg *= buff.meleeDamageFactor();
//			}


			if (enemy.buff(MonkEnergy.MonkAbility.Meditate.MeditateResistance.class) != null){
				dmg *= 0.2f;
			}

			if ( buff(Weakness.class) != null ){
				dmg *= 0.67f;
			}

			//flat damage bonus is affected by multipliers
			dmg += dmgBonus;


			float effectiveDamage = enemy.防御时( this, dmg );
			//防御时内的固定减伤（近卫-3/战士-1/未知防御-幸运*10等）可能把伤害减成负数，
			//负伤害传入受伤时会变成回血，必须钳为0（与物理受伤路径的clamp保持一致）
			if (effectiveDamage < 0) effectiveDamage = 0;
			//do not trigger on-hit logic if defenseProc returned a negative value
			if (effectiveDamage >= 0) {
				//LOL护甲

				if(护甲穿透()>0){
					dr*=1-护甲穿透();
				}
				if(穿甲()>0){
					dr-=穿甲();
				}
				if(Dungeon.更改玩法(更改玩法.英雄联盟)){
					effectiveDamage = Math.max(effectiveDamage*(1f-(dr*0.06f)/(dr*0.06f+1)), 0);
				}else effectiveDamage = Math.max(effectiveDamage - dr, 0);

				if (enemy.buff(Viscosity.ViscosityTracker.class) != null) {
					effectiveDamage = enemy.buff(Viscosity.ViscosityTracker.class).deferDamage(effectiveDamage);
					enemy.buff(Viscosity.ViscosityTracker.class).detach();
				}

				//vulnerable specifically applies after armor reductions
				if (enemy.buff(Vulnerable.class) != null) {
					effectiveDamage *= 1.33f;
				}

				effectiveDamage = attackProc(enemy, effectiveDamage);
			}
			if (visibleFight) {
				if (effectiveDamage > 0 || !enemy.blockSound(Random.Float(0.96f, 1.05f))) {
					hitSound(Random.Float(0.87f, 1.15f));
				}
			}

			// If the enemy is already dead, interrupt the attack.
			// This matters as defence procs can sometimes inflict self-damage, such as armor glyphs.
			if (!enemy.isAlive()){
				return true;
			}
			if(enemy.distance(this)>viewDistance/2){
				enemy.sprite.愤怒();//你别让我接近！远距离受伤
			}

			enemy.damage( effectiveDamage, this );

			if (buff(FireImbue.class) != null)  buff(FireImbue.class).proc(enemy);
			if (buff(FrostImbue.class) != null) buff(FrostImbue.class).proc(enemy);

			if (enemy.isAlive() && enemy.alignment != alignment && prep != null && prep.canKO(enemy)){
				enemy.HP = 0;
				for (Buff b : enemy.buffs(Brute.BruteRage.class)){
					b.detach();
				}
				if (!enemy.isAlive()) {

						enemy.die(this);
				}
				if (enemy.sprite != null) {
					enemy.sprite.showStatus(CharSprite.削弱红,Messages.get(Preparation.class,"assassinated"));
				}
			}



			if (enemy.sprite != null) {
				enemy.sprite.bloodBurstA(sprite.center(), effectiveDamage);
				enemy.sprite.flash();
			}

			if (!enemy.isAlive() && visibleFight) {
				if (enemy == Dungeon.hero) {
					
					if (this == Dungeon.hero) {
						return true;
					}

					if (this instanceof WandOfLivingEarth.EarthGuardian
							|| this instanceof MirrorImage || this instanceof PrismaticImage|| this instanceof 白猫){
						Badges.validateDeathFromFriendlyMagic();
					}
					Dungeon.fail( this );
					GLog.n( Messages.capitalize(Messages.get(Char.class, "kill", name())) );
					
				} else if (this == Dungeon.hero) {
					GLog.i( Messages.capitalize(Messages.get(Char.class, "defeat", enemy.name())) );
				}
			}
			
			return true;
			
		} else if (!Char.hasProp(enemy, Property.OBJECT)) {

			if (enemy.sprite != null){
				if (hitMissIcon != -1){
					//dooking is a playful sound Ferrets can make, like low pitched chirping
					// I doubt this will translate, so it's only in English
					if (hitMissIcon == FloatingText.MISS_TUFT && Messages.lang() == Languages.ENGLISH && Random.Int(10) == 0) {
						enemy.sprite.showStatusWithIcon(CharSprite.中性黄,"dooked",hitMissIcon);
					} else {
						enemy.sprite.showStatusWithIcon(CharSprite.中性黄,enemy.defenseVerb(),hitMissIcon);
					}
					hitMissIcon = -1;
				} else {
					enemy.sprite.showStatus(CharSprite.中性黄,enemy.defenseVerb());
				}
			}
			if (visibleFight) {
				//TODO enemy.defenseSound? currently miss plays for monks/crab even when they parry
				Sample.INSTANCE.play(Assets.Sounds.MISS);
			}
			
			return false;
			
		} else {
			return false;
		}

	}

	public static int INFINITE= 1_000_000;

	final public static boolean hit( Char attacker, Char defender ) {
		return hit(attacker, defender, 1, false);
	}

	final public static boolean hit( Char attacker, Char defender, boolean magic ) {
		return hit(attacker, defender, magic ? 2f : 1f, magic);
	}

	/** 幸运区间修正：幸运>1抬高roll下限，幸运<0压低roll上限，均以区间宽度为基数，返回{min,max} */
	public static float[] 幸运修正区间(float min, float max, float Lucky){
		if(Lucky>1){
			min = Math.min(max, min+(max-min)*(Lucky-1));
		}else if(Lucky<0){
			max = Math.max(min, max-(max-min)*(-Lucky));
		}
		return new float[]{min,max};
	}

	public static boolean hit( Char attacker, Char defender, float accMulti, boolean magic ){
		float min命=attacker.最小命中(attacker);
		float max命=attacker.attackSkill(defender);

		float min闪=defender.最小闪避(attacker);
		float max闪=defender.defenseSkill(attacker);

		if(attacker instanceof Hero hero){
			//只取一次幸运值，避免"时来运转"符文的随机数在同一次判定中漂移
			float[] r=幸运修正区间(min命,max命,hero.幸运值());
			min命=r[0];max命=r[1];
		}

		if(defender instanceof Hero hero){
			float[] r=幸运修正区间(min闪,max闪,hero.幸运值());
			min闪=r[0];max闪=r[1];
		}

		float acuStat=Random.Float(min命,max命);
		float defStat=Random.Float(min闪,max闪);

		if(attacker instanceof Hero hero){
			if(hero.belongings.weapon(Evan破碎之刃.class))return true;
			if(hero.belongings.weapon(隐名刀.class))return true;

			if(magic&&!Document.ADVENTURERS_GUIDE.isPageRead(Document.法伤)){
				GameScene.flashForDocument(Document.ADVENTURERS_GUIDE,Document.法伤);
			}
			if(hero.符文("三国杀:赵云"))acuStat+=defStat;


			if(defender.恶魔亡灵()&&hero.heroClass(HeroClass.道士)){
				defStat=0;
			}
			if(defender.hasbuff(TalismanOfForesight.CharAwareness.class)){
				defStat=0;
			}

			if(hero.符文("我让你闪避"))defStat=0;
			defStat*=Dungeon.难度闪避(defender);
		}else{
			if(attacker.诡异)
				acuStat*=5;

			acuStat*=Dungeon.难度命中(attacker);

			//数值锚定：英雄闪避成长远超怪物命中时，按膨胀比例抬高怪的命中roll，
			//使命中率维持在合理下限（约25%），前期（膨胀不足2倍）不受影响
//			if(defender instanceof Hero && max命 > 0 && max闪 > max命*2f){
//				acuStat *= max闪/(max命*2f);
//			}
		}
		if(defender instanceof Hero hero){
			//丢失纹理：英雄的"贴图"偶尔丢失，使本应命中的攻击穿身而过
			if(hero.符文("三国杀:赵云"))defStat+=acuStat;

			if(attacker.恶魔亡灵()&&hero.belongings.armorDR(道袍.class)){
				acuStat*=0.85f;
			}
			if(hero.天赋概率(Talent.避他锋芒,10))acuStat=0;

			if(hero.符文("仿生:巨钳螃蟹")&&attacker.hasbuff(被发现.class)&&attacker.buff(被发现.class).visualcooldown()<5)
				acuStat=0;

			if(hero.damageInterrupt){
				hero.interrupt();
			}
		}else{
			if(defender.诡异)
				defStat*=5;
			if(Dungeon.符文("三国杀:吕布"))defStat/=2f;
		}

		if(attacker.hasbuff(Blindness.class)){
			acuStat=0;
		}
		if(attacker.hasbuff(必定命中.class)){
			defStat=0;
			Buff.detach(attacker,必定命中.class);
		}
		if(defender.hasbuff(必定闪避.class)){
			acuStat=0;
			Buff.detach(defender,必定闪避.class);
		}

		//invisible chars always hit (for the hero this is surprise attacking)
		if(attacker.invisible>0&&attacker.canSurpriseAttack()){
			defStat=0;
		}

		if(defender.buff(MonkEnergy.MonkAbility.Focus.FocusBuff.class)!=null){
			defStat=INFINITE;
		}

		//if accuracy or evasion are large enough, treat them as infinite.
		//note that infinite evasion beats infinite accuracy
		//命中大于闪避
		if (acuStat>=INFINITE||defStat==0){
			attacker.未命中=0;
			if(attacker instanceof Hero hero&&投机之剑.增加()>0&&算法.概率学(投机之剑.增加())){
				hero.投机之剑+=new Gold().random().quantity();
			}
			hitMissIcon = FloatingText.getHitReasonIcon(attacker,INFINITE,defender,defStat);
			return true;
		}else if (defStat>=INFINITE||acuStat==0){
			attacker.未命中++;

			if(attacker instanceof Hero hero&&投机之剑.增加()>0){
				hero.投机之剑-=Math.round(hero.投机之剑*投机之剑.减少());
			}
			if(attacker.未命中>=2&&attacker.未命中%2==0){
				if(attacker.sprite!=null)
					attacker.sprite.无语();
			}

			hitMissIcon = FloatingText.getMissReasonIcon(attacker,acuStat,defender,INFINITE);
			return false;
		}

			//region 命中
		if (attacker.buff(Bless.class) != null) acuStat *= 1.25f;
		if (attacker.buff(  Hex.class) != null) acuStat *= 0.8f;
		if (attacker.buff( Daze.class) != null) acuStat *= 0.5f;
		for (ChampionEnemy buff : attacker.buffs(ChampionEnemy.class)){
			acuStat *= buff.evasionAndAccuracyFactor();
		}

		acuStat *= accMulti;
		//endregion
		
		//region 闪避
		if (defender.buff(Bless.class) != null) defStat *= 1.25f;
		if (defender.buff(  Hex.class) != null) defStat *= 0.8f;
		if (defender.buff( Daze.class) != null) defStat *= 0.5f;
		for (ChampionEnemy buff : defender.buffs(ChampionEnemy.class)){
			defStat *= buff.evasionAndAccuracyFactor();
		}

		defStat *= FerretTuft.evasionMultiplier();
		//endregion

		if (acuStat >= defStat){
			attacker.未命中=0;
			if(attacker instanceof Hero hero){
				if(投机之剑.增加()>0&&算法.概率学(投机之剑.增加())){
					hero.投机之剑+=new Gold().random().quantity();
				}
			}
			hitMissIcon = FloatingText.getHitReasonIcon(attacker, acuStat, defender, defStat);
			return true;
		} else {
			attacker.未命中++;
			if(defender instanceof Hero hero){


				if(hero.符文("闪避的宠爱"))hero.闪避成长+=0.5f;
				if(hero.符文("侧滑"))hero.回百分比血(0.03f);

				if(hero.符文("幻影突袭"))
					Buff.affect(hero,必定暴击.class);
			}
			if(attacker instanceof Hero hero){

				if(投机之剑.增加()>0)
				hero.投机之剑-=Math.round(hero.投机之剑*投机之剑.减少());
			}
			if(attacker.未命中>=2&&attacker.未命中%2==0){
				if(attacker.sprite!=null)
					attacker.sprite.无语();
			}
			hitMissIcon = FloatingText.getMissReasonIcon(attacker, acuStat, defender, defStat);
			return false;
		}
	}

	private static int hitMissIcon = -1;
	public float 增加命中(Char target){
		float x=1;
		return x;
	}
	public float 增加闪避(Char enemy){
		float x=1;
		return x;
	}

	public int 最小命中(Char target ) {
		return 0;
	}
	
	public int attackSkill(Char target) {
		return 0;
	}
	
	public int 最小闪避(Char enemy ) {
		return 0;
	}
	
	public int defenseSkill( Char enemy ) {
		return 0;
	}
	
	public String defenseVerb() {
		return Messages.get(this, "def_verb");
	}
	
	public float 最小防御() {
		int dr = 1;

		return dr;
	}
	public float 增加防御(){
		float x=1;
		return x;
	}
	public float drRoll() {
		int dr = 1;
		dr += Barkskin.currentLevel(this);

		return dr;
	}
	public float 增加攻击(){
		float x=1;
		return x;
	}
	
	public float min() {
		return 1;
	}
	public float max() {
		return 1;
	}
	
	//TODO it would be nice to have a pre-armor and post-armor proc.
	// atm attack is always post-armor and defence is already pre-armor

	public float 暴击率(){
		float 暴击率=0.08f;
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			暴击率+=buff.暴击率();
		}
		return 暴击率;
	}
	public float 暴击伤害(){
		float 暴击伤害=0.45f;
		if(Dungeon.更改玩法(更改玩法.英雄联盟)){
			暴击伤害+=0.55f;
		}
		return 暴击伤害;
	}
	public float 穿甲(){
		return 0;
	}
	public float 护甲穿透(){
		return 0;
	}
	public float 法穿(){
		return 0;
	}
	public float 法术穿透(){
		return 0;
	}
	public float 暴击判定(final Char enemy,float dmg){
		if(enemy!=null){
			if((hasbuff(必定暴击.class)||算法.概率学(暴击率()))){
				dmg*=(1+暴击伤害());
				if(this instanceof Mob m&&m.alignment==Alignment.ENEMY)
					if(Dungeon.符文("你已有取死之道")&&isAlive())
						damage(dmg);
				Buff.detach(this,必定暴击.class);
				x次必暴=0;

				if(sprite!=null&&dmg>enemy.HT(SPDSettings.数值显示()*0.02f)){
					sprite.绿说("暴击！");
					sprite.歪嘴();
				}
			}else{
				x次必暴++;
				if(暴击率()!=0&&x次必暴>=600/暴击率()){
					Buff.affect(this,必定暴击.class);
					sprite.绿说("手感火热！");
				}
			}
		}
		return dmg;
	}

	public int 攻击范围(){
		int x= 1;
		return x;
	}
	public float attackProc(final Char enemy, float damage ) {

		if(enemy!=null&&黑桃印记.回合()>0&&算法.概率学(15))
			Buff.affect(enemy,Charm.class,黑桃印记.回合());

		if(enemy!=null)
		第x次攻击++;
		if(enemy!=null&&Dungeon.符文("诚信互钢")&&enemy.第x次防御==1){
			damage+=叠钢();
			Sample.INSTANCE.play(Assets.Sounds.心之钢);
		}

		if(enemy!=null)
		Buff.刷新(this,战斗状态.class,5);

		if(enemy!=null&&Dungeon.符文("友好老鬼")&&(老鬼()||小老鬼()))Dungeon.hero.回百分比血(0.05f);

		if(this instanceof Hero hero){
			if(!hero.符文("狂怒攻击")){
				damage=暴击判定(enemy,damage);
			}
		}else
		damage=暴击判定(enemy,damage);
		
		if(enemy!=null&&吸血()>0){
			if(this instanceof Hero hero){
				if(hero.符文("猛攻")||hero.符文("升级全能吸血")){

				}else
					回血(damage * 吸血());
			}else
			回血(damage * 吸血());
		}
		if(enemy!=null)
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			buff.onAttackProc( enemy );
		}
		if(折叠屏)damage*=0.8f;
		if(诡异)damage*=5;
		if(Dungeon.符文("辐射")&&首次死亡)damage*=1.35f;
		return damage;
	}
	
	public float 防御时(Char enemy, float damage ) {
		if(enemy!=null)
		第x次防御++;
		if(enemy!=null)
		Buff.刷新(this,战斗状态.class,5);

		Earthroot.Armor armor = buff( Earthroot.Armor.class );
		if (enemy!=null&&armor != null) {
			damage = armor.absorb( damage );
		}

		float scaledDmg = damage;


		//if dmg is from a character we already reduced it in Char.attack
		if(Dungeon.hero.alignment==alignment&&Dungeon.hero.buff(守御灵光.class)!=null&&
		   Dungeon.level.distance(pos,Dungeon.hero.pos)<=2){
			damage*=1f-Dungeon.hero.pointsInTalent(Talent.守御灵光,0.1f);
		}
		if(enemy!=null)
		damage=护甲伤害(damage);

		if(史莱姆)
			damage=算法.固衰(scaledDmg,5);
		return damage;
	}

	//Returns the level a glyph is at for a char, or -1 if they are not benefitting from that glyph
	//This function is needed as (unlike enchantments) many glyphs trigger in a variety of cases
	public float glyphLevel(Class<? extends Armor.Glyph> cls){
		return -1;
	}
	public float enchantmentlevel(Class<? extends Weapon.Enchantment> cls){
		return -1;
	}

	public float speed() {
		float speed =this.speed;
		if ( buff( Cripple.class ) != null ) speed /= 2f;
		if ( buff( Stamina.class ) != null) speed *= 1.5f;
		if ( buff( Adrenaline.class ) != null) speed *= 2f;
		if (buff( 翻2倍移速1回合.class)!=null) speed *= 2f;
		if ( buff( Haste.class ) != null) speed *= 3f;
		if ( buff( Dread.class ) != null) speed *= 2f;

		speed*=重力场球.移速(this);

		if(诡异)speed*=5;

		if(移速翻倍){
			speed*=2;
		}
		if(移速减半){
			speed/=2;
		}
		if(this instanceof Hero hero){
			if(hero.英精英雄==3&&Dungeon.level!=null)
				if ((Dungeon.level.map[hero.pos] != Terrain.DOOR && Dungeon.level.map[hero.pos] != Terrain.OPEN_DOOR )) {

				} else {
					if (hero.sprite != null){
						hero.sprite.emitter().startDelayed(ShadowParticle.UP,0.02f,5,0.05f);
					}
					speed/=2;
				}
		}
		if(Dungeon.符文("冰寒"))speed-=0.1f;
		return speed;
	}

	//currently only used by invisible chars, or by the hero
	public boolean canSurpriseAttack(){
		return true;
	}
	
	//used so that buffs(Shieldbuff.class) isn't called every time unnecessarily
	private float cachedShield = 0;
	public boolean needsShieldUpdate = true;
	
	public float shielding(){
		if (!needsShieldUpdate){
			return cachedShield;
		}
		
		cachedShield = 0;
		for (ShieldBuff s : buffs(ShieldBuff.class)){
			cachedShield += s.护盾量();
		}
		needsShieldUpdate = false;
		return cachedShield;
	}
	public float 元素反应(Object src,float d){
		if(!Dungeon.符文("元素反应"))return 1;
		if(sprite==null)return 1;
		if(hasbuff(延迟元素反应.class))return 1;

		Buff.affect(this,延迟元素反应.class,2);

		if(火焰伤害(src)&&冰霜伤害(src)){
			sprite.蓝说("融化");//融化
			new Bomb().heroexplode(pos);
			return 1.5f;
		}
		if(冰霜伤害(src)&&火焰伤害(src)){
			sprite.橙说("蒸发");//蒸发
			return 1.5f;
		}
		if(火焰伤害(src)&&雷电伤害(src)){
			sprite.紫说("超载");//超载
			return 2.75f;
		}
		if(水伤害(src)&&雷电伤害(src)){
			sprite.紫说("超导");//超导
			Buff.affect(this,Vulnerable.class,5);
			return 1.5f;
		}
		if(水伤害(src)&&冰霜伤害(src)){
			sprite.青说("冻结");//冻结
			算法.修复效果(()->{
				Buff.affect(this,Frost.class,Frost.DURATION);
			});
			return 1;
		}
		if(hasbuff(Frost.class)&&土伤害(src)){
			sprite.棕说("碎冰");//碎冰
			Buff.detach(this,Frost.class);
			return 3;
		}
		if(雷电伤害(src)&&水伤害(src)){
			sprite.紫说("感电");//感电
			new StoneOfShock().activate(pos);
			return 2;
		}
		if(风伤害(src)&&(火焰伤害(src)||水伤害(src)||雷电伤害(src)||冰霜伤害(src))){
			sprite.白说("扩散");//扩散
			return 1+0.6f;
		}
		if(木伤害(src)&&火焰伤害(src)){
			sprite.橙说("燃烧");//燃烧
			Buff.affect( this, Burning.class ).reignite( this );

			return 1+0.25f;
		}
		if(木伤害(src)&&火焰伤害(src)){
			sprite.绿说("绽放");//绽放
			new Bomb().heroexplode(pos);

			return 2;
		}
		return 1;
	}
	public boolean 火焰伤害(Object src){
		for(Class c:元素类型.火焰){
			if(hasbuff(c)){
				return true;
			}
		}
		return 元素类型.火焰.contains(src);
	}
	public boolean 冰霜伤害(Object src){
		for(Class c:元素类型.冰霜){
			if(hasbuff(c)){
				return true;
			}
		}
		return 元素类型.冰霜.contains(src);
	}
	public boolean 酸性伤害(Object src){
		for(Class c:元素类型.毒){
			if(hasbuff(c)){
				return true;
			}
		}
		return 元素类型.毒.contains(src);
	}
	public boolean 血肉伤害(Object src){
		for(Class c:元素类型.血肉害怕){
			if(hasbuff(c)){
				return true;
			}
		}
		return 元素类型.血肉害怕.contains(src);
	}

	public boolean 土伤害(Object src){
		return 元素类型.土.contains(src)||在地板();
	}
	public boolean 木伤害(Object src){
		return 元素类型.木.contains(src)||在草丛();
		//||
		//			   hasbuff(Earthroot.Armor.class)||
		//			   hasbuff(Barkskin.class)
	}
	public boolean 水伤害(Object src){
		return 元素类型.水.contains(src)||在水中();
	}
	public boolean 风伤害(Object src){
		return 元素类型.风.contains(src);
	}
	public boolean 雷电伤害(Object src){
		for(Class c:元素类型.电){
			if(hasbuff(c)){
				return true;
			}
		}
		return 元素类型.电.contains(src);
	}

	public float 最小魔抗(){
		float x=0;
		return x;
	}
	public float 最大魔抗(){
		float x=0;

		return x;
	}
	public void damage(float dmg){
		damage(dmg,Dungeon.class);
	}
	public void 火受伤时(float dmg){
		damage(dmg,Burning.class);
	}
	public void 冰受伤时(float dmg){
		damage(dmg,Frost.class);
	}
	public void 电受伤时(float dmg){
		damage(dmg,Shocking.class);
	}

	public boolean cellIsPathable(int cell){
		if(!Dungeon.level.passable[cell]){
			if(flying||buff(Amok.class)!=null){
				if(Dungeon.level.avoid[cell]) return false;
			}else return false;
		}
		if(Char.hasProp(this,Char.Property.LARGE)&&!Dungeon.level.openSpace[cell]) return false;
		return Actor.findChar(cell)==null;
	}
	public void damage(float dmg,Object 来源){

		if(!isAlive()||dmg<0){
			return;
		}

		if(isInvulnerable(来源.getClass())){
			sprite.showStatus(CharSprite.增强绿,Messages.get(this,"invulnerable"));
			return;
		}

		if(!(来源 instanceof LifeLink||来源 instanceof Hunger)&&buff(LifeLink.class)!=null){
			HashSet<LifeLink> links=buffs(LifeLink.class);
			for(LifeLink link: links.toArray(new LifeLink[0])){
				if(Actor.findById(link.object)==null){
					links.remove(link);
					link.detach();
				}
			}
			dmg=dmg/(links.size()+1);
			for(LifeLink link: links){
				Char ch=(Char)Actor.findById(link.object);
				if(ch!=null){
					ch.damage(dmg,link);
					if(!ch.isAlive()){
						link.detach();
						if(ch==Dungeon.hero){
							Badges.validateDeathFromFriendlyMagic();
							Dungeon.fail(来源);
							GLog.n(Messages.get(LifeLink.class,"ondeath"));
						}
					}
				}
			}
		}

		if(Dungeon.hero()){
			if(Dungeon.hero.nobuff(战斗状态.class)&&Dungeon.hero.符文("虔焚之热")&&火焰伤害(来源)){
				if(Dungeon.hero.暴击判定(null,1)>1)
					dmg*=Dungeon.hero.暴击伤害();
				Dungeon.hero.回血(dmg);
			}

			if(Dungeon.hero.符文("裁决使")&&残血())
				dmg*=1.1f;

			if(来源 instanceof Wand){
				if(Dungeon.hero.符文("珠光护手"))
					if(暴击判定(null,1)>1)
						dmg*=暴击伤害();
			}

			if(来源 instanceof Weapon){
				if(Dungeon.hero.符文("易损"))
					if(暴击判定(null,1)>1)
						dmg*=暴击伤害();
			}
		}


		元素反应(来源,dmg);

		Terror t=buff(Terror.class);
		if(t!=null){
			t.recover();
		}
		Dread d=buff(Dread.class);
		if(d!=null){
			d.recover();
		}
		Charm c=buff(Charm.class);
		if(c!=null){
			c.recover(来源);
		}
		if(this.buff(Frost.class)!=null){
			Buff.detach(this,Frost.class);
		}
		if(this.buff(MagicalSleep.class)!=null){
			Buff.detach(this,MagicalSleep.class);
		}
		if(this.buff(Doom.class)!=null&&!isImmune(Doom.class)){
			dmg*=1.67f;
		}



		if(诡异)dmg/=5;

		Class<?> srcClass = 来源.getClass();
		if (isImmune( srcClass )) {
			dmg = 0;
		} else {
			dmg *= 抗性计算(srcClass);
			dmg *= 害怕计算(srcClass);
			dmg *= 克制计算(srcClass);
		}

		//we ceil these specifically to favor the player vs. champ dmg reduction
		// most important vs. giant champions in the earlygame
//		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
//			dmg = dmg * buff.damageTakenFactor();
//		}
		
		//TODO improve this when I have proper damage source logic
		if (元素类型.RESISTS.contains(来源.getClass())){
			if(Dungeon.hero()){
				float 魔抗=Random.NormalFloat(最小魔抗(),最大魔抗());

				if(!(this instanceof Hero)){
					if(Dungeon.hero.法术穿透()>0)
						魔抗*=1-Dungeon.hero.法术穿透();

					if(Dungeon.hero.法穿()>0)
						魔抗-=Dungeon.hero.法穿();
				}
				dmg -= 魔抗;
				if(this instanceof Mob&&Dungeon.hero.符文("法态:穿透"))
					Buff.affect(Dungeon.hero,法态穿透.class,5);

			}
			if (buff(ArcaneArmor.class) != null) {
				dmg -= Random.NormalFloat(0, buff(ArcaneArmor.class).level());
			}
			if (dmg < 0) dmg = 0;
		}
		
		if (buff( Paralysis.class ) != null) {
			buff( Paralysis.class ).processDamage(dmg);
		}

		BrokenSeal.WarriorShield shield = buff(BrokenSeal.WarriorShield.class);
		if (!(来源 instanceof Hunger)
				&& dmg > 0
				&& shield != null && !shield.coolingDown()){
			shield.activate();
		}


		float shielded = dmg;
		dmg = ShieldBuff.processDamage(this,dmg,来源);
		shielded -= dmg;

		if(Dungeon.符文("吸收痛苦")&&!(来源 instanceof 吸收痛苦))
			Buff.affect(Dungeon.hero,吸收痛苦.class).吸收(dmg);

		if(Dungeon.hero.符文("炼狱导管")){
			Buff.affect(this,炼狱导管.class).set(1);
			if(hasbuff(炼狱导管.class)){
				Recharging.chargeWands(0.16f*buff(炼狱导管.class).count);
				ArtifactRecharge.chargeArtifacts(Dungeon.hero,0.16f*buff(炼狱导管.class).count);
				Weapon.chargeWeapons(0.625f*buff(炼狱导管.class).count);
			}
			dmg*=1.1f;
		}

		HP-= dmg;

		if(sprite!=null){
			if(dmg>=HT(0.5f)||HP<=HT(0.5f))
			sprite.扣6();
			else if(dmg>=HT(0.34f)||HP<=HT(0.34f))
				sprite.哭泣();
		}

		if (HP>0&&来源 instanceof Char && ((Char) 来源).buff(Grim.GrimTracker.class) != null){

			float finalChance =((Char) 来源).buff(Grim.GrimTracker.class).maxChance;
			finalChance *= 已损失生命();

			if (Random.Float() < finalChance) {
				float extraDmg =HP*抗性计算(Grim.class);
				dmg += extraDmg;
				HP -= extraDmg;

				sprite.emitter().burst( ShadowParticle.UP, 5 );
				if (!isAlive() && ((Char) 来源).buff(Grim.GrimTracker.class).qualifiesForBadge){
					Badges.validateGrimWeapon();
				}
			}
		}

			if (来源 instanceof Char && ((Char) 来源).buff(Kinetic.KineticTracker.class) != null){
				float dmgToAdd = 0;
				//hitting an ally can spend conserved dmg, but not build it
				if (HP < 0 && alignment != ((Char) 来源).alignment){
					dmgToAdd = -HP;
					dmgToAdd -= ((Char)来源).buff(Kinetic.KineticTracker.class).conservedDamage;
					dmgToAdd = dmgToAdd * Weapon.Enchantment.genericProcChanceMultiplier((Char)来源);

				}
				if (dmgToAdd > 0) {
					Buff.affect((Char)来源,Kinetic.ConservedDamage.class).setBonus(dmgToAdd);
				} else if (((Char) 来源).buff(Kinetic.ConservedDamage.class) != null){
					((Char) 来源).buff(Kinetic.ConservedDamage.class).detach();
				}
				((Char)来源).buff(Kinetic.KineticTracker.class).detach();
			}

		
		if (sprite != null) {
			//defaults to normal damage icon if no other ones apply
			int  icon = FloatingText.物理伤害;
//			if (NO_ARMOR_PHYSICAL_SOURCES.contains(来源.getClass())) icon = FloatingText.PHYS_DMG_NO_BLOCK;
			if (元素类型.RESISTS.contains(来源.getClass())) icon = FloatingText.魔法伤害;
//			if (来源 instanceof 镐子) icon = FloatingText.PICK_DMG;

			//special case for sniper when using ranged attacks
//			if (来源==Dungeon.hero
//				&& Dungeon.hero.subClass == HeroSubClass.狙击手){
//				icon = FloatingText.PHYS_DMG_NO_BLOCK;
//			}

			//special case for monk using unarmed abilities
//			if (来源==Dungeon.hero
//				&& Dungeon.hero.buff(MonkEnergy.MonkAbility.UnarmedAbilityTracker.class) != null){
//				icon = FloatingText.PHYS_DMG_NO_BLOCK;
//			}

			if (来源 instanceof Hunger) icon = FloatingText.饥饿伤害;
			if (来源 instanceof Burning||元素类型.火焰.contains(来源)) icon = FloatingText.火焰伤害;
			if (来源 instanceof 灵焰) icon = FloatingText.灵焰伤害;
			if (来源 instanceof 火毒) icon = FloatingText.火毒伤害;
			if (元素类型.电.contains(来源)) icon = FloatingText.电伤害;
			if (元素类型.冰霜.contains(来源)) icon = FloatingText.冰伤害;
			if (元素类型.水.contains(来源)) icon = FloatingText.水伤害;
			if (来源 instanceof Bleeding) icon = FloatingText.流血伤害;

			if (来源 instanceof ToxicGas) icon = FloatingText.TOXIC;
			if (来源 instanceof Corrosion) icon = FloatingText.CORROSION;
			if (来源 instanceof Poison) icon = FloatingText.POISON;
			if (来源 instanceof Ooze) icon = FloatingText.OOZE;
			if (来源 instanceof Viscosity.DeferedDamage) icon = FloatingText.DEFERRED;

			if (来源 instanceof Corruption) icon = FloatingText.CORRUPTION;
//			if (来源 instanceof GeyserTrap||来源 instanceof StormCloud) icon = FloatingText.WATER;
//			if (来源 instanceof Electricity) icon = FloatingText.SHOCKING;
//			if (来源 instanceof AscensionChallenge) icon = FloatingText.AMULET;

//			if ((icon == FloatingText.PHYS_DMG || icon == FloatingText.PHYS_DMG_NO_BLOCK) && hitMissIcon != -1){
//				if (icon == FloatingText.PHYS_DMG_NO_BLOCK)
//					hitMissIcon += 18; //extra row
//				icon = hitMissIcon;
//			}
//			hitMissIcon = -1;
			if((dmg + shielded>HT(SPDSettings.数值显示()*0.025f)))//伤害显示
			{
				if (元素类型.RESISTS.contains(来源.getClass()))
				sprite.showStatusWithIcon(CharSprite.蓝色,kw2(dmg+shielded),icon);
//				else if(来源 instanceof 燃烧||来源 instanceof Corrosion)
//					sprite.showStatusWithIcon(CharSprite.警告橙,dmg+shielded,icon);
//				else if (来源 instanceof Chill||来源 instanceof Frost||来源 instanceof GeyserTrap)
//					sprite.showStatusWithIcon(CharSprite.蓝色,dmg+shielded,icon);
//				else if (来源 instanceof ToxicGas||来源 instanceof Poison||来源 instanceof Hunger)
//					sprite.showStatusWithIcon(CharSprite.增强绿,dmg+shielded,icon);
//				else if (来源 instanceof Electricity)
//					sprite.showStatusWithIcon(CharSprite.中性黄,dmg+shielded,icon);
//				else if (来源 instanceof Ooze||来源 instanceof Corruption)
//					sprite.showStatusWithIcon(CharSprite.黑色,dmg+shielded,icon);
//				else if (来源 instanceof StormCloud)
//					sprite.showStatusWithIcon(CharSprite.默认白,dmg+shielded,icon);
//				else if (来源 instanceof 流血)
//					sprite.showStatusWithIcon(CharSprite.削弱红,dmg+shielded,icon);
				else {
					sprite.showStatusWithIcon(CharSprite.削弱红,kw2(dmg+shielded),icon);//物理
				}
			}
		}

		if (HP<0) {
			HP= 0;
			护甲=0;
		}

		if (!isAlive()) {
			die(来源);
		}
	}

	//these are misc. sources of physical damage which do not apply armor, they get a different icon
	private static HashSet<Class> NO_ARMOR_PHYSICAL_SOURCES = new HashSet<>();
	{
		NO_ARMOR_PHYSICAL_SOURCES.add(CrystalSpire.SpireSpike.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(GnollGeomancer.Boulder.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(GnollGeomancer.GnollRockFall.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(GnollRockfallTrap.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(DwarfKing.KingDamager.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(DwarfKing.Summoning.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(LifeLink.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(Chasm.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(WandOfBlastWave.Knockback.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(Heap.class); //damage from wraiths attempting to spawn from heaps
		NO_ARMOR_PHYSICAL_SOURCES.add(Necromancer.SummoningBlockDamage.class);
		NO_ARMOR_PHYSICAL_SOURCES.add(DriedRose.GhostHero.NoRoseDamage.class);
	}
	
	public void destroy() {
		HP = 0;
		Actor.remove( this );

		for (Char ch : Actor.chars().toArray(new Char[0])){
			if (ch.buff(Charm.class) != null && ch.buff(Charm.class).object == id()){
				ch.buff(Charm.class).detach();
			}
			if (ch.buff(Dread.class) != null && ch.buff(Dread.class).object == id()){
				ch.buff(Dread.class).detach();
			}
			if (ch.buff(Terror.class) != null && ch.buff(Terror.class).object == id()){
				ch.buff(Terror.class).detach();
			}
			if (ch.buff(SnipersMark.class) != null && ch.buff(SnipersMark.class).object == id()){
				ch.buff(SnipersMark.class).detach();
			}
			
		}
	}
	
	public void die(Object 来源) {
		destroy();

		if(首次死亡)
		首次死亡=false;

		if (来源!=Chasm.class) {

			if(来源 instanceof 尘遁) sprite.速度die();
			else sprite.die();

			if (!flying && Dungeon.level != null && sprite instanceof MobSprite && Dungeon.level.map[pos] == Terrain.CHASM){
				((MobSprite) sprite).fall();
			}
			if(来源 instanceof Bee bee){
				if(Dungeon.hero.hasTalent(Talent.蜂蛊技术)){
					bee.level+=Dungeon.hero.pointsInTalent(Talent.蜂蛊技术);
					bee.spawn(bee.level);
				}

				if(Dungeon.hero.subClass(HeroSubClass.养殖专家)&&Dungeon.hero.职业精通())
					bee.回血(bee.HT);
			}
		}
	}

	public boolean isAlive() {
		return HP>0;
	}

	public boolean isActive() {
		return isAlive();
	}
	
	public void spendConstant() {
		spendConstant(1);
	}
	@Override
	public void spendConstant(float time) {
		TimekeepersHourglass.timeFreeze freeze = buff(TimekeepersHourglass.timeFreeze.class);
		if (freeze != null) {
			freeze.processTime(time);
			return;
		}

		Swiftthistle.TimeBubble bubble = buff(Swiftthistle.TimeBubble.class);
		if (bubble != null){
			bubble.processTime(time);
			return;
		}

		super.spendConstant(time);
	}
	
	public void spend() {
		spend(1);
	}
	
	public float attackDelay() {
		float delay =attackdelay;
		if(诡异)delay/=5;
		delay/=重力场球.攻速(this);
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			delay/=buff.攻速();
		}

		return delay;
	}
	
	@Override
	protected void spend( float time ) {

		float timeScale = 1f;
		if (buff( Slow.class ) != null) {
			timeScale *= 0.5f;
			//slowed and chilled do not stack
		} else if (buff( Chill.class ) != null) {
			timeScale *= buff( Chill.class ).speedFactor();
		} else if (buff( 燥热.class)!=null) {
			timeScale *= buff( 燥热.class ).speedFactor();
		}

		if(alignment==Alignment.ENEMY)
			timeScale*=冰心.speedBoost(this);

		super.spend( time / timeScale );
	}
	
	public synchronized LinkedHashSet<Buff> buffs() {
		return new LinkedHashSet<>(buffs);
	}
	
	@SuppressWarnings("unchecked")
	//returns all buffs assignable from the given buff class
	public synchronized <T extends Buff> HashSet<T> buffs( Class<T> c ) {
		HashSet<T> filtered = new HashSet<>();
		for (Buff b : buffs) {
			if (c.isInstance( b )) {
				filtered.add( (T)b );
			}
		}
		return filtered;
	}

	@SuppressWarnings("unchecked")
	//returns an instance of the specific buff class, if it exists. Not just assignable
	public synchronized  <T extends Buff> T buff( Class<T> c ) {
		for (Buff b : buffs) {
			if (b.getClass() == c) {
				return (T)b;
			}
		}
		return null;
	}
	public synchronized  <T extends FlavourBuff> T buff(Class<T> c,String name) {
		for (Buff b : buffs) {
			if (b.getClass() == c&&b.name.equals(name)) {
				return (T)b;
			}
		}
		return null;
	}
	public boolean hasbuff( Class c ,String name){
		return buff(c)!= null&&buff(c).name.equals(name);
	}
	public boolean hasbuff( Class c ){
		return buff(c)!= null;
	}
	public boolean nobuff( Class c ){
		return buff(c)== null;
	}

	public synchronized boolean isCharmedBy( Char ch ) {
		int chID = ch.id();
		for (Buff b : buffs) {
			if (b instanceof Charm && ((Charm)b).object == chID) {
				return true;
			}
		}
		return false;
	}

	public synchronized boolean add( Buff buff ) {

		if (buff(PotionOfCleansing.Cleanse.class) != null) { //cleansing buff
			if (buff.type == Buff.buffType.NEGATIVE
					&& !(buff instanceof AllyBuff)
					&& !(buff instanceof LostInventory)){
				return false;
			}
		}

		if (sprite != null && buff(Challenge.SpectatorFreeze.class) != null){
			return false; //can't add buffs while frozen and game is loaded
		}

		buffs.add( buff );
		if (Actor.chars().contains(this)) Actor.add( buff );

		if (sprite != null && sprite.alive && buff.announced) {
			switch (buff.type) {
				case POSITIVE:
					sprite.showStatus(CharSprite.增强绿,Messages.titleCase(buff.name()));
					break;
				case NEGATIVE:
					吞噬灵魂(this);
					sprite.showStatus(CharSprite.警告橙,Messages.titleCase(buff.name()));
					break;
				case NEUTRAL:
				default:
					sprite.showStatus(CharSprite.中性黄,Messages.titleCase(buff.name()));
					break;
			}
		}

		return true;

	}

	public static void 吞噬灵魂(Char target){
		if(target instanceof Hero){

		}else{
			if(target.alignment==Char.Alignment.ENEMY){
				if(Dungeon.符文("吞噬灵魂")){
					Dungeon.hero.生命成长+=3;
				}
			}
		}
	}
	public synchronized boolean remove( Buff buff ) {
		
		buffs.remove( buff );
		Actor.remove( buff );

		return true;
	}
	
	public synchronized void remove( Class<? extends Buff> buffClass ) {
		for (Buff buff : buffs( buffClass )) {
			remove( buff );
		}
	}
	
	@Override
	protected synchronized void onRemove() {
		//本角色从调度移除时，若 actor 线程正以它为 current 挂起（act 返回 false 等渲染线程回调），
		//必须清掉 current：否则 GameScene 的 !Actor.processing() 永远不成立、永不 notify，
		//actor 线程睡死、全局时间冻结（典型：腐化灾兵飞剑打死攻击动画中的怪，攻击回调被死亡动画顶掉）
		next();
		for (Buff buff : buffs.toArray(new Buff[buffs.size()])) {
			buff.detach();
		}
	}
	
	public synchronized void updateSpriteState() {
		for (Buff buff:buffs) {
			buff.fx( true );
		}
	}
	
	public float stealth() {
		float stealth = 0;


		return stealth;
	}

	public final void move( int step ) {
		move( step, true );
	}

	public boolean 水平移动=false;
	public boolean 垂直移动=false;

	//travelling may be false when a character is moving instantaneously, such as via teleportation
	public void move( int step, boolean travelling ) {

		if (travelling&&Dungeon.level.adjacent(step,pos)&&buff(Vertigo.class)!=null) {
			sprite.interruptMotion();
			int newPos = pos + PathFinder.NEIGHBOURS8[Random.Int(8)];
			if (!(Dungeon.level.passable[newPos] || Dungeon.level.avoid[newPos])
					|| (properties().contains(Property.LARGE)&&!Dungeon.level.openSpace[newPos])
					|| Actor.findChar( newPos ) != null)
				return;
			else {
				sprite.move(pos, newPos);
				step = newPos;
			}
			step = newPos;
		}

		if (Dungeon.level.map[pos] == Terrain.OPEN_DOOR) {
			Door.leave( pos );
		}

		水平移动=水平移动(step);
		垂直移动=垂直移动(step);

		if (travelling){
			previousPos = pos;
		} else {
			previousPos = -1;
		}

		pos = step;
		
		if (this != Dungeon.hero) {
			//贴图显示
			sprite.visible = sprite.visibleOutOfFFOV || Dungeon.level.heroFOV[pos];
		}
		
		Dungeon.level.occupyCell(this );
	}
	public boolean 水平移动(int step){

		for(int n: PathFinder.水平32){
			if(pos+n==step)return true;
		}
		return false;
	}
	public boolean 垂直移动(int step){

		for(int n: PathFinder.垂直32){
			if(pos+n==step)return true;
		}
		return false;
	}

	public boolean NEIGHBOURS8(int pos2){
		return distance(pos2)<=1;
	}
	public boolean NEIGHBOURS8(Char c){//adjacent
		return Dungeon.level.adjacent(pos,c.pos);
	}
	public boolean 近战( Char other ) {
		return Dungeon.level.distance(pos,other.pos)<=2;
	}
	public boolean 近战( int target ) {
		return Dungeon.level.distance(pos,target)<=2;
	}
	public boolean 远程( Char other ) {
		return Dungeon.level.distance(pos,other.pos)>2;
	}
	public boolean 远程( int target ) {
		return Dungeon.level.distance(pos,target)>2;
	}
	public boolean 狙击( Char other ) {
		return Dungeon.level.distance(pos,other.pos)>7;
	}
	public boolean 狙击( int target ) {
		return Dungeon.level.distance(pos,target)>7;
	}
	public int distance(Char other) {//distance
		return Dungeon.level.distance(pos,other.pos);
	}
	public int distance(int target) {
		return Dungeon.level.distance(pos,target);
	}
	public boolean[] modifyPassable( boolean[] passable){
		//do nothing by default, but some chars can pass over terrain that others can't
		return passable;
	}
	
	public void onMotionComplete() {
		//Does nothing by default
		//The main actor thread already accounts for motion,
		// so calling next() here isn't necessary (see Actor.process)
	}
	
	public void onAttackComplete() {
		next();
	}
	
	public void onOperateComplete() {
		next();
	}

	protected final HashSet<Class> 抗性表= new HashSet<>();

	//returns percent effectiveness after resistances
	//TODO currently resistances reduce effectiveness by a static 50%, and do not stack.
	public float 抗性计算(Class effect){
		HashSet<Class> 抗性x= new HashSet<>(抗性表);
		for (Property p : properties()){
			抗性x.addAll(p.抗性());
		}
		for (Buff b : buffs()){
			抗性x.addAll(b.抗性表());
		}
		float result = 1f;
		for (Class c : 抗性x){
			if (c.isAssignableFrom(effect)){
				result /=2f;
			}
		}
		return result*RingOfElements.抗性(this,effect);
	}

	protected final HashSet<Class> 害怕表= new HashSet<>();
		public float 害怕计算(Class effect){
		float result = 1f;
		HashSet<Class> 害怕x = new HashSet<>(害怕表);

		for (Property p : properties()){
			害怕x.addAll(p.害怕());
		}
			for (Buff b : buffs()){
				害怕x.addAll(b.害怕表());
			}
		for (Class c : 害怕x){
			if (c.isAssignableFrom(effect)){
				result *= 2;
			}
		}
		return result*RingOfElements.害怕(this,effect);
	}
	protected final HashSet<Class> 克制表= new HashSet<>();
		public float 克制计算(Class effect){
		float result = 1f;
		HashSet<Class> 克制x = new HashSet<>(克制表);

		for (Property p : properties()){
			克制x.addAll(p.克制());
		}
			for (Buff b : buffs()){
				克制x.addAll(b.克制表());
			}
		for (Class c : 克制x){
			if (c.isAssignableFrom(effect)){
				result *= 4;
			}
		}
		return result;
	}

	protected final HashSet<Class> immunities= new HashSet<>();
	
	public boolean isImmune(Class effect ){
		HashSet<Class> immunes = new HashSet<>(immunities);
		for (Property p : properties()){
			immunes.addAll(p.immunities());
		}
		for (Buff b : buffs()){
			immunes.addAll(b.immunities());
		}
		
		for (Class c : immunes){
			if (c.isAssignableFrom(effect)){
				return true;
			}
		}
		return false;
	}

	//similar to isImmune, but only factors in damage.
	//Is used in AI decision-making
	public boolean isInvulnerable( Class effect ){
		return buff(Challenge.SpectatorFreeze.class) != null || buff(Invulnerability.class) != null;
	}

	public HashSet<Property> properties= new HashSet<>();

	public HashSet<Property> properties() {
		HashSet<Property> props = new HashSet<>(properties);
		//TODO any more of these and we should make it a property of the buff, like with resistances/immunities
		if (buff(ChampionEnemy.Giant.class) != null) {
			props.add(Property.LARGE);
		}
		return props;
	}
	public enum Property{
		BOSS ( 元素类型.老鬼),
		MINIBOSS (元素类型.小老鬼),
		老鬼傀儡,
		傀儡,
		活尸(),
		灵魂(null,元素类型.无机免疫,null,元素类型.雷光),
		UNDEAD(),
		DEMONIC(null,null,null,元素类型.光),
		昆虫(null,null,null,元素类型.雷火),

		动物(null,null,元素类型.血肉害怕),
		树妖(null,null,null,元素类型.雷火),
		海妖( null,null,null,元素类型.毒电),

		INORGANIC ( null,元素类型.无机免疫),
		FIERY (null,元素类型.火焰,null,元素类型.冰霜),
		ICY (null,元素类型.冰霜,null,元素类型.火焰),
		ACIDIC (null,元素类型.毒,null,元素类型.火焰),
		//ELECTRIC
		电(null,元素类型.电),
		LARGE,
		穴居(null,null,null,new HashSet<Class>(Arrays.asList(Pickaxe.class,
															 钻石镐.class))),
		IMMOVABLE ( null,元素类型.不能移动),//免疫AI状态减益或晕眩减速
		//A character that is functionally an interactable object or piece of scenery
		// (or a mimic that is effectively pretending to be one with the help of a mimic tooth)
		OBJECT,
		STATIC( null,元素类型.静态),
		机械(null,元素类型.电),
		;

		private HashSet<Class> 抗性;
		private HashSet<Class> immunities;
		private HashSet<Class> 害怕;
		private HashSet<Class> 克制;

		Property(){
			this(null,null,null,null);
		}
		
		Property(HashSet<Class> immunities){
			this(null,immunities,null,null);
		}
		Property(HashSet<Class> 抗性,HashSet<Class> immunities){
			this(抗性,immunities,null,null);
		}
		Property(HashSet<Class> 抗性,HashSet<Class> immunities,HashSet<Class> 害怕){
			this(抗性,immunities,害怕,null);
		}
		Property(HashSet<Class> 抗性,HashSet<Class> immunities,
				 HashSet<Class> 害怕,HashSet<Class> 克制){
			if(抗性==null)抗性=new HashSet<Class>();
			if(immunities==null)immunities=new HashSet<Class>();
			if(害怕==null)害怕=new HashSet<Class>();
			if(克制==null)克制=new HashSet<Class>();

			this.抗性=抗性;
			this.immunities=immunities;
			this.害怕=害怕;
			this.克制=克制;
		}
		
		public HashSet<Class> 抗性(){
			return new HashSet<>(抗性);
		}
		
		public HashSet<Class> immunities(){
			return new HashSet<>(immunities);
		}
		public HashSet<Class> 害怕(){
			return new HashSet<>(害怕);
		}
		public HashSet<Class> 克制(){
			return new HashSet<>(克制);
		}
	}

	public static boolean hasProp( Char ch, Property p){
		return (ch != null && ch.properties().contains(p));
	}
	public float 生命力(){
		return (float)Math.sqrt(HT);
	}
	public float 生命力(float x){
		return 生命力()*x;
	}
	public void 护甲(float x){
		if(sprite!=null){
			if(x>最大护甲(SPDSettings.数值显示()*0.02f))
				sprite.showStatusWithIcon(CharSprite.增强绿,kw2(x),FloatingText.护盾护甲数值);

			if(x<-最大护甲(SPDSettings.数值显示()*0.02f))
				sprite.showStatusWithIcon(CharSprite.削弱红,kw2(x),FloatingText.护盾护甲数值);
		}
		护甲=Math.min(Math.max(护甲+x,0),最大护甲);
	}
	public float 最大护甲(float x){
		return 最大护甲*x;
	}
	public void 回百分比护甲(float x){
		护甲(最大护甲*x);
	}

	public float 护甲伤害(float dmg){
		if(dmg>0&&护甲>0){
			if (护甲<=最大护甲(0.5f)&&!Document.ADVENTURERS_GUIDE.isPageRead(Document.护甲)){
				GameScene.flashForDocument(Document.ADVENTURERS_GUIDE,Document.护甲);
			}
			//记录扣盾前的护甲值，用"实际扣除量"结算：Hero重写的护甲(x)内有硬肤等减免乘区，
			//若按名义dmg结算会导致伤害凭空消失（护甲成了无限盾）
			float pre护甲=护甲;
			if(护甲>=dmg){
				护甲(-dmg);
				dmg-=Math.min(pre护甲-护甲,dmg);
			}else{
				dmg-=护甲;
				护甲=0;
			}
		}
		if(dmg<0)dmg=0;
		return dmg;
	}
	public float 回满护甲(){
		护甲(最大护甲);
		return 最大护甲;
	}
	public float 护甲恢复(){
		float 护甲恢复=0;
		return 1/150f*护甲恢复;
	}
	public float 更新护甲(){
		float 最大护甲=HT(0.25f);

		this.最大护甲=最大护甲;
		return 最大护甲;
	}
	public float 已损失护甲(){
		return 最大护甲-护甲;
	}
	public float 已损失护甲(float x){
		return 已损失护甲()*x;
	}
	public float 根据已损失护甲(){
		return 已损失护甲()/最大护甲;
	}
	public float 已损失生命(){
		return HT-HP;
	}
	public float 根据生命(){
		return HP/HT;
	}
	public float 根据护甲(){
		return 护甲/最大护甲;
	}
	public float 根据已损失生命(){
		return 已损失生命()/HT;
	}
	public float 已损失生命(float x){
		return 已损失生命()*x;
	}
	public float 生命(float x){
		return HP*x;
	}
	public float HT(float x){
		return HT*x;
	}
	public boolean 大残(){
		return HP/HT<0.15f;
	}
	public boolean 残血(){
		return HP/HT<0.4f;
	}
	public boolean 半血(){
		return !残血()&&!康血();
	}
	public boolean 半血以上(){
		return HP/HT>0.5f;
	}
	public boolean 半血以下(){
		return HP/HT<0.5f;
	}
	public boolean 康血(){
		return HP/HT>0.6f;
	}
	public boolean 满血(){
		return HP==HT;
	}
	public float 回满血(){
		回血(HT);
		return HT;
	}
	public void 回百分比血(float x){
		回血(HT(x));
	}
	public void 回已损失血(float x){
		回血(已损失生命(x));
	}
	public float 治疗护盾(){
		return 1;
	}
	public float 叠钢(){
		Dungeon.叠钢+=0.12f*0.06f;

		if(老鬼()||小老鬼()){

		}else{
			if(this instanceof Hero hero)hero.生命成长+=HT(0.12f*0.06f);
//			GLog.i(Dungeon.叠钢+"");
			HT*=1+Dungeon.叠钢;
			回血(HT(0.12f*0.06f));
		}
		return HT(0.12f);
	}
	public void 回血(float x){
		x*=治疗护盾();

		if(x>0){
			HP=Math.min(HP+x,HT);

			if(sprite!=null)
			if (pos!=-1&&Dungeon.level!=null&&Dungeon.level.heroFOV[pos]){
				if(x>HT(SPDSettings.数值显示()*0.02f)&&sprite!=null&&sprite.visible&&x>=25&&!Dungeon.更改玩法(更改玩法.塔防地牢)){
					sprite.showStatusWithIcon(CharSprite.增强绿,kw2(x),FloatingText.回血数值);
					sprite.emitter().burst(Speck.factory(Speck.HEALING),Math.min(6,x/25));
				}
			}

		}else if(x<0){
			damage(x);
		}
	}

	public float 物理受伤(float damage,Object scr){
		damage-=Random.NormalFloat(最小防御(),drRoll());

		if(scr instanceof Char c)
		damage=防御时(c,damage);

		damage=护甲伤害(damage);

		if(damage<0)damage=0;

		damage(damage,scr);

		return damage;
	}
	public int 视野范围(){
		int x=viewDistance;
		return x;
	}

	public boolean 孤立无援(){

		int 敌人=0;
		for(int n: PathFinder.NEIGHBOURS8){
			Char c=Actor.findChar(pos+n);
			if(c!=null&&c.alignment!=Alignment.ALLY){
				敌人++;
			}
		}
		if(敌人==0)return true;return false;

	}
	public boolean 在上边(int pos2){
		if(Dungeon.level==null)return false;
		else
			return pos2==上边(pos);
	}
	public boolean 在左上边(int pos2){
		if(Dungeon.level==null)return false;
		else
			return pos2==左上边(pos);
	}
	public boolean 在右上边(int pos2){
		if(Dungeon.level==null)return false;
		else
			return pos2==右上边(pos);
	}
	public boolean 在下边(int pos2){
		if(Dungeon.level==null)return false;
		else
			return pos2==下边(pos);
	}
	public boolean 在左下边(int pos2){
		if(Dungeon.level==null)return false;
		else
			return pos2==左下边(pos);
	}
	public boolean 在右下边(int pos2){
		if(Dungeon.level==null)return false;
		else
			return pos2==右下边(pos);
	}
	public boolean 在左边(int pos2){
		if(Dungeon.level==null)return false;
		else
			return pos2==左边(pos);
	}
	public boolean 在右边(int pos2){
		if(Dungeon.level==null)return false;
		else
		return pos2==右边(pos);
	}
	public int 上边(int pos2){
		return pos2-Dungeon.level.width();
	}
	public int 左上边(int pos2){
		return pos2-Dungeon.level.width()-1;
	}
	public int 右上边(int pos2){
		return pos2-Dungeon.level.width()+1;
	}
	public int 下边(int pos2){
		return pos2+Dungeon.level.width();
	}
	public int 左下边(int pos2){
		return pos2+Dungeon.level.width()-1;
	}
	public int 右下边(int pos2){
		return pos2+Dungeon.level.width()+1;
	}
	public int 左边(int pos2){
		return pos2-1;
	}
	public int 右边(int pos2){
		return pos2+1;
	}
	public int 溜冰(int pos2){
		if(在上边(pos2))pos2=上边(pos2);
		if(在左上边(pos2))pos2=左上边(pos2);
		if(在右上边(pos2))pos2=右上边(pos2);

		if(在下边(pos2))pos2=下边(pos2);
		if(在左下边(pos2))pos2=左下边(pos2);
		if(在右下边(pos2))pos2=右下边(pos2);

		if(在左边(pos2))pos2=左边(pos2);
		if(在右边(pos2))pos2=右边(pos2);
		return pos2;
	}
	public boolean 在地板(){
		if(Dungeon.level==null)return false;
		else
		return Dungeon.level.map[pos] == Terrain.EMPTY||Dungeon.level.map[pos] == Terrain.EMPTY_DECO;
	}
	public boolean 在陷阱(){
		if(Dungeon.level==null)return false;
		else
		return Dungeon.level.map[pos] == Terrain.TRAP|| Dungeon.level.map[pos] == Terrain.INACTIVE_TRAP;
	}
	public boolean 在坟墓(){
		if(Dungeon.level==null)return false;
		else{
			Heap heap = Dungeon.level.heaps.get(pos);
			if (heap != null &&(
					heap.type==Heap.Type.TOMB||
					heap.type==Heap.Type.REMAINS||
					heap.type==Heap.Type.SKELETON
					))return true;
		}
		return false;
	}
	public boolean 相邻坟墓(){
		if(Dungeon.level==null)return false;
		else{
			for(int nx: PathFinder.NEIGHBOURS8){
				Heap heap=Dungeon.level.heaps.get(pos+nx);

				if(heap!=null&&(heap.type==Heap.Type.TOMB||heap.type==Heap.Type.REMAINS||heap.type==Heap.Type.SKELETON))
					return true;
			}
		}

		return false;
	}
	public boolean 相邻装饰(){
		if(Dungeon.level==null)return false;
		else
			for(int nx: PathFinder.NEIGHBOURS8)
				if(
						Dungeon.level.map[pos+nx]==Terrain.WALL_DECO
				)return true;

		return false;
	}
	public boolean 相邻木桶(){
		if(Dungeon.level==null)return false;
		else
			for(int nx: PathFinder.NEIGHBOURS8)
				if(
						Dungeon.level.map[pos+nx]==Terrain.REGION_DECO||
						Dungeon.level.map[pos+nx]==Terrain.REGION_DECO_ALT
				)return true;

		return false;
	}

	public boolean 在水中(){
		if(Dungeon.level==null)return false;
		else
		return Dungeon.level.map[pos] == Terrain.WATER;
	}
	public boolean 大墟(){
		if(Dungeon.level==null)return false;
		else
			for(int nx: PathFinder.NEIGHBOURS8)
					if(
						Dungeon.level.map[pos+nx]==Terrain.WALL_DECO||
						Dungeon.level.map[pos+nx]==Terrain.EXIT||
						Dungeon.level.map[pos+nx]==Terrain.ENTRANCE
					)return true;

			return false;
	}
	public boolean 在草丛(){
		if(Dungeon.level==null)return false;
		else
		return Dungeon.level.map[pos] == Terrain.GRASS||
				Dungeon.level.map[pos] == Terrain.HIGH_GRASS||
				Dungeon.level.map[pos] == Terrain.FURROWED_GRASS;
	}
	public boolean 在深渊(){
		if(Dungeon.level==null)return false;
		else
		return Dungeon.level.map[pos] == Terrain.CHASM;
	}
	public boolean 在门上(){
		if(Dungeon.level==null)return false;
		else
		return Dungeon.level.map[pos] == Terrain.OPEN_DOOR;
	}
	public boolean 在狭窄(){
		int 墙 = 0;
		for (int i : PathFinder.NEIGHBOURS8) {
			if (Dungeon.level.solid[pos + i]) {
				墙 ++;
			}
		}
		if(墙>=5){
			return true;
		}
		return false;
	}
	public boolean 实体墙(int x){
		int 墙 = 0;
		for (int i : PathFinder.NEIGHBOURS8) {
			if (Dungeon.level.solid[pos + i]) {
				墙 ++;
			}
		}
		if(墙<=x){//周围4墙横穿是最好的，5包括以上都会卡
			return true;
		}
		return false;
	}
	public float 吸血(){
		float x=0;
		for (ChampionEnemy buff : buffs(ChampionEnemy.class)){
			x+=buff.吸血();
		}
		return x;
	}
	public float 全能吸血(){
		return 0;
	}

	public void 扔出(int to,Item item,Callback c){
		if(item instanceof Weapon w)w.hitSound(1);
		MissileSprite m=((MissileSprite) sprite.parent.recycle(MissileSprite.class));
		m.reset(sprite,
				to,
				item,
				c);
	}

	int flurryCount = -1;
	Actor flurryActor = null;
	public void 扔出(int to,Item item,Callback c,int 次数){
		if(item instanceof Weapon w)w.hitSound(1);

		if(flurryCount==-1)flurryCount=次数;

		MissileSprite m=((MissileSprite) sprite.parent.recycle(MissileSprite.class));
		m.reset(sprite,
				to,
				item,
				()->{
					c.call();


					flurryCount--;
					if (flurryCount > 0){
						Actor.add(new Actor() {

							{
								actPriority = MAX;
							}

							@Override
							protected boolean act() {
								flurryActor = this;
								扔出(to,item,c,flurryCount);
								Actor.remove(this);
								return false;
							}
						});
						next();
					} else {
						flurryCount = -1;
					}
					if (flurryActor != null){
						flurryActor.next();
						flurryActor = null;
					}
				}
			   );


	}

	public float 强度(){
		float 强度=Dungeon.区域()*0.1f;
		if(老鬼()||小老鬼())强度=0.5f;
		return 强度;
	}
	public boolean 防刷(){
		if(Dungeon.符文("叠角龙"))return true;
		if(老鬼())return true;
		if(老鬼傀儡())return true;
		if(小老鬼())return true;
		if(傀儡())return true;
		return false;
	}
	public boolean 恶魔(){
		if(Dungeon.符文("白骨皮肉"))return true;
		return properties().contains(Property.DEMONIC);
	}
	public boolean 亡灵(){
		if(Dungeon.符文("白骨皮肉"))return true;
		return properties().contains(Property.UNDEAD);
	}
	public boolean 恶魔亡灵(){
		return 恶魔()||亡灵();
	}
	public boolean 老鬼(){
		return properties().contains(Property.BOSS);
	}
	public boolean 豺狼(){
		if(this instanceof Brute||
		   this instanceof Gnoll||
		   this instanceof GnollExile||
		   this instanceof GnollGeomancer||
		   this instanceof GnollGuard||
		   this instanceof GnollSapper||
		   this instanceof GnollTrickster||
		   this instanceof 地狱猎犬||
		   this instanceof Shaman
		)return true;

		return false;
	}
	public boolean 老鬼傀儡(){
		return properties().contains(Property.老鬼傀儡);
	}
	public boolean 傀儡(){
		return properties().contains(Property.傀儡);
	}
	public boolean 小老鬼(){
		return properties().contains(Property.MINIBOSS);
	}
	public boolean 庞大(){
		return properties().contains(Property.LARGE);
	}
	public boolean 无机物(){
		return properties().contains(Property.INORGANIC);
	}
	public boolean 火焰(){
		return properties().contains(Property.FIERY);
	}
	public boolean 冰霜(){
		return properties().contains(Property.ICY);
	}
	public boolean 酸性(){
		return properties().contains(Property.ACIDIC);
	}
	public boolean 闪电(){
		return properties().contains(Property.电);
	}
	public boolean 低活动度生物(){
		return properties().contains(Property.STATIC);
	}
	public boolean 静物(){
		return properties().contains(Property.IMMOVABLE);
	}
	public boolean 动物(){
		return properties().contains(Property.动物);
	}
	public boolean 昆虫(){
		return properties().contains(Property.昆虫);
	}
	public boolean 树妖(){
		return properties().contains(Property.树妖);
	}
	public boolean 穴居(){
		return properties().contains(Property.穴居);
	}
	public boolean 海妖(){
		return properties().contains(Property.海妖);
	}
	public boolean 机械(){
		return properties().contains(Property.机械);
	}
	//===== 4.0.3 兼容成员 =====
	public boolean deathMarked = false;
	protected int cachedIncomingDOT = 0;

	//4.0.3 兼容：本回合将受到的持续性伤害
	public int incomingDOT(){
		return 0;
	}

}
