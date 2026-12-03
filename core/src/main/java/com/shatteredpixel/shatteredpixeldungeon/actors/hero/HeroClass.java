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

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.QuickSlot;
import com.shatteredpixel.shatteredpixeldungeon.Rankings;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.BlobImmunity;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.上楼;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.下楼;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.地牢时间;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.塔防波次;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.开局属性更新;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.每150回合回档;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.每45回合备份;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.白猫保护;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.ArmorAbility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.Challenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.ElementalStrike;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.Feint;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.huntress.SpiritHawk;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.mage.WildMagic;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.rogue.ShadowClone;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.DM0;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elemental;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Piranha;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Rat;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.RipperDemon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.RotLasher;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Wraith;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.毒气宝箱怪;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Goo;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.蟑螂;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.超级魔法绵羊;
import com.shatteredpixel.shatteredpixeldungeon.items.Ankh;
import com.shatteredpixel.shatteredpixeldungeon.items.ArcaneResin;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.TengusMask;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.勇装;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.巫服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.忍服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.战甲;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.披风;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.武服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.法袍;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.祭服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.背心;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.胸铠;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.能袍;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.训服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.道袍;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.铠甲;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.风衣;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.魔披;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HornOfPlenty;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.叛忍护额;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.四叶草法典;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.心之钢;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CloakOfShadows;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemistsToolkit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HolyTome;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.鬼帝钟;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.MagicalHolster;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.PotionBandolier;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.ScrollHolder;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.宝物袋;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.VelvetPouch;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Pasty;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfCleansing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfPurity;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLevitation;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfMindVision;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfParalyticGas;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.EscapeCrystal;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.六神之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAccuracy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPassage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfLullaby;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRecharging;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRetribution;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTerror;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMagicMapping;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMirrorImage;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界时表;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.中国国旗;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.优惠卡;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.心源芯片;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.断魂佛珠;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.本命玉佩;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.皇室佩剑;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.灵月法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.书包;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.修理扳手;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.冰门重盾;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.匕首;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.吸血刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.嗜血爪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.石子;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.早锥;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.未知武器;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Cudgel;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.AK47;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.AWM;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.M16;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.M4A1;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.MP5;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.P250;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.QBZ95;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.UZI;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.双管猎枪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.圣银十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.左轮;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.弹弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.枪98K;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.毛瑟;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.汤姆逊;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.沙鹰;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.火炮;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.炼金动力十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.霰弹枪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.灵鞭;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.白带;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.短剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.ThrowingStone;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.碧蓝巨剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.臂铠;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.血砍刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.血荆棘;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.覀虎;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.言刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Rapier;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.金玫苦无;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.铜钱剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.镜刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.镶钉手套;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.长矛;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.雪球;
import com.shatteredpixel.shatteredpixeldungeon.items.传说之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.未来空间器;
import com.shatteredpixel.shatteredpixeldungeon.items.Waterskin;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.圣诞礼物;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯移除器;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.物品生成;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.红包;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.自残绳;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Icecap;
import com.shatteredpixel.shatteredpixeldungeon.utils.Holiday;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.简易轻松;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.Set;


public enum HeroClass{
	
	WARRIOR(HeroSubClass.剑魔,HeroSubClass.先天饭桶,HeroSubClass.战斗法师,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	MAGE(HeroSubClass.冰魄剑神,HeroSubClass.大魔法师,HeroSubClass.战斗法师,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	盗贼(HeroSubClass.冥法刺客,HeroSubClass.神偷无影,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	HUNTRESS(HeroSubClass.狙击手,HeroSubClass.守望者,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	
	DUELIST(HeroSubClass.武器大师,HeroSubClass.角斗士,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	CLERIC(HeroSubClass.圣骑士,HeroSubClass.祭司,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	巫女(HeroSubClass.金刚独狼,HeroSubClass.黑魔导师,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	重武(HeroSubClass.盾之勇者,HeroSubClass.轻装步兵,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	镜魔(HeroSubClass.灵魂武者,HeroSubClass.内力武者,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	道士(HeroSubClass.死灵术士,HeroSubClass.真人,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	行僧(HeroSubClass.苦行者,HeroSubClass.符文法师,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	近卫(HeroSubClass.征服者,HeroSubClass.皇室卫兵,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	兽灵(HeroSubClass.神兽之灵,HeroSubClass.养殖专家,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	机器(HeroSubClass.机械教主,HeroSubClass.魔法灵枢,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	女忍(HeroSubClass.灵月杀手,HeroSubClass.土影,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	戒老(HeroSubClass.阿修罗,HeroSubClass.指环王,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	逐姝(HeroSubClass.灵剪刺客,HeroSubClass.圣女,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	狼卜(HeroSubClass.刑天化身,HeroSubClass.不灭战士,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	学士(HeroSubClass.幸运之子,HeroSubClass.图书管理员,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	灵猫(HeroSubClass.黑白双子,HeroSubClass.猫头鹰,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	鼠弟(HeroSubClass.巫咒王鼠,HeroSubClass.实验狂鼠,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	凌云(HeroSubClass.解咒真人,HeroSubClass.吞噬云烟,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	血鬼(HeroSubClass.狂战士,HeroSubClass.血法师,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	来世(HeroSubClass.时间刺客,HeroSubClass.戏命师,HeroSubClass.奇经八脉,HeroSubClass.多面手),
	NONE(HeroSubClass.奇经八脉,HeroSubClass.多面手);
	
	//4.0.3 英文别名
	public static final HeroClass ROGUE = 盗贼;
	
	private HeroSubClass[] subClasses;

	HeroClass( HeroSubClass...subClasses ) {
		this.subClasses = subClasses;
	}
	
	public void initHero(Hero hero){
		hero.heroClass=this;
		hero.海克斯重置();

		if(SPDSettings.应对使用()){
			Notes.物品类别备注(new PotionOfHealing(),"使用技巧","站在献祭之火上并向其扔出，直接完成献祭，无需拉怪击杀来献祭(必刷治疗药剂)");
			Notes.物品类别备注(new PotionOfLevitation(),"使用技巧","饮用后，浮空Buff拥有时时可以无伤跳楼，不踩踏陷阱、深渊等地形直接飞过去(必刷浮空药剂)。");
			Notes.物品类别备注(new PotionOfInvisibility(),"使用技巧","饮用后，隐形Buff，敌人不会攻击，特别是巨型食人鱼(必刷隐形药剂)很多的房间。");
			Notes.物品类别备注(new PotionOfHaste(),"使用技巧","饮用后，只要你跑得够快，敌人就追不上你，血色哨卫(必刷极速药剂)同理。");

			Notes.物品类别备注(new PotionOfLiquidFlame(),"使用技巧","生成的火焰元素，可以燃烧单位、障碍墙和融化魔法冰霜墙(必刷烈焰花种子和液火药剂)");
			Notes.物品类别备注(new PotionOfFrost(),"使用技巧","生成的冰霜元素，可以冻僵单位、熄灭魔法火焰墙(必刷冰冠花种子和冰霜药剂)");

			Notes.物品类别备注(new PotionOfPurity(),"使用技巧","可以无视很多负面效果，如直接去满是毒气的房间(必刷净化药剂)一探究竟。");

			Notes.物品类别备注(new PotionOfToxicGas(),"使用技巧","生成毒气元素，毒气能对单位造成伤害，也只有毒气能杀死毒气宝箱怪(必刷毒气药剂)");
			Notes.物品类别备注(new PotionOfParalyticGas(),"使用技巧","生成麻痹元素，能让单位麻痹，也只有各种控制效果(麻痹、冻僵等)能让DM0停止飞行(必刷麻痹药剂和冰冠花种子)");
			Notes.物品类别备注(new PotionOfMindVision(),"使用技巧","饮用后，透视全图感知到单位，也只有灵视能看到超级魔法绵羊(必刷灵视药剂)");

			Notes.物品类别备注(new PotionOfCleansing(),"使用技巧","你的饥饿值为0时饮用可以填充所有饥饿。");

			Notes.物品类别备注(new Waterskin(),"使用技巧","装满水可以合成永生秘药。");

			Notes.怪物备注(new Elemental.FireElemental(),"火焰怪物应对技巧","用冰霜伤害(x4)能更快击杀它！");
			Notes.怪物备注(new Elemental.FrostElemental(),"冰霜怪物应对技巧","用火焰伤害(x4)能更快击杀它！");
			Notes.怪物备注(new Goo(),"酸性怪物应对技巧","用火焰伤害(x4)能更快击杀它！");
			Notes.怪物备注(new Wraith(),"亡灵应对技巧","用雷和光伤害(x4)能更快击杀它！");
			Notes.怪物备注(new RipperDemon(),"恶魔应对技巧","用光伤害(x4)能更快击杀它！");
			Notes.怪物备注(new 蟑螂(),"昆虫应对技巧","用电和火伤害(x4)能更快击杀它！");
			Notes.怪物备注(new RotLasher(),"树妖应对技巧","用电和火伤害(x4)能更快击杀它！");
			Notes.怪物备注(new Piranha(),"海妖应对技巧","用电和毒伤害(x4)能更快击杀它！");
			Notes.怪物备注(new Rat(),"动物应对技巧","用冰火、电毒、流血伤害(x4)能更快击杀它！");


			Notes.怪物备注(new DM0(),"应对技巧","用麻痹、眩晕、魅惑、恐惧、魂飞魄散、冻僵、冻结能直接秒杀它！");
			Notes.怪物备注(new 毒气宝箱怪(),"应对技巧","用毒气、中毒伤害能直接秒杀它！");
			Notes.怪物备注(new 超级魔法绵羊(),"应对技巧","用灵视Buff看到它！然后找到将其击杀，最好不要让他传送跑了。");
		}


		if(hero.heroClass(HeroClass.鼠弟)||hero.heroClass(HeroClass.灵猫))
			if(Random.Int(3)==0)
			Dungeon.老鼠蝙蝠= true;

		if(Dungeon.系统挂来(系统挂来.英精英雄)){
			switch(Random.Int(6+3)){
				case 0:
				default:
					hero.英精英雄=0;
					break;
				case 1:
					hero.英精英雄=1;
					break;
				case 2:
					hero.英精英雄=2;
					break;
				case 3:
					hero.英精英雄=3;
					break;
				case 4:
					hero.英精英雄=4;
					break;
				case 5:
					hero.英精英雄=5;
					hero.英精英雄成长=0.2f;
					break;
				case 6:
					hero.英精英雄=6;
					break;
				case 7:
					hero.英精英雄=7;
					break;
				case 8:
					hero.英精英雄=8;
					break;
			}
		}
		
		Talent.initClassTalents(hero);
		
		//		Item i = new ClothArmor().鉴定();
		//		if (!Challenges.isItemBlocked(i)) hero.belongings.armor = (ClothArmor)i;
		
		//		i = new Food();
		//		if (!Challenges.isItemBlocked(i)) i.放背包();


		if(Dungeon.系统挂来(系统挂来.种族天赋)){
			if(!(hero.heroClass(鼠弟)||hero.heroClass(机器)||hero.heroClass(灵猫)))
			if(hero.种族天赋.equals("")){
				hero.种族天赋=Random.oneOf("人类","兽人","鲛人","精灵",
										   "汪星人","龙人","矮人","猩人","恶魔",
										   "吸血鬼","不死族","机器","树妖","半人马","地精","巨灵"
										   );

				String s=switch(hero.种族天赋){
					case "人类"->"综合属性+5%。";
					case "兽人"->"暴击率+20%。";
					case "鲛人"->"在水中综合属性+15%。";
					case "精灵"->"在草丛中综合属性+15%。";
					case "汪星人"->"感知范围+7。";
					case "龙人"->"+30%元素抗性，敌人+30%法术穿透。";
					case "猩人"->"力量和最大生命+30%。";
					case "恶魔"->"治疗护盾-40%，击杀敌人+0.1攻击和0.2最大生命。";
					case "矮人"->"升级武器、防具、法杖、戒指能够50%概率额外升级一次。";
					case "吸血鬼"->"吸血+8%，白天吸血减半。";
					case "不死族"->"饥饿不再受伤。";
					case "机器"->"英雄机器的特性。";
					case "树妖"->"在草丛上，再生生命x5。";
					case "半人马"->"移速+50%。";
					case "地精"->"爆炸伤害x3。";
					case "巨灵"->"一直飞行，并且魔力+25%";
					default ->"";
				};
				Notes.备注("种族:"+hero.种族天赋,s);
			}
		}
		if(Dungeon.系统挂来(系统挂来.钢门联盟)){
			心之钢 钢门=new 心之钢();
			钢门.identify();
			钢门.activate(hero);
			钢门.collect();
		}
		if(Dungeon.系统挂来(系统挂来.海克斯乱斗)){
			new 海克斯移除器().collect();
		}
		if(Dungeon.更改玩法(更改玩法.规则怪谈)){
			new Food().quantity(2).collect();
		}

		Buff.affect(hero,开局属性更新.class);

		if(Dungeon.更改玩法(更改玩法.塔防地牢)){
			Buff.affect(hero,塔防波次.class);
		}else {
			Buff.affect(hero,上楼.class);
			Buff.affect(hero,下楼.class);

			Buff.affect(hero,每45回合备份.class);
			Buff.affect(hero,每150回合回档.class);
			Buff.affect(hero,地牢时间.class);
		}
//			Buff.施加(hero,无法回头.class);




		if(算法.彩蛋("随机武器"))
		Generator.randomWeapon().collect();

		if(算法.彩蛋("随机法杖"))
		Generator.randomWand().collect();

		if(算法.彩蛋("随机戒指"))
		Generator.randomRing().collect();

		if(算法.彩蛋("随机神器"))
		Generator.randomArtifact().collect();

		if(Dungeon.更改玩法(更改玩法.塔防地牢)){

		}else{
			//初始物品！
				if(Holiday.getCurrentHoliday()==Holiday.春节){
					new 红包().collect();
				}
				if(Holiday.getCurrentHoliday()==Holiday.国庆节){
					new 中国国旗().collect();
				}
				if(Holiday.getCurrentHoliday()==Holiday._1111){
					new 优惠卡().collect();
				}
				if(Holiday.getCurrentHoliday()==Holiday.圣诞节){
					new 圣诞礼物().collect();
				}

				if(Holiday.getCurrentHoliday()==Holiday.感恩节){
					new HornOfPlenty().collect();
				}

				new VelvetPouch().collect();
				Dungeon.LimitedDrops.VELVET_POUCH.drop();

				new 自残绳().collect();
			}

		//region 初始
		if(Dungeon.更改玩法(更改玩法.塔防地牢)){

		}else
		switch(this){
			case WARRIOR:
				initWarrior( hero );
				break;
			case MAGE:
				initMage( hero );
				break;
			case 盗贼:
				initRogue(hero);
				break;
			case HUNTRESS:
				initHuntress( hero );
				break;

			case DUELIST:
				initDuelist( hero );
				break;

			case CLERIC:
				initCleric(hero);
				break;
			case 巫女:
				初始巫女(hero);
				break;
			case 重武:
				初始重武(hero);
				break;
			case 镜魔:
				初始镜魔(hero);
				break;
			case 道士:
				初始道士(hero);
				break;
			case 行僧:
				初始行僧(hero);
				break;
			case 近卫:
				初始近卫(hero);
				break;
			case 兽灵:
				初始兽灵(hero);
				break;
			case 机器:
				初始机器(hero);
				break;
			case 女忍:
				初始女忍(hero);
				break;
			case 戒老:
				初始戒老(hero);
				break;
			case 逐姝:
				初始逐姝(hero);
				break;
			case 狼卜:
				初始狼卜(hero);
				break;
			case 学士:
				初始学士(hero);
				break;
			case 灵猫:
				初始灵猫(hero);
				break;
			case 鼠弟:
				初始鼠弟(hero);
				break;
			case 凌云:
				初始凌云(hero);
				break;
			case 血鬼:
				初始血鬼(hero);
				break;
			case 来世:
				初始来世(hero);
				break;
		}

		if(hero.belongings.weapon!=null)
		hero.belongings.weapon.activate(hero);
		
		if(hero.belongings.armor!=null)
		hero.belongings.armor.activate(hero);
		
		if(hero.belongings.misc!=null)
		hero.belongings.misc.activate(hero);
		if(hero.belongings.misc2!=null)
		hero.belongings.misc2.activate(hero);
		if(hero.belongings.misc3!=null)
		hero.belongings.misc3.activate(hero);
		if(hero.belongings.misc4!=null)
		hero.belongings.misc4.activate(hero);
		if(hero.belongings.misc5!=null)
		hero.belongings.misc5.activate(hero);
		if(hero.belongings.misc6!=null)
			hero.belongings.misc6.activate(hero);
		if(hero.belongings.misc7!=null)
			hero.belongings.misc7.activate(hero);
		if(hero.belongings.misc8!=null)
			hero.belongings.misc8.activate(hero);
		if(hero.belongings.misc9!=null)
			hero.belongings.misc9.activate(hero);
		if(hero.belongings.misc10!=null)
			hero.belongings.misc10.activate(hero);

//		hero.belongings.misc10=new 幸运之戒();
//		hero.belongings.misc10.activate(hero);
//		hero.belongings.misc10.鉴定();
//		hero.belongings.misc10.升级(30);

		if(Dungeon.更改玩法(更改玩法.塔防地牢)){
			hero.belongings.weapon=null;
			hero.belongings.armor=null;
			hero.belongings.misc=null;
			hero.belongings.misc2=null;
			hero.belongings.misc3=null;
			hero.belongings.Lucky=null;
			Buff.detach(hero,RingOfWealth.Wealth.class);
		}
		if(Dungeon.更改玩法(更改玩法.塔防地牢)){
			new EscapeCrystal().storeHeroBelongings(Dungeon.hero);
			Dungeon.quickslot.reset();
//			Item item=new 结晶法杖();
//			item.放背包();
//			Dungeon.quickslot.setSlot(0,item);

			if(Dungeon.更改玩法(更改玩法.塔防地牢))
				Dungeon.energy(650);

		}
		//endregion

		if(算法.isDebug()){
			hero.belongings.weapon=(Weapon)new 血荆棘().level(15);
			hero.belongings.armor=(Armor)new PlateArmor().level(15);
			hero.belongings.misc=(Ring)new RingOfAccuracy().level(15);

			new PotionBandolier().collect();
			new MagicalHolster().collect();
			new 宝物袋().collect();
			new ScrollHolder().collect();

			new P250().collect();
			new 左轮().collect();
			new UZI().collect();
			new MP5().collect();

			new 沙鹰().collect();
			new 毛瑟().collect();
			new 汤姆逊().collect();
			new 双管猎枪().collect();

			new M4A1().collect();
			new AK47().collect();
			new QBZ95().collect();
			new M16().collect();

			new 霰弹枪().collect();
			new 枪98K().collect();
			new AWM().collect();

			new 火炮().collect();

//			new 高级弹弓().放背包();
//			new 魔法弹弓().放背包();
//			new 灵能短弓().放背包();
//			new 自然之力().放背包();
//			new 暗裔短弓().放背包();
//			new 冰结短弓().放背包();

			new 炼金动力十字弩().collect();
			new 圣银十字弩().collect();
			int x=999;
			new PotionOfExperience().quantity(x).collect();
			new PotionOfHealing().quantity(x).collect();
			new PotionOfHaste().quantity(x).collect();
			new PotionOfStrength().quantity(x).collect();
			new PotionOfLiquidFlame().quantity(x).collect();
			new PotionOfLevitation().quantity(x).collect();
			new PotionOfHaste().quantity(x).collect();
			new PotionOfPurity().quantity(x).collect();
			new PotionOfInvisibility().quantity(x).collect();
			new PotionOfMindVision().quantity(x).collect();
						new Icecap.Seed().quantity(x).collect();
			new PotionOfToxicGas().quantity(x).collect();
			//			new DarkGold().数量(x).放背包();

			//			new 狂怒之戒().放背包();
			//			new 狂怒之戒().放背包();
			//			new 恢复之戒().放背包();
			//			new 闪避之戒().放背包();
			//			new 命中之戒().放背包();

			new 言刃().collect();
			new 覀虎().collect();
			new 早锥().collect();
			new 未知武器().collect();
			new 物品生成().collect();

			new Torch().quantity(x).collect();
			new Pasty().quantity(x).collect();


			new Honeypot().quantity(x).collect();

			new TengusMask().collect();
			new AlchemistsToolkit().collect();

			new ArcaneResin().quantity(x).collect();


			new ScrollOfUpgrade().quantity(x).collect();
			new ScrollOfIdentify().quantity(x).collect();
			new ScrollOfTransmutation().quantity(x).collect();
			new ScrollOfRetribution().quantity(x).collect();
			new ScrollOfRemoveCurse().quantity(x).collect();
			new ScrollOfMirrorImage().quantity(x).collect();

			Item x1=new ScrollOfMagicMapping().quantity(x);
			x1.collect();
			Item x2=new ScrollOfPassage().quantity(x);
			x2.collect();

			Dungeon.quickslot.setSlot(1,x1);
			Dungeon.quickslot.setSlot(2,x2);

			for (Item item : hero.belongings){
				item.identify();
			}
		}

		for (Item item : hero.belongings){
			item.首次拾取=false;
			item.首次拾取显示=false;
		}
		new ScrollOfIdentify().identify();
		if(Dungeon.更改玩法(更改玩法.简单模式)||Dungeon.简易轻松(简易轻松.全知冒险家)){
			identifyAll(Potion.getUnknown(), p -> p.identify());
			identifyAll(Scroll.getUnknown(),  s -> s.identify());
			identifyAll(Ring.getUnknown(),    r -> r.setKnown());
		}
		Waterskin Waterskin=hero.belongings.getItem(Waterskin.class);
		if(Waterskin!=null)
		if(SPDSettings.quickslotWaterskin()){
			for(int s=0;s<QuickSlot.SIZE;s++){
				if(Dungeon.quickslot.getItem(s)==null){
					if(hero.heroClass(WARRIOR)){
						Dungeon.quickslot.setSlot(s,Waterskin);
						break;
					}
				}
			}
		}


	}


	interface Action<T> { void run(T item); }

	private <T> void identifyAll(Set<Class<? extends T>> unknown, Action<T> action) {
		while (!unknown.isEmpty()) {
			T item = Reflection.newInstance(Random.element(unknown));
			action.run(item);
			unknown.remove(item.getClass());
		}
	}

	private static void initWarrior(Hero hero){
		(hero.belongings.weapon=new 短剑()).identify();
		
		Item i=new 铠甲().identify();
			hero.belongings.armor=(铠甲)i;
		
		if(hero.belongings.armor!=null){
			hero.belongings.armor.affixSeal(new BrokenSeal());
			Catalog.setSeen(BrokenSeal.class); //as it's not added to the inventory
		}

		new ThrowingStone().identify().collect();

		new 石子().quantity(10).collect();

		弹弓 d=new 弹弓();
		d.identify().collect();
		Dungeon.quickslot.setSlot(0,d);

		new Waterskin().collect();

		new PotionOfHealing().identify();
		new ScrollOfRage().identify();
	}
	
	private static void initMage(Hero hero){
		Item i=new 法袍().identify();
			hero.belongings.armor=(法袍)i;
		
		MagesStaff staff=new MagesStaff(new WandOfMagicMissile());
		(hero.belongings.weapon=staff).identify();

		四叶草法典 tome=new 四叶草法典();
		(hero.belongings.misc=tome).identify();

		Dungeon.quickslot.setSlot(0,staff);
		Dungeon.quickslot.setSlot(1,tome);

		new ScrollOfRecharging().identify();
		new PotionOfLiquidFlame().identify();
	}
	
	private static void initRogue(Hero hero){
		Item i=new 风衣().identify();
			hero.belongings.armor=(风衣)i;
		
//		new 英雄断剑().鉴定().放背包();

		new Torch().collect();
		
		(hero.belongings.weapon=new 匕首()).identify();

//		hero.belongings.weapon.enchant(new 诡秘());
//		hero.belongings.armor.inscribe(new 冰心());

		CloakOfShadows cloak=new CloakOfShadows();
		(hero.belongings.misc=cloak).identify();
		
		
		Dungeon.quickslot.setSlot(0,cloak);
		new ScrollOfMagicMapping().identify();
		new PotionOfInvisibility().identify();
	}
	
	private static void initHuntress(Hero hero){
		(hero.belongings.armor=new 披风()).identify();


		(hero.belongings.weapon=new 短弓()).identify();
		(hero.belongings.副手套=new 镶钉手套()).identify();


		Dungeon.quickslot.setSlot(0,hero.belongings.weapon);

		new 箭矢().quantity(20).collect();
		
		new PotionOfMindVision().identify();
		new ScrollOfLullaby().identify();
	}
	
	private static void initDuelist(Hero hero){
		Item i=new 胸铠().identify();
			hero.belongings.armor=(胸铠)i;
		(hero.belongings.weapon=new Rapier()).identify();
		
		
		new PotionOfStrength().identify();
		new ScrollOfRetribution().identify();
	}
	
	private static void initCleric(Hero hero){
		Item i=new 祭服().identify();
			hero.belongings.armor=(祭服)i;
		
		(hero.belongings.weapon=new Cudgel()).identify();
		
		HolyTome tome=new HolyTome();
		(hero.belongings.misc=tome).identify();
		
		Dungeon.quickslot.setSlot(0,tome);
		Ankh a=new Ankh();
		a.blessed=true;
		a.collect();

		new PotionOfPurity().identify();
		new ScrollOfRemoveCurse().identify();
	}
	
	private static void 初始巫女(Hero hero){
		Item i=new 巫服().identify();
		hero.belongings.armor=(巫服)i;
		
		血砍刀 x=new 血砍刀();
		(hero.belongings.weapon=x).identify();
		
		灵月法杖 bow=new 灵月法杖();
		bow.identify().collect();
		
		Dungeon.quickslot.setSlot(0,bow);
		
		new ScrollOfTerror().identify();
		new PotionOfExperience().identify();
	}
	
	private static void 初始重武(Hero hero){
		
		冰门重盾 x=new 冰门重盾();
		(hero.belongings.weapon=x).identify();

		雪球 雪球=new 雪球();
		雪球.identify().collect();
		Dungeon.quickslot.setSlot(0,雪球);


		new ScrollOfLullaby().identify();
		new PotionOfFrost().identify();
	}
	
	private static void 初始镜魔(Hero hero){
		(hero.belongings.weapon=new 镜刃()).identify();
		(hero.belongings.armor=new 武服()).identify();
		
		new ScrollOfMirrorImage().identify();
		new ScrollOfRetribution().identify();
	}
	
	private static void 初始道士(Hero hero){
		(hero.belongings.weapon=new 铜钱剑()).identify();
		(hero.belongings.armor=new 道袍()).identify();

		鬼帝钟 tome=new 鬼帝钟();
		(hero.belongings.misc=tome).identify();
		new 本命玉佩().collect();
		Dungeon.quickslot.setSlot(0,tome);
		new ScrollOfRemoveCurse().identify();
		new PotionOfPurity().identify();
	}
	
	private static void 初始行僧(Hero hero){
		(hero.belongings.主手套=new 白带()).identify();
		Buff.prolong(hero,BlobImmunity.class,450*27);
		new 世界时表().collect();
		new PotionOfHaste().identify();
		new PotionOfPurity().identify();
	}
	
	private static void 初始近卫(Hero hero){
		
		(hero.belongings.weapon=new 长矛()).identify();
		(hero.belongings.armor=new 战甲()).identify();
		new 皇室佩剑().collect();
		new PotionOfStrength().identify();
		new ScrollOfRage().identify();
	}
	
	private static void 初始兽灵(Hero hero){
		
		(hero.belongings.主手套=new 臂铠()).identify();
		new 断魂佛珠().collect();
		new ScrollOfLullaby().identify();
		new PotionOfMindVision().identify();
	}
	
	private static void 初始机器(Hero hero){
		
		(hero.belongings.weapon=new 修理扳手()).identify();
		
		new 心源芯片().collect();
		Dungeon.quickslot.setSlot(0,hero.belongings.weapon);
		new ScrollOfMagicMapping().identify();
		new PotionOfMindVision().identify();
	}
	
	private static void 初始女忍(Hero hero){
		
		(hero.belongings.weapon=new 金玫苦无()).identify();
		(hero.belongings.armor=new 忍服()).identify();
		
		
		叛忍护额 tome=new 叛忍护额();
		(hero.belongings.misc=tome).identify();
		
		Dungeon.quickslot.setSlot(0,tome);
		new PotionOfLiquidFlame().identify();
		new PotionOfInvisibility().identify();
	}
	
	private static void 初始戒老(Hero hero){
		(hero.belongings.weapon=new 碧蓝巨剑()).identify();
		new 传说之戒().collect();
		(hero.belongings.armor=new 能袍()).identify();
		(hero.belongings.misc=new 六神之戒()).identify();
		new ScrollOfUpgrade().identify();
		new ScrollOfRecharging().identify();
	}
	
	private static void 初始逐姝(Hero hero){
		(hero.belongings.weapon=new 灵鞭()).identify();
		
		(hero.belongings.armor=new 勇装()).identify();
		new ScrollOfUpgrade().identify();
		new ScrollOfTransmutation().identify();
	}
	
	private static void 初始狼卜(Hero hero){
		(hero.belongings.主手套=new 嗜血爪()).identify();
		
//		(hero.belongings.armor=new 连裙()).鉴定();
//		干涸绝露 tome=new 干涸绝露();
//		(hero.belongings.misc=tome).鉴定();
//
//		Dungeon.quickslot.setSlot(0,tome);

		new ScrollOfRetribution().identify();
		new ScrollOfTerror().identify();
	}
	
	private static void 初始学士(Hero hero){
		(hero.belongings.weapon=new 书包()).identify();
		(hero.belongings.armor=new 训服()).identify();

		Generator.randomUsingDefaults(Generator.Category.POTION).collect();
		Generator.randomUsingDefaults(Generator.Category.POTION).collect();
		Generator.randomUsingDefaults(Generator.Category.POTION).collect();

		Generator.randomUsingDefaults(Generator.Category.SCROLL).collect();
		Generator.randomUsingDefaults(Generator.Category.SCROLL).collect();
		Generator.randomUsingDefaults(Generator.Category.SCROLL).collect();
		new PotionOfLiquidFlame().identify();
		new PotionOfToxicGas().identify();
	}
	
	private static void 初始灵猫(Hero hero){
		
		(hero.belongings.armor=new 背心()).identify();
		new ScrollOfRemoveCurse().identify();
		new PotionOfMindVision().identify();

			Buff.affect(hero,白猫保护.class);
	}
	
	private static void 初始鼠弟(Hero hero){
		十字弩 x=new 十字弩();
		(hero.belongings.weapon=x).identify();

		new 箭矢().quantity(10).collect();

		Dungeon.quickslot.setSlot(0,x);
		(hero.belongings.armor=new 魔披()).identify();
		
		new PotionOfParalyticGas().identify();
		new PotionOfToxicGas().identify();
		
	}
	
	private static void 初始凌云(Hero hero){
		
		new PotionOfLevitation().identify();
		new PotionOfHaste().identify();
	}
	
	private static void 初始血鬼(Hero hero){
		
		(hero.belongings.weapon=new 吸血刀()).identify();
		
		new PotionOfHealing().identify();
		new ScrollOfRetribution().identify();
	}
	
	private static void 初始来世(Hero hero){

//		飞镖 x=new 飞镖();
//		(hero.belongings.weapon=x).鉴定();

		Item i=new 未来空间器();
		i.collect();
		Dungeon.quickslot.setSlot(0,i);
		Dungeon.gold=Rankings.INSTANCE.来世金币;
		Dungeon.energy=Rankings.INSTANCE.来世能量;
		
		new ScrollOfTeleportation().identify();
		new PotionOfHaste().identify();
	}
	
	public String title(){
		if(Dungeon.hero()&&!Dungeon.hero.名字.equals(""))
		return Dungeon.hero.名字;
		return Messages.get(HeroClass.class,name());

	}

	public String desc(){
		return Messages.get(HeroClass.class,name()+"_desc");
	}
	
	public String shortDesc(){
		return Messages.get(HeroClass.class, name()+"_desc_short");
	}

	public HeroSubClass[] subClasses() {
		return subClasses;
	}
	
	public ArmorAbility[] armorAbilities(){//护甲技能
		switch(this){
			case WARRIOR:
			default:
			case MAGE:
				return new ArmorAbility[]{new WildMagic()};
			case 盗贼:
				return new ArmorAbility[]{
										  new ShadowClone()};
			case HUNTRESS:
				return new ArmorAbility[]{
										  new SpiritHawk()};
			case DUELIST:
				return new ArmorAbility[]{new Challenge(),
										  new ElementalStrike(),
										  new Feint()};
		}
	}
	
	public String spritesheet(){
		switch(this){
			case WARRIOR:
			default:
				return Assets.Sprites.WARRIOR;
			case MAGE:
				return Assets.Sprites.MAGE;
			case 盗贼:
				return Assets.Sprites.ROGUE;
			case HUNTRESS:
				return Assets.Sprites.HUNTRESS;
			case DUELIST:
				return Assets.Sprites.DUELIST;
			case CLERIC:
				return Assets.Sprites.CLERIC;
			case 巫女:
				return Assets.Sprites.巫女;
			case 重武:
				return Assets.Sprites.重武;
			case 镜魔:
				return Assets.Sprites.镜魔;
			case 道士:
				return Assets.Sprites.道士;
			case 行僧:
				return Assets.Sprites.行僧;
			case 近卫:
				return Assets.Sprites.近卫;
			case 兽灵:
				return Assets.Sprites.兽灵;
			case 机器:
				return Assets.Sprites.机器;
			case 女忍:
				return Assets.Sprites.女忍;
			case 戒老:
				return Assets.Sprites.戒老;
			case 逐姝:
				return Assets.Sprites.逐姝;
			case 狼卜:
				return Assets.Sprites.狼卜;
			case 学士:
				return Assets.Sprites.学士;
			case 灵猫:
				return Assets.Sprites.灵猫;
			case 鼠弟:
				return Assets.Sprites.鼠弟;
			case 凌云:
				if(Dungeon.hero()&&Dungeon.hero.subClass(HeroSubClass.解咒真人))
					return Assets.Sprites.凌云真人;
				return Assets.Sprites.凌云;
			case 血鬼:
				return Assets.Sprites.血鬼;
			case 来世:
				return Assets.Sprites.来世;
		}
	}
	public static String spritesheet(HeroClass heroClass){
		switch(heroClass){
			case WARRIOR:
			default:
				return Assets.Sprites.WARRIOR;
			case MAGE:
				return Assets.Sprites.MAGE;
			case 盗贼:
				return Assets.Sprites.ROGUE;
			case HUNTRESS:
				return Assets.Sprites.HUNTRESS;
			case DUELIST:
				return Assets.Sprites.DUELIST;
			case CLERIC:
				return Assets.Sprites.CLERIC;
			case 巫女:
				return Assets.Sprites.巫女;
			case 重武:
				return Assets.Sprites.重武;
			case 镜魔:
				return Assets.Sprites.镜魔;
			case 道士:
				return Assets.Sprites.道士;
			case 行僧:
				return Assets.Sprites.行僧;
			case 近卫:
				return Assets.Sprites.近卫;
			case 兽灵:
				return Assets.Sprites.兽灵;
			case 机器:
				return Assets.Sprites.机器;
			case 女忍:
				return Assets.Sprites.女忍;
			case 戒老:
				return Assets.Sprites.戒老;
			case 逐姝:
				return Assets.Sprites.逐姝;
			case 狼卜:
				return Assets.Sprites.狼卜;
			case 学士:
				return Assets.Sprites.学士;
			case 灵猫:
				return Assets.Sprites.灵猫;
			case 鼠弟:
				return Assets.Sprites.鼠弟;
			case 凌云:
				if(Dungeon.hero()&&Dungeon.hero.subClass(HeroSubClass.解咒真人))
					return Assets.Sprites.凌云真人;
				return Assets.Sprites.凌云;
			case 血鬼:
				return Assets.Sprites.血鬼;
			case 来世:
				return Assets.Sprites.来世;
		}
	}
	
	public String splashArt(){
		return Assets.Splashes.SEWERS;
	}
	
	public boolean isUnlocked(){
		//always unlock on debug builds
		if(算法.isDebug()){
			return true;
		}
		
		switch(this){
			case WARRIOR:
			default:
				return true;
			case MAGE:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_MAGE);
			case 盗贼:
				return Badges.isUnlocked(Badges.Badge.解锁盗贼);
			case HUNTRESS:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_HUNTRESS);
			case DUELIST:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_DUELIST);
			case CLERIC:
				return Badges.isUnlocked(Badges.Badge.UNLOCK_CLERIC);
			case 巫女:
				return Badges.isUnlocked(Badges.Badge.解锁巫女);
			case 重武:
				return Badges.isUnlocked(Badges.Badge.解锁重武);
			case 镜魔:
				return Badges.isUnlocked(Badges.Badge.解锁镜魔);
			case 道士:
				return Badges.isUnlocked(Badges.Badge.解锁道士);
			case 行僧:
				return Badges.isUnlocked(Badges.Badge.解锁行僧);
			case 近卫:
				return Badges.isUnlocked(Badges.Badge.解锁近卫);
			case 兽灵:
				return Badges.isUnlocked(Badges.Badge.解锁兽灵);
			case 机器:
				return Badges.isUnlocked(Badges.Badge.解锁机器);
			case 女忍:
				return Badges.isUnlocked(Badges.Badge.解锁女忍);
			case 戒老:
				return Badges.isUnlocked(Badges.Badge.解锁戒老);
			case 逐姝:
				return Badges.isUnlocked(Badges.Badge.解锁逐姝);
			case 狼卜:
				return Badges.isUnlocked(Badges.Badge.解锁狼卜);
			case 学士:
				return Badges.isUnlocked(Badges.Badge.解锁学士);
			case 灵猫:
				return Badges.isUnlocked(Badges.Badge.解锁灵猫);
			case 鼠弟:
				return Badges.isUnlocked(Badges.Badge.解锁鼠弟);
			case 凌云:
				return Badges.isUnlocked(Badges.Badge.解锁凌云);
			case 血鬼:
				return Badges.isUnlocked(Badges.Badge.解锁血鬼);
			case 来世:
				return Badges.isUnlocked(Badges.Badge.解锁来世);
		}
	}
	
	public String unlockMsg() {
		return shortDesc() + "\n\n" + Messages.get(HeroClass.class, name()+"_unlock");
	}

}
