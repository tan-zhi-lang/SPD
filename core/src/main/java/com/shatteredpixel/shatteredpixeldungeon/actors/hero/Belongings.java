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

package com.shatteredpixel.shatteredpixeldungeon.actors.hero;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.GamesInProgress;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LostInventory;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.KindOfWeapon;
import com.shatteredpixel.shatteredpixeldungeon.items.KindofMisc;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClassArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.food.ChargrilledMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.金苹果;
import com.shatteredpixel.shatteredpixeldungeon.items.food.金萝卜;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfForce;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.装甲之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.身法之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.魔攻之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.狂妄皇冠;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.真正护符;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.技能;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.石子;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.箭矢;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.utils.游戏日志;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.高玩禁止;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class Belongings implements Iterable<Item> {

	private Hero owner;

	public Item 最高等级(){
		Item ir=null;
		int x=0;
		for (Item i : Dungeon.hero.belongings) {
			if(i.isEquipped(owner)){
				if(i.isUpgradable()){
					ir=i;
					if(i.真等级()>x){
						x=i.真等级();
						ir=i;
					}
				}
			}
		}
		return ir;
	}

	private static final Class<?>[] 不可转换表 = {
			真正护符.class,
			狂妄皇冠.class,

			金萝卜.class,
			金苹果.class,
	};

	private static boolean 不可转换( Item item ){
		for (Class<?> c : 不可转换表){
			if (c.isInstance( item )) return true;
		}
		return false;
	}

	public static Item 转换物品(Item item){
		if(不可转换(item)) {
			游戏日志.记录行为("获得",item.getClass().getSimpleName());
			return item;
		}

		Item olditem=item;
		int l=item.真等级();
		int q=item.quantity();
		if(Dungeon.高玩禁止(高玩禁止.防具禁止)&&item instanceof Armor
		   ||Dungeon.高玩禁止(高玩禁止.神器禁止)&&item instanceof Artifact
		   ||Dungeon.高玩禁止(高玩禁止.戒指禁止)&&item instanceof Ring
		   ||Dungeon.高玩禁止(高玩禁止.法杖禁止)&&item instanceof Wand
		   ||Dungeon.高玩禁止(高玩禁止.食物禁止)&&item instanceof Food
		   ||Dungeon.高玩禁止(高玩禁止.火把禁止)&&item instanceof Torch

		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof RingOfForce
		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof 装甲之戒
		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof 魔攻之戒
		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof RingOfMight
		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof 身法之戒

		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Food
		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof PotionOfStrength
		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof ScrollOfIdentify

		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Trinket
		   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Artifact
			//				   ||item instanceof Gold||item instanceof EnergyCrystal
		   ){
			do
			{
				   if(Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Food
					 ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof PotionOfStrength
					 ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof ScrollOfIdentify)
					   item=new 金萝卜();
				   else if(Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Trinket
						   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Artifact)
					   item=Generator.randomRing();
				   else item=Generator.random();

			}while(!不可转换(item)&&(Dungeon.高玩禁止(高玩禁止.防具禁止)&&item instanceof Armor
				   ||Dungeon.高玩禁止(高玩禁止.神器禁止)&&item instanceof Artifact
				   ||Dungeon.高玩禁止(高玩禁止.戒指禁止)&&item instanceof Ring
				   ||Dungeon.高玩禁止(高玩禁止.法杖禁止)&&item instanceof Wand
				   ||Dungeon.高玩禁止(高玩禁止.食物禁止)&&item instanceof Food
				   ||Dungeon.高玩禁止(高玩禁止.火把禁止)&&item instanceof Torch

				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof RingOfForce
				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof 装甲之戒
				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof 魔攻之戒
				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof RingOfMight
				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof 身法之戒

				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Food
				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof PotionOfStrength
				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof ScrollOfIdentify

				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Trinket
				   ||Dungeon.更改玩法(更改玩法.简单模式)&&item instanceof Artifact

//				   ||item instanceof Gold||item instanceof EnergyCrystal
			));
		}
		if(item instanceof MysteryMeat){

			//读档时 Dungeon.hero 尚未赋值，需判空
			if(Dungeon.hero()&&Dungeon.hero.heroClass(HeroClass.HUNTRESS))
				item=new ChargrilledMeat();
		}


		if(item!=olditem){

			游戏日志.记录行为("转换",item.getClass().getSimpleName());
			if(item.isUpgradable())
				item.level(l);
			if(item.stackable)
				item.quantity(q);
		}else{
			游戏日志.记录行为("获得",item.getClass().getSimpleName());
		}
		return item;
	}
	public void 装备升级(){
		for (Item i : Dungeon.hero.belongings) {
			if(i.isEquipped(owner)){
				if(i.isUpgradable())i.升级();
			}
		}
	}

	public void 装备升级(int x){
		for (Item i : Dungeon.hero.belongings) {
			if(i.isEquipped(owner)){
				if(i.isUpgradable())i.升级(x);
			}
		}
	}

	public static class Backpack extends Bag {
		{
			image = ItemSpriteSheet.BACKPACK;
		}
		public int capacity(){
			int cap = super.capacity();
			for (Item item : items){
				if (item instanceof Bag){
					cap++;
				}
			}
			//secondary weapons still occupy an inv. slot
			if(Dungeon.hero()){
//				if(Dungeon.hero.belongings.armor!=null) cap--;
//				if(Dungeon.hero.belongings.weapon!=null) cap--;
//				if(Dungeon.hero.belongings.幸运!=null) cap--;
//				if(Dungeon.hero.belongings.armor2!=null) cap--;
//				if(Dungeon.hero.belongings.secondWep!=null) cap--;

			}
			return cap;
		}
	}

	public Backpack backpack;
	/**

	 if(算法.概率学(33)){
	 LinkedList<Item> items = new LinkedList<>();
	 for(Item item:belongings){
	 items.add(item);
	 }
	 GLog.p("b"+items);
	 }
	 else if(算法.概率学(50)){
	 LinkedList<Item> items = new LinkedList<>();
	 for(Item item:belongings.backpack){
	 items.add(item);
	 }
	 GLog.p("bb"+items);
	 }
	 else{
	 LinkedList<Item> items = new LinkedList<>();
	 for(Item item:belongings.backpack.items){
	 items.add(item);
	 }
	 GLog.p("bbi"+items);
	 }

	 belonings所有物品包括装备
	 belonings.backpack背包物品
	 belonings.backpack.items主背包物品
	*/
	public Belongings( Hero owner ) {
		this.owner = owner;
		
		backpack = new Backpack();
		backpack.owner = owner;

	}

	public Weapon weapon = null;
	//used by the champion subclass
	public Weapon secondWep = null;
	public Armor armor = null;
	public Armor armor2 = null;
	public KindofMisc misc = null;
	public KindofMisc misc2 = null;
	public KindofMisc misc3 = null;
	public KindofMisc misc4 = null;
	public KindofMisc misc5 = null;
	public KindofMisc misc6 = null;
	public KindofMisc misc7 = null;
	public KindofMisc misc8 = null;
	public KindofMisc misc9 = null;
	public KindofMisc misc10 = null;
	public KindofMisc Lucky = null;
	//手套槽：存放是手套()为true的武器类物品
	public Weapon 主手套 = null;
	public Weapon 副手套 = null;
	public LinkedList<Item> 装备(){
		LinkedList<Item> items = new LinkedList<>();
		if(weapon1()!=null)
		items.add(weapon1());
		if(weapon2()!=null)
		items.add(weapon2());
		if(armor1()!=null)
		items.add(armor1());
		if(armor2()!=null)
		items.add(armor2());


		if(misc()!=null)
		items.add(misc());
		if(misc2()!=null)
		items.add(misc2());
		if(misc3()!=null)
		items.add(misc3());
		if(misc4()!=null)
		items.add(misc4());
		if(misc5()!=null)
		items.add(misc5());
		if(misc6()!=null)
		items.add(misc6());
		if(misc7()!=null)
		items.add(misc7());
		if(misc8()!=null)
		items.add(misc8());
		if(misc9()!=null)
		items.add(misc9());
		if(misc10()!=null)
		items.add(misc10());

		if(Lucky()!=null)
		items.add(Lucky());
		if(手套1()!=null)
		items.add(手套1());
		if(手套2()!=null)
		items.add(手套2());
		return items;
	}

	//used when thrown weapons temporary become the current weapon
	public Item thrown= null;

	//used to ensure that the duelist always uses the weapon she's using the ability of
	public Weapon abilityWeapon = null;


	//*** these accessor methods are so that worn items can be affected by various effects/debuffs
	// we still want to access the raw equipped items in cases where effects should be ignored though,
	// such as when equipping something, showing an interface, or dealing with items from a dead hero

	//normally the primary equipped weapon, but can also be a thrown weapon or an ability's weapon
	public Item 投掷物品(){
		if (thrown!=null) return thrown;
		return null;
	}

	//we cache whether belongings are lost to avoid lots of calls to hero.buff(LostInventory.class)
	private boolean lostInvent;
	public void lostInventory( boolean val ){
		lostInvent = val;
	}

	public Ring ring(){
		Item[] slots = {misc, misc2, misc3, misc4, misc5, misc6, misc7, misc8, misc9, misc10};
		for (Item i : slots){
			if (i instanceof Ring) return (Ring) i;
		}
		return null;
	}
	public Artifact artifact(){
		Item[] slots = {misc, misc2, misc3, misc4, misc5, misc6, misc7, misc8, misc9, misc10};
		for (Item i : slots){
			if (i instanceof Artifact) return (Artifact) i;
		}
		return null;
	}

	public boolean lostInventory(){
		return lostInvent;
	}

	// 4.0.3 兼容访问器（与同名字段并存）
	public Weapon weapon(){
		if (!lostInventory() || (weapon != null && weapon.keptThroughLostInventory())){
			return weapon;
		}
		return null;
	}

	public Armor armor(){
		if (!lostInventory() || (armor != null && armor.keptThroughLostInventory())){
			return armor;
		}
		return null;
	}

	public Weapon secondWep(){
		if (!lostInventory() || (secondWep != null && secondWep.keptThroughLostInventory())){
			return secondWep;
		}
		return null;
	}

	public KindOfWeapon attackingWeapon(){
		return weapon();
	}


	//取攻击范围最大的武器（主副武器比较）
	public Weapon weapon范围(){
		Weapon item =null;

		if(weapon1()!=null){
			if(weapon2()!=null){
				if(weapon2().reachFactor(Dungeon.hero)>weapon1().reachFactor(Dungeon.hero)){
					item=weapon2();
				}
			}
			item=weapon1();
		}else if(weapon2()!=null){
			item=weapon2();
		}

		return item;
	}

	//取DPS最高的武器（主副武器比较）
	public Weapon weaponDPS(){
		ArrayList<Weapon> weapons=new ArrayList<>();
		if(weapon1()!=null)weapons.add(weapon1());
		if(weapon2()!=null)weapons.add(weapon2());
		Weapon w1=null;
		float dps=0;
		for(Weapon w:weapons){
			if(w.DPS()>dps){
				w1=w;
				dps=w.DPS();
			}
		}

		return w1;
	}
	public boolean weapon12(){
		return weapon1()!=null&&weapon2()!=null;
	}
	public Weapon weapon1(){
		if (!lostInventory() || (weapon != null && weapon.keptThroughLostInventory())){
			return weapon;
		} else {
			return null;
		}
	}
	public Weapon weapon2(){
		if (!lostInventory() || (secondWep != null && secondWep.keptThroughLostInventory())){
			return secondWep;
		} else {
			return null;
		}
	}


	public Armor armorDR(){
		if (!lostInventory() ){
			//if the hero has two weapons (champion), pick the stronger one
			Armor item =null;
			if(armor1()!=null)
				item=armor1();


			if(armor1()!=null&&armor2()!=null)
				if (armor2().DR()>armor1().DR()){
					item = armor2();
				}

			if(item!=null)
				return item;
		}

		return null;
	}

	public Armor armor1(){
		if (!lostInventory() || (armor != null && armor.keptThroughLostInventory())){
			return armor;
		} else {
			return null;
		}
	}
	public boolean armor12(){
		return armor1()!=null&&armor2()!=null;
	}
	public Armor armor2(){
		if (!lostInventory() || (armor2 != null && armor2.keptThroughLostInventory())){
			return armor2;
		} else {
			return null;
		}
	}
	public KindofMisc misc(){
		if (!lostInventory() || (misc != null && misc.keptThroughLostInventory())){
			return misc;
		} else {
			return null;
		}
	}
	public KindofMisc misc2(){
		if (!lostInventory() || (misc2 != null && misc2.keptThroughLostInventory())){
			return misc2;
		} else {
			return null;
		}
	}
	public KindofMisc misc3(){
		if (!lostInventory() || (misc3 != null && misc3.keptThroughLostInventory())){
			return misc3;
		} else {
			return null;
		}
	}

	public KindofMisc misc4(){
		if (!lostInventory() || (misc4 != null && misc4.keptThroughLostInventory())){
			return misc4;
		} else {
			return null;
		}
	}

	public KindofMisc misc5(){
		if (!lostInventory() || (misc5 != null && misc5.keptThroughLostInventory())){
			return misc5;
		} else {
			return null;
		}
	}
	public KindofMisc misc6(){
		if (!lostInventory() || (misc6 != null && misc6.keptThroughLostInventory())){
			return misc6;
		} else {
			return null;
		}
	}
	public KindofMisc misc7(){
		if (!lostInventory() || (misc7 != null && misc7.keptThroughLostInventory())){
			return misc7;
		} else {
			return null;
		}
	}
	public KindofMisc misc8(){
		if (!lostInventory() || (misc8 != null && misc8.keptThroughLostInventory())){
			return misc8;
		} else {
			return null;
		}
	}

	public KindofMisc misc9(){
		if (!lostInventory() || (misc9 != null && misc9.keptThroughLostInventory())){
			return misc9;
		} else {
			return null;
		}
	}
	public KindofMisc misc10(){
		if (!lostInventory() || (misc10 != null && misc10.keptThroughLostInventory())){
			return misc10;
		} else {
			return null;
		}
	}

	public KindofMisc Lucky(){
		if (!lostInventory() || (Lucky != null && Lucky.keptThroughLostInventory())){
			return Lucky;
		} else {
			return null;
		}
	}

	public boolean 手套12(){
		return 手套1()!=null&&手套2()!=null;
	}
	public Weapon 手套1(){
		if (!lostInventory() || (主手套 != null && 主手套.keptThroughLostInventory())){
			return 主手套;
		} else {
			return null;
		}
	}
	public Weapon 手套2(){
		if (!lostInventory() || (副手套 != null && 副手套.keptThroughLostInventory())){
			return 副手套;
		} else {
			return null;
		}
	}

	// ***
	
	private static final String WEAPON		= "weapon";
	private static final String ARMOR		= "armor";
	private static final String ARMOR2		= "armor2";
	private static final String MISC       = "misc";
	private static final String MISC2       = "misc2";
	private static final String MISC3       = "misc3";
	private static final String MISC4       = "misc4";
	private static final String MISC5       = "misc5";
	private static final String MISC6       = "misc6";
	private static final String MISC7       = "misc7";
	private static final String MISC8       = "misc8";
	private static final String MISC9       = "misc9";
	private static final String MISC10      = "misc10";
	private static final String 幸运x       = "幸运";
	private static final String 主手套x     = "主手套";
	private static final String 副手套x     = "副手套";

	private static final String SECOND_WEP = "second_wep";

	public void storeInBundle( Bundle bundle ) {
		
		backpack.storeInBundle( bundle );
		
		bundle.put( WEAPON, weapon );
		bundle.put( ARMOR, armor );
		bundle.put( ARMOR2, armor2 );
		bundle.put( MISC, misc );
		bundle.put( MISC2, misc2 );
		bundle.put( MISC3, misc3 );
		bundle.put( MISC4, misc4 );
		bundle.put( MISC5, misc5 );
		bundle.put( MISC6, misc6 );
		bundle.put( MISC7, misc7 );
		bundle.put( MISC8, misc8 );
		bundle.put( MISC9, misc9 );
		bundle.put( MISC10, misc10 );
		bundle.put( 幸运x, Lucky );
		bundle.put( SECOND_WEP, secondWep );
		bundle.put( 主手套x, 主手套 );
		bundle.put( 副手套x,副手套 );
	}

	public static boolean bundleRestoring = false;
	
	public void restoreFromBundle( Bundle bundle ) {
		bundleRestoring = true;
		backpack.clear();
		backpack.restoreFromBundle( bundle );


		weapon = (Weapon) bundle.get(WEAPON);
		if (weapon1() != null)       weapon1().activate(owner);

		armor = (Armor)bundle.get( ARMOR );
		if (armor1() != null)        armor1().activate( owner );

		armor2 = (Armor)bundle.get( ARMOR2 );
		if (armor2() != null)        armor2().activate( owner );

		misc = (KindofMisc) bundle.get(MISC);
		if (misc() != null)         misc().activate( owner );


		misc2 = (KindofMisc) bundle.get(MISC2);
		if (misc2() != null)         misc2().activate( owner );


		misc3 = (KindofMisc) bundle.get(MISC3);
		if (misc3() != null)         misc3().activate( owner );

		misc4 = (KindofMisc) bundle.get(MISC4);
		if (misc4() != null)         misc4().activate( owner );

		misc5 = (KindofMisc) bundle.get(MISC5);
		if (misc5() != null)         misc5().activate( owner );

		misc6 = (KindofMisc) bundle.get(MISC6);
		if (misc6() != null)         misc6().activate( owner );

		misc7 = (KindofMisc) bundle.get(MISC7);
		if (misc7() != null)         misc7().activate( owner );

		misc8 = (KindofMisc) bundle.get(MISC8);
		if (misc8() != null)         misc8().activate( owner );

		misc9 = (KindofMisc) bundle.get(MISC9);
		if (misc9() != null)         misc9().activate( owner );

		misc10 = (KindofMisc) bundle.get(MISC10);
		if (misc10() != null)        misc10().activate( owner );
		Lucky = (KindofMisc) bundle.get(幸运x);
		if (Lucky() != null)         Lucky().activate( owner );

		secondWep = (Weapon) bundle.get(SECOND_WEP);
		if (weapon2()!=null)    weapon2().activate(owner);

		主手套 = (Weapon) bundle.get(主手套x);
		if (手套1() != null)     手套1().activate( owner );

		副手套 = (Weapon) bundle.get(副手套x);
		if (手套2() != null)     手套2().activate( owner );
		bundleRestoring = false;
	}

	public void clear(){
		backpack.clear();
		weapon = secondWep = null;
		armor = armor2 = null;
		misc = misc2 = misc3 = misc4 = misc5 = misc6 = misc7 = misc8 = misc9 = misc10 = null;
		Lucky = null;
		主手套 = 副手套 = null;
	}
	
	public static void preview( GamesInProgress.Info info, Bundle bundle ) {
		if (bundle.contains( ARMOR )){
			Armor armor = ((Armor)bundle.get( ARMOR ));
			if (armor instanceof ClassArmor||armor.专属){
				info.armorTier = 6;
				if(info.heroClass==HeroClass.灵猫||
				info.heroClass==HeroClass.鼠弟){
					info.armorTier = 1;
				}
			} else {
				info.armorTier = armor.tier();
			}
		} else {
			info.armorTier = 0;
		}
	}

	//ignores lost inventory debuff
	public ArrayList<Bag> getBags(){
		ArrayList<Bag> result = new ArrayList<>();

		result.add(backpack);

		for (Item i : this){
			if (i instanceof Bag){
				result.add((Bag)i);
			}
		}

		return result;
	}
	public boolean weapon盾(){
		boolean 是=false;
		if(weapon!=null&&weapon.盾())
			是=true;
		if(secondWep!=null&&secondWep.盾())
			是=true;
		return 是;
	}
	public boolean weapon剑(){
		boolean 是=false;
		if(weapon!=null&&weapon.剑())
			是=true;
		if(secondWep!=null&&secondWep.剑())
			是=true;
		return 是;
	}
	public boolean weapon双手(){
		boolean 是=false;
		if(weapon!=null&&weapon.双手())
			是=true;
		if(secondWep!=null&&secondWep.双手())
			是=true;
		return 是;
	}
	public boolean weapon锤(){
		boolean 是=false;
		if(weapon!=null&&weapon.锤())
			是=true;
		if(secondWep!=null&&secondWep.锤())
			是=true;
		return 是;
	}
	public boolean weapon斧(){
		boolean 是=false;
		if(weapon!=null&&weapon.斧())
			是=true;
		if(secondWep!=null&&secondWep.斧())
			是=true;
		return 是;
	}
	public boolean weapon棍(){
		boolean 是=false;
		if(weapon!=null&&weapon.棍())
			是=true;
		if(secondWep!=null&&secondWep.棍())
			是=true;
		return 是;
	}
	public boolean weapon鞭(){
		boolean 是=false;
		if(weapon!=null&&weapon.鞭())
			是=true;
		if(secondWep!=null&&secondWep.鞭())
			是=true;
		return 是;
	}
	public boolean weapon刀(){
		boolean 是=false;
		if(weapon!=null&&weapon.刀())
			是=true;
		if(secondWep!=null&&secondWep.刀())
			是=true;
		return 是;
	}
	public boolean weapon(Class itemClass){
		return itemClass.isInstance( weapon )||itemClass.isInstance( secondWep )
			||itemClass.isInstance( 主手套 )||itemClass.isInstance( 副手套 );
	}
	public boolean armorDR(Class itemClass){
		return itemClass.isInstance( armor )||itemClass.isInstance( armor2 );
	}
	public boolean hasItem(Class itemClass){
		return getItem(itemClass)!=null;
	}
	public boolean 技能(Class itemClass){

		if(hasItem(itemClass)){
			return true;
		}
		return false;
	}
	public boolean 充满技能(Class itemClass){

		if(hasItem(itemClass)&&getItem(itemClass) instanceof 技能 k){
			k.gainCharge(1);
			if(k.满充能()){
				k.wandUsed();
				return true;
			}
		}
		return false;
	}
	public int 技能等级(Class itemClass){

		if(hasItem(itemClass)){
			return getItem(itemClass).强化等级();
		}
		return 0;
	}
	@SuppressWarnings("unchecked")
	public<T extends Item> T getItem( Class<T> itemClass ) {

		boolean lostInvent = lostInventory();

		for (Item item : this) {
			if (itemClass.isInstance( item )) {
				if (!lostInvent || item.keptThroughLostInventory()) {
					return (T) item;
				}
			}
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	public<T extends Item> T get弹药( Class<T> itemClass ) {

		boolean lostInvent = lostInventory();

		for (Item item : this) {
			if(itemClass==箭矢.class||itemClass==石子.class||itemClass==Plant.Seed.class){
				if(itemClass.isInstance( item )||
				   itemClass==item.getClass().getSuperclass()){
					if (!lostInvent || item.keptThroughLostInventory()) {
						return (T) item;
					}
				}
			}else{
				if (itemClass.isInstance( item )) {
					if (!lostInvent || item.keptThroughLostInventory()) {
						return (T) item;
					}
				}
			}
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public int get弹药数量( Class itemClass ) {
		int x=0;
		boolean lostInvent = lostInventory();

		for (Item item : this) {
			if(itemClass==箭矢.class||itemClass==石子.class||itemClass==Plant.Seed.class){
				if(itemClass.isInstance( item )||
				   itemClass==item.getClass().getSuperclass()){
					if (!lostInvent || item.keptThroughLostInventory()) {
						x+=item.quantity();
					}
				}
			}else{
				if (itemClass.isInstance( item )) {
					if (!lostInvent || item.keptThroughLostInventory()) {
						x+=item.quantity();
					}
				}
			}
		}

		return x;
	}

	public<T extends Item> ArrayList<T> getAllItems( Class<T> itemClass ) {
		ArrayList<T> result = new ArrayList<>();

		boolean lostInvent = lostInventory();

		for (Item item : this) {
			if (itemClass.isInstance( item )) {
				if (!lostInvent || item.keptThroughLostInventory()) {
					result.add((T) item);
				}
			}
		}

		return result;
	}
	
	public boolean contains( Item contains ){

		boolean lostInvent = lostInventory();
		
		for (Item item : this) {
			if (contains == item) {
				if (!lostInvent || item.keptThroughLostInventory()) {
					return true;
				}
			}
		}
		
		return false;
	}
	
	public Item getSimilar( Item similar ){

		boolean lostInvent = lostInventory();
		
		for (Item item : this) {
			if (similar != item && similar.isSimilar(item)) {
				if (!lostInvent || item.keptThroughLostInventory()) {
					return item;
				}
			}
		}
		
		return null;
	}
	
	public ArrayList<Item> getAllSimilar( Item similar ){
		ArrayList<Item> result = new ArrayList<>();

		boolean lostInvent = lostInventory();
		
		for (Item item : this) {
			if (item != similar && similar.isSimilar(item)) {
				if (!lostInvent || item.keptThroughLostInventory()) {
					result.add(item);
				}
			}
		}
		
		return result;
	}

	//triggers when a run ends, so ignores lost inventory effects
	public void identify() {
		for (Item item : this) {
			item.identify(false);
		}
	}
	
	public void observe() {
		if (weapon1() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && weapon1() instanceof Weapon){
				((Weapon) weapon1()).setIDReady();
			} else {
				weapon1().identify();
				Badges.validateItemLevelAquired(weapon1());
			}
		}
		if (weapon2()!=null){
			if (ShardOfOblivion.passiveIDDisabled()&&weapon2() instanceof Weapon){
				((Weapon) weapon2()).setIDReady();
			} else {
				weapon2().identify();
				Badges.validateItemLevelAquired(weapon2());
			}
		}
		if (armorDR()!=null) {
			if (ShardOfOblivion.passiveIDDisabled()){
				armorDR().setIDReady();
			} else {
				armorDR().identify();
				Badges.validateItemLevelAquired(armorDR());
			}
		}
		if (armor2() != null) {
			if (ShardOfOblivion.passiveIDDisabled()){
				armor2().setIDReady();
			} else {
				armor2().identify();
				Badges.validateItemLevelAquired(armor2());
			}
		}
		if (misc() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc() instanceof Ring){
				((Ring) misc()).setIDReady();
			} else {
				misc().identify();
				Badges.validateItemLevelAquired(misc());
			}
		}
		if (misc2() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc2() instanceof Ring){
				((Ring) misc2()).setIDReady();
			} else {
				misc2().identify();
				Badges.validateItemLevelAquired(misc2());
			}
		}
		if (misc3() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc3() instanceof Ring){
				((Ring) misc3()).setIDReady();
			} else {
				misc3().identify();
				Badges.validateItemLevelAquired(misc3());
			}
		}
		if (misc4() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc4() instanceof Ring){
				((Ring) misc4()).setIDReady();
			} else {
				misc4().identify();
				Badges.validateItemLevelAquired(misc4());
			}
		}
		if (misc5() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc5() instanceof Ring){
				((Ring) misc5()).setIDReady();
			} else {
				misc5().identify();
				Badges.validateItemLevelAquired(misc5());
			}
		}		if (misc6() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc6() instanceof Ring){
				((Ring) misc6()).setIDReady();
			} else {
				misc6().identify();
				Badges.validateItemLevelAquired(misc6());
			}
		}
		if (misc7() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc7() instanceof Ring){
				((Ring) misc7()).setIDReady();
			} else {
				misc7().identify();
				Badges.validateItemLevelAquired(misc7());
			}
		}
		if (misc8() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc8() instanceof Ring){
				((Ring) misc8()).setIDReady();
			} else {
				misc8().identify();
				Badges.validateItemLevelAquired(misc8());
			}
		}
		if (misc9() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc9() instanceof Ring){
				((Ring) misc9()).setIDReady();
			} else {
				misc9().identify();
				Badges.validateItemLevelAquired(misc9());
			}
		}
		if (misc10() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && misc10() instanceof Ring){
				((Ring) misc10()).setIDReady();
			} else {
				misc10().identify();
				Badges.validateItemLevelAquired(misc10());
			}
		}

		if (Lucky() != null) {
			if (ShardOfOblivion.passiveIDDisabled() && Lucky() instanceof Ring){
				((Ring) Lucky()).setIDReady();
			} else {
				Lucky().identify();
				Badges.validateItemLevelAquired(Lucky());
			}
		}
		if (ShardOfOblivion.passiveIDDisabled()){
			GLog.绿(Messages.get(ShardOfOblivion.class,"identify_ready_worn"));
		}
		if (手套1() != null) {
			手套1().identify();
			Badges.validateItemLevelAquired(手套1());
		}
		if (手套2() != null) {
			手套2().identify();
			Badges.validateItemLevelAquired(手套2());
		}
		for (Item item : backpack) {
			if (item instanceof EquipableItem || item instanceof Wand) {
				item.cursedKnown = true;
			}
		}
		Item.updateQuickslot();
	}
	
	public void uncurseEquipped() {
		ScrollOfRemoveCurse.uncurse(owner,armorDR(),armor2(),
					  weapon1(),misc(),misc2(),misc3(),misc4(),misc5(),
					  Lucky(),weapon2(),
					  手套1(),手套2());
	}
	
	public Item randomUnequipped() {
		if (owner.buff(LostInventory.class) != null) return null;

		return Random.element( backpack.items );
	}
	
	public int charge( float charge ) {
		
		int count = 0;
		
		for (Wand.Charger charger : owner.buffs(Wand.Charger.class)){
			charger.gainCharge(charge);
			count++;
		}
		
		for (Weapon.Charger charger : owner.buffs(Weapon.Charger.class)){
			charger.gainCharge(charge);
			count++;
		}
		//new
//		for (Artifact.ArtifactBuff charger: owner.buffs(Artifact.ArtifactBuff.class)){
//			charger.charge(owner,charge);
//			count++;
//		}
		
		return count;
	}

	@Override
	public Iterator<Item> iterator() {
		return new ItemIterator();
	}
	
	private class ItemIterator implements Iterator<Item> {

		private int index = 0;
		//最近一次next()返回的物品所在的装备槽位，-1表示来自背包
		private int lastIndex = -1;

		private Iterator<Item> backpackIterator = backpack.iterator();

		private Item[] equipped = {weapon, armor, misc, misc2, misc3, Lucky,
				secondWep, armor2, misc4, misc5
				,misc6,misc7,misc8,misc9,misc10
				,主手套,副手套
		};
		private int backpackIndex = equipped.length;
		
		@Override
		public boolean hasNext() {
			
			for (int i=index; i < backpackIndex; i++) {
				if (equipped[i] != null) {
					return true;
				}
			}
			
			return backpackIterator.hasNext();
		}

		@Override
		public Item next() {
			
			while (index < backpackIndex) {
				Item item = equipped[index++];
				if (item != null) {
					lastIndex = index - 1;
					return item;
				}
			}

			lastIndex = -1;
			return backpackIterator.next();
		}

		@Override
		public void remove() {
			//必须清除"最近返回的槽位"：next()中的index++已把index推进到下一槽，
			//旧的switch(index)会错删下一个未读取的装备槽，导致物品被移除但字段残留
			if (lastIndex < 0) {
				backpackIterator.remove();
				return;
			}
			switch (lastIndex) {
			case 0:
				equipped[0] = weapon = null;
				break;
			case 1:
				equipped[1] = armor = null;
				break;
			case 2:
				equipped[2] = misc = null;
				break;
			case 3:
				equipped[3] = misc2 = null;
				break;
			case 4:
				equipped[4] = misc3 = null;
				break;
			case 5:
				equipped[5] = Lucky = null;
				break;
			case 6:
				equipped[6] = secondWep = null;
				break;
			case 7:
				equipped[7] = armor2 = null;
				break;
			case 8:
					equipped[8] = misc4 = null;
					break;
			case 9:
				equipped[9] = misc5 = null;
				break;
			case 10:
				equipped[10] = misc6 = null;
				break;
			case 11:
				equipped[11] = misc7 = null;
				break;
			case 12:
				equipped[12] = misc8 = null;
				break;
			case 13:
				equipped[13] = misc9 = null;
				break;
			case 14:
				equipped[14] = misc10 = null;
				break;
			case 15:
				equipped[15] = 主手套 = null;
				break;
			case 16:
				equipped[16] = 副手套 = null;
				break;
			}
		}
	}
}
