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

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.ChaliceOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MasterThievesArmband;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SandalsOfNature;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SkeletonKey;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.UnstableSpellbook;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HornOfPlenty;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.九龙拉管;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.干枯玫瑰;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.心之钢;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.LloydsBeacon;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.灵魂焰灯;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemistsToolkit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.生命蜡烛;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CapeOfThorns;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.EtherealChains;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.虫箭;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.骷髅钥匙;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Pasty;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.brews.Brew;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.Elixir;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.ExoticPotion;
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
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfTenacity;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.丛林之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.仓鼠之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.六神之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.利害之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAccuracy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfArcana;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.府备之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.强健之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.恢复之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.杀戮之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.极肚之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.果刚之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfMight;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfForce;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.汲取之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.法爆之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfFuror;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.破防之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfSharpshooting;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.神知之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.装甲之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfWealth;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.身法之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.钢壁之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.镜钓之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.门神之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEvasion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.魔攻之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ExoticScroll;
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
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Spell;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.Runestone;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAggression;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfBlink;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfClairvoyance;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfDeepSleep;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfFear;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfFlock;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfShock;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAugmentation;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfIntuition;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfDetectMagic;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfEnchantment;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfBlast;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ChaoticCenser;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.CrackedSpyglass;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.DimensionalSundial;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ExoticCrystals;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.EyeOfNewt;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.FerretTuft;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MimicTooth;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MossyClump;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ParchmentScrap;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.PetrifiedSeed;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.SaltCube;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ThirteenLeafClover;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Tmod;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrapMechanism;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.VialOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.WondrousResin;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界光源;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界时表;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界标尺;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.丛林玫瑰;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.丢失纹理;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.中国国旗;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.优惠卡;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.动力之靴;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.圣金之沙;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.妖精粉尘;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.宝石肛塞;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.巨大蟹钳;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.RatSkull;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.幸运硬币;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.心源芯片;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.投机之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.断骨法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.断魂佛珠;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.暗影飞刀;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.本命玉佩;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.桃木剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.水晶碎块;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.火毒箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.狂妄皇冠;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.男人国徽章;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.皇室佩剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.真正护符;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.破损短剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.磨刀石;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.神圣之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.精神支柱;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.紫色心情;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.红色高跟;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.绿箭口香糖;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.耐力叶子;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.虚无透纱;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.血腥生肉;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.角斗链枷;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.遗失符石;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.重力场球;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.锁精环;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.闪亮石;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.阴阳丝袜;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.阴阳猫袜;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.骸骨左轮;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.魔法飞刀;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.黑桃印记;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfBlastWave;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorrosion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfCorruption;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfDisintegration;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLightning;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfLivingEarth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfMagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfPrismaticLight;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfTransfusion;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.冰海法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.影织法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.棱镜法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.浓毒法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.潮霆法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.烈焰法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFireblast;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.落石法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.*;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.AK47;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.AWM;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.M16;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.M4A1;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.MP5;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.P250;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.QBZ95;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.UZI;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.冰结短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.双管猎枪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.圣银十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.左轮;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.暗裔短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.枪98K;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.毛瑟;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.汤姆逊;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.沙鹰;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.火炮;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.种子吹管;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.自然之力;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.金币枪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.霰弹枪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.魔法弹弓;
import com.shatteredpixel.shatteredpixeldungeon.plants.Blindweed;
import com.shatteredpixel.shatteredpixeldungeon.plants.Earthroot;
import com.shatteredpixel.shatteredpixeldungeon.plants.Fadeleaf;
import com.shatteredpixel.shatteredpixeldungeon.plants.Firebloom;
import com.shatteredpixel.shatteredpixeldungeon.plants.Icecap;
import com.shatteredpixel.shatteredpixeldungeon.plants.Mageroyal;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Rotberry;
import com.shatteredpixel.shatteredpixeldungeon.plants.Sorrowmoss;
import com.shatteredpixel.shatteredpixeldungeon.plants.Starflower;
import com.shatteredpixel.shatteredpixeldungeon.plants.Stormvine;
import com.shatteredpixel.shatteredpixeldungeon.plants.Sungrass;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class Generator {

	public enum Category {
		TRINKET ( 0, 0, Trinket.class),

		WEAPON	( 2, 2, Weapon.class),
		WEP_T1	( 0, 0, Weapon.class),
		WEP_T2	( 0, 0, Weapon.class),
		WEP_T3	( 0, 0, Weapon.class),
		WEP_T4	( 0, 0, Weapon.class),
		WEP_T5	( 0, 0, Weapon.class),
		
		ARMOR	( 2, 1, Armor.class ),
		
		WAND	( 1, 1, Wand.class ),
		RING	( 1, 0, Ring.class ),
		ARTIFACT( 0, 1, Artifact.class),
		
		FOOD	( 0, 0, Food.class ),
		
		POTION	( 8, 8, Potion.class ),
		SEED	( 1, 1, Plant.Seed.class ),
		
		SCROLL	( 8, 8, Scroll.class ),
		STONE   ( 1, 1, Runestone.class),
		
		GOLD	( 10, 10,   Gold.class );
		
		public Class<?>[] classes;

		//some item types use a deck-based system, where the probs decrement as items are picked
		// until they are all 0, and then they reset. Those generator classes should define
		// defaultProbs. If defaultProbs is null then a deck system isn't used.
		//Artifacts in particular don't reset, no duplicates!
		public float[] probs;
		public float[] defaultProbs = null;

		//some items types have two decks and swap between them
		// this enforces more consistency while still allowing for better precision
		public float[] defaultProbs2 = null;
		public boolean using2ndProbs = false;
		//but in such cases we still need a reference to the full deck in case of non-deck generation
		public float[] defaultProbsTotal = null;

		//These variables are used as a part of the deck system, to ensure that drops are consistent
		// regardless of when they occur (either as part of seeded levelgen, or random item drops)
		public Long seed = null;
		public int dropped = 0;

		//game has two decks of 35 items for overall category probs
		//one deck has a ring and extra armor, the other has an artifact and extra thrown weapon
		//Note that pure random drops only happen as part of levelgen atm, so no seed is needed here
		public float firstProb;
		public float secondProb;
		public Class<? extends Item> superClass;
		
		private Category( float firstProb, float secondProb, Class<? extends Item> superClass ) {
			this.firstProb = firstProb;
			this.secondProb = secondProb;
			this.superClass = superClass;
		}

		//some generator categories can have ordering within that category as well
		// note that sub category ordering doesn't need to always include items that belong
		// to that categories superclass, e.g. bombs are ordered within thrown weapons
		private static HashMap<Class, ArrayList<Class>> subOrderings = new HashMap<>();
		static {
			subOrderings.put(Trinket.class, new ArrayList<>(Arrays.asList(Trinket.class, TrinketCatalyst.class)));
			subOrderings.put(Potion.class, new ArrayList<>(Arrays.asList(Waterskin.class, Potion.class, ExoticPotion.class, Brew.class, Elixir.class)));
			subOrderings.put(Scroll.class, new ArrayList<>(Arrays.asList(Scroll.class, ExoticScroll.class, Spell.class, ArcaneResin.class)));
		}

		//in case there are multiple matches, this will return the latest match
		public static int order( Item item ) {
			int catResult = -1, subResult = 0;
			for (int i=0; i < values().length; i++) {
				ArrayList<Class> subOrdering = subOrderings.get(values()[i].superClass);
				if (subOrdering != null){
					for (int j=0; j < subOrdering.size(); j++){
						if (subOrdering.get(j).isInstance(item)){
							catResult = i;
							subResult = j;
						}
					}
				} else {
					if (values()[i].superClass.isInstance(item)) {
						catResult = i;
						subResult = 0;
					}
				}
			}
			if (catResult != -1) return catResult*100 + subResult;

			//items without a category-defined order are sorted based on the spritesheet
			return Short.MAX_VALUE+item.image();
		}

		static {
			GOLD.classes = new Class<?>[]{
					Gold.class };
			GOLD.probs = new float[]{ 1 };
			
			POTION.classes = new Class<?>[]{
					PotionOfStrength.class, //2 drop every chapter, see Dungeon.posNeeded()
					PotionOfHealing.class,
					PotionOfMindVision.class,
					PotionOfFrost.class,
					PotionOfLiquidFlame.class,
					PotionOfToxicGas.class,
					PotionOfHaste.class,
					PotionOfInvisibility.class,
					PotionOfLevitation.class,
					PotionOfParalyticGas.class,
					PotionOfPurity.class,
					PotionOfExperience.class};
			POTION.defaultProbs  = new float[]{ 0, 3, 2, 1, 2, 1, 1, 1, 1, 1, 1, 1 };
			POTION.defaultProbs2 = new float[]{ 0, 3, 2, 2, 1, 2, 1, 1, 1, 1, 1, 0 };
			POTION.probs = POTION.defaultProbs.clone();
			
			SEED.classes = new Class<?>[]{
					Rotberry.Seed.class, //quest item
					Sungrass.Seed.class,
					Fadeleaf.Seed.class,
					Icecap.Seed.class,
					Firebloom.Seed.class,
					Sorrowmoss.Seed.class,
					Swiftthistle.Seed.class,
					Blindweed.Seed.class,
					Stormvine.Seed.class,
					Earthroot.Seed.class,
					Mageroyal.Seed.class,
					Starflower.Seed.class};
			SEED.defaultProbs = new float[]{ 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1 };
			SEED.probs = SEED.defaultProbs.clone();
			
			SCROLL.classes = new Class<?>[]{
					ScrollOfUpgrade.class, //3 drop every chapter, see Dungeon.souNeeded()
					ScrollOfIdentify.class,
					ScrollOfRemoveCurse.class,
					ScrollOfMirrorImage.class,
					ScrollOfRecharging.class,
					ScrollOfTeleportation.class,
					ScrollOfLullaby.class,
					ScrollOfMagicMapping.class,
					ScrollOfRage.class,
					ScrollOfRetribution.class,
					ScrollOfTerror.class,
					ScrollOfTransmutation.class
			};
			SCROLL.defaultProbs  = new float[]{ 0, 3, 2, 1, 2, 1, 1, 1, 1, 1, 1, 1 };
			SCROLL.defaultProbs2 = new float[]{ 0, 3, 2, 2, 1, 2, 1, 1, 1, 1, 1, 0 };
			SCROLL.probs = SCROLL.defaultProbs.clone();
			
			STONE.classes = new Class<?>[]{
					StoneOfEnchantment.class,   //1 is guaranteed to drop on floors 6-19
					StoneOfIntuition.class,     //1 additional stone is also dropped on floors 1-3
					StoneOfDetectMagic.class,
					StoneOfFlock.class,
					StoneOfShock.class,
					StoneOfBlink.class,
					StoneOfDeepSleep.class,
					StoneOfClairvoyance.class,
					StoneOfAggression.class,
					StoneOfBlast.class,
					StoneOfFear.class,
					StoneOfAugmentation.class  //1 is sold in each shop
			};
			STONE.defaultProbs = new float[]{ 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0 };
			STONE.probs = STONE.defaultProbs.clone();

			WAND.classes = new Class<?>[]{
					WandOfMagicMissile.class,
					WandOfLightning.class,
					潮霆法杖.class,
					WandOfDisintegration.class,
					影织法杖.class,

					WandOfFireblast.class,
					冰海法杖.class,

					浓毒法杖.class,
					WandOfCorrosion.class,
					WandOfBlastWave.class,

					WandOfLivingEarth.class,
					落石法杖.class,
					WandOfFrost.class,
					烈焰法杖.class,
					WandOfPrismaticLight.class,
					棱镜法杖.class,

					WandOfWarding.class,
					WandOfTransfusion.class,
					WandOfCorruption.class,
					WandOfRegrowth.class };
			WAND.defaultProbs = new float[]{ 3, 3, 3, 3,3,
											 3, 3,
											3, 3, 3,
											 3, 3,3, 3,3,3,

											 3, 3, 3,3 };
			WAND.probs = WAND.defaultProbs.clone();
			
			//see generator.randomWeapon
			WEAPON.classes = new Class<?>[]{};
			WEAPON.probs = new float[]{};
			
			WEP_T1.classes = new Class<?>[]{
					短剑.class,//1
					HeavyBoomerang.class,//0.7
					HandAxe.class,//1.2
					
					手里剑.class,//0.8
					木棍.class,//0.7
					Sickle.class,//1.3
					RoundShield.class,//0.7
					小刀.class,//0.8

					尼泊尔弯刀.class,//0.8
					指虎.class,//0.5
					Mace.class,//1.2


			};
			WEP_T1.defaultProbs = new float[]{ 2,2,2,
											   2,2,2,2,
											   2,2,2,2,
			};
			WEP_T1.probs = WEP_T1.defaultProbs.clone();
			
			WEP_T2.classes = new Class<?>[]{
					
					Sword.class,//1
					Flail.class,//1.1
					锏.class,//0.7
					
					Scimitar.class,//0.8
					Whip.class,//0.7
					爪.class,//0.5
					狼筅.class,//1.2

					Dagger.class,//1.2
					细剑.class,//1.2
					Quarterstaff.class,//0.7
					小锥.class,//0.8
			};
			WEP_T2.defaultProbs = new float[]{  2, 2, 2,
												2,2,2,2
					,2,2,2,2
			};
			WEP_T2.probs = WEP_T2.defaultProbs.clone();
			
			WEP_T3.classes = new Class<?>[]{
					Longsword.class,//1
					BattleAxe.class,//1.3
					鹿角刀.class,//1.1
					
					Greatshield.class,//0.7
					Katana.class,//1.2
					半月刃.class,//1.5
					破甲锥.class,//0.8
					
					Bolas.class,//0.8
					Kunai.class,//0.8
					链刃.class,//0.7
					三节棍.class,//0.5
			};
			WEP_T3.defaultProbs = new float[]{ 2, 2, 2,
											   2, 2,2,2,
											   2,2,2,2};
			WEP_T3.probs = WEP_T3.defaultProbs.clone();
			
			WEP_T4.classes = new Class<?>[]{
					Greatsword.class,//1
					WarHammer.class,//0.7
					Trident.class,//1.1
					
					巨斧.class,//1.5
					Gauntlet.class,//0.5
					轮刃.class,//0.8
					WarScythe.class,//1.4
					
					ForceCube.class,//0.6
					Glaive.class,//1.2
					锯齿匕首.class,//0.8
					斩马刀.class,//1.5

			};
			WEP_T4.defaultProbs = new float[]{ 2, 2, 2,
											   2, 2,2,2,
											   2,2,2,2};
			WEP_T4.probs = WEP_T4.defaultProbs.clone();
			
			WEP_T5.classes = new Class<?>[]{
					//1
					英雄断剑.class,//0.8
					腐化灾兵.class,//0.8
					AssassinsBlade.class,//0.8
					寒冰鱼剑.class,//1

					封印之杖.class,//0.7
					金纹拐.class,//0.7
					草剃.class,//0.8
					碎缘剑.class,//1.1

				    臻冰刃.class,//0.8
					锈右斧.class,//1.5
					无尽之刃.class,//0.8
					饮血之剑.class,//0.8

					//3
					死神镰刀.class,//1.5
					神农锄.class,//1.2
					日炎链刃.class,//0.8
					流火.class,//0.8

					火焰剑.class,//0.9
					地裂镰.class,//1.5
					寒冰镖.class,//0.8
					闪电双截棍.class,//0.7

					真铜短剑.class,//0.8
					猩红散华.class,//0.8
					重锤.class,//1.5
					无影剑.class,//0.8

					//6
					变态刀.class,//0.8
					蝙蝠棒.class,//0.6
					破败王剑.class,//0.8
					妖刀村正.class,//0.8

					无限之剑.class,//0.8
					锯齿剑.class,//0.8
					炼狱铲.class,//0.7
					联合盾.class,//0.7

					雷神锤.class,//0.7
					骨刀.class,//0.8
					星云拳套.class,//1
					疯狂斧.class,//1.3

					//9
					血荆棘.class,//0.7
					裂天剑.class,//0.8
					虚哭神去.class,//0.8
					回旋之刃.class,//0.8

					诅咒之刃.class,//3
					未知武器.class,//1
					钻石镐.class,//0.7
					海神三叉戟.class,//1.2

					猪鲨链球.class,//1.3
					RunicBlade.class,//0.9
					菱形刀.class,//0.8
					玉龙.class,//0.8
					//12
					金铲铲.class,//0.7
					彩虹猫之刃.class,//0.8
					投掷手套.class,//0.5
					龙牙锤.class,//0.7

					圣剑.class,//0.8
					黑暗剑.class,//0.8
					Joker大王.class,//0.7
					燧石.class,//1.5

					蘑菇长矛.class,//1.3
					奇袭终刃.class,//0.1
					无限宝石拳套.class,//0.1 2
					岩祖大哥大.class,//0.1 2
					//15
					阴阳棋子.class,//0.5
					明星篮球.class,//0.6
					命运骰子.class,//0.6
					蜜剑.class,//1

					种子吹管.class,//0.6
					言刃.class,//
					覀虎.class,//
					早锥.class,//

					冰结短弓.class,//
					暗裔短弓.class,//
					自然之力.class,//
					圣银十字弩.class,//

					魔刀千刃.class,//1
					Evan破碎之刃.class,//1
					雷霆大戟把.class,//
					魔法弹弓.class,//

					暗夜之剑.class,//1.68
					神之放大镜.class,//0.6
					挑战奖杯.class,//0.6
					金币枪.class,//0.6

					隐名刀.class,//1
					昼光.class,//1
					附魔之剑.class,//0.9
					钻石剑.class,//1

					末地烛剑.class,//0.8
					晶裂.class,//0.8
					星怒.class,//1
					种子弯刀.class,//0.8

					糖棒剑.class,//1
					无头骑士剑.class,//0.8
					黑8球.class,//0.6
			};
			WEP_T5.defaultProbs = new float[]{
					//1
					0, 2,2,2,
				   2,2,2,2,
					2,2,2,2,
					//3
											   2,2,2,2,
											   2,2,2,2,
											   2,2,2,2,
					//6
				   2,2,2,2,
					2,2,2,2,
					2,2,2,2,
					//9
					2,2,2,2,
					2,2,2,2,
					2,2,2,2,
					//12
					2,2,2,2,
					2,2,2,2,
					2,2,2,2,

					//15
					2,2,2,2,
					2,2,2,2,
					2,2,2,2,

					2,2,2,2,
					2,2,2,2,

					2,2,2,2,
					2,2,2,2,

					2,2,2,


											   };
			WEP_T5.probs = WEP_T5.defaultProbs.clone();
			
			//see Generator.randomArmor
			ARMOR.classes = new Class<?>[]{
					ClothArmor.class,
					LeatherArmor.class,
					MailArmor.class,
					ScaleArmor.class,
					PlateArmor.class,
			};
			ARMOR.probs = new float[]{ 1, 1, 1, 1, 1,  };
			
			FOOD.classes = new Class<?>[]{
					Food.class,
					Pasty.class,
					MysteryMeat.class };
			FOOD.defaultProbs = new float[]{ 4, 1, 0 };
			FOOD.probs = FOOD.defaultProbs.clone();
			
			RING.classes = new Class<?>[]{
					RingOfAccuracy.class,
					RingOfArcana.class,
					RingOfElements.class,
					
					RingOfEnergy.class,
					RingOfEvasion.class,
					RingOfForce.class,
					
					RingOfFuror.class,
					RingOfHaste.class,
					RingOfMight.class,
					
					RingOfSharpshooting.class,
					RingOfTenacity.class,
					RingOfWealth.class,
					
					魔攻之戒.class,
					装甲之戒.class,
					恢复之戒.class,
					极肚之戒.class,
					//
					六神之戒.class,

					强健之戒.class,
					钢壁之戒.class,
					身法之戒.class,

					府备之戒.class,
					汲取之戒.class,
					神知之戒.class,

					镜钓之戒.class,
					利害之戒.class,
					破防之戒.class,

					杀戮之戒.class,
					丛林之戒.class,
					法爆之戒.class,

					仓鼠之戒.class,
					果刚之戒.class,
					门神之戒.class,

			};
			RING.defaultProbs = new float[]{ 3, 3, 3,
											 3, 3, 3,
											 3, 3, 3,
											 3, 3, 3,
											 
											 3,3 ,3,3,

										 3,
										3,3,3,
										 3,3,3,
										 3,3,3,
										3,3,3,
					3,3,3,

			};
			RING.probs = RING.defaultProbs.clone();
			
			ARTIFACT.classes = new Class<?>[]{
					AlchemistsToolkit.class,//
					ChaliceOfBlood.class,//
					
					干枯玫瑰.class,//DriedRose NO!
					LloydsBeacon.class,//
					CapeOfThorns.class,//

					心之钢.class,//

					九龙拉管.class,//
					生命蜡烛.class,//
					灵魂焰灯.class,//
					虫箭.class,//

					EtherealChains.class,//
					HornOfPlenty.class,//
					MasterThievesArmband.class,//
					SandalsOfNature.class,//

					TalismanOfForesight.class,//
					TimekeepersHourglass.class,//
					UnstableSpellbook.class,//
					骷髅钥匙.class//
			};
			ARTIFACT.defaultProbs = new float[]{ 1, 1,
					1,1, 1,
					1,
					1, 1, 1,1,
					1, 1, 1, 1,
					1, 1,1,1 };
			ARTIFACT.probs = ARTIFACT.defaultProbs.clone();

			//Trinkets are unique like artifacts, but unlike them you can only have one at once
			//So we don't need the same enforcement of uniqueness
			TRINKET.classes = new Class<?>[]{
					RatSkull.class,
					巨大蟹钳.class,
					火毒箭矢.class,

					狂妄皇冠.class,
					真正护符.class,
					心源芯片.class,

					本命玉佩.class,
					皇室佩剑.class,
					断魂佛珠.class,

					世界时表.class,

					丛林玫瑰.class,
					中国国旗.class,
					优惠卡.class,

					ParchmentScrap.class,
					PetrifiedSeed.class,

					FerretTuft.class,
					宝石肛塞.class,
					
					ExoticCrystals.class,
					MossyClump.class,
					DimensionalSundial.class,
					
					ThirteenLeafClover.class,
					TrapMechanism.class,
					MimicTooth.class,
					
					WondrousResin.class,
					EyeOfNewt.class,
					SaltCube.class,
					
					VialOfBlood.class,
					ShardOfOblivion.class,
					ChaoticCenser.class,

					世界标尺.class,
					妖精粉尘.class,
					水晶碎块.class,
					重力场球.class,
					
					圣金之沙.class,
					精神支柱.class,
					虚无透纱.class,
					动力之靴.class,

					幸运硬币.class,
					磨刀石.class,
					角斗链枷.class,
					破损短剑.class,
					
					遗失符石.class,
					断骨法杖.class,
					骸骨左轮.class,
					血腥生肉.class,
					
					投机之剑.class,
					神圣之剑.class,
					男人国徽章.class,
					紫色心情.class,

					魔法飞刀.class,
					暗影飞刀.class,
					桃木剑.class,
					黑桃印记.class,

					红色高跟.class,
					丢失纹理.class,
					世界光源.class,
					绿箭口香糖.class,

					Tmod.class,
					锁精环.class,
					阴阳丝袜.class,
					阴阳猫袜.class,

					耐力叶子.class,
					闪亮石.class,
			};
			TRINKET.defaultProbs = new float[]{
					0,0,0,
					0,0,0,
					0,0,0,
					0,0,0,
					0,
												1, 1,1,1,
												
												1, 1, 1,
												1, 1, 1,
												1, 1, 1,
												1, 1, 1,

												1,1,1,1,
												1,1,1,1,
												1,1,1,1,
												1,1,1,1,
												1,1,1,1,
												1,1,1,1,
												1,1,1,1,

												1,1,1,1,
												1,1,


												};
			TRINKET.probs = TRINKET.defaultProbs.clone();

			for (Category cat : Category.values()){
				if (cat.defaultProbs2 != null){
					cat.defaultProbsTotal = new float[cat.defaultProbs.length];
					for (int i = 0; i < cat.defaultProbs.length; i++){
						cat.defaultProbsTotal[i] = cat.defaultProbs[i] + cat.defaultProbs2[i];
					}
				}
			}
		}
	}

	private static final float[][] floorSetTierProbs = new float[][] {
//			{40,30,20,10,01},
//			{30,40,30,20,05},
//			{10,30,40,30,10},
//			{05,20,30,40,30},
//			{01,10,20,30,40}

//			{40,30,20,10,00},
//			{30,40,30,20,10},
//			{20,30,40,30,20},
//			{10,20,30,40,30},
//			{00,10,20,30,40}

			{80, 15, 4, 1, 0},   // 1区
			{64, 20, 10, 5, 1},  // 2区
			{48, 25, 16, 9, 2},  // 3区
			{32, 30, 22, 13, 3}, // 4区
			{16, 35, 28, 17, 4}  // 5区

//			{0,75,20,4,1},
//			{0,25,50,20,5},
//			{0,0,40,50,10},
//			{0,0,20,40,40},
//			{0,0,0,20,80}


	};

	private static boolean usingFirstDeck = false;
	private static HashMap<Category,Float> defaultCatProbs = new LinkedHashMap<>();
	private static HashMap<Category,Float> categoryProbs = new LinkedHashMap<>();

	public static void fullReset() {
		usingFirstDeck = Random.Int(2) == 0;
		generalReset();
		for (Category cat : Category.values()) {
			cat.using2ndProbs =  cat.defaultProbs2 != null && Random.Int(2) == 0;
			reset(cat);
			if (cat.defaultProbs != null) {
				cat.seed = Random.Long();
				cat.dropped = 0;
			}
		}
	}

	public static void generalReset(){
		for (Category cat : Category.values()) {
			categoryProbs.put( cat, usingFirstDeck ? cat.firstProb : cat.secondProb );
			defaultCatProbs.put( cat, cat.firstProb + cat.secondProb );
		}
	}

	public static void reset(Category cat){
		if (cat.defaultProbs != null) {
			if (cat.defaultProbs2 != null){
				cat.using2ndProbs = !cat.using2ndProbs;
				cat.probs = cat.using2ndProbs ? cat.defaultProbs2.clone() : cat.defaultProbs.clone();
			} else {
				cat.probs = cat.defaultProbs.clone();
			}
		}
	}

	//reverts changes to drop chances generates by this item
	//equivalent of shuffling the card back into the deck, does not preserve order!
	public static void undoDrop(Item item){
		undoDrop(item.getClass());
	}

	public static void undoDrop(Class cls){
		for (Category cat : Category.values()){
			if (cls.isAssignableFrom(cat.superClass)){
				if (cat.defaultProbs == null) continue;
				for (int i = 0; i < cat.classes.length; i++){
					if (cls == cat.classes[i]){
						cat.probs[i]++;
					}
				}
			}
		}
	}
	
	public static Item random() {
		Category cat = Random.chances( categoryProbs );
		if (cat == null){
			usingFirstDeck = !usingFirstDeck;
			generalReset();
			cat = Random.chances( categoryProbs );
		}
		categoryProbs.put( cat, categoryProbs.get( cat ) - 1);

		if (cat == Category.SEED) {
			//We specifically use defaults for seeds here because, unlike other item categories
			// their predominant source of drops is grass, not levelgen. This way the majority
			// of seed drops still use a deck, but the few that are spawned by levelgen are consistent
			return randomUsingDefaults(cat);
		} else {
			return random(cat);
		}
	}

	public static Item random匕首(){
		return random匕首(Dungeon.相对层数() / 5);
	}

	public static Item random匕首(int floorSet){
		floorSet = (int)GameMath.gate(0, floorSet, floorSetTierProbs.length - 1);
		Class<?>[][] 阶 = new Class<?>[][]{
				new Class<?>[]{匕首.class, 指虎.class,
						小刺.class,HandAxe.class,
						Sickle.class, 小刀.class,
						木棍.class, 尼泊尔弯刀.class,
						RoundShield.class,Mace.class,
				},//1
				new Class<?>[]{Dagger.class, 小锥.class,
						Scimitar.class,锏.class,
						爪.class,Quarterstaff.class,
				},//2
				new Class<?>[]{Kunai.class, 破甲锥.class,
						Greatshield.class,三节棍.class,
				},//3
				new Class<?>[]{锯齿匕首.class,Gauntlet.class,
				},//4
				new Class<?>[]{骨刀.class, AssassinsBlade.class,
//						臻冰刃.class, 变态刀.class,
//						联合盾.class,星云拳套.class,
//						投掷手套.class,星云拳套.class,
//						疯狂斧.class,血荆棘.class,
				}//5
		};
		int tier = Random.chances(floorSetTierProbs[floorSet]);
		return (Item) Reflection.newInstance(阶[tier][Random.Int(阶[tier].length)]);
	}


	public static Item random枪械(){
		return random枪械(Dungeon.相对层数() / 5);
	}

	public static Item random枪械(int floorSet){
		floorSet = (int)GameMath.gate(0, floorSet, floorSetTierProbs.length - 1);
		Class<?>[][] 阶 = new Class<?>[][]{
				new Class<?>[]{
						P250.class,
						左轮.class,
						UZI.class,
						MP5.class,
				},//1
				new Class<?>[]{
						沙鹰.class,
						双管猎枪.class,
						汤姆逊.class,
						毛瑟.class,
				},//2
				new Class<?>[]{
						M4A1.class,
						AK47.class,
						QBZ95.class,
						M16.class,
				},//3
				new Class<?>[]{
						霰弹枪.class,
						枪98K.class,
						AWM.class,
				},//4
				new Class<?>[]{火炮.class,
				}//5
		};
		int tier = Random.chances(floorSetTierProbs[floorSet]);
		return (Item) Reflection.newInstance(阶[tier][Random.Int(阶[tier].length)]);
	}


	public static Item randomUsingDefaults(){
		return randomUsingDefaults(Random.chances( defaultCatProbs ));
	}
	
	public static Item random( Category cat ) {
		switch (cat) {
			case ARMOR:
				return randomArmor();
			case WEAPON:
				return randomWeapon();
			case ARTIFACT:
				Item item = randomArtifact();
				//if we're out of artifacts, return a ring instead.
				//do not use decks for that ring, as the # of artifacts genned can vary by gameplay
				return item != null ? item : randomUsingDefaults(Category.RING);
			default:

				if (cat.defaultProbs != null && cat.seed != null){
					Random.pushGenerator(cat.seed);
					for (int i = 0; i < cat.dropped; i++) Random.Long();
				}

				int i = Random.chances(cat.probs);
				if (i == -1) {
					reset(cat);
					i = Random.chances(cat.probs);
				}
				if (i >= cat.classes.length) i = cat.classes.length - 1;
				if (cat.defaultProbs != null) cat.probs[i]--;
				Class<?> itemCls = cat.classes[i];

				if (cat.defaultProbs != null && cat.seed != null){
					Random.popGenerator();
					cat.dropped++;
				}

				if (ExoticPotion.regToExo.containsKey(itemCls)){
					if (Random.Float() < ExoticCrystals.consumableExoticChance()){
						itemCls = ExoticPotion.regToExo.get(itemCls);
					}
				} else if (ExoticScroll.regToExo.containsKey(itemCls)){
					if (Random.Float() < ExoticCrystals.consumableExoticChance()){
						itemCls = ExoticScroll.regToExo.get(itemCls);
					}
				}

				return ((Item) Reflection.newInstance(itemCls)).random();
		}
	}

	//overrides any deck systems and always uses default probs
	// except for artifacts, which must always use a deck
	public static Item randomUsingDefaults( Category cat ){
		if (cat == Category.WEAPON){
			return randomWeapon(true);
		}  else if (cat.defaultProbs == null || cat == Category.ARTIFACT) {
			return random(cat);
		} else if (cat.defaultProbsTotal != null){
			return ((Item) Reflection.newInstance(cat.classes[Random.chances(cat.defaultProbsTotal)])).random();
		} else {
			Class<?> itemCls = cat.classes[Random.chances(cat.defaultProbs)];

			if (ExoticPotion.regToExo.containsKey(itemCls)){
				if (Random.Float() < ExoticCrystals.consumableExoticChance()){
					itemCls = ExoticPotion.regToExo.get(itemCls);
				}
			} else if (ExoticScroll.regToExo.containsKey(itemCls)){
				if (Random.Float() < ExoticCrystals.consumableExoticChance()){
					itemCls = ExoticScroll.regToExo.get(itemCls);
				}
			}

			return ((Item) Reflection.newInstance(itemCls)).random();
		}
	}
	
	public static Item random( Class<? extends Item> cl ) {
		return Reflection.newInstance(cl).random();
	}

	public static Item randomPotion(){
		return randomUsingDefaults(Category.POTION);
	}
	public static Item randomScroll(){
		return randomUsingDefaults(Category.SCROLL);
	}
	public static Item randomSeed(){
		return randomUsingDefaults(Category.SEED);
	}
	public static Item randomFood(){
		return randomUsingDefaults(Category.FOOD);
	}
	public static Armor randomArmor(){
		return randomArmor(Dungeon.相对层数() / 5,false);
	}
	
	public static Armor randomArmor(int floorSet) {
		return randomArmor(floorSet, false);
	}

	public static Armor randomArmor(int floorSet, boolean useDefaults) {

		floorSet = (int)GameMath.gate(0,floorSet,floorSetTierProbs.length-1);
		Armor a;
		if (useDefaults){
			a = (Armor)Reflection.newInstance(Category.ARMOR.classes[Random.chances(floorSetTierProbs[floorSet])]);
		} else {
			a = (Armor)Reflection.newInstance(Category.ARMOR.classes[floorSet]);//之前还有机会
		}

		a.random();
		return a;
	}

	public static final Category[] wepTiers = new Category[]{
			Category.WEP_T1,
			Category.WEP_T2,
			Category.WEP_T3,
			Category.WEP_T4,
			Category.WEP_T5
	};

	public static Weapon randomWeapon(){
		return randomWeapon(Dungeon.相对层数() / 5);
	}

	public static Weapon randomWeapon(int floorSet) {
		return randomWeapon(floorSet, false);
	}

	public static Weapon randomWeapon(boolean useDefaults) {
		return randomWeapon(Dungeon.相对层数() / 5, useDefaults);
	}
	
	public static Weapon randomWeapon(int floorSet, boolean useDefaults) {

		floorSet = (int)GameMath.gate(0,floorSet,floorSetTierProbs.length-1);
		
		Weapon w;
		if (useDefaults){
			w = (Weapon) randomUsingDefaults(wepTiers[Random.chances(floorSetTierProbs[floorSet])]);
		} else {
			w = (Weapon) random(wepTiers[floorSet]);//之前还有机会
		}
		if(Dungeon.更改玩法(更改玩法.循环周目)){
			w.level(Math.round(Random.IntRange(Dungeon.depth/25,Dungeon.depth/5)*(Dungeon.难度掉率(null)-1)));
		}
		return w;
	}
	
	public static Ring randomRing() {

		Category cat = Category.RING;

		if (cat.defaultProbs != null && cat.seed != null){
			Random.pushGenerator(cat.seed);
			for (int i = 0; i < cat.dropped; i++) Random.Long();
		}

		int i = Random.chances( cat.probs );

		if (cat.defaultProbs != null && cat.seed != null){
			Random.popGenerator();
			cat.dropped++;
		}

		//if no artifacts are left, return null
		if (i == -1){
			return null;
		}

		cat.probs[i]--;
		Ring r=(Ring) Reflection.newInstance((Class<? extends Ring>) cat.classes[i]).random();
		
		if(Dungeon.更改玩法(更改玩法.循环周目)){
			r.level(Math.round(Random.IntRange(Dungeon.depth/25,Dungeon.depth/5)*(Dungeon.难度掉率(null)-1)));
		}
		return r;

	}
	public static Wand randomWand() {

		Category cat = Category.WAND;

		if (cat.defaultProbs != null && cat.seed != null){
			Random.pushGenerator(cat.seed);
			for (int i = 0; i < cat.dropped; i++) Random.Long();
		}

		int i = Random.chances( cat.probs );

		if (cat.defaultProbs != null && cat.seed != null){
			Random.popGenerator();
			cat.dropped++;
		}

		//if no artifacts are left, return null
		if (i == -1){
			return null;
		}

		cat.probs[i]--;
		Wand w= (Wand) Reflection.newInstance((Class<? extends Wand>) cat.classes[i]).random();
		
		if(Dungeon.更改玩法(更改玩法.循环周目)){
			w.level(Math.round(Random.IntRange(Dungeon.depth/25,Dungeon.depth/5)*(Dungeon.难度掉率(null)-1)));
		}
		return w;
	}
	//enforces uniqueness of artifacts throughout a run.
	public static Artifact randomArtifact() {

		Category cat = Category.ARTIFACT;

		if (cat.defaultProbs != null && cat.seed != null){
			Random.pushGenerator(cat.seed);
			for (int i = 0; i < cat.dropped; i++) Random.Long();
		}

		int i = Random.chances( cat.probs );

		if (cat.defaultProbs != null && cat.seed != null){
			Random.popGenerator();
			cat.dropped++;
		}

		//if no artifacts are left, return null
		if (i == -1){
			return null;
		}

		cat.probs[i]--;
		return (Artifact) Reflection.newInstance((Class<? extends Artifact>) cat.classes[i]).random();

	}

	public static boolean removeArtifact(Class<?extends Artifact> artifact) {
		Category cat = Category.ARTIFACT;
		for (int i = 0; i < cat.classes.length; i++){
			if (cat.classes[i].equals(artifact) && cat.probs[i] > 0) {
				cat.probs[i] = 0;
				return true;
			}
		}
		return false;
	}

	private static final String FIRST_DECK = "first_deck";
	private static final String GENERAL_PROBS = "general_probs";
	private static final String CATEGORY_PROBS = "_probs";
	private static final String CATEGORY_USING_PROBS2 = "_using_probs2";
	private static final String CATEGORY_SEED = "_seed";
	private static final String CATEGORY_DROPPED = "_dropped";

	public static void storeInBundle(Bundle bundle) {
		bundle.put(FIRST_DECK, usingFirstDeck);

		Float[] genProbs = categoryProbs.values().toArray(new Float[0]);
		float[] storeProbs = new float[genProbs.length];
		for (int i = 0; i < storeProbs.length; i++){
			storeProbs[i] = genProbs[i];
		}
		bundle.put( GENERAL_PROBS, storeProbs);

		for (Category cat : Category.values()){
			if (cat.defaultProbs == null) continue;

			bundle.put(cat.name().toLowerCase() + CATEGORY_PROBS, cat.probs);

			if (cat.defaultProbs2 != null){
				bundle.put(cat.name().toLowerCase() + CATEGORY_USING_PROBS2, cat.using2ndProbs);
			}

			if (cat.seed != null) {
				bundle.put(cat.name().toLowerCase() + CATEGORY_SEED, cat.seed);
				bundle.put(cat.name().toLowerCase() + CATEGORY_DROPPED, cat.dropped);
			}
		}
	}

	public static void restoreFromBundle(Bundle bundle) {
		fullReset();

		usingFirstDeck = bundle.getBoolean(FIRST_DECK);

		if (bundle.contains(GENERAL_PROBS)){
			float[] probs = bundle.getFloatArray(GENERAL_PROBS);
			if (probs.length == Category.values().length) {
				for (int i = 0; i < probs.length; i++) {
					categoryProbs.put(Category.values()[i], probs[i]);
				}
			}
		}

		for (Category cat : Category.values()){
			if (bundle.contains(cat.name().toLowerCase() + CATEGORY_PROBS)){
				float[] probs = bundle.getFloatArray(cat.name().toLowerCase() + CATEGORY_PROBS);
				if (cat.defaultProbs != null && probs.length == cat.defaultProbs.length){
					cat.probs = probs;
				}
				if (bundle.contains(cat.name().toLowerCase() + CATEGORY_USING_PROBS2)){
					cat.using2ndProbs = bundle.getBoolean(cat.name().toLowerCase() + CATEGORY_USING_PROBS2);
				} else {
					cat.using2ndProbs = false;
				}
				if (bundle.contains(cat.name().toLowerCase() + CATEGORY_SEED)){
					cat.seed = bundle.getLong(cat.name().toLowerCase() + CATEGORY_SEED);
					cat.dropped = bundle.getInt(cat.name().toLowerCase() + CATEGORY_DROPPED);
				}

				//pre-v3.3.0 conversion for artifacts (addition of tome and key)
				if (cat == Category.ARTIFACT && probs.length != cat.defaultProbs.length){
					int keyIDX = 9;
					int j = 0;
					for (int i = 0; i < probs.length; i++){
						if (j == keyIDX){
							cat.probs[j] = 1;
							j++;
						}
						cat.probs[j] = probs[i];
						j++;
					}
				}

			}
		}
		
	}
}
