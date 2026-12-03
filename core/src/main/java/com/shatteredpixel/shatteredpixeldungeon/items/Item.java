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

package com.shatteredpixel.shatteredpixeldungeon.items;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;
import static com.shatteredpixel.shatteredpixeldungeon.算法.金额;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Degrade;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.RevealedArea;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.广告15秒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.延迟1回合掉落;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Succubus;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.红蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.绿蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.蓝蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.蜂蜜;
import com.shatteredpixel.shatteredpixeldungeon.items.food.金苹果;
import com.shatteredpixel.shatteredpixeldungeon.items.food.金萝卜;
import com.shatteredpixel.shatteredpixeldungeon.items.food.面包;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.Key;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.Brew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.Elixir;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.DarkGold;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.GooBlob;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.MetalShard;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.DwarfToken;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfForce;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Spell;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.Runestone;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Tmod;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界光源;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.丢失纹理;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.优惠卡;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.妖精粉尘;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.幸运硬币;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.暗影飞刀;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.水晶碎块;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.角斗链枷;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.重力场球;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.闪亮石;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.魔法飞刀;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.技能;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.下界合金剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.回旋之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.圣剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.妖刀村正;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.寒冰鱼剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.彩虹猫之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.投掷手套;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.无头骑士剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.日炎链刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.星云拳套;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.星怒;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.暗夜之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.末地烛剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.种子吹管;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.金币枪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.死神镰刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.海神三叉戟;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.爪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.猩红散华;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.猪鲨链球;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.疯狂斧;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.真铜短剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.种子弯刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.糖棒剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.致胜拳炮;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.英雄断剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.蘑菇长矛;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.蜜剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.蝙蝠棒;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.血荆棘;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.裂天剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.重锤;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.钻石剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.钻石镐;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.雷霆大戟把;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.骨刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.黑暗剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.龙牙锤;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.圣诞礼物;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.坠牢之星;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.奥术水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.星之果实;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.活力水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯秘卷;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.火把神的恩宠;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.生命果;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.生命水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.用品;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.神盾果;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.魔力水晶;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Firebloom;
import com.shatteredpixel.shatteredpixeldungeon.plants.Icecap;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.scenes.CellSelector;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MissileSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.InventoryPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.utils.游戏日志;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTextInput;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndUseItem;
import com.shatteredpixel.shatteredpixeldungeon.windows.应对使用;
import com.shatteredpixel.shatteredpixeldungeon.简易轻松;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.particles.Emitter;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Item implements Bundlable {

	protected static final String TXT_TO_STRING_LVL		= "%s %+d";
	protected static final String TXT_TO_STRING_X		= "%s x%d";

	public static final String AC_DROP		= "DROP";
	public static final String AC_THROW		= "THROW";
	public static final String AC_RENAME		= "RENAME";
	public static final String AC_吞噬= "吞噬";
	public static final String AC_融合= "融合";
	public static final String AC_祛邪= "祛邪";
	public static final String AC_广告双倍= "广告双倍";
	public static final String AC_荣耀升级= "荣耀升级";

	protected String defaultAction;
	public boolean usesTargeting=true;

	//TODO should these be private and accessed through methods?
	public int image = 0;
	public int maximage = -1;
	public boolean 横条右上角= false;
	public boolean 竖条右上角= false;
	//描边颜色，默认黑色（与原描边一致），每个物品可单独覆盖
	public int 描边颜色 = 0x000000;
	public int icon = -1; //used as an identifier for items with randomized images
	public String 真name = "";
	public String name = "";

	public boolean 药剂=false;
	public boolean 卷轴=false;
	public boolean 符石=false;
	public boolean 结晶=false;
	public boolean 法杖=false;
	public boolean 秘卷=false;

	public boolean stackable= false;
	public boolean 物品 = false;
	public boolean 丢过 = false;

	public boolean 无动作= false;
	public boolean 幸运装备= false;
	public boolean 不能丢扔= false;
	public boolean 价值提升 = false;
	public boolean 能量提升 = false;
	public boolean 炼金全放 = false;
	public boolean 可以空间 = true;
	protected int quantity = 1;
	public boolean dropsDownHeap = false;//?
	protected float hitSoundPitch = 1f;

	public String hitSound		= Assets.Sounds.HIT;
	public void hitSound( float pitch ){
		Sample.INSTANCE.play(hitSound, 1, pitch * hitSoundPitch);
	}
	public String item_Miss		= Assets.Sounds.MISS;
	public void MissSound( float pitch ){
		Sample.INSTANCE.play(item_Miss, 1, pitch * hitSoundPitch);
	}
	public boolean alpha = false;
	protected int level = 0;
	public float 装备能量 = 1;
	public float 金币价值 = 1;
	public float 能量价值 = 1;

	public boolean 白底色 = false;
	public boolean 黑底色 = false;
	public boolean 黄底色 = false;
	public boolean 青底色 = false;
	public boolean 紫底色 = false;
	public boolean 红底色 = false;
	public boolean 绿底色 = false;
	public boolean 蓝底色 = false;
	public boolean 橙底色 = false;
	public boolean 棕底色 = false;
	public boolean 粉底色 = false;
	public boolean 靛底色 = false;
	public boolean 彩底色 = false;

	public boolean 白底色() { return 白底色; }
	public boolean 黑底色() { return 黑底色; }
	public boolean 黄底色() { return 黄底色; }
	public boolean 青底色() { return 青底色; }
	public boolean 紫底色() { return 紫底色; }
	public boolean 红底色() { return 红底色; }
	public boolean 绿底色() { return 绿底色; }
	public boolean 蓝底色() { return 蓝底色; }
	public boolean 橙底色() { return 橙底色; }
	public boolean 棕底色() { return 棕底色; }
	public boolean 粉底色() { return 粉底色; }
	public boolean 靛底色() { return 靛底色; }
	public boolean 彩底色() { return 彩底色; }
	public boolean 白光 = false;
	public boolean 黑光 = false;
	public boolean 黄光 = false;
	public boolean 青光 = false;
	public boolean 紫光 = false;
	public boolean 红光 = false;
	public boolean 绿光 = false;
	public boolean 蓝光 = false;
	public boolean 橙光 = false;
	public boolean 棕光 = false;
	public boolean 粉光 = false;
	public boolean 靛光 = false;
	public boolean 彩光 = false;
	public boolean 血金光 = false;
	public boolean 金光 = false;
	public boolean 暗金光 = false;
	public boolean 白金光= false;
	public boolean 黑金光 = false;
	public boolean 血光 = false;

	public boolean 白光() { return 白光; }
	public boolean 黑光() { return 黑光; }
	public boolean 黄光() { return 黄光; }
	public boolean 青光() { return 青光; }
	public boolean 紫光() { return 紫光; }
	public boolean 红光() { return 红光; }
	public boolean 绿光() { return 绿光; }
	public boolean 蓝光() { return 蓝光; }
	public boolean 橙光() { return 橙光; }
	public boolean 棕光() { return 棕光; }
	public boolean 粉光() { return 粉光; }
	public boolean 靛光() { return 靛光; }
	public boolean 彩光() { return 彩光; }
	public boolean 血金光() { return 血金光; }
	public boolean 金光() { return 金光; }
	public boolean 暗金光() { return 暗金光; }
	public boolean 白金光() { return 白金光; }
	public boolean 黑金光() { return 黑金光; }
	public boolean 血光() { return 血光; }
	public boolean levelKnown = false;
	public boolean cursed=false;
	public boolean cursedKnown=false;

	// Unique items persist through revival
	public boolean Burning(){
		if(this instanceof Plant.Seed){
			if(!(this instanceof Firebloom.Seed||this instanceof Icecap.Seed))return true;

		}
		return this instanceof Scroll;
	}
	public boolean 冻坏(){
		return this instanceof Potion;
	}
	public boolean 破坏(){
		return this instanceof Scroll||this instanceof Potion||this instanceof Runestone||this instanceof Plant.Seed;
	}
	public boolean 缴械= true;
	public boolean 嬗变= true;
	public boolean 专属 = false;
	public boolean 一次性 = false;
	public boolean 消受投掷 = false;
	public boolean 首次使用= true;
	public boolean 首次拾取显示 = true;
	public boolean 首次拾取 = true;
	//放背包时经高玩禁止转换后的实际物品，仅供拾取提示展示
	public transient Item 转换结果 = null;
	public boolean 首次装备 = true;
	public boolean 房间物品 = false;
	public boolean 超级等级 = false;
	public float 速度收益 = 1;
	public float 防御收益 = 1;
	public float 魔力收益 = 1;
	public boolean 饥荒(){

		if(this instanceof 蝙蝠棒)return true;
		if(this instanceof 暗夜之剑)return true;
		if(this instanceof 蜂蜜)return true;
		if(this instanceof 红蘑菇)return true;
		if(this instanceof 蓝蘑菇)return true;
		if(this instanceof 绿蘑菇)return true;

		return false;
	}
	public boolean 星露谷物语(){

		if(this instanceof 龙牙锤)return true;
		if(this instanceof 星之果实)return true;
		if(this instanceof 圣剑)return true;
		if(this instanceof 黑暗剑)return true;
		if(this instanceof 彩虹猫之刃)return true;
		return false;
	}

	public boolean 我的世界(){
		if(this instanceof 下界合金剑)return true;
		if(this instanceof 回旋之刃)return true;
		if(this instanceof 钻石镐)return true;
		if(this instanceof 钻石剑)return true;
		if(this instanceof 末地烛剑)return true;
		if(this instanceof 海神三叉戟)return true;
		if(this instanceof 重锤)return true;

		if(this instanceof 丢失纹理)return true;
		if(this instanceof 世界光源)return true;


		if(this instanceof 面包)return true;
		if(this instanceof 金苹果)return true;
		if(this instanceof 金萝卜)return true;
		return false;
	}
	public boolean tr(){
		if(this instanceof 圣诞礼物)return true;
		if(this instanceof 生命水晶)return true;
		if(this instanceof 生命果)return true;
		if(this instanceof 坠牢之星)return true;
		if(this instanceof 魔力水晶)return true;
		if(this instanceof 奥术水晶)return true;
		if(this instanceof 活力水晶)return true;
		if(this instanceof 神盾果)return true;
		if(this instanceof 火把神的恩宠)return true;

		if(this instanceof 雷霆大戟把)return true;
		if(this instanceof 投掷手套)return true;
		if(this instanceof 猪鲨链球)return true;
		if(this instanceof 致胜拳炮)return true;
		if(this instanceof 蘑菇长矛)return true;
		if(this instanceof 金币枪)return true;
		if(this instanceof 种子吹管)return true;
		if(this instanceof 星怒)return true;
		if(this instanceof 种子弯刀)return true;
		if(this instanceof 无头骑士剑)return true;
		if(this instanceof 糖棒剑)return true;
		if(this instanceof 猩红散华)return true;

		if(this instanceof 真铜短剑)return true;
		if(this instanceof 蜜剑)return true;
		if(this instanceof 日炎链刃)return true;
		if(this instanceof 死神镰刀)return true;
		if(this instanceof 妖刀村正)return true;
		if(this instanceof 英雄断剑)return true;
		if(this instanceof 爪)return true;
		if(this instanceof 寒冰鱼剑)return true;
		if(this instanceof 星云拳套)return true;
		if(this instanceof 疯狂斧)return true;
		if(this instanceof 血荆棘)return true;
		if(this instanceof 骨刀)return true;
		if(this instanceof 裂天剑)return true;

		if(this instanceof 优惠卡)return true;
		if(this instanceof 妖精粉尘)return true;
		if(this instanceof 幸运硬币)return true;
		if(this instanceof 角斗链枷)return true;
		if(this instanceof 水晶碎块)return true;
		if(this instanceof 重力场球)return true;
		if(this instanceof 魔法飞刀)return true;
		if(this instanceof 暗影飞刀)return true;
		if(this instanceof Tmod)return true;
		if(this instanceof 闪亮石)return true;
		return false;
	}
	public Item 房间物品(){
		房间物品=true;
		return this;
	}

	// These items are preserved even if the hero's inventory is lost via unblessed ankh
	// this is largely set by the resurrection window, items can override this to always be kept
	public boolean keptThoughLostInvent = false;

	public int customNoteID = -1;
	
	public static final Comparator<Item> itemComparator = new Comparator<Item>() {
		@Override
		public int compare( Item lhs, Item rhs ) {
			return Generator.Category.order( lhs ) - Generator.Category.order( rhs );
		}
	};
	
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = new ArrayList<>();
		if(无动作){
			return new ArrayList<>();
		}
		if(!不能丢扔){
			actions.add(AC_DROP);
			actions.add(AC_THROW);
		}
		if(SPDSettings.物品命名())
		actions.add( AC_RENAME );

		if(hero.subClass(HeroSubClass.吞噬云烟)){
			if(this instanceof Bag){

			}else{
				if(this instanceof EquipableItem&&isEquipped(hero)){

				}else if(能量提升()>0||金币提升()>0)
					actions.add(AC_吞噬);
			}
		}
		if(hero.符文("装备融合")&&isUpgradable())
		actions.add(AC_融合);

		if(hero.符文("我让你诅咒")&&cursed)
		actions.add(AC_祛邪);
		if(hero.符文("广告双倍")&&stackable)
		actions.add(AC_广告双倍);
		if(hero.符文("荣耀升级")&&isUpgradable())
		actions.add(AC_荣耀升级);
		return actions;
	}

	public String actionName(String action, Hero hero){
		return Messages.get(this, "ac_" + action);
	}

	public final boolean doPickUp() {
		return doPickUp( Dungeon.hero, Dungeon.hero.pos );
	}
	public final boolean doPickUp( Hero hero ) {
		return doPickUp( hero, hero.pos );
	}

	public boolean doPickUp(Hero hero, int pos) {
		if (collect( hero.belongings.backpack )) {

			GameScene.pickUp( 转换结果 != null ? 转换结果 : this, pos );
			转换结果 = null;

			if(this instanceof Gold||this instanceof EnergyCrystal){

			}else
			Sample.INSTANCE.play( Assets.Sounds.ITEM );
			hero.spendAndNext( pickupDelay() );
			return true;
			
		} else {
			return false;
		}
	}
	public float pickupDelay(){

		if(Dungeon.hero())
			return Dungeon.hero.attackDelay();

		return 1;
	}
	public void doDrop( Hero hero ) {
		hero.spendAndNext(Dungeon.hero.attackDelay());
		int pos = hero.pos;
		Dungeon.level.drop(detachAll(hero.belongings.backpack), pos).sprite().drop(pos);
	}

	//resets an item's properties, to ensure consistency between runs
	public void reset(){
		keptThoughLostInvent = false;
	}

	public boolean keptThroughLostInventory(){
		return keptThoughLostInvent;
	}

	public void doThrow( Hero hero ) {
		if((this instanceof Weapon)&&hero.天赋概率(Talent.消受投掷,25)){
			消受投掷=true;
		}
		GameScene.selectCell(thrower);
	}

	public static final String AC_CHOOSE = "CHOOSE";

	private class 装备融合 extends WndBag.ItemSelector {

		@Override
		public String textPrompt() {
			return Messages.get(this,"prompt");
		}

		@Override
		public Class<?extends Bag> preferredBag(){
			return Belongings.Backpack.class;
		}

		@Override
		public boolean itemSelectable(Item item) {
			Item item1=Item.this;
			Item item2=item;
			boolean 选择=true;
			//need 2 items
			if (item1 == null || item2 == null) {
				选择=false;
				//both of the same type
			} else if (item1.getClass() != item2.getClass()) {
				选择=false;
				//and not the literal same item
			} else if (item1 == item2) {
				选择=false;
			}
			return 选择;
		}

		@Override
		public void onSelect(Item item) {
			if (item != null) {
				升级(item.强化等级());
				item.detach();
				Sample.INSTANCE.play(Assets.Sounds.EVOKE);
				ScrollOfUpgrade.upgrade(Dungeon.hero);
				Item.evoke( Dungeon.hero );


				Dungeon.hero.sprite.operate(Dungeon.hero.pos);
				Dungeon.hero.spend( 1f );
				Dungeon.hero.busy();

			}
		}
	}
	public void execute( Hero hero, String action ) {

		游戏日志.记录行为("使用",name()+"的"+actionName(action, hero));
		GameScene.cancel();
		curUser = hero;
		curItem = this;


		if (action.equals( AC_CHOOSE )){
			GameScene.show(new WndUseItem(null,this));
		}else if (action.equals( AC_DROP )) {

			if (hero.belongings.backpack.contains(this) || isEquipped(hero)) {
				doDrop(hero);
				丢过=true;
			}
			
		} else if (action.equals( AC_THROW )) {
			if(usesTargeting)
				InventoryPane.useTargeting();

			if (hero.belongings.backpack.contains(this) || isEquipped(hero)) {
				doThrow(hero);
				丢过=true;
			}

		}else if (action.equals(AC_祛邪)){
			ScrollOfRemoveCurse.uncurse(hero,this);
		}else if (action.equals(AC_荣耀升级)){
			Buff.affect(hero,广告15秒.class);
			升级();
		}else if (action.equals(AC_广告双倍)){
			Buff.affect(hero,广告15秒.class);
			数量改动(2);
		}else if (action.equals(AC_融合)){
			GameScene.selectItem(new 装备融合());
		}else if (action.equals(AC_吞噬)) {
			detachAll(hero.belongings.backpack);

			float x=0.0008f;
			x+=(金币提升()+1f)*quantity/8_000f;
			x+=(能量提升()+1f)*quantity/3_000f;

			x*=1+(hero.职业精通()?0.25f:0)+hero.pointsInTalent(Talent.全面吞噬,0.25f);

			hero.属性成长+=x;
		} else if (action.equals( AC_RENAME )) {
			if(this instanceof MysteryMeat m&&!m.真name.equals(""))return;

			GameScene.show(new WndTextInput("物品重命名",
											"",
											"",
											50,
											false,
											"确定",
											"取消"){
				@Override
				public void onSelect(boolean positive, String text) {
					if (positive && !text.isEmpty()){
						name=text;
					}
				}
			});

		}
	}

	//can be overridden if default action is variable
	public String defaultAction(){
		return defaultAction;
	}
	
	public void execute( Hero hero ) {
		String action = defaultAction();
		if (action != null) {
			execute(hero, defaultAction());
		}
	}
	
	protected void onThrow( int cell ) {
		if(一次性)
			return;

		if((this instanceof Weapon)&&消受投掷){
			消受投掷=false;
			return;
		}
		Heap heap = Dungeon.level.drop( this, cell );
		if (!heap.isEmpty()) {
			heap.sprite().drop( cell );
		}
	}
	
	//takes two items and merges them (if possible)
	public Item merge( Item other ){
		if (isSimilar( other )){
			quantity += other.quantity;
			other.quantity = 0;
		}
		return this;
	}

	public boolean collect(Bag container ) {
		if (quantity <= 0){
			return true;
		}
		//炼狱高玩禁用：放背包时将被禁类物品随机转换
		Item 转换后 = Belongings.转换物品(this);
		if (转换后 != this) {
			quantity = 0;
			转换结果 = 转换后;
			return 转换后.collect( container );
		}

		ArrayList<Item> items = container.items;

		if (items.contains( this )) {
			return true;
		}

		for (Item item:items) {
			if (item instanceof Bag && ((Bag)item).canHold( this )) {
				if (collect( (Bag)item )){
					return true;
				}
			}
		}

		if (!container.canHold(this)){
			return false;
		}
		
		if (stackable) {
			for (Item item:items) {
				if (isSimilar( item )) {
					item.merge( this );
					item.updateQuickslot();
					if (Dungeon.hero() && Dungeon.hero.isAlive()) {
						Badges.validateItemLevelAquired( this );
						Talent.拾取时(Dungeon.hero, item);
						if (isIdentified()) {
							Catalog.setSeen(getClass());
							Statistics.itemTypesDiscovered.add(getClass());
						}
					}
					return true;
				}
			}
		}

		if (Dungeon.hero() && Dungeon.hero.isAlive()) {
			Badges.validateItemLevelAquired( this );
			Talent.拾取时( Dungeon.hero, this );
			if (isIdentified()){
				Catalog.setSeen(getClass());
				Statistics.itemTypesDiscovered.add(getClass());
			}
		}
		if(房间物品&&首次拾取){
//			GLog.w("你拾取的该次物品，是某个房间中所需的解密。");
			Notes.CustomRecord note = Notes.findCustomRecord(getClass());
			if (note != null) {
				应对使用.显示(note.title(),note.desc());
			}
			房间物品=false;
		}
		if(Dungeon.hero()&&Dungeon.hero.sprite!=null){
			if(!isIdentified()){
				if(isUpgradable()){
					Dungeon.hero.sprite.礼物();
				}else{

					Dungeon.hero.sprite.showLost();
				}
			}
		}
		if(首次拾取)
		首次拾取=false;
		if(首次拾取显示)
		首次拾取显示 = true;
		Dungeon.quickslot.alphaItem( this ,false);
		items.add( this );
		Dungeon.quickslot.replacePlaceholder(this);
		Collections.sort( items, itemComparator );
		updateQuickslot();
		return true;

	}
	
	public final boolean collect() {
		boolean 放=collect( Dungeon.hero.belongings.backpack );
		if(!放){
			//0 楼层尚未切换时(Dungeon.level==null，如 newLevel 中发放奖励)不能 drop，强制塞入
			if(Dungeon.level!=null) Dungeon.level.drop(this,Dungeon.hero.pos);
			else if(Dungeon.hero!=null)
				Buff.affect(Dungeon.hero,延迟1回合掉落.class,1).call(()->{
					Dungeon.level.drop(this,Dungeon.hero.pos);
				});
		}
		return 放;
	}
	
	//returns a new item if the split was sucessful and there are now 2 items, otherwise null
	public Item split( int amount ){
		if (amount <= 0 || amount >= quantity()) {
			return null;
		} else {
			//pssh, who needs copy constructors?
			Item split = Reflection.newInstance(getClass());
			
			if (split == null){
				return null;
			}
			
			Bundle copy = new Bundle();
			this.storeInBundle(copy);
			split.restoreFromBundle(copy);
			split.quantity(amount);

			quantity(quantity-amount);
//			quantity -= amount;

			return split;
		}
	}

	public Item duplicate(){
		Item dupe = Reflection.newInstance(getClass());
		if (dupe == null){
			return null;
		}
		Bundle copy = new Bundle();
		this.storeInBundle(copy);
		dupe.restoreFromBundle(copy);
		return dupe;
	}

	public final Item detach(){
		return detach(Dungeon.hero.belongings.backpack);
	}
	public final Item detach( Bag container ) {
		
		if (quantity <= 0) {
			return null;
		} else{
			if(quantity==1){
				Dungeon.quickslot.alphaItem(Item.this,true);
				updateQuickslot();
				if(stackable){
					Dungeon.quickslot.convertToPlaceholder(this);
				}

				return detachAll(container);

			}else{
				Item detached=split(1);
				updateQuickslot();
				if(detached!=null)
					detached.onDetach();
				return detached;

			}
		}
	}

	public final Item detachAll(){
		return detachAll(Dungeon.hero.belongings.backpack);
	}
	public final Item detachAll( Bag container ) {

		for (Item item : container.items) {
			if (item == this) {
				container.items.remove(this);
				item.onDetach();
				container.grabItems(); //try to put more items into the bag as it now has free space
				updateQuickslot();
				return this;
			} else if (item instanceof Bag) {
				Bag bag = (Bag)item;
				if (bag.contains( this )) {
					return detachAll( bag );
				}
			}
		}

		updateQuickslot();
		return this;
	}
	
	public boolean isSimilar( Item item ) {
		return getClass() == item.getClass();
	}

	protected void onDetach(){}

	//returns the true level of the item, ignoring all modifiers aside from upgrades
	public final int 真等级(){
		if(超级等级)return 10086;
		return level;
	}

	//returns the persistant level of the item, only affected by modifiers which are persistent (e.g. curse infusion)
	public int level(){
		if(超级等级)return 10086;
		return level;
	}
	public static int 转移等级(Item 物品1给2,int 最大等级,int 当前等级){
		int 转移量=最大等级-当前等级;
		int 剩余转移=物品1给2.真等级();
		int 转移=当前等级;
		if(剩余转移<=0||转移量<=0){
			GLog.绿("无转移等级！");
			return 转移;
		}
		for(int x=1;x<=转移量;x++){
			//必须用>0：>=0会在剩余等级为0时多转移一次，导致护甲等级被扣到-1
			if(剩余转移-- > 0){
				int 改变=物品1给2.真等级()-1;
				物品1给2.level(改变);
				转移++;
			}
		}
		return 转移;
	}
	//returns the level of the item, after it may have been modified by temporary boosts/reductions
	//note that not all item properties should care about buffs/debuffs! (e.g. str requirement)
	//===== 4.0.3 英文别名 =====
	public boolean bones = false;
	public boolean unique = false;
	public int buffedLvl(){ return 强化等级(); }
	public int trueLevel(){ return level(); }

	public int 强化等级(){
		if(超级等级)return 10086;
		int x=0;
		if(Dungeon.符文("升级升级:等级"))
			if(isUpgradable())
				x+=Dungeon.hero.lvl;

		//only the hero can be affected by Degradation
		if (Dungeon.hero() && Dungeon.hero.buff( Degrade.class ) != null
			&& (isEquipped( Dungeon.hero ) || Dungeon.hero.belongings.contains( this ))) {
			return Degrade.reduceLevel(level()+x);
		} else {
			return level()+x;
		}
	}

	public Item level(int value){
		level = value;
		if(level>=算法.最大数值)level=算法.最大数值;
		updateQuickslot();

		return this;
	}

	public Item upgrade(){ return 升级(); }

	public Item 升级() {
		this.level++;

		//region 额外升级
		if(isUpgradable()){
			if (!Document.ADVENTURERS_GUIDE.isPageRead(Document.装备)){
				GameScene.flashForDocument(Document.ADVENTURERS_GUIDE,Document.装备);
			}
			if(算法.isDebug())
				this.level+=10;

			if(Dungeon.符文("衰退的堕落")){
				this.level++;
				this.level++;
				Buff.prolong(Dungeon.hero,Degrade.class,Degrade.DURATION*5);
			}
			if(Dungeon.hero()&&Dungeon.hero.种族天赋.equals("矮人")&&Random.Int(0,1)==0){
				this.level++;
			}
			if(Dungeon.符文("天材地宝")){
				this.level++;
			}
			if(Dungeon.符文("升级升级")){
				this.level+=2;
			}
			if(Dungeon.符文("升级升级卷轴:自升")){
				this.level+=Dungeon.hero.自升;
			}
			if(false){
				//升级武器、防具、法杖、戒指有概率掉级。\n\n\
				//目标等级/成功率/失败后果\n\
				//+1~+3/100%/不掉级\n\
				//+4/95%/不掉级\n\
				//+5/85%/不掉级\n\
				//+6/70%/不掉级\n\
				//+7/60%/不掉级\n\
				//+8/50%/不掉级\n\
				//+9/40%/不掉级\n\
				//+10/35%/不掉级\n\
				//+11/30%/掉到+7\n\
				//+12/25%/掉到+8\n\
				//+13/20%/掉到0\n\
				//+14/18%/掉到0\n\
				//+15/16%/掉到0\n\
				//+16/11%/掉到0\n\
				//+17及以上/10%/掉到0
				if(level>=17){
					if(算法.概率学(10)){
						this.level++;
					}else{
						this.level(0);
					}
				}
				if(level>=16){
					if(算法.概率学(11)){
						this.level++;
					}else{
						this.level(0);
					}
				}
				if(level>=15){
					if(算法.概率学(16)){
						this.level++;
					}else{
						this.level(0);
					}
				}
				if(level>=14){
					if(算法.概率学(18)){
						this.level++;
					}else{
						this.level(0);
					}
				}
				if(level>=13){
					if(算法.概率学(20)){
						this.level++;
					}else{
						this.level(0);
					}
				}
				if(level>=12){
					if(算法.概率学(25)){
						this.level++;
					}else{
						this.level(8);
					}
				}
				if(level>=11){
					if(算法.概率学(30)){
						this.level++;
					}else{
						this.level(7);
					}
				}
				if(level>=10){
					if(算法.概率学(35))
						this.level++;
				}
				if(level>=9){
					if(算法.概率学(40))
						this.level++;
				}
				if(level>=8){
					if(算法.概率学(50))
						this.level++;
				}
				if(level>=7){
					if(算法.概率学(60))
						this.level++;
				}
				if(level>=6){
					if(算法.概率学(70))
						this.level++;
				}
				if(level>=5){
					if(算法.概率学(85))
						this.level++;
				}
				if(level>=4){
					if(算法.概率学(95))
						this.level++;
				}
				if(level<=3)
					this.level++;
			}
		}
		//endregion

		if(level>=算法.最大数值)level=算法.最大数值;

		updateQuickslot();
		return this;
	}

	final public Item 升级(int n ) {
		for (int i=0; i < n; i++) {
			升级();
		}
		
		return this;
	}
	public Item 降级() {

		this.level--;

		return this;
	}

	final public Item 降级(int n ) {
		for (int i=0; i < n; i++) {
			降级();
		}
		
		return this;
	}
	
	public int visiblyUpgraded() {
		return levelKnown ? level() : 0;
	}

	public int buffedVisiblyUpgraded() {
		return levelKnown ? 强化等级() : 0;
	}
	
	public boolean visiblyCursed() {
		return cursed && cursedKnown;
	}


	public boolean isUpgradable() {

		if(this instanceof Weapon||this instanceof Armor||this instanceof Ring||this instanceof Wand){
			return true;
		}
		if(物品)
			return false;

		return true;
	}

	public boolean isIdentified() {
		if(物品||this instanceof 技能){
			return true;
		}
		return levelKnown && cursedKnown;
	}
	
	public boolean isEquipped( Hero hero ) {
		return false;
	}

	public final Item identify(){
		return identify(true);
	}

	public Item identify(boolean byHero ) {
		if(!levelKnown||!cursedKnown){
			if(byHero){
				if (Dungeon.hero()&& Dungeon.hero.isAlive()){

					Catalog.setSeen(getClass());
					Statistics.itemTypesDiscovered.add(getClass());
				}
			}

			if(Dungeon.简易轻松(简易轻松.点石成金)){
				if(isUpgradable())
					升级();
			}
			if(Dungeon.符文("鉴定的宠爱")){
				if(isUpgradable())
					升级();
			}
			if(Dungeon.hero()&&Dungeon.hero.sprite!=null&&!cursed&&level()>0)
				Dungeon.hero.sprite.微笑();



			levelKnown = true;
			cursedKnown = true;
			Notes.鉴定刷新物品类别备注(this);
			Item.updateQuickslot();
		}

		return this;
	}
	
	public void onHeroGainExp( float levelPercent, Hero hero ){
		//do nothing by default
	}
	
	public static void evoke( Hero hero ) {
		hero.sprite.emitter().burst( Speck.factory( Speck.EVOKE ), 5 );
	}

	public String title() {

		String name = name();

		if (visiblyUpgraded() != 0)
			name = Messages.format( TXT_TO_STRING_LVL, name, visiblyUpgraded()  );

		if (buffedVisiblyUpgraded()-visiblyUpgraded() > 0)
			name+="+"+(buffedVisiblyUpgraded()-visiblyUpgraded());

		if (quantity > 1)
			name = Messages.format( TXT_TO_STRING_X, name, quantity );

		return name;

	}
	
	public String name() {
		return trueName();
	}
	
	public final String trueName() {
		if(!name.equals("")){
			return name;
		}
		if(!真name.equals("")){
			return 真name;
		}
		return Messages.get(this, "name");
	}
	
	public int image() {
		return image;
	}
	
	public ItemSprite.Glowing glowing() {
		return null;
	}

	public ItemSprite.Glowing glowing2() {

		if(黑光()){
			return new ItemSprite.Glowing( 0x000000 );
		}
		if(白光()){
			return new ItemSprite.Glowing( 0xFFFFFF );
		}
		if(黄光()){
			return new ItemSprite.Glowing( 0xFFFF00 );
		}
		if(红光()){
			return new ItemSprite.Glowing( 0x660022 );
		}
		if(绿光()){
			return new ItemSprite.Glowing( 0x448822 );
		}

		if(蓝光()){
			return new ItemSprite.Glowing( 0x0000FF );
		}
		if(紫光()){
			return new ItemSprite.Glowing( 0x8844CC );
		}
		if(青光()){
			return new ItemSprite.Glowing( 0x88EEFF );
		}
		if(橙光()){
			return new ItemSprite.Glowing( 0xFF4400 );
		}
		if(棕光()){
			return new ItemSprite.Glowing( 0x663300 );
		}
		if(粉光()){
			return new ItemSprite.Glowing( 0xFF4488 );
		}
		if(靛光()){
			return new ItemSprite.Glowing( 0x2c0d49 );
		}

		return null;
	}

	public Emitter emitter() { return null; }

	public int 金币提升(){
		int x=value();
		if(专属)x*=1.25f;
		return Math.round((价值提升?x*1.25f:x)*金币价值/金额);
	}
	public int 能量提升(){
		int x=energyVal();
		if(能量提升)x*=1.33f;
		if(专属)x*=1.25f;
		if(this instanceof Weapon||this instanceof Armor
		   ||this instanceof Ring||this instanceof Wand||
		   this instanceof Artifact){
			return Math.round(x*能量价值/金币价值);
		}
		return Math.round(x*能量价值);
	}

	//物品窗口元信息：使用备注+代码名+金币/能量价值+物品分类（独立于info()显示）
	public String 详细信息() {
		String n="";
		if (Dungeon.hero()) {
			Notes.CustomRecord note = Notes.findCustomRecord(customNoteID);
			if (note != null) {
					//使用技巧没鉴定不显示
					//we swap underscore(0x5F) with low macron(0x2CD) here to avoid highlighting in the item window
					n+=Messages.get(this,"custom_note",note.title().replace('_','ˍ'),
									note.desc().replace('_','ˍ'))+"\n\n";
			} else {
				note=Notes.findCustomRecord(getClass());
				if(note!=null){
					//使用技巧没鉴定不显示
					//we swap underscore(0x5F) with low macron(0x2CD) here to avoid highlighting in the item window
					if(isIdentified())
					n+=Messages.get(this,"custom_note_type",note.title().replace('_','ˍ'),
									note.desc().replace('_','ˍ'))+"\n\n";
				}
			}
		}



		String s="";
		if(isIdentified()){
			String 真代码名=this.getClass().getSimpleName();
			if(this instanceof Plant.Seed)
				真代码名=this.getClass().getName().replaceAll("com.shatteredpixel.shatteredpixeldungeon.plants.","").replaceAll("\\$Seed","");
			s="\n代码名:"+真代码名;
			s+="\n";
		}
		if(isIdentified()){
			if(value()>0){
			s+="_"+"金币价值:"+(value()>0?
									   金币提升()+"(出售价)/"+Shopkeeper.sellPrice(this)+"购入价":
									   "无价")+"_";
			}
			if(energyVal()>0){
				s+="\n@@能量价值:"+(energyVal()>0?
										   ""+能量提升():
										   "无价")+"@@";
			}
			s+="\n";
		}
		s+="物品类型:物品";
		if(this instanceof Bag){
			s+="、"+"背包";
		}
		if(this instanceof Bomb){
			s+="、"+"炸弹";
		}
		if(this instanceof Food){
			s+="、"+"食物";
		}
		if(this instanceof Key){
			s+="、"+"钥匙";
		}
		if(this instanceof Trinket){
			s+="、"+"禁忌物";
		}
		if(this instanceof Potion||药剂){
			s+="、"+"药剂";
		}
		if(this instanceof Plant.Seed){
			s+="、"+"种子";
		}
		if(this instanceof Elixir){
			s+="、"+"秘药";
		}
		if(this instanceof Brew){
			s+="、"+"魔药";
		}
		if(this instanceof ExoticPotion){
			s+="、"+"合剂";
		}
		if(this instanceof Scroll||卷轴){
			s+="、"+"卷轴";
		}
		if(this instanceof Spell||结晶){
			s+="、"+"结晶";
		}
		if(this instanceof ExoticScroll||秘卷){
			s+="、"+"秘卷";
		}
		if(this instanceof Runestone||符石){
			s+="、"+"符石";
		}

		boolean 消耗=false;
		{
			if(this instanceof Bomb){
				消耗=true;
			}
			if(this instanceof Food){
				消耗=true;
			}
			if(this instanceof Potion){
				消耗=true;
			}
			if(this instanceof Plant.Seed){
				消耗=true;
			}
			if(this instanceof Scroll){
				消耗=true;
			}
			if(this instanceof Spell){
				消耗=true;
			}
			if(this instanceof Runestone){
				消耗=true;
			}
			if(this instanceof 用品){
				消耗=true;
			}
		}

		if(消耗){
			s+="、"+"用品";
		}
		if(this instanceof EquipableItem){
			s+="、"+"装备";
		}
		if(this instanceof Weapon w){
			s+="/";
			if(w.双手())s+="双手 ";
			else s+="双持 ";

			if(w.tr())s+="泰拉瑞亚";
			if(w.我的世界())s+="我的世界";
			if(w.星露谷物语())s+="星露谷物语";
			if(w.饥荒())s+="饥荒";

			if(w.幻影忍者())s+="乐高幻影忍者";
			if(w.复仇者联盟())s+="复仇者联盟";
			if(w.拳套())s+="拳套";
			if(w.钝器())s+="钝器";
			if(w.匕首())s+="匕首";
			if(w.短剑())s+="短剑";
			if(w.HeavyBoomerang())s+="回旋镖";
			if(w.盾())s+="盾";
			if(w.剑())s+="剑";
			if(w.Greatsword())s+="巨剑";
			if(w.刀())s+="刀";
			if(w.斧())s+="斧";
			if(w.锤())s+="锤";
			if(w.鞭())s+="鞭";
			if(w.镰())s+="镰";
			if(w.棍())s+="棍";
			if(w.镖())s+="镖";

		   s+="类武器";
		}
		if(this instanceof Armor){
			s+="、"+"防具";
		}
		if(this instanceof Artifact){
			s+="、"+"神器";
		}
		if(this instanceof Ring){
			s+="、"+"神器";
		}
		if(this instanceof Wand||法杖){
			s+="、"+"法杖";
		}
		return n+(SPDSettings.隐藏细节()?"":s);
	}
	public String 扔出信息(){
		String 扔="";
		if(!(this instanceof Weapon)&&!(this instanceof Runestone)){
			扔+="\n\n"+"扔出伤害"+kw2(最小扔出伤害())+"~"+kw2(最大扔出伤害());
		}
		return 扔;
	}
	public float 最小扔出伤害(){
		float x=RingOfForce.heromin();
		return 扔出伤害(x);
	}
	public float 最大扔出伤害(){
		float x=RingOfForce.heromax();
		return 扔出伤害(x);
	}
	public float 扔出伤害(float damage){
		if(Dungeon.hero())
			damage*=1+Dungeon.hero.pointsInTalent(Talent.点子王,0.5f);
		if(Dungeon.hero.符文("重扔"))
			damage+=Dungeon.hero.strength()/2;
		return damage;
	}

	public float 扔出伤害时(Char attacker, Char defender, float damage ) {
		if(attacker instanceof Hero hero&&defender!=null){


			if(hero.符文("王炸"))
				new Bomb().explode(defender.pos);

			if(hero.符文("这太几把黄了"))
				if(Item.this instanceof LiquidMetal){
					if(defender instanceof Succubus){
						Buff.affect(hero,Charm.class,Charm.DURATION);
						new LiquidMetal().quantity(2).collect();
					}
				}
			if(hero.hasTalent(Talent.杂物骚扰)&&defender.第x次防御==1)
				Buff.prolong(defender,Blindness.class,hero.pointsInTalent(Talent.杂物骚扰,1.5f));
		}
		return damage;
	}
	public String info() {

		return desc();
	}
	
	public String desc() {
		return Messages.get(this, "desc");
	}
	
	public int quantity() {
		return quantity;
	}
	public Item 数量1() {
		return quantity(1);
	}
	public Item 数量0() {
		return quantity(0);
	}
	public Item 数量加() {
		return quantity(quantity()+1);
	}
	public Item 数量改动(int x) {
		return quantity(quantity()+x);
	}
	public Item 数量减() {
		return quantity(quantity()-1);
	}
	public Item quantity(int value) {
		if(quantity!=1&&quantity!=0){
			if(Dungeon.系统挂来(系统挂来.无限资源)){
				boolean 消耗=false;
				if(this instanceof Bomb){
					消耗=true;
				}
				if(this instanceof Food){
					消耗=true;
				}
				if(this instanceof Potion){
					消耗=true;
				}
				if(this instanceof Plant.Seed){
					消耗=true;
				}
				if(this instanceof Scroll){
					消耗=true;
				}
				if(this instanceof Spell){
					消耗=true;
				}
				if(this instanceof Runestone){
					消耗=true;
				}
				if(this instanceof 用品){
					消耗=true;
				}
				if(this instanceof 海克斯秘卷){
					消耗=false;
				}
				if(消耗){
					value+=2;
				}
			}

			if(Dungeon.符文("无限材料"))
				if(this instanceof GooBlob||this instanceof DarkGold||
				   this instanceof MetalShard||this instanceof DwarfToken)
					value+=2;
		}
		quantity = value;
		if(!stackable&&quantity>1)quantity=1;
		if(quantity>=算法.最大数值)quantity=算法.最大数值;
		return this;
	}

	//item's value in gold coins
	public int value() {
		return 0;
	}

	//item's value in energy crystals
	public int energyVal() {
		return 0;
	}
	
	public Item virtual(){
		Item item = Reflection.newInstance(getClass());
		if (item == null) return null;
		
		item.quantity = 0;
		item.level = level;
		return item;
	}
	
	public Item random() {
		return this;
	}
	
	public String status() {
		return quantity != 1 ? Integer.toString( quantity ) : null;
	}

	public static void updateQuickslot() {
		GameScene.updateItemDisplays = true;
	}
	
	private static final String QUANTITY		= "quantity";
	private static final String LEVEL			= "level";
	private static final String LEVEL_KNOWN		= "levelKnown";
	private static final String CURSED			= "cursed";
	private static final String CURSED_KNOWN	= "cursedKnown";
	private static final String QUICKSLOT		= "quickslotpos";
	private static final String KEPT_LOST       = "kept_lost";
	private static final String CUSTOM_NOTE_ID = "custom_note_id";
	private static final String NAME = "name";
	private static final String 真NAME = "真name";
	private static final String IMAGE = "image";
	private static final String 首次使用x = "首次使用";
	private static final String 首次拾取显示x = "首次拾取显示";
	private static final String 首次拾取x = "首次拾取";
	private static final String 首次装备x = "首次装备";
	private static final String 房间物品x = "房间物品";
	private static final String 价值提升x = "价值提升";
	private static final String 能量提升x = "能量提升";
	private static final String 超级等级x = "超级等级";
	private static final String 速度收益x = "速度收益x";
	private static final String 防御收益x = "防御收益x";
	private static final String 魔力收益x = "魔力收益";
	private static final String 无动作x = "无动作";
	private static final String 幸运装备x = "幸运装备";
	private static final String 丢过x = "丢过";
	private static final String ALPHA = "alpha";

	@Override
	public void storeInBundle( Bundle bundle ) {
		bundle.put( QUANTITY, quantity );
		bundle.put( LEVEL, level);
		bundle.put( LEVEL_KNOWN, levelKnown );
		bundle.put( CURSED, cursed );
		bundle.put( CURSED_KNOWN, cursedKnown );
		bundle.put( NAME, name );
		bundle.put( 真NAME, 真name );
		bundle.put( IMAGE, image );
		bundle.put(首次使用x,首次使用);
		bundle.put( 首次拾取显示x, 首次拾取显示 );
		bundle.put( 首次拾取x, 首次拾取 );
		bundle.put( 首次装备x, 首次装备 );
		bundle.put( 房间物品x, 房间物品 );
		bundle.put( 价值提升x, 价值提升 );
		bundle.put( 能量提升x, 能量提升 );
		bundle.put( 超级等级x, 超级等级 );
		bundle.put( 速度收益x, 速度收益 );
		bundle.put( 防御收益x, 防御收益 );
		bundle.put( 魔力收益x, 魔力收益 );
		bundle.put( 无动作x, 无动作 );
		bundle.put( 幸运装备x, 幸运装备 );
		bundle.put( 丢过x, 丢过 );
		bundle.put( ALPHA, alpha );
		if (Dungeon.quickslot.contains(this)) {
			bundle.put( QUICKSLOT, Dungeon.quickslot.getSlot(this) );
		}
		bundle.put( KEPT_LOST, keptThoughLostInvent );
		if (customNoteID != -1)     bundle.put(CUSTOM_NOTE_ID, customNoteID);
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		quantity	= bundle.getInt( QUANTITY );
		levelKnown	= bundle.getBoolean( LEVEL_KNOWN );
		cursedKnown	= bundle.getBoolean( CURSED_KNOWN );
		name	= bundle.getString( NAME );
		真name	= bundle.getString( 真NAME );
		image	= bundle.getInt( IMAGE );
		首次使用= bundle.getBoolean(首次使用x);
		首次拾取显示	= bundle.getBoolean( 首次拾取显示x );
		首次拾取	= bundle.getBoolean( 首次拾取x );
		首次装备	= bundle.getBoolean( 首次装备x );
		房间物品	= bundle.getBoolean( 房间物品x );
		价值提升	= bundle.getBoolean( 价值提升x );
		能量提升	= bundle.getBoolean( 能量提升x );
		超级等级	= bundle.getBoolean( 超级等级x );
		速度收益	= bundle.getFloat( 速度收益x );
		防御收益	= bundle.getFloat( 防御收益x );
		魔力收益	= bundle.getFloat( 魔力收益x );
		无动作	= bundle.getBoolean( 无动作x );
		幸运装备	= bundle.getBoolean( 幸运装备x );
		丢过	= bundle.getBoolean( 丢过x );
		alpha	= bundle.getBoolean( ALPHA );

		level = bundle.getInt( LEVEL );
//		if (level > 0) {
//			升级( level );
//		} else if (level < 0) {
//			降级( -level );
//		}

		cursed	= bundle.getBoolean( CURSED );
		//only want to populate slots when restoring belongings
		if (Belongings.bundleRestoring) {
			if (bundle.contains(QUICKSLOT)) {
				Dungeon.quickslot.setSlot(bundle.getInt(QUICKSLOT), this);
			}
		}

		keptThoughLostInvent = bundle.getBoolean( KEPT_LOST );
		if (bundle.contains(CUSTOM_NOTE_ID))    customNoteID = bundle.getInt(CUSTOM_NOTE_ID);
	}

	public int targetingPos( Hero user, int dst ){
		return throwPos( user, dst );
	}

	public int throwPos( Hero user, int dst){
		return new Ballistica( user.pos, dst, (this instanceof Weapon w&&w.穿透回旋镖()?Ballistica.STOP_TARGET:Ballistica.PROJECTILE) ).collisionPos;
	}

	public void cast( final Hero user, final int dst ) {
		
		final int cell = throwPos( user, dst );
		user.sprite.zap( cell );
		user.busy();

		Char enemy = Actor.findChar( cell );
		if(enemy == user)enemy=null;//不能对自己
		QuickSlotButton.target(enemy);


		final float delay = castDelay(user, cell);

		if (false){//SEER_SHOT
			RevealedArea a = Buff.affect(user,RevealedArea.class,5);
			a.depth = Dungeon.depth;
			a.branch = Dungeon.branch;
			a.pos = cell;
		}
		if (enemy != null) {
			Char finalEnemy=enemy;
			((MissileSprite) user.sprite.parent.recycle(MissileSprite.class)).
					reset(user.sprite,
							enemy.sprite,
							this,
							new Callback() {
						@Override
						public void call() {
							curUser = user;
							Item i;
							if(一次性){

								i=Item.this.detach(user.belongings.backpack);
							}else if((Item.this instanceof Weapon)&&消受投掷){
								i=Item.this;
								Dungeon.quickslot.alphaItem(Item.this,false);
								updateQuickslot();
							}else{
								i=Item.this.detach(user.belongings.backpack);
							}

							if (i != null) i.onThrow(cell);

							if(!(Item.this instanceof Runestone||
								 Item.this instanceof Bomb||
								 Item.this instanceof Weapon)&&finalEnemy.isAlive()){
								user.shoot(finalEnemy,Item.this);
							}

							//给效果
							if(user.buff(Talent.LethalMomentumTracker.class)!=null){
								user.buff(Talent.LethalMomentumTracker.class).detach();
								user.next();
							}else{
								user.spendAndNext(castDelay(user, finalEnemy.pos));
							}
						}
					});
		} else {
			((MissileSprite) user.sprite.parent.recycle(MissileSprite.class)).
					reset(user.sprite,
							cell,
							this,
							new Callback() {
						@Override
						public void call() {
							curUser = user;
							Item i;
							if(一次性){
								i=Item.this.detach(user.belongings.backpack);
							}else if((Item.this instanceof Weapon)&&消受投掷){
								i=Item.this;
								Dungeon.quickslot.alphaItem(Item.this,false);
								updateQuickslot();

							}else{
								i=Item.this.detach(user.belongings.backpack);
							}

							user.spend(delay);
							MissSound(1);

							if (i != null) i.onThrow(cell);
							user.next();
						}
					});
		}


	}
	public float adjacentAccFactor(Char owner, Char target){
		float x=1;
		if (owner instanceof Hero hero){
			x+=hero.pointsInTalent(Talent.鹰眼远视,0.15f);
		}

		if (target!=null&&Dungeon.level.distance(owner.pos,target.pos)>owner.攻击范围()) {
			//抵近射击非近距离
			int 合适距离=Dungeon.level.distance(owner.pos,target.pos)-owner.攻击范围();
			if(合适距离>0){
				if(owner instanceof Hero hero&&hero.subClass(HeroSubClass.多面手)){

				}else
					x-=Math.min(0.6f,(合适距离-owner.攻击范围())*0.1f);
			}
		}

		return x;
	}
	
	public float castDelay( Char user, int cell ){
		return Dungeon.hero.attackDelay();
	}

	public static Hero curUser = null;
	public static Item curItem = null;
	public void setCurrent( Hero hero ){
		curUser = hero;
		curItem = this;
	}

	protected static CellSelector.Listener thrower = new CellSelector.Listener() {
		@Override
		public void onSelect( Integer target ) {
			if (target != null) {
				curItem.cast( curUser, target );
			}
		}
		@Override
		public String prompt() {
			return Messages.get(Item.class, "prompt");
		}
	};
}
