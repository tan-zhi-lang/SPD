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

import static com.shatteredpixel.shatteredpixeldungeon.Dungeon.hero;
import static com.shatteredpixel.shatteredpixeldungeon.Dungeon.时间;
import static com.shatteredpixel.shatteredpixeldungeon.Dungeon.背包格子;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.GamesInProgress;
import com.shatteredpixel.shatteredpixeldungeon.Rankings;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Blob;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Electricity;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Fire;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Freezing;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.SacrificialFire;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.ToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AdrenalineSurge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Amok;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ArtifactRecharge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AscensionChallenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Awareness;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bless;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.BlobImmunity;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corrosion;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Corruption;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.任务病毒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.击杀累计;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.受伤累计;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.吸收痛苦;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.回血累计;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.守护灵次数;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.快炖;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.慢炖;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.暴击律动;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.暴雨层;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.泰坦的坚决;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.物法皆修;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.登神长阶;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.经验累计;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.罪恶快感;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.踢踏舞;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.高压锅;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名.黑暗收割;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Cripple;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Degrade;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Drowsy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Foresight;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.GreaterHaste;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.HeroDisguise;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.HoldFast;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invulnerability;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Levitation;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Light;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LostInventory;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicalSight;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MindVision;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Ooze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.PhysicalEmpower;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Recharging;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Roots;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Shadows;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.TimeStasis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vertigo;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vulnerable;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.WarpBeaconTracker;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.火毒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.灵焰;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.燥热;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Regeneration;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.圣盾;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.幽灵保护;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.怒气;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Barrier;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.不灭之握冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.专注;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.丛刃;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.丛刃冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.仙法;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.光盾打击冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.冥想;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.吸元秘术冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.回力OK标冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.外交豁免;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.守护天使冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.心之钢冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.无形威胁;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.无终恨意冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.星蚀;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.星蚀冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.月影神读;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.死亡荣耀;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.疾射火炮;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.神圣干预冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.装甲冲击;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.赐死剑气冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.连拨击锤上冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.连拨击锤下冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.连拨击锤右冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.连拨击锤左冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.量子计算冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.鬼刀;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.麒麟骨;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.无名.黑暗收割冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.替身保护;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.塔防波次;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.广告15秒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.广告复活冷却;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.开局属性更新;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.必定命中;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.必定暴击;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.战斗状态;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.被发现;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.调试海克斯;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.调试物品;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.连杀状态;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.静止状态;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Haste;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.死舞;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.SoulMark;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.老婆保护;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Momentum;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MonkEnergy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.职业.多面手施法;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.职业.征服;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.职业.时间能力;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Combo;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.ArmorAbility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.Challenge;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.ElementalStrike;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.土遁;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.圣光;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.尘遁;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.掌心雷;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.木遁;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.死血;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.火墙术;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.火球术;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.痛命;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.符咒;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.赐福;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.风刃;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.DM0;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Elemental;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Monk;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Piranha;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Rat;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Snake;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.TransmogRat;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Wraith;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.NPC;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.塔防阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.白猫;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.毒气宝箱怪;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.超级魔法绵羊;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Flare;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;
import com.shatteredpixel.shatteredpixeldungeon.effects.MagicMissile;
import com.shatteredpixel.shatteredpixeldungeon.effects.Pushing;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.SpellSprite;
import com.shatteredpixel.shatteredpixeldungeon.effects.Splash;
import com.shatteredpixel.shatteredpixeldungeon.effects.Swap;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.SparkParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.万剑归宗;
import com.shatteredpixel.shatteredpixeldungeon.effects.天降;
import com.shatteredpixel.shatteredpixeldungeon.items.Ankh;
import com.shatteredpixel.shatteredpixeldungeon.items.BrokenSeal;
import com.shatteredpixel.shatteredpixeldungeon.items.Dewdrop;
import com.shatteredpixel.shatteredpixeldungeon.items.EnergyCrystal;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap.Type;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.LiquidMetal;
import com.shatteredpixel.shatteredpixeldungeon.items.Stylus;
import com.shatteredpixel.shatteredpixeldungeon.items.TengusMask;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClassArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.元法;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.同位素;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.晦暗;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.涌流;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Viscosity;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.臃肿;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.Swiftness;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.巫服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.忍服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.披风;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.武服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.法袍;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.祭服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.训服;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.连裙;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.铠甲;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.风衣;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.魔披;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.ChaliceOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.MasterThievesArmband;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.SandalsOfNature;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HornOfPlenty;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.九龙拉管;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.叛忍护额;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.召唤物品;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.四叶草法典;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.心之钢;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CloakOfShadows;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.灵魂焰灯;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.AlchemistsToolkit;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.生命蜡烛;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HolyTome;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.CapeOfThorns;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.EtherealChains;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.骷髅钥匙;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.鬼帝钟;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.MagicalHolster;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Berry;
import com.shatteredpixel.shatteredpixeldungeon.items.food.蛋糕;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.Guidebook;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.CrystalKey;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.GoldenKey;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.IronKey;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.Key;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.SkeletonKey;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.WornKey;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfFeatherFall;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.exotic.PotionOfDivineInspiration;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.DarkGold;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.EscapeCrystal;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.DwarfToken;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfTenacity;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.丛林之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.仓鼠之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.六神之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.利害之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAccuracy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfArcana;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.强健之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.恢复之戒;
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
import com.shatteredpixel.shatteredpixeldungeon.items.rings.身法之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.钢壁之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.镜钓之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.门神之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEvasion;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.魔攻之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfChallenge;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfSirensSong;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfMetamorphosis;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMagicMapping;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.Runestone;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfBlink;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.EyeOfNewt;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ThirteenLeafClover;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Tmod;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Trinket;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界光源;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界时表;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界标尺;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.丢失纹理;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.中国国旗;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.动力之靴;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.妖精粉尘;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.宝石肛塞;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.巨大蟹钳;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.心源芯片;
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
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.神圣之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.紫色心情;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.红色高跟;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.绿箭口香糖;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.耐力叶子;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.虚无透纱;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.角斗链枷;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.遗失符石;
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
import com.shatteredpixel.shatteredpixeldungeon.items.wands.三重爪击;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.冰海法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.影织法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.攻击力;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.新月护卫;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.无畏冲锋;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.果决攻击;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.棱镜法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.潮霆法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.灵月法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.烈焰法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfFireblast;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.生命力;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.落石法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.防御力;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.风斩电刺;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Evan破碎之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Kinetic;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Grim;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.enchantments.Shocking;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.魔法箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.下界合金剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.修理扳手;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.变态刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.HeavyBoomerang;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.圣剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.地裂镰;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.大肉棒;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.寒冰镖;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.岩砾;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Greatsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.弹药;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.挑战奖杯;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.无尽之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.无影剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.末地烛剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.弹弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.枪械;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Katana;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.海神三叉戟;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.火焰剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.灵鞭;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.炼狱铲;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.猩红散华;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.玉龙;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.ThrowingStone;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.破败王剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.神之放大镜;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.联合盾;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.诅咒之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Rapier;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.金铲铲;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.钻石镐;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.铜钱剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Pickaxe;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.闪电双截棍;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.阴阳棋子;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.隐名刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.饮血之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.魄罗;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.龙牙锤;
import com.shatteredpixel.shatteredpixeldungeon.items.未来空间器;
import com.shatteredpixel.shatteredpixeldungeon.items.Waterskin;
import com.shatteredpixel.shatteredpixeldungeon.items.涂药.电击药物;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.坠牢之星;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.属性锻造器;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯宝典;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯秘卷;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯移除器;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.生命水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.用品;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.红包;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.贤者之石;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.超级升级符石;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.LastLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.MiningLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.WeakFloorRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.ConeAOE;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.ShadowCaster;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.scenes.AlchemyScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.ui.AttackIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.StatusPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.TargetHealthIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog2;
import com.shatteredpixel.shatteredpixeldungeon.utils.Holiday;
import com.shatteredpixel.shatteredpixeldungeon.utils.游戏日志;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndHero;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndResurrect;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTradeItem;
import com.shatteredpixel.shatteredpixeldungeon.windows.Wnd选择物品;
import com.shatteredpixel.shatteredpixeldungeon.windows.应对使用;
import com.shatteredpixel.shatteredpixeldungeon.windows.新手引导;
import com.shatteredpixel.shatteredpixeldungeon.元素类型;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.简易轻松;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.shatteredpixel.shatteredpixeldungeon.高玩禁止;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.audio.Music;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.tweeners.Delayer;
import com.watabou.utils.BArray;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.GameMath;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Point;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

public class Hero extends Char {

    {
        actPriority = HERO_PRIO;

        alignment = Alignment.ALLY;
    }

    public static final int 最大等级 = 25;

    private static final float TIME_TO_REST = 1f;
    private static final float TIME_TO_SEARCH = 2f;
    private static final float HUNGER_FOR_SEARCH = 6f;

    public HeroClass heroClass = HeroClass.NONE;
    public HeroClass heroClass蜕变 = HeroClass.NONE;
    public HeroSubClass subClass = HeroSubClass.NONE;
    public ArmorAbility armorAbility = null;
    public ArrayList<LinkedHashMap<Talent, Integer>> talents = new ArrayList<>();
    public LinkedHashMap<Talent, Talent> metamorphedTalents = new LinkedHashMap<>();

    private int 最大命中 = 0;
    private int 最大闪避 = 0;
    public int 自升 = 0;
    public float 之前健身= 0;
    public float 现在健身= 0;
    public float 大小成长= 0;
    public float 缩小引擎= 0;
    public float 坦克引擎= 0;
    public float 巨物= 0;
    public float 击杀数量= 0;
    public float 属性翻倍= 1;
    public float 寸止= 1;
    public boolean[] 天赋 = {false,false,false,false,false,};
    public boolean 进阶 = false;
    public boolean 奥术 = false;
    public boolean 生化 = true;
    public Class 适应性头盔 = null;
    public String 备注="";
    public String 名字="";
    public boolean 第1层天赋 = false;
    public boolean 第2层天赋 = false;
    public float 幸运值 = 0;
    //region 海克斯
    public ArrayList<Class> 击杀表 = new ArrayList<>();
    public HashMap<String, Integer> 海克斯表 = new HashMap<>();

    public void put1(String s,int 权重,int 获得){
        海克斯表.put(s,100+权重*10+获得);
    }
    public void put1(String s,int 权重){
        海克斯表.put(s,100+权重*10+0);
    }
    public void put2(String s,int 权重,int 获得){
        海克斯表.put(s,200+权重*10+获得);
    }
    public void put2(String s,int 权重){
        海克斯表.put(s,200+权重*10+0);
    }
    public void put3(String s,int 权重,int 获得){
        海克斯表.put(s,300+权重*10+获得);
    }
    public void put3(String s,int 权重){
        海克斯表.put(s,300+权重*10+0);
    }

    public void 海克斯重置(){
        //put1
        {
            put1("孤勇者",2);
            put1("攻击物是水滴",2);
            put1("十指连心",2);
            put1("溺水之赠礼",2);
            put1("死亡荣耀",2);
            put1("巫妖大脑",2);
            put1("喷射",2);
            put1("Red之滚石",2);
            put1("巨剑术",2);
            put1("灵能投射器",2);
            put1("签到系统",2);
            put1("野火烧不尽",2);
            put1("自我改造",2);
            put1("升级升级:生命",2);
            put1("升级升级:命中",2);
            put1("升级升级:闪避",2);
            put1("饿啊",2);
            put1("虚空袋",2);
            put1("内部传感器",2);
            put1("叶绿体",2);
            put1("你已有取死之道",2);
            put1("不再错过海克斯",2);
            put1("我让你诅咒",2);
            put1("命运绳子",2);
            put1("生命渗透压",2);
            put1("股市",2);
            put1("动漫量",2);
            put1("期货季节",2);
            put1("远航",2);
            put1("法杖工具人",2);
            put1("自然即是治愈",2);
            put1("双手武器专家",2);
            put1("气功",2);
            put1("偷袭",2);
            put1("升级金液",2);
            put1("鞋底抹油",2);
            put1("吃货",2);
            put1("步步高升",2);
            put1("月影神读",2);
            put1("坠入深渊",2);
            put1("血条剑",2);
            put1("AI脑",2);
            put1("俺的血条",2);
            put1("人工肌肉",2);
            put1("止渴",2);
            put1("标局",2);
            put1("升级升级:防御",2);
            put1("升级升级:攻击",2);
            put1("死歌",2);
            put1("暴杀",2);
            put1("顺子",2);
            put1("对子",2);
            put1("击暴",2);
            put1("麒麟骨",2);
            put1("重扔",2);
            put1("忍者恢复",2);
            put1("湿了",2);
            put1("寸止",2);
            put1("毁灭高潮",2);
            put1("王炸",2);
            put1("紫极魔瞳",2);
            put1("任务:病毒",2);
            put1("升级升级卷轴:武器专精",2);
            put1("升级升级卷轴:法杖专精",2);
            put1("这是不是太隐晦了",2);
            put1("只要1级海克斯",2);
            put1("春暖花开",2);
            put1("初生之誓",2);
            put1("进攻是最好的防御",2);
            put1("爆伤",2);
            put1("艾哲红石",2);
            put1("第一滴血",2);
            put1("贯穿星辰",2);
            put1("脆皮秒了",2);
            put1("铁男单挑竞技场",2);
            put1("逃脱者",2);
            put1("升级升级:力量",2);
            put1("升级升级:魔力",2);
            put1("真穿甲流",2);
            put1("神赐",2);
            put1("算你倒霉",2);
            put1("溜冰",2);
            put1("鹰头猫",2);
            put1("占位符",2);
            put1("独眼",2);
            put1("坚韧之躯",2);
            put1("手慢无",2);
            put1("致命",2);
            put1("坚固",2);
            put1("升级水:纯水",2);
            put1("瞄准脑袋",2);
            put1("凯旋",2);
            put1("阿玛特拉斯",2);
            put1("装备大师",2);
            put1("随行圣器",2);
            put1("给你打成折叠屏",2);
            put1("暗裔恶魔",2);
            put1("地牢原点",2);
            put1("贪婪之握",2);
            put1("杰作锻造锤",2);
            put1("作弊:我能回城",2);
            put1("面壁者",2);
            put1("原神:不屈",2);
            put1("盈能攻击！",2);
            put1("给我暴！",2);
            put1("黑洞",2);
            put1("无畏北伐",2);
            put1("农夫三拳",2);
            put1("砸开那颗蛋",2);
            put1("绝对爆率",2);
            put1("行万里路",2);
            put1("宇宙安全声明",2);
            put1("偷偷变强一鸣惊人",2);
            put1("烈士墓",2);
            put1("吸元秘术",2);
            put1("没事就吃浆果",2);
            put1("赐死剑气",2);
            put1("神射法师",2);
            put1("虚空灌注",2);
            put1("邦！",2);
            put1("专横",2);
            put1("严厉斥责",2);
            put1("神速力",2);
            put1("三国杀:黄盖",2);
            put1("三国杀:华佗",2);
            put1("三国杀:赵云",2);
            put1("三国杀:司马懿",2);
            put1("我让你额啊",2);
            put1("暴雨",2);
            put1("双重打击",2);
            put1("大赦天下",2);
            put1("双重暴击",2);
            put1("三重暴击",2);
            put1("明牌",2);
            put1("致盲",2);
            put1("伤敌100自损100",2);
            put1("风暴",2);
            put1("奉献",2);
            put1("苦行僧",2);
            put1("高倍望远镜",2);
            put1("真大力之泉",2);
            put1("幸不辱命",2);
            put1("劣变",2);
            put1("玉足",2);
            put1("一剑破万法",2);
            put1("混沌",2);
            put1("勇气",2);
            put1("我让你跑",2);
            put1("饿死鬼投胎",2);
            put1("我让你破坏",2);
            put1("夜狩",2);
            put1("我让你闪避",2);
            put1("大力",2);
            put1("一口吃得成大胖子",2);
            put1("真:吸血鬼",2);
            put1("任务:海克斯获取",2);
            put1("泰君",2);
            put1("大胃王",2);
            put1("胡来的左手",2);
            put1("双剑华斩",2);
            put1("右手麒麟臂",2);
            put1("备用治疗药剂",2);
            put1("备用口粮",2);
            put1("你已经是一名成熟的英雄了",2);
            put1("急急小子",2);
            put1("俺是一个大信球",2);
            put1("wc冰!",2);
            put1("2233暴击",2);
            put1("幻影突袭",2);
            put1("血腥洞察",2);
            put1("侧滑",2);
            put1("燕返",2);
            put1("晶体护甲",2);
            put1("吃虫饱兰博",2);
            put1("升级综合属性",2);
            put1("缩小射线",2);
            put1("子时已到",2);
            put1("巫师式思考",2);
            put1("伶俐斗士",2);
            put1("加倍",2);
            put1("坚定风采",2);
            put1("仿生:巨钳螃蟹",2);
            put1("狂热者",2);
            put1("磨刀霍霍向猪羊",2);
            put1("冰寒",2);
            put1("我是瘦子",2);
            put1("面包和黄油",2);
            put1("面包和奶酪",2);
            put1("面包和果酱",2);//12
            put1("药剂赌狗",2);
            put1("物品赌狗",2);
            put1("卷轴赌狗",2);
            put1("牙结石",2);
            put1("你好我能换个位置吗",2);
            put1("鬼刀一开看不见",2);
            put1("先攻",2);
            put1("升级防具:护甲",2);
            put1("装备死亡之舞",2);
            put1("唯物主义者",2);
            put1("控鹤擒龙",2);
            put1("地牢圈传来噩耗",2);
            put1("屠夫",2);
            put1("什么档次也配和我同等级",2);
            put1("血气方刚",2);
            put1("升级死神镰刀",2);
            put1("电能震荡",2);
            put1("升级破碎像素地牢",2);
            put1("专注",2);
            put1("鬼影迷踪",2);
            put1("收集者",2);
            put1("骰子收集者",2);
            put1("升级全能吸血",2);
            put1("吸吸物质为俊杰",2);
            put1("力速双A替身",2);
            put1("小怪猎手",2);
            put1("猛攻",2);
            put1("风语者的祝福",2);
            put1("残暴之力",2);
            put1("唯快不破",2);
            put1("什么都没有",2);
            put1("橡皮长枪手",2);
            put1("佯攻",2);
            put1("捐赠",2);
            put1("接二连三",2);
            put1("珠光护手",2);
            put1("实用海克斯移除器",2);
            put1("海克斯秘卷移除器",2);
            put1("易损",2);
            put1("嗜血",2);
            put1("木之虚幻",2);
            put1("水之虚幻",2);
            put1("虚幻武器",2);
            put1("左拳伤害高右拳高伤害",2);
            put1("会心防御",2);
            put1("会心治疗",2);
            put1("会心闪避",2);
            put1("穿甲的宠爱",2);
            put1("远视人启动",2);
            put1("乌龟",2);
            put1("失败的Man",2);
            put1("止戈",2);
            put1("末法",2);
            put1("力量的爆发",2);
            put1("速度的承载",2);
            put1("战场Boss",2);
            put1("树懒转世",2);
            put1("铁布衫",2);
            put1("龙鳞甲",2);
            put1("魔法披风",2);
            put1("急救用具",2);
            put1("一板一眼",2);
            put1("暴风吸入",2);
            put1("神圣的宠爱",2);
            put1("灵巧",2);
            put1("瞄准镜",2);
            put1("虚空之眼",2);
            put1("纪元",2);
            put1("饭桶",2);
            put1("鉴定的宠爱",2);
            put1("祛邪的宠爱",2);
            put1("最终祝福",2);
            put1("由暴生急",2);
            put1("交锋",2);
            put1("钢铁意志",2);
            put1("战斗狂怒",2);
            put1("魔法转物理",2);
            put1("点亮他们",2);
            put1("尖端发明家",2);
            put1("魔术回路",2);
            put1("死神",2);
            put1("我有一剑",2);
            put1("我懂个锤子",2);
            put1("盘古开天",2);
            put1("齐天大圣",2);
            put1("闪电五连鞭",2);
            put1("我身为汽车维修",2);
            put1("站在布隆后面",2);
            put1("真我的刀盾",2);
            put1("对冲基金",2);
            put1("来互秒",2);
            put1("超级背包",2);
            put1("时来运转",2);
            put1("小源魔力",2);
            put1("不耐揍的敌人",2);
            put1("货币互通",2);
            put1("千里眼顺风耳",2);
            put1("轮回",2);
            put1("背水一战",2);
            put1("戒指的宠爱",2);
            put1("额外闪现",2);
            put1("古式佳酿",2);
            put1("虔焚之热",2);
            put1("摸金校尉",2);
            put1("羽落的宠爱",2);
            put1("豪赌",2);
            put1("自杀式攻击",2);
            put1("大难不死必有后福",2);
            put1("冰霜之书",2);
            put1("怕光",2);
            put1("心灵净化",2);
            put1("火把之神的馈赠",2);
            put1("全能石",2);
            put1("玻璃大炮",2);
            put1("不全能吸血",2);
            put1("升级便无敌的我",2);
            put1("永不动摇",2);
            put1("太有用了",2);
            put1("5阶武器库",2);
            put1("法杖库",2);
            put1("戒指库",2);
            put1("来吧老弟",2);
            put1("黑幕",2);
            put1("天狗的宠爱",2);
            put1("黄金幻影忍者",2);
            put1("保底机制",2);
            put1("刃下生风",2);
            put1("无法上吊之物",2);
            put1("神圣干预",2);
            put1("回力OK标",2);
            put1("穿针引线",2);
            put1("石头剪刀布",2);
            put1("畸变选择",2);
            put1("起源:切断与结合",2);
            put1("快手",2);
            put1("炸死这群王八蛋",2);
            put1("蜂后",2);
            put1("投影魔术",2);
            put1("炸弹狂人",2);
            put1("适应性头盔",2);
            put1("彼岸",2);
            put1("民以食为天",2);
            put1("魔术基盘",2);
            put1("尊我为王",2);
            put1("黑市:升级卷轴",2);
            put1("黑市:潜力药剂",2);
            put1("黑市:六神之戒",2);
            put1("幸运",2);
            put1("M4A1仲达",2);
            put1("好记性如烂笔头",2);
            put1("M4A1星象",2);
            put1("溢流",2);
            put1("起源:剑",2);
            put1("恢复恢复",2);
            put1("星星之火可以燎原",2);
            put1("拿来吧你",2);
            put1("食以民为天",2);
            put1("吞噬星空",2);
            put1("家园卫士",2);
            put1("生命跃动",2);
            put1("击杀获得护盾",2);
            put1("罪恶快感",2);
            put1("炼狱绳",2);
            put1("迅雷不及掩耳",2);
            put1("043809438",2);
            put1("雌雄同体",2);
            put1("狂暴",2);
            put1("玩命",2);
            put1("细嚼慢咽",2);
            put1("什么档次也配跟我在草丛",2);
            put1("跟着我左手右手一个慢动作",2);
            put1("死腿快跑啊",2);
            put1("打野",2);
            put1("燃血法",2);
            put1("白骨皮肉",2);
            put1("附魔神剑",2);
            put1("免疫学",2);
            put1("动力法术学",2);
            put1("水到渠成",2);
            put1("属性叠",2);
            put1("草上飞",2);
            put1("手银",2);
        }
        //put2
        {
            put2("水之瞬移",2);
            put2("草之瞬移",2);
            put2("门之瞬移",2);
            put2("原初海克斯",2);
            put2("装甲冲击",2);
            put2("大腕",2);
            put2("屹立不倒",2);
            put2("时间就是金钱",2);
            put2("元素反应",2);
            put2("我是色批",2);
            put2("水鬼",2);
            put2("万剑归宗",2);
            put2("背包砸死他",2);
            put2("随身仓库",2);
            put2("安内",2);
            put2("敏敏敏敏敏敏敏",2);
            put2("暴击邦！",2);
            put2("登神长阶",2);
            put2("人皇步",2);
            put2("还是躲在水里最自在",2);
            put2("不灭之握",2);
            put2("六脉神剑",2);
            put2("仆从大师",2);
            put2("太玄经",2);
            put2("越女剑法",2);
            put2("心之疗",2);
            put2("士兵男孩",2);
            put2("心之力",2);
            put2("广告复活",2);
            put2("死亡复活",2);
            put2("高帧战士",2);
            put2("花岗岩护盾",2);
            put2("追雷赶电靴",2);
            put2("追上命都给你噢",2);
            put2("给我砸",2);
            put2("倘若我说我绷住了呢",2);
            put2("无限变强",2);
            put2("好运来",2);
            put2("未知防御",2);
            put2("综合公式",2);
            put2("术士果汁盒",2);
            put2("升级升级卷轴:自升",2);
            put2("升级升级:幸运",2);
            put2("光合作用",2);
            put2("哎哟我的硬币",2);
            put2("升级升级:暴击",2);
            put2("溶烛化紫",2);
            put2("高压锅",2);
            put2("猩红诅咒",2);
            put2("狂怒攻击",2);
            put2("英雄平衡性增益",2);
            put2("你才是老鬼",2);
            put2("太合理了",2);
            put2("得劲儿魔法",2);
            put2("猩红之力",2);
            put2("三国杀:吕布",2);
            put2("法态:穿透",2);
            put2("这不合理",2);
            put2("露出癖",2);
            put2("这波不活了",2);
            put2("这太几把黄了",2);
            put2("灵魂熔炉",2);
            put2("抓住未来",2);
            put2("诚信互钢",2);
            put2("过敏性鼻炎",2);
            put2("你只是失去了生命",2);
            put2("主角模板",2);
            put2("无形威胁",2);
            put2("超级加倍",2);
            put2("雷霆腰带",2);
            put2("大墟",2);
            put2("狂战之怒",2);
            put2("雷霆大A",2);
            put2("丘比",2);
            put2("铁板鞋",2);
            put2("魔法箭矢",2);
            put2("凡灵双剑",2);
            put2("装备黄金之心",2);
            put2("持久战",2);
            put2("丛刃",2);
            put2("强攻",2);
            put2("黑暗收割",2);
            put2("三人",2);
            put2("泰坦的坚决",2);
            put2("爬楼",2);
            put2("读万卷书",2);
            put2("我不是药王",2);
            put2("光盾打击",2);
            put2("灵魂虹吸",2);
            put2("揠苗助攻",2);
            put2("砍倒",2);
            put2("威慑纪元",2);
            put2("守护灵",2);
            put2("多兰剑",2);
            put2("多兰盔",2);
            put2("疾风步",2);
            put2("守护天使",2);
            put2("浪客之道",2);
            put2("缚法宝珠",2);
            put2("双发快射",2);
            put2("海克斯获取:经验",2);
            put2("海克斯获取:强制贸易",2);
            put2("海克斯获取:强制炼金",2);
            put2("海克斯获取:锻炼",2);
            put2("海克斯获取:学习",2);
            put2("虚空腐蚀",2);
            put2("肉鸽:武器",2);
            put2("我让你饥饿",2);
            put2("纯粹主义术师",2);
            put2("连锁闪电",2);
            put2("万世催化石",2);
            put2("我的眼就算尺度",2);
            put2("穿山甲",2);
            put2("心寒",2);
            put2("真以身做法",2);
            put2("星界躯体",2);
            put2("没有魔力的魔法帝",2);
            put2("附魔剑",2);
            put2("天材地宝",2);
            put2("勤劳的一天",2);
            put2("飞机手",2);
            put2("修罗血场",2);
            put2("左撇子",2);
            put2("海克斯获取:任务",2);
            put2("贤者之石",2);
            put2("米4达",2);
            put2("超强大脑",2);
            put2("我还以为减速带呢",2);
            put2("你也不想被发现吧",2);
            put2("短跑壮如牛长跑瘦如猴",2);
            put2("谁说女子不如男",2);
            put2("高级5阶武器库",2);
            put2("高级法杖库",2);
            put2("高级戒指库",2);
            put2("健身",2);
            put2("宝库",2);
            put2("海克斯收集家",2);
            put2("魔法帝",2);
            put2("台风",2);
            put2("III型药剂",2);
            put2("冥想",2);
            put2("升级经验",2);
            put2("升级海克斯",2);
            put2("飞升",2);
            put2("全副武装",2);
            put2("淬体",2);
            put2("深渊的宠爱",2);
            put2("陷阱的宠爱",2);
            put2("流水的宠爱",2);
            put2("神殿的宠爱",2);
            put2("范围的宠爱",2);
            put2("装备融合",2);
            put2("起源:进食",2);
            put2("轻音战士",2);
            put2("草木的宠爱",2);
            put2("临终轻语",2);
            put2("暴击率的宠爱",2);
            put2("防御转魔抗",2);
            put2("新命运",2);
            put2("升级缝合像素地牢",2);
            put2("即死",2);
            put2("攻击Bug",2);
            put2("升级升级:吸血",2);
            put2("无休回复",2);
            put2("攻守兼备",2);
            put2("死亡之环",2);
            put2("我的刀盾",2);
            put2("我不是药神",2);
            put2("时间之神白野",2);
            put2("轻装上阵",2);
            put2("巨人杀手",2);
            put2("友好老鬼",2);
            put2("刷新海克斯",2);
            put2("嘟嘟哒嘟嘟哒",2);
            put2("灵感咕力咕力咕力灵感菇",2);
            put2("夺金",2);
            put2("青青子衿悠悠我心",2);
            put2("骷髅打金服",2);
            put2("护甲是生命",2);
            put2("力量的护甲",2);
            put2("海克斯获取:血祭",2);
            put2("护甲的力量",2);
            put2("装备疾射火炮",2);
            put2("砍伤",2);
            put2("狂怒",2);
            put2("裁决使",2);
            put2("老练狙神",2);
            put2("海克斯获取:收获",2);
            put2("海克斯获取:幸运",2);
            put2("叠角龙",2);
            put2("繁花的宠爱",2);
            put2("草丛伦",2);
            put2("!!!",2);
            put2("???",2);
            put2("献血",2);
            put2("击杀击杀",2);
            put2("痛苦",2);
            put2("重量级打击手",2);
            put2("真战士",2);
            put2("武器>防具",2);
            put2("混乱",2);
            put2("小型打击",2);
            put2("吸血鬼",2);
            put2("渴血",2);
            put2("装备无穷饥渴",2);
            put2("关键暴击",2);
            put2("暴击律动",2);
            put2("超级玻璃大炮",2);
            put2("装备无终恨意",2);
            put2("慢炖",2);
            put2("快炖",2);
            put2("万用瞄准镜",2);
            put2("攻击转防御",2);
            put2("防御转攻击",2);
            put2("武器收集家",2);
            put2("防具收集家",2);
            put2("法杖收集家",2);
            put2("神器收集家",2);
            put2("闪电打击",2);
            put2("动物园园长",2);
            put2("海妖杀手",2);
            put2("终结者",2);
            put2("卧槽炫狗",2);
            put2("你肩上的恶魔",2);
            put2("强健体魄",2);
            put2("正义右拳",2);
            put2("无极剑道",2);
            put2("最后生还者",2);
            put2("吞噬细胞",2);
            put2("伤害转嫁",2);
            put2("祖母辣椒油",2);
            put2("腺上激素",2);
            put2("多克特",2);
            put2("暴伤暴伤",2);
            put2("选牌",2);
            put2("日蚀",2);
            put2("眼球收集者",2);
            put2("回归基本功",2);
            put2("魄罗爆破手",2);
            put2("我让你海克斯随机",2);
            put2("武器赌狗",2);
            put2("防具赌狗",2);
            put2("法杖赌狗",2);
            put2("海克斯赌狗",2);
            put2("戒指赌狗",2);
            put2("最终Boss",2);
            put2("吃胀到了",2);
            put2("升级等级",2);
            put2("Man!",2);
            put2("暴击暴击",2);
            put2("辐射",2);
            put2("物理转魔法",2);
            put2("属性叠属性",2);
            put2("日月星辰",2);
            put2("命中的宠爱",2);
            put2("生命的宠爱",2);
            put2("防御的宠爱",2);
            put2("攻击的宠爱",2);
            put2("破败之王",2);
            put2("当头一棒",2);
            put2("无法刷新海克斯",2);
            put2("粘咕的宠爱",2);
            put2("精巧狙击手",2);
            put2("亮出你的剑",2);
            put2("DM-300的宠爱",2);
            put2("传送",2);
            put2("海克斯获取:贸易",2);
            put2("海克斯获取:宝藏",2);
            put2("孤立无援",2);
            put2("我不是人我只是个怪物",2);
            put2("更多生命水晶和生命果",2);
            put2("毒素",2);
            put2("多重施法",2);
            put2("不死意志",2);
            put2("海克斯获取:卷轴转换",2);
            put2("海克斯获取:药剂转换",2);
            put2("帝星飘摇荧惑高",2);
            put2("肉鸽:卷轴",2);
            put2("肉鸽:药剂",2);
            put2("踢踏舞",2);
            put2("还得是高玩",2);
            put2("我不吃牛肉",2);
            put2("千咒卷轴",2);
            put2("应急储蓄",2);
        }
        //put3
        {
            put3("马东锡",2);
            put3("梦中悟道",2);
            put3("波罗神盾",2);
            put3("无情道",2);
            put3("万流沧澜",2);
            put3("隐形人",2);
            put3("鬼脑",2);
            put3("一拳超人",2);
            put3("囤囤鼠神召唤",2);
            put3("Boss阴到没边但是我能回档",2);
            put3("经验地牢",2);
            put3("荣耀升级",2);
            put3("升级升级:等级",2);
            put3("广告双倍",2);
            put3("地狱诅咒",2);
            put3("天命之子",2);
            put3("真连击",2);
            put3("心之抗",2);
            put3("牙仙子",2);
            put3("真灵魂虹吸",2);
            put3("591铂金60金15银3铜",2);
            put3("风雷翅:左风右雷随心意而动",2);
            put3("5号化合剂",2);
            put3("万魂幡力",2);
            put3("海克斯获取:屠杀",2);
            put3("智慧末刃:医学奇迹",2);
            put3("海克斯获取:恢复",2);
            put3("禁忌物001",2);
            put3("怪物猎人",2);
            put3("狂食鸦群",2);
            put3("海克斯宝典",2);
            put3("摸不着头脑",2);
            put3("芝诺龟",2);
            put3("无限材料",2);
            put3("内部恐怖",2);
            put3("淬炼血液",2);
            put3("淬炼皮肤",2);
            put3("海克斯获取:海克斯获取",2);
            put3("阴得没边",2);
            put3("费米悖论",2);
            put3("海克斯获取:真血祭",2);
            put3("升级升级:综合",2);
            put3("连拨击锤",2);
            put3("虚空裂隙",2);
            put3("战斗久",2);
            put3("我让你打我",2);
            put3("炒能力",2);
            put3("无敌左手",2);
            put3("暗黑破坏神",2);
            put3("恩赐解脱",2);
            put3("魔法:神代回归",2);
            put3("帝王引擎",2);
            put3("量子计算",2);
            put3("升级进阶宝典",2);
            put3("装备禁忌时机",2);
            put3("秘术冲拳",2);
            put3("吸收痛苦",2);
            put3("梦魇",2);
            put3("至死方休:老婆",2);
            put3("区区致命伤",2);
            put3("太阳神",2);
            put3("防具的宠爱",2);
            put3("我开挂了",2);
            put3("外交豁免",2);
            put3("坚固壁垒",2);
            put3("双刀流",2);
            put3("恢复的宠爱",2);
            put3("不详契约",2);
            put3("当心小蛋糕",2);
            put3("每日属性翻倍",2);
            put3("孤注一掷",2);
            put3("亮出你的枪",2);
            put3("潘多拉魔盒",2);
            put3("300颗够吗",2);
            put3("黑暗森林",2);
            put3("鞭尸",2);
            put3("血之饥渴",2);
            put3("当务之急安装洋柿子",2);
            put3("我秒升级",2);
            put3("越级挑战",2);
            put3("最大护甲转生命再生",2);
            put3("暴击不暴击",2);
            put3("究极玻璃大炮",2);
            put3("无限火力",2);
            put3("装备星蚀",2);
            put3("出售防具Bug",2);
            put3("出售武器Bug",2);
            put3("千锤百炼",2);
            put3("物法皆修",2);
            put3("闪避的宠爱",2);
            put3("吞噬灵魂",2);
            put3("属性转换",2);
            put3("+10086",2);
            put3("大饥霸",2);
            put3("重殇",2);
            put3("海克斯获取:掉落",2);
            put3("歌尽云梦",2);
            put3("红包",2);
            put3("飞身踢",2);
            put3("科学狂人",2);
            put3("衰退的堕落",2);
            put3("缩小引擎",2);
            put3("坦克引擎",2);
            put3("均衡打击",2);
            put3("解除人体限制的诅咒",2);
            put3("超凡邪恶",2);
            put3("人不犯我我不犯人",2);
            put3("我等你",2);
            put3("属性叠属性叠",2);
            put3("吸血习性",2);
            put3("电火迸射",2);
            put3("玄武",2);
            put3("作弊我能复活",2);
            put3("我无限回档洞悉所有底牌",2);
            put3("歌利亚巨人",2);
            put3("巨型坦克",2);
            put3("蛋白粉奶昔",2);
            put3("我独自升级",2);
            put3("古神",2);
            put3("杀戮之神",2);
            put3("沃尔夫冈",2);
            put3("升级升级",2);
            put3("智慧的宠爱",2);
            put3("属性买买买",2);
            put3("铜皮铁骨",2);
            put3("生命的祝福",2);
            put3("炼狱导管",2);
            put3("你赢了老弟",2);

            put3("战神",2);
            put3("法神",2);
            put3("无妨我已经看到了未来",2);
            put3("我全都要",2);
            put3("装备:狂徒铠甲",2);
            put3("恶魔耀光",2);
            put3("EX咖喱棒",2);
            put3("装备:冰霜之心",2);
            put3("命运之武器",2);
            put3("命运之防具",2);
            put3("命运之手套",2);
            put3("超级暴击",2);
        }

        {
            put1("不是老弟你有石粒吗？",1);
            put1("我是Evan",1);
            put1("小猫咪找爸爸",1);
            put1("地雷",1);
            put2("原子弹",1);
            put3("爆炸就是艺术",1);

            put1("真未来空间器",1);
            put1("猴子给给",1);
            put1("黄金忍者",1);
            put1("没坐",1);

            put1("钢化你心",1);
            put1("升级水袋",1);
            put1("认真的一拳",1);
            put2("拳拳叠加",1);
            put3("空手道",1);

            put2("不是哥们我海克斯呢",1);

            put1("金验",1);
            put1("吃金液",1);
            put1("圣水",1);
            put2("要射金液了",1);

            put1("冰雹",1);
            put1("升级石头",1);
            put1("碎石",1);
            put1("圣石",1);
            put2("巨石强森",1);
            put3("陨石",1);

            put1("道长",1);

            put1("升级荣誉纹章",1);
            put1("升级法师魔杖",1);
            put1("升级暗影斗篷",1);
            put1("升级弹弓",1);
            put1("走完红色路线",1);

            put1("升级荆棘斗篷",1);
            put1("升级蓄血圣杯",1);
            put1("升级丰饶之角",1);
            put1("升级自然之履",1);
            put1("升级生命蜡烛",1);
            put1("升级灵魂焰灯",1);

            put1("升级猩红散华",1);
            put1("升级无影剑",1);
            put1("升级变态刀",1);

            put1("升级无尽之刃",1);
            put1("升级饮血之剑",1);
            put1("升级破败王剑",1);
            put1("升级狂妄皇冠",1);
            put2("王者之翼手雷",1);
            put1("爆裂黎明",1);
            put1("核聚变",1);

            put1("随行圣衣",1);
            put1("极限剂量",1);

            put1("属性:空",1);
            put1("属性:虚",1);
            put1("属性:火",1);
            put1("属性:冰",1);
            put1("属性:光",1);
            put1("属性:暗",1);
            put1("属性:地",1);

            put2("挑战之神",1);
            put2("炼狱之神",1);
            put2("我是地牢大佬",1);

        }
    }

    public void 分配海克斯(){

        if(belongings.hasItem(中国国旗.class))
            权重3海克斯("走完红色路线");

        if(belongings.hasItem(CloakOfShadows.class))
            权重3海克斯("升级暗影斗篷");

        if(belongings.hasItem(MagesStaff.class))
            权重3海克斯("升级法师魔杖");

        if(belongings.hasItem(弹弓.class))
            权重3海克斯("升级弹弓");

        if(belongings.hasItem(狂妄皇冠.class))
            权重3海克斯("升级狂妄皇冠");

        if(belongings.hasItem(CapeOfThorns.class))
            权重3海克斯("升级荆棘斗篷");

        if(belongings.hasItem(ChaliceOfBlood.class))
            权重3海克斯("升级蓄血圣杯");

        if(belongings.hasItem(HornOfPlenty.class))
            权重3海克斯("升级丰饶之角");

        if(belongings.hasItem(SandalsOfNature.class))
            权重3海克斯("升级自然之履");

        if(belongings.hasItem(生命蜡烛.class))
            权重3海克斯("升级生命蜡烛");

        if(belongings.hasItem(灵魂焰灯.class))
            权重3海克斯("升级灵魂焰灯");

        if(belongings.hasItem(猩红散华.class))
            权重3海克斯("升级猩红散华");

        if(belongings.hasItem(无影剑.class))
            权重3海克斯("升级无影剑");

        if(belongings.hasItem(变态刀.class))
            权重3海克斯("升级变态刀");

        if(belongings.hasItem(无尽之刃.class))
            权重3海克斯("升级无尽之刃");

        if(belongings.hasItem(饮血之剑.class))
            权重3海克斯("升级饮血之剑");

        if(belongings.hasItem(破败王剑.class))
            权重3海克斯("升级破败王剑");

        if(belongings.hasItem(Waterskin.class))
            权重3海克斯("升级水袋");
        if(belongings.armor1()!=null&&belongings.armor1().专属)
            权重3海克斯("随行圣衣");
        if(belongings.hasItem(九龙拉管.class))
            权重3海克斯("极限剂量");
        if(belongings.hasItem(LiquidMetal.class)){
            权重3海克斯("金验");
            权重3海克斯("吃金液");
            权重3海克斯("圣水");
            权重3海克斯("要射金液了");
        }
        if(belongings.hasItem(ThrowingStone.class)){
            权重3海克斯("升级石头");
            权重3海克斯("冰雹");
            权重3海克斯("圣石");
            权重3海克斯("碎石");
            权重3海克斯("石头剪刀布");
            权重3海克斯("巨石强森");
            权重3海克斯("陨石");
        }

        if(belongings.hasItem(WandOfMagicMissile.class)||
           belongings.hasItem(WandOfBlastWave.class)
        ){
            权重3海克斯("属性:空");
        }
        if(belongings.hasItem(WandOfCorruption.class)||
           belongings.hasItem(WandOfTransfusion.class)
        ){
            权重3海克斯("属性:虚");
        }
        if(belongings.hasItem(WandOfFireblast.class)||
           belongings.hasItem(烈焰法杖.class)
        ){
            权重3海克斯("属性:火");
        }
        if(belongings.hasItem(冰海法杖.class)||
           belongings.hasItem(WandOfFrost.class)
        ){
            权重3海克斯("属性:冰");
        }

        if(belongings.hasItem(WandOfPrismaticLight.class)||
           belongings.hasItem(棱镜法杖.class)
        ){
            权重3海克斯("属性:光");
        }
        if(belongings.hasItem(WandOfDisintegration.class)||
           belongings.hasItem(影织法杖.class)
        ){
            权重3海克斯("属性:暗");
        }
        if(belongings.hasItem(WandOfLivingEarth.class)||
           belongings.hasItem(落石法杖.class)
        ){
            权重3海克斯("属性:地");
        }
        if(belongings.hasItem(心之钢.class)){
            权重3海克斯("钢化你心");
        }
        if(belongings.hasItem(Evan破碎之刃.class)){
            权重3海克斯("我是Evan");
        }
        if(belongings.hasItem(ThrowingStone.class)&&belongings.hasItem(岩砾.class)){
            权重3海克斯("不是老弟你有石粒吗？");
        }
        if(belongings.hasItem(铜钱剑.class)){
            权重3海克斯("道长");
        }
        if(空手()){
            权重3海克斯("认真的一拳");
            权重3海克斯("拳拳叠加");
            权重3海克斯("空手道");
        }

        if(拥有海克斯()>0){
            权重3海克斯("不是哥们我海克斯呢");
        }
        if(
                belongings.hasItem(火焰剑.class)||
                belongings.hasItem(地裂镰.class)||
                belongings.hasItem(寒冰镖.class)||
                belongings.hasItem(闪电双截棍.class)
           ){
            权重3海克斯("黄金忍者");
        }
        if(
                belongings.hasItem(Rapier.class)||
                belongings.hasItem(Katana.class)
           ){
            权重3海克斯("猴子给给");
        }

        if(belongings.hasItem(未来空间器.class)
           ){
            权重3海克斯("真未来空间器");
        }

        if(belongings.hasItem(Bomb.class)
           ){

            权重3海克斯("核聚变");
            权重3海克斯("王者之翼手雷");
            权重3海克斯("爆裂黎明");
            权重3海克斯("地雷");
            权重3海克斯("原子弹");
            权重3海克斯("爆炸就是艺术");
        }

        if(Dungeon.区域()<4){
            权重3海克斯("没坐");
        }
        if(heroClass(HeroClass.灵猫))
        权重3海克斯("小猫咪找爸爸");

        if(Challenges.activeChallenges()>4)
            权重3海克斯("挑战之神");

        if(高玩禁止.使用()>4)
            权重3海克斯("炼狱之神");

        if(Challenges.activeChallenges()>1&&
           高玩禁止.使用()>1&&
		   简易轻松.使用()>1&&
           系统挂来.使用()>1
        )
            权重3海克斯("我是地牢大佬");
    }

    public String 海克斯描述(String 选择){
        switch(选择){
            default:return "What?";
            //put1
            case "真未来空间器":return "未来空间器在放入物品，可堆叠物品数量x2，但是之后需要1350回合冷却";
            case "水到渠成":return "在水中时，每回合恢复1%最大生命";
            case "猴子给给":return "配刺剑、武士刀的技能伤害+50%，恢复8%最大生命，并且击杀敌人不消耗充能";
            case "家园卫士":return "未战斗状态时，移速+50%";
            case "死腿快跑啊":return "根据已经损失生命最多+70%移速";
            case "生命跃动":return "敏捷+3%最大生命";
            case "吞噬星空":return "暗金有吞噬按钮，吞噬之后消耗掉暗金并0.65%综合属性";
            case "石头剪刀布":return "石头的攻击33%概率造成9倍伤害";
            case "属性叠":return "获得2个属性锻造器";
            case "手银":return "暴击时获得(力量+敏捷)/10的金液";
            case "畸变选择":return "海克斯秘卷的选择按顺序123级3个选择";
            case "好记性如烂笔头":return "之后获得的海克斯不会再备注，但是海克斯秘卷刷新次数+4";
            case "神赐":return "升级所需经验x3，祝福时同时x3综合属性";
            case "逃脱者":return "与视野内敌人距离非相邻时候移速+35%";
            case "铁男单挑竞技场":return "决斗秘卷中击杀敌人会永久获得敌人10%最大生命、最大攻击、最大防御、攻速、移速、命中、闪避";
            case "真穿甲流":return "穿甲+最大护甲，最大防御+穿甲";
            case "升级升级:力量":return "+50%等级力量";
            case "升级升级:魔力":return "+50%等级魔力";
            case "贯穿星辰":return "攻击会无限穿过敌人对后面的所有敌人也物理伤害，直到碰到墙体";
            case "第一滴血":return "蛇皮走位满层使攻击伤害+45%";
            case "艾哲红石":return "背包中有天狗面具时，元素抗性+90%";
            case "吃金液":return "金液可以吃，填充450饥饿";
            case "初生之誓":return "暴击额外造成1%魔力x攻击伤害的魔法伤害";
            case "这是不是太隐晦了":return "金液可以转换为2瓶隐形药剂";
            case "春暖花开":return "每天地图生长新的草丛、植物";
            case "只要1级海克斯":return "只能刷到1级海克斯";
            case "进攻是最好的防御":return "最大防御+最大攻击，最小防御+最小攻击，防御+攻击";
            case "金验":return "金液新增按钮，可以转变为经验药剂";
            case "圣水":return "1个金液可以填充4/20水袋";
            case "算你倒霉":return "幸运值-1";
            case "爆伤":return "攻击暴击会触发炸弹爆炸(不过不会和炸弹一样炸弹英雄以及破坏物品，且伤害减半)";
            case "鹰头猫":return "+4%x视野范围的暴击率";
            case "溜冰":return "你的移动在1格时会多走一格，敌人攻速和移速仅33%";
            case "脆皮秒了":return "首次攻击秒杀了敌人则恢复15%最大生命、最大护甲、饥饿";
            case "升级升级卷轴:武器专精":return "升级卷轴无法提升法杖等级，但是对武器额外升1级";
            case "升级升级卷轴:法杖专精":return "升级卷轴无法提升武器等级，但是对法杖额外升3级";
            case "占位符":return "无效果";
            case "王炸":return "狂妄皇冠扔出可以产生炸弹效果";
            case "寸止":return "任何爆炸效果每次爆炸都会使其爆炸效果永久+30%";
            case "毁灭高潮":return "产生任何爆炸效果获得15金液";
            case "紫极魔瞳":return "视野范围+35%魔力";
            case "湿了":return "每回合将你的所在位置变成水";
            case "火把之神的馈赠":return "光照范围+4";
            case "燃血法":return "攻击伤害+10%生命";
            case "动力法术学":return "半血以下时，魔力+20%";
            case "免疫学":return "50%概率免疫负面Buff";
            case "附魔神剑":return "剑武器攻击会附带背包所有武器的附魔";
            case "白骨皮肉":return "所有敌人视为恶魔、亡灵";
            case "橡皮长枪手":return "搜索范围+2倍攻击范围";
            case "迅雷不及掩耳":return "暴击率+1%敏捷";
            case "炼狱绳":return "自残绳使用伤害降低至15%最大生命的魔法伤害，并永久+0.5力量";
            case "罪恶快感":return "击杀敌人获得5回合30%攻速和50%移速";
            case "击杀获得护盾":return "击杀会获得15%最大攻击的护盾";
            case "043809438":return "任何英雄都判定为女人，并获得妇女节加成";
            case "雌雄同体":return "具备男英雄和女英雄的所有特征";
            case "食以民为天":return "击杀敌人恢复敌人最大生命的饥饿";
            case "拿来吧你":return "首次攻击获得敌人战利品";
            case "星星之火可以燎原":return "燃烧伤害会x剩余燃烧回合";
            case "恢复恢复":return "生命再生和护甲恢复速度+250%";
            case "虔焚之热":return "未战斗状态时，敌人受到的火焰伤害可以暴击额外造成暴击伤害，并恢复造成伤害的生命";
            case "冰霜之书":return "暴击时对敌人施加冻结，且冻结伤害可以暴击额外造成暴击伤害，并恢复造成伤害的生命";
            case "怕光":return "对视野范围内的敌人攻击伤害+10%，游戏亮度低，且网格可视度关闭";
            case "古式佳酿":return "法杖施法、神器使用、武技使用都会恢复4.5%最大生命";
            case "额外闪现":return "如果没有闪现符石，在蛇皮走位满层后的攻击获得1个闪现符石";
            case "轮回":return "满级后，升级依旧会获得升级的属性(最大生命、最大命中、最大闪避)";
            case "戒指的宠爱":return "戒指的结合等级x";
            case "背水一战":return "吸血+2%，攻击伤害+吸血";
            case "吸吸物质为俊杰":return "+3%全能吸血";
            case "对冲基金":return "每天金币+2.5%x天数";
            case "幸运":return "幸运值+1";
            case "来互秒":return "敌人最大生命仅20%，但是攻击x3";
            case "小源魔力":return "最大生命-15%，魔力+最大生命9%";
            case "不耐揍的敌人":return "敌人最大生命值仅90%";
            case "时来运转":return "幸运值随机-1~2";
            case "超级背包":return "所有背包都能装任意物品，但失去专属特性";
            case "货币互通":return "获得金币+能量，获得能量金币";
            case "千里眼顺风耳":return "视野范围和感知范围+4";
            case "我有一剑":return "剑类武器攻击+20%";
            case "我懂个锤子":return "锤类武器攻击+30%";
            case "盘古开天":return "斧类武器攻击+25%";
            case "齐天大圣":return "棍类武器攻击+35%";
            case "闪电五连鞭":return "鞭类武器攻击+50%";
            case "我身为汽车维修":return "修理扳手攻击+400%";
            case "站在布隆后面":return "盾类武器攻击+50%防御+50%";
            case "真我的刀盾":return "装备刀+盾武器，攻击和防御+200%";
            case "死神":return "对残血敌人+30%攻击伤害";
            case "交锋":return "攻击对满血敌人必定暴击";
            case "子时已到":return "23:00-1:00，综合属性+500%";
            case "巫师式思考":return "魔力+15";
            case "仿生:巨钳螃蟹":return "必定闪避被发现回合小于5的敌人";
            case "狂热者":return "+3%魔力的暴击率和攻速";
            case "磨刀霍霍向猪羊":return "每次交互魔法绵羊永久+刀类武器7.5%攻击";
            case "冰寒":return "敌人的额外移速-0.1(固定减移速)";
            case "吃虫饱兰博":return "击杀水蛭，永久+20最大生命";
            case "晶体护甲":return "暴击恢复45%最大护甲";
            case "侧滑":return "闪避恢复3%最大生命";
            case "急急小子":return "移速受武器，法杖和神器的75%充能影响";
            case "你已经是一名成熟的英雄了":return "升级时会恢复所有生命、护甲、饥饿";
            case "双剑华斩":return "副武器攻击效果+60%";
            case "胡来的左手":return "副武器攻击效果-30%~+45%";
            case "泰君":return "综合属性+2%x泰拉瑞亚物品";
            case "大力":return "攻击+15%";
            case "混沌":return "敌人的最大魔抗-你的最大防御";
            case "一剑破万法":return "最大魔抗+剑数量x15%最大攻击";
            case "圣石":return "石头首次攻击获得2回合无敌";
            case "勇气":return "战斗状态获得25最大魔抗，连杀状态获得25最大魔抗";
            case "劣变":return "敌人的最大魔抗-防御次数x15";
            case "双重暴击":return "50%暴击率在暴击时额外x暴击伤害";
            case "双重打击":return "每第4次攻击会额外攻击一次，并+50%伤害";
            case "大赦天下":return "在2区和4区，刷怪数量+1倍，刷怪速度x2，但是掉率x10";
            case "暴雨":return "在水中，每回合叠加1层，每层提供5%综合属性，离开水会移除所有层";
            case "我让你额啊":return "受到致命伤害不会有声音和打断英雄，并且恢复15%最大护甲";
            case "三重暴击":return "33%暴击率在暴击时额外x2次暴击伤害";
            case "明牌":return "感知范围+15";
            case "三国杀:黄盖":return "每累计受到25%最大生命的伤害都会随机获得一个物品";
            case "三国杀:华佗":return "饮用其他药剂33%概率额外附带治疗药剂效果";
            case "严厉斥责":return "暴击伤害随机+0~暴击率%";
            case "专横":return "力量+15%最大生命";
            case "神速力":return "敏捷+15";
            case "虚空灌注":return "魔力+7.5%最大生命";
            case "赐死剑气":return "攻击额外造成10%敌人最大生命值的魔法伤害，并恢复额外伤害的生命值，冷却20回合，攻击会减少2回合冷却，暴击额外减少2";
            case "吸元秘术":return "攻击恢复10%最大生命值，但是冷却30回合，攻击和防御都会减少三回合冷却，如果是对老鬼则额外减少1.5回合冷却";
            case "绝对爆率":return "掉率必定100%";
            case "行万里路":return "总移速仅80%，但是综合属性+25%";
            case "面壁者":return "相邻每有一个墙体提供8%元素抗性";
            case "杰作锻造锤":return "锻造锤升级限制+14";
            case "作弊:我能回城":return "阅读来去秘卷获得1张来去秘卷";
            case "升级石头":return "石头+4阶级";
            case "冰雹":return "石头首次攻击冻结敌人10回合";
            case "碎石":return "石头攻击会施加100%伤害的流血";
            case "伶俐斗士":return "受到的伤害减少百分之0.2%魔力";
            case "坚定风采":return "防御和魔抗+20%，残血时翻倍";
            case "暗裔恶魔":return "对老鬼和小老鬼+15%全能吸血";
            case "装备大师":return "副武器和副防具效果+15%";
            case "随行圣器":return "英雄初始武器+4阶级";
            case "阿玛特拉斯":return "发现敌人会施加火毒";
            case "地牢原点":return "在13层时，幸运值+3，综合属性x3";
            case "给你打成折叠屏":return "首次攻击永久将敌人高度变为一个面，并使其攻击伤害-20%";
            case "凯旋":return "击杀获得33%金币并恢复10%已损失生命";
            case "坚固":return "最大防御和魔抗+15";
            case "致命":return "暴击率和暴击伤害+10%";
            case "手慢无":return "购买商店物品33%概率不消耗金币";
            case "坚韧之躯":return "根据已损失生命，最多20%物理抗性";
            case "独眼":return "左边的视野你看不见，但是视野范围x2，感知范围+5";
            case "随行圣衣":return "英雄初始防具+4阶级";
            case "升级水:纯水":return "在水中时，每回合10%概率生成露珠";
            case "瞄准脑袋":return "暴击率最高50%，且超过50%的暴击率同超过100%暴击率一样转暴击伤害";
            case "贪婪之握":return "全能吸血+1%，击杀区域的BOSS+1%全能吸血(1~4区域)";
            case "心灵净化":return "击杀敌人会对周围敌人造成25%生命的魔法伤害";
            case "给我暴！":return "暴击伤害+85%";
            case "农夫三拳":return "每第三次攻击会额外攻击3次";
            case "原神:不屈":return "非健康血量时，最小命中为最大命中，暴击伤害+50%";
            case "盈能攻击！":return "蛇皮走位满层额外造成敌人20%生命的魔法伤害";
            case "无畏北伐":return "每次脱离战斗状态恢复5%最大生命";
            case "黑洞":return "敌人相邻深渊都会每回合受到敌人5%最大生命值魔法伤害";
            case "砸开那颗蛋":return "你的护盾在减少时会对周围敌人造成200%减少值的魔法伤害";
            case "宇宙安全声明":return "最大攻击+80/视野范围";
            case "偷偷变强一鸣惊人":return "获得隐形时，力量+1";
            case "烈士墓":return "敌人相邻有坟墓时，会每回合受到敌人30%最大生命值的魔法伤害";
            case "神射法师":return "攻击伤害+75%魔力";
            case "邦！":return "攻击对敌人和敌人相邻的敌人造成10%的伤害";
            case "没事就吃浆果":return "每回合1/150回合概率获得一个地牢浆果";
            case "任务:病毒":return "每回合受到1伤害，触发100次受伤综合属性永久+5%";
            case "三国杀:赵云":return "闪避判定+命中，命中判定+闪避";
            case "忍者恢复":return "防御10%概率恢复10%最大生命";
            case "标局":return "只能刷到1和2级海克斯";
            case "死歌":return "击杀额外触发3.5%魔力的次数";
            case "暴杀":return "击杀额外触发暴击率x2次数";
            case "对子":return "主武器等级+副武器等级";
            case "顺子":return "背包出现1，2，3，4，5阶的5个武器或者防具，每个顺子都会+50%综合属性";
            case "击暴":return "攻击+50%暴击率";
            case "升级金液":return "金液升级武器所需仅1/3";
            case "鞋底抹油":return "总移速+25%";
            case "升级升级:防御":return "最大防御+等级*1";
            case "升级升级:攻击":return "最大攻击+等级*1.5";
            case "草上飞":return "在草丛中移速+25%，并且一直飞行";
            case "止渴":return "饮用药剂恢复8%最大生命";
            case "血条剑":return "攻击范围+1.5%生命";
            case "AI脑":return "魔力固定20";
            case "俺的血条":return "最大生命固定200";
            case "人工肌肉":return "力量固定20";
            case "坠入深渊":return "跳楼获得地牢层数回合的无敌";
            case "吃货":return "吃饭恢复12.5%最大生命";
            case "步步高升":return "每层的首次下楼时获得1个升级卷轴";
            case "月影神读":return "获得此海克斯之后的10回合内海克斯卷轴每个选项额外增加6次刷新机会";
            case "偷袭":return "首次对敌人的攻击必定暴击";
            case "气功":return "暴击时恢复所有武器法杖神器的能量";
            case "双手武器专家":return "装备主副武器时，攻击，暴击率和暴击伤害+15%";
            case "自然即是治愈":return "在草丛中每回合恢复5%最大生命";
            case "生命渗透压":return "吸血+0.07%最大生命值";
            case "股市":return "你的金币每300回合在0.01~200倍变化";
            case "动漫量":return "获得金液x25";
            case "叶绿体":return "白天时每回合吃饭2";
            case "虚空袋":return "背包格子+20";
            case "地雷":return "炸弹伤害x2，炸弹将不再定时，而是在怪物存在于炸弹所在格时爆炸";
            case "饿啊":return "每次复活获得15个口粮";
            case "灵能投射器":return "最大防御和魔抗+40%魔力";
            case "巨剑术":return "剑类武器在攻击时攻击时1/3概率召唤巨剑，造成100%的魔法伤害";
            case "Red之滚石":return "攻击时1/3概率扔出一个巨大石头，造成50%的魔法伤害";
            case "签到系统":return "每天随机获得40个物品";
            case "攻击物是水滴":return "露珠被敌人踩到会受到敌人45%最大生命伤害";
            case "孤勇者":return "6格范围内每有一个敌人，则你获得15%攻速，10最大防御和魔抗";
            case "巫妖大脑":return "魔力+5%最大生命";
            case "死亡荣耀":return "复活获得10回合的攻击伤害+10%敌人最大生命和100%吸血";
            case "十指连心":return "10个装备栏都装备戒指时，戒指强化等级+10，最大生命x10倍";
            case "溺水之赠礼":return "穿甲+最大生命/20";
            case "自我改造":return "阅读升级卷轴永久+7.5%综合属性";
            case "喷射":return "金液扔出伤害x10";
            case "野火烧不尽":return "你相邻的余烬会生成草丛";
            case "升级升级:生命":return "升级所带来的生命x2";
            case "升级升级:命中":return "升级所带来的命中x2";
            case "升级升级:闪避":return "升级所带来的闪避x2";
            case "你已有取死之道":return "敌人暴击时会对自己造成魔法伤害";
            case "内部传感器":return "视野范围固定为1，但攻击必定命中和暴击";
            case "不再错过海克斯":return "没拥有过的海克斯会重新出现在池子，未选择的海克斯也不会移除";
            case "我让你诅咒":return "诅咒的装备新增祛邪按钮直接移除诅咒";
            case "期货季节":return "商品的打折每300回合在0.1~10倍变化";
            case "命运绳子":return "自残绳受伤百分比减半，并且50%几率恢复将受伤改成回血";
            case "远航":return "1级时获得此海克斯，则获得15张升级卷轴、10瓶潜力药剂、25个口粮";
            case "法杖工具人":return "法杖充能+神器和武器充能(默认+1级能量之戒)";
            case "麒麟骨":return "暴击时+45%攻击，持续5回合";
            case "重扔":return "扔出伤害+50%力量";
            case "三国杀:司马懿":return "受到伤害如果伤害来源是敌人则获得其战利品，如果有此敌人的战利品则受到的伤害为0";
            case "幸不辱命":return "最大生命+幸运值x100";
            case "苦行僧":return "总移速-15%，受伤获得25回合净化";
            case "奉献":return "防御会对首次攻击你的敌人造成30%生命的魔法伤害";
            case "核聚变":return "每有爆炸效果产生，都会使你恢复所有生命值";
            case "风暴":return "在攻击触发额外攻击次数时，攻速翻倍，攻击翻倍";
            case "致盲":return "致盲会使敌人命中为0，且首次攻击对敌人施加5回合致盲";
            case "伤敌100自损100":return "自残绳会对所有敌人造成伤害";
            case "真大力之泉":return "如果是英雄力量+175，如果是武器、法杖、戒指、防具+35级";
            case "高倍望远镜":return "攻击根据距离，最多在4格+40%伤害";
            case "玉足":return "女人裸衣防御+600%";
            case "我让你闪避":return "取消敌人的闪避机制";
            case "我让你跑":return "敌人移速大于你时，每回合受到你最大攻击的魔法伤害";
            case "夜狩":return "击杀敌人获得20回合隐形";
            case "饿死鬼投胎":return "饥饿为0时吃饭会恢复20%最大生命";
            case "我让你破坏":return "物品不会被烧毁，炸毁，冻碎";
            case "极限剂量":return "九龙拉管每次使用永久+10%已损失生命的最大生命值";
            case "一口吃得成大胖子":return "吃饭+5最大生命和0.025大小";
            case "真:吸血鬼":return "吸血+全能吸血大于20%，则治疗护盾+250%";
            case "任务:海克斯获取":return "即刻:获得1个刷新次数为0海克斯秘卷\n需求:以非升级方式获得1个海克斯秘卷\n奖励:获得2个海克斯秘卷";
            case "大胃王":return "饥饿速度仅1/3，再生生命x3，饱食上限+600";
            case "右手麒麟臂":return "攻击+15%，但是副武器攻击效果-15%";
            case "备用治疗药剂":return "饮用治疗50%获得1个治疗药剂";
            case "备用口粮":return "吃下食物有50%概率获得食物";
            case "俺是一个大信球":return "当幸运值是负数时，综合属性-幸运值倍";
            case "wc冰!":return "冻结伤害+最小攻击+力量+最大攻击";
            case "2233暴击":return "暴击时50%暴击率概率额外造成50%暴击伤害，之后33%暴击率的概率额外造成50%暴击伤害";
            case "幻影突袭":return "闪避后攻击必定暴击";
            case "燕返":return "攻击效果+1";
            case "血腥洞察":return "受到超过4%最大生命的伤害后攻击必定暴击";
            case "升级综合属性":return "综合属性现在会改变治疗护盾，为150%效果";
            case "缩小射线":return "战斗状态的敌人大小-0.15，且敌人的攻击伤害为大小";
            case "我是瘦子":return "你不能吃饭，只能在饥饿值为0的时候才能吃饭，且饥饿速度仅25%，但是饥饿的伤害翻倍";
            case "面包和黄油":return "法杖充能速度+50%";
            case "面包和奶酪":return "神器充能神器+50%";
            case "面包和果酱":return "武器充能速度+50%";
            case "卷轴赌狗":return "随机45张卷轴";
            case "药剂赌狗":return "随机45瓶药剂";
            case "物品赌狗":return "随机60个物品";
            case "起源:剑":return "剑类武器等级+20%魔力";
            case "鬼刀一开看不见":return "使用武技后总移速x3，持续5回合";
            case "你好我能换个位置吗":return "攻击与敌人交换位置";
            case "牙结石":return "吃饭时恢复7.5%的饭量的护甲";
            case "先攻":return "首次攻击伤害x1.1，并获得伤害的金币";
            case "升级防具:护甲":return "最大防御+3倍最大护甲";
            case "地牢圈传来噩耗":return "潜力药剂额外+1力量";
            case "唯物主义者":return "对怨灵总命中和闪避+75%";
            case "装备死亡之舞":return "受到的攻击30%，像流血那样";
            case "控鹤擒龙":return "武器和防具所需力量为-8";
            case "血气方刚":return "防御+吸血+全能吸血";
            case "什么档次也配和我同等级":return "对同等级敌人攻击伤害+100%";
            case "屠夫":return "攻击生物类型敌人时候1/8概率掉落生肉";
            case "升级死神镰刀":return "无需残血也能造成暴击伤害，且残血也能再次x暴击伤害";
            case "电能震荡":return "冲击波法杖额外造成最大攻击力的伤害";
            case "升级破碎像素地牢":return "地牢敌人数量和刷怪速度x3，但是掉率几率x4";
            case "专注":return "攻击前3回合也攻击过的敌人时，攻击伤害+15%";
            case "鬼影迷踪":return "移速+1.5%魔力";
            case "力速双A替身":return "替身+45%总攻速和总攻击";
            case "收集者":return "生命值低于5%的敌人会被秒杀，并掉落金币";
            case "骰子收集者":return "海克斯秘卷刷新次数+2";
            case "升级全能吸血":return "全能吸血+2倍吸血，但是吸血无效";
            case "小怪猎手":return "对非BOSS+15%攻击伤害";
            case "猛攻":return "吸血和全能吸血无效，但攻击伤害+50%吸血+50%全能吸血";
            case "风语者的祝福":return "防御+150%治疗护盾";
            case "远视人启动":return "视野范围+5";
            case "乌龟": return "总移速-10%，防御+50%";
            case "失败的Man":return "力量+40%";
            case "止戈":return "攻击伤害+20%，-10%物理抗性";
            case "末法":return "无法使用法杖，受到的伤害-20%";
            case "力量的爆发": return "使用潜力药剂时，力量x10，持续900回合，持续时间结束时永久+10%力量";
            case "速度的承载": return "使用极速药剂时，攻速+200%，持续900回合，持续时间结束时永久+20%攻速和10%移速";
            case "战场Boss":return "Boss层+20%攻击伤害";
            case "树懒转世":return "饥饿速度-50%，隐匿+12，动画加快关闭";
            case "小型打击":return "攻击伤害仅30%，但是攻击4次";
            case "武器>防具":return "武器+已装备的防具等级";
            case "升级暗影斗篷":return "每层充能额外获得4回合隐形，充能速度+45%";
            case "升级荆棘斗篷":return "最大防御+最大护甲x(1+神器等级)/3，充能速度+45%";
            case "走完红色路线":return "中国国旗不再减速，+20%物理抗性";
            case "升级蓄血圣杯":return "生命再生额外恢复2.25%已损失生命";
            case "升级丰饶之角":return "每层充能填充+100%，充能速度+45%";
            case "升级法师魔杖":return "+50%魔杖等级";
            case "铁布衫":return "布甲防御+550%";
            case "龙鳞甲":return "鳞甲防御+200%";
            case "小猫咪找爸爸":return "白猫存在时，黑猫治疗护盾+100%，移速+35%";
            case "魔法披风":return "狂乱分离时永久+20魔力";
            case "升级荣誉纹章":return "取消纹章携带等级限制";
            case "升级暗杀之刃":return "伏击伤害可以暴击";
            case "升级饮血之剑":return "+10%吸血";
            case "升级破败王剑":return "+2%吸血，同时造成攻击额外造成3.5%敌人最大生命";
            case "升级猩红散华":return "+2%吸血，必定伤害最高";
            case "升级无影剑":return "无影剑+20%伤害";
            case "道长":return "装备铜钱剑且拥有桃木剑时，攻击+400%";
            case "黄金幻影忍者":return "综合属性+100%x幻影忍者的黄金武器数量";
            case "保底机制":return "随机到保底海克斯的概率x3";
            case "刃下生风":return "移速+10%穿甲和法穿、100%护甲穿透和法术穿透";
            case "无法上吊之物":return "自残绳子使用不会受到伤害，并且恢复2%最大生命";
            case "升级狂妄皇冠":return "+20穿甲，狂妄在连杀时回血20%已损失生命，并且连杀状态+25%移速";
            case "神圣干预":return "每25回合，获得3回合无敌，冷却从神器充能收益";
            case "穿针引线":return "+20%护甲穿透，+20%法术穿透";
            case "起源:切断与结合":return "+40%护甲穿透";
            case "回力OK标":return "每10回合对视野内一个敌人扔出一个回旋镖，对敌人造成50%最大攻击力的魔法伤害，冷却从神器充能收益";
            case "升级弹弓":return "射击伤害+350%";
            case "急救用具":return "治疗护盾+25%";
            case "快手":return "装备和卸下装备不消耗回合";
            case "炸死这群王八蛋":return "获得25个炸弹";
            case "蜂后":return "获得25个蜂蜜罐";
            case "属性:空":return "魔弹法杖和冲击波法杖魔力收益+50%";
            case "属性:虚":return "腐化法杖和注魂法杖魔力收益+50%";
            case "属性:火":return "焰浪法杖和烈焰法杖魔力收益+50%";
            case "属性:冰":return "冰海法杖和冰霜法杖魔力收益+50%";
            case "属性:光":return "棱光法杖和棱镜法杖魔力收益+50%";
            case "属性:暗":return "解离法杖和影织法杖魔力收益+50%";
            case "属性:地":return "灵壤法杖和落石法杖魔力收益+50%";
            case "炸弹狂人":return "炸弹爆炸后获得一个炸弹";
            case "彼岸":return "地牢将有1/8概率生成的是隐形怪，但是你击杀敌人获得的经验x2";
            case "黑市:升级卷轴":return "新的商店会卖升级卷轴禁止3";
            case "黑市:潜力药剂":return "新的商店会卖潜力药剂禁止2";
            case "黑市:六神之戒":return "新的商店会卖六神之戒";
            case "M4A1仲达":return "能像灵视那样感知地牢中的物品";
            case "M4A1星象":return "能像灵视那样感知地牢中的陷阱";
            case "溢流":return "法杖消耗x2，但是魔力收益x2";
            case "尊我为王":return "在获得Yendor护符时，会随机获得一个3级海克斯";
            case "适应性头盔":return "受到与上次受到同类型伤害时-20%伤害";
            case "民以食为天":return "获得20份随机食物";
            case "魔术基盘":return "触发复活，魔力永久+5";
            case "投影魔术":return "总魔力-10%，所有武器都具备回旋镖的特性";
            case "一板一眼":return "攻速固定1，攻速+25%，攻速变为提升攻击";
            case "暴风吸入":return "吸血+10%暴击伤害";
            case "神圣的宠爱":return "使饮用经验药剂+40最大命中和40最大闪避";
            case "灵巧":return "攻速+60%";
            case "瞄准镜":return "攻击范围+2，如果攻击范围大于3则攻击范围+1";
            case "虚空之眼":return "攻击范围+1/3视野范围";
            case "升级变态刀":return "不再减总移速，且隐形时暴击伤害再次x1.2";
            case "升级无尽之刃":return "+25%暴击率，暴击伤害+50%暴击率";
            case "升级灵魂焰灯":return "击杀判定和击杀获取x2";
            case "升级生命蜡烛":return "无敌回合x2，受到伤害/2";
            case "升级自然之履":return "踩草的自然层+2，自然层=神器等级+1，种子掉率=1/(25f - 自然层 *4f)，露珠掉率=1/(6f - 自然层 /2f)";
            case "会心治疗":return "+25%暴击率，治疗护盾可以暴击然后额外恢复暴击伤害的量";
            case "会心防御":return "+25%暴击率，根据暴击率最多+20%物理抗性";
            case "会心闪避":return "暴击率+25%，闪避可以暴击额外+暴击伤害";
            case "穿甲的宠爱":return "穿甲+15%最大防御";
            case "左拳伤害高右拳高伤害":return "每第二次攻击伤害和攻速+15%";
            case "嗜血":return "视野内每一个未满血单位都会为你提供30%攻速和10%移速";
            case "易损":return "+25%暴击率，武技造成伤害可以暴击，造成额外暴击伤害";
            case "珠光护手":return "+25%暴击率，法杖造成伤害可以暴击，造成额外暴击伤害";
            case "水之虚幻":return "敌人在水上时，每回合施加1伤害的攻击效果";
            case "木之虚幻":return "敌人在草丛上时，每回合施加1伤害的攻击效果";
            case "虚幻武器":return "对目标施法同时会施加1伤害的攻击效果";
            case "实用海克斯移除器":return "获得4个海克斯移除器";
            case "海克斯秘卷移除器":return "海克斯秘卷新增移除，与海克斯移除器一样的效果，不过使用会消耗海克斯刷新次数，清零则消失";
            case "纪元":return "攻击伤害+敌人被发现的回合x5";
            case "饭桶":return "吃饭恢复5%最大生命和10%最大护甲";
            case "祛邪的宠爱":return "祛邪物品会同时升级1次(武器、防具、戒指、法杖)";
            case "鉴定的宠爱":return "鉴定物品会同时升级1次(武器、防具、戒指、法杖)";
            case "最终祝福":return "满级之后一直拥有祝福";
            case "认真的一拳":return "空手暴击伤害x2";
            case "钢化你心":return "心之钢叠钢生命x2";
            case "没坐":return "第四区的boss无需击败";
            case "黄金忍者":return "持有4把乐高幻影忍者的黄金武器，综合属性+45%，元素抗性+50%，对恶魔的攻击伤害+45%";
            case "接二连三":return "每第三次攻击会额外攻击一次";
            case "捐赠":return "金币+1000，能量+125";
            case "佯攻":return "首次攻击伤害仅0%，之后的攻击伤害+15%";
            case "唯快不破":return "攻击根据移速差距增伤，每比敌人多3%+1%伤害";
            case "残暴之力":return "最大攻击+16，穿甲+8";
            case "海克斯获取:幸运":return "每过去一天时，50%概率获得海克斯秘卷";
            case "海克斯获取:收获":return "踩踏草丛，1/300获得海克斯秘卷";
            case "裁决使":return "对残血敌人+10%伤害，同时在击杀会恢复武器法杖神器的能量";
            case "老练狙神":return "法杖施法敌人在攻击范围外会恢复法杖所有充能";
            case "由暴生急":return "+50%暴击率的法杖、神器、武器充能";
            case "尖端发明家":return "法杖、神器、武器充能速度+35%";
            case "魔术回路":return "魔力将不再是固定值，而是75%~125%";
            case "钢铁意志":return "根据已损失生命最多+300%最大护甲";
            case "战斗狂怒":return "根据已损失生命最多+50%暴击率";
            case "魔法转物理":return "50%此消(魔力)彼长(力量)";
            case "点亮他们":return "每第四次攻击额外最大攻击的魔法伤害";
            case "不全能吸血":return "全能吸血无效，吸血+200%全能吸血。";
            case "升级便无敌的我":return "升级会获得等级回合的无敌";
            case "来吧老弟":return "攻击伤害+20%，敌人攻击伤害+8%";
            case "永不动摇":return "静止状态超过5回合时，每回合恢复5%已损失生命";
            case "太有用了":return "随机出高等级的海克斯概率x4";
            case "5阶武器库":return "随机+5等级的三选一5阶武器";
            case "法杖库":return "随机+5等级的三选一法杖";
            case "戒指库":return "随机+5等级的三选一戒指";
            case "凡灵双剑":return "攻击伤害25%转换为魔法伤害";
            case "黑幕":return "属性面板不显示，综合属性+30%";
            case "天狗的宠爱":return "发现敌人会投掷一个魔法箭矢，造成50%最大攻击的魔法伤害";
            case "全能石":return "获得10张蜕变秘卷";
            case "铁板鞋":return "最大防御+25，+10%物理抗性，移速+30%";
            case "雷霆大A":return "攻击伤害+25%";
            case "大墟":return "在装饰墙和出入口相邻时，综合属性+65%，光照范围+8";
            case "狂战之怒":return "根据已损失生命最多+100%攻速和10%吸血";
            case "雷霆腰带":return "攻击永久+0.075最大防御和最大魔抗";
            case "要射金液了":return "攻击超过3距离会获得1个金液";
            case "你才是老鬼":return "最大生命x10，但是敌人+25%吸血，刷怪数量+1倍，刷怪速度x10，敌人移速x3，敌人攻击额外造成你1%最大生命的魔法伤害";
            case "主角模板":return "第1层额外+4天赋点，第2层额外+6天赋点，第3层额外+8天赋点";
            case "术士果汁盒":return "全能吸血+0.7%魔力";
            case "好运来":return "+25%暴击率，+2幸运值";
            case "无限变强":return "每次复活获得一个随机海克斯";
            case "倘若我说我绷住了呢":return "20%概率无视所受伤害";
            case "追上命都给你噢":return "攻击x移速";
            case "给我砸":return "所有武器+15%麻痹";
            case "死亡复活":return "击杀敌人触发一次你的复活";
            case "心之疗":return "首次攻击+0.3%治疗护盾";
            case "仆从大师":return "友军攻击伤害+40%，所受伤害-30%，大小+0.4";
            case "越女剑法":return "所有武器都视为剑类，并且攻击额外造成25%的魔法伤害";
            case "太玄经":return "攻击和施法无攻击动画，并且命中+40%";
            case "不灭之握":return "攻击伤害+4%最大生命的魔法伤害，并永久+5最大生命，并恢复2%最大生命，冷却5回合";
            case "六脉神剑":return "武器是剑时，命中+65%，且攻击范围+2，攻速+45%";
            case "心之力":return "首次攻击+0.2力量";
            case "人皇步":return "你向非东南西北方向移动速度x2";
            case "敏敏敏敏敏敏敏":return "敏捷+100%";
            case "随身仓库":return "背包格子+60";
            case "水鬼":return "敌人在水上每回合受到10%最大生命的魔法伤害";
            case "背包砸死他":return "背包格子-20，攻击x背包格子";
            case "原子弹":return "炸弹伤害x10，炸弹范围x40，并且残留10%爆炸伤害的火焰元素和腐蚀元素";
            case "登神长阶":return "升级所需经验x2。攻击+0.6%魔力的攻速，持续战斗状态回合，最多5层，满层+10%移速。8级之后+4攻击范围，并且攻击对相邻敌人造成20%的魔法伤害，22级之后+1攻击范围，并且永久满层";
            case "还是躲在水里最自在":return "水上每回合恢复2%最大生命和护甲";
            case "士兵男孩":return "受到致命伤害产生爆炸效果(不过不会和炸弹一样炸弹英雄以及破坏物品，且伤害减半)";
            case "广告复活":return "死亡后满血复活，并且麻痹15秒，该效果每天重置";
            case "花岗岩护盾":return "根据护甲，防御最少+10%，最多90%，以及治疗护盾，不过仅1/3效果";
            case "追雷赶电靴":return "移动对相邻敌人造成移动敏捷x距离x移速的魔法伤害";
            case "综合公式":return "综合属性x(((2+3.14)x6.18-0.7652)/10)-1.1)";
            case "未知防御":return "物理抗性+幸运值x10";
            case "光合作用":return "地图中的每个草丛和植物都会为你提供0.03再生";
            case "升级升级:幸运":return "+15%等级幸运";
            case "哎哟我的硬币":return "击杀敌人会在相邻格子生成15金币";
            case "得劲儿魔法":return "魔力+地牢层数x1.5";
            case "高压锅":return "每回合对相邻内敌人造成1%最大生命的无限叠加伤害";
            case "猩红之力":return "每块生肉为你提供0.3%全能吸血";
            case "法态:穿透":return "+100%元素抗性，在造成魔法伤害时，会-100%元素抗性持续5回合";
            case "猩红诅咒":return "移除生命再生，根据已损失生命最多+200%治疗护盾";
            case "升级升级:暴击":return "+3%等级暴击率";
            case "溶烛化紫":return "击杀敌人永久+1.5%攻速";
            case "英雄平衡性增益":return "根据敌人生命攻击伤害最多+40%，治疗护盾+20%";
            case "狂怒攻击":return "+25%暴击率，你的攻击无法暴击，但是攻击伤害x(1+暴击率x暴击伤害)";
            case "你只是失去了生命":return "击杀敌人66%概率不触发击杀效果，33%概率触发x3次";
            case "过敏性鼻炎":return "每回合2%概率地震，同时永久+0.02力量";
            case "这不合理":return "老鬼和小老鬼的生命，攻击，防御，命中，闪避，攻速，移速仅20%，但是其他怪物为200%";
            case "太合理了":return "老鬼和小老鬼，生命，攻击，防御，命中，闪避，攻速，移速为300%，其他怪物为30%";
            case "这太几把黄了":return "金液扔给魅魔时，你获得2格金液，并魅惑10回合";
            case "这波不活了":return "你的复活会施加150回合无敌";
            case "露出癖":return "空手+裸衣时，你的综合属性+200%";
            case "抓住未来":return "女人英雄背包每个金液都会+8%综合属性";
            case "诚信互钢":return "你与首次攻击都将额外造成自身6%最大生命的伤害(敌人共享叠钢)，并最大生命永久+12%额外伤害";
            case "灵魂熔炉":return "击杀敌人永久+5最大生命";
            case "升级升级卷轴:自升":return "升级卷轴新增自升按钮，可以使升级永久额外升级1次";
            case "丘比":return "+80魔力，击杀会-0.5，最多-70";
            case "玻璃大炮":return "最大生命-20%，+20%攻击伤害";
            case "自杀式攻击":return "死亡会对视野内的所有敌人造成自身最大生命的无视防御伤害，对老鬼只有25%效果";
            case "我是Evan":return "装备Evan破碎之刃综合属性+150%";
            case "不是老弟你有石粒吗？":return "有石头和岩砾时，综合属性+150%";
            case "大难不死必有后福":return "死亡时会在其位置生成60个随机物品";
            case "摸金校尉":return "翻开坟墓时获得地牢层数x75的金币";
            case "羽落的宠爱":return "获得1瓶羽落秘药，羽落Buff消失时会再次获得1瓶羽落秘药";
            case "豪赌":return "随机3级海克斯，并加入5个没卵用在海克斯组，但是之后的海克斯升级概率/4";
            case "玩命":return "你残血以下时，攻击伤害+45%";
            case "细嚼慢咽":return "吃饭时间x1.5，但是饱腹填充x2，以及恢复的生命值x2";
            case "什么档次也配跟我在草丛":return "在草丛且视野内敌人也在草丛则攻击+35%";
            case "狂暴":return "你半血以下时，攻击伤害+20%";
            case "跟着我左手右手一个慢动作":return "切换副武器回合x3，但是每次切换恢复3%最大生命";
            case "打野":return "敌人最大生命x3，同时获得7%全能吸血";
            case "加倍":return "可堆叠战利品掉落数量x2";
            case "爆裂黎明":return "爆炸伤害x3";
            //put2
            case "王者之翼手雷":return "炸弹伤害x5";
            case "龟息法":return "残血时，隐匿+6，移速+50%，防御+50%";
            case "装甲冲击":return "法杖施法、神器使用、武技使用之后，下次攻击伤害+最大防御x3.5";
            case "屹立不倒":return "根据已损失生命最多+200%攻速和35%吸血";
            case "水之瞬移":return "非Boss层移动可以在水上传送";
            case "草之瞬移":return "非Boss层移动可以在草丛传送";
            case "门之瞬移":return "非Boss层移动可以在门上传送";
            case "原初海克斯":return "升级到1/6/11/16/21级时获得海克斯秘卷";
            case "大腕":return "攻击+35%，攻速固定1，暴击伤害+75%攻速";
            case "时间就是金钱":return "每回合金币和能量+1";
            case "元素反应":return "可以打出原神元素反应，每次元素反应有2回合冷却";
            case "我是色批":return "击杀魅魔会永久+1力量，但是被魅惑时会同时施加麻痹";
            case "万剑归宗":return "攻击对视野敌人发射背包剑数量x10的剑，每把剑伤害为10%攻击的魔法伤害";
            case "应急储蓄":return "获得金币时恢复金币量的生命";
            case "安内":return "对相邻敌人攻击伤害+75%，对之外的敌人-30%伤害";
            case "暴击邦！":return "攻击对敌人和敌人相邻的敌人造成45%的伤害";
            case "孤立无援":return "攻击伤害+45%，前提是该敌人没有相邻敌人";
            case "无法刷新海克斯":return "海克斯秘卷无法刷新，但是根据海克斯刷新上限额外获得海克斯秘卷";
            case "高帧战士":return "攻击伤害+50%帧率";
            case "我让你海克斯随机":return "你将无法使用海克斯秘卷获得海克斯，但是你可以用祈愿直接获得对应名字的海克斯并使用掉";
            case "超级加倍":return "可堆叠战利品掉落数量x4";
            case "三国杀:吕布":return "敌人的闪避和防御判定减半";
            case "装备黄金之心":return "最大生命+25，10最大防御，且每回合50%概率获得1金币";
            case "超强大脑":return "最大护甲+3倍魔力";
            case "飞升":return "升级到满级时会获得2个海克斯秘卷";
            case "巨石强森":return "石头的攻击伤害x10";
            case "缚法宝珠":return "+45%护甲穿透，+45%法术穿透";
            case "浪客之道":return "+25%暴击率，并且总暴击几率x2.5，但是暴击伤害x0.9";
            case "灵魂虹吸":return "+25%暴击率，作用于暴击的12.5%吸血";
            case "光盾打击":return "对敌人的攻击必定暴击，并恢复自身15%已损失生命，每个目标10回合冷却，冷却从武器充能收益";
            case "三人":return "每回合相邻敌人2时隐形";
            case "读万卷书":return "阅读卷轴永久+5最大生命";
            case "爬楼":return "移速/25%地牢区域，但是防御x50%层数";
            case "泰坦的坚决":return "攻击和防御都会获得层，每层+0.1主属性，1最大防御和最大魔抗，0.01大小，，可以无限叠加，脱离战斗状态会移除所有";
            case "黑暗收割":return "对半血以下的敌人攻击伤害+35，并永久对半血以下敌人5攻击伤害，冷却30回合，击杀会刷新冷却";
            case "我不是药王":return "饮用药剂永久+5最大生命";
            case "强攻":return "攻击一个敌人3次后会+50攻击伤害，并使对其后续攻击伤害+10%";
            case "丛刃":return "攻击会获得10回合的3次+150%攻速，并额外造成该伤害10%的魔法伤害，冷却12回合";
            case "日月星辰":return "综合属性+日期x月份x1%";
            case "持久战":return "攻击-10%，但是战斗状态和击杀状态都会+20%攻击";
            case "魔法箭矢":return "敌人受到伤害会投掷1个箭矢，每个箭矢根据飞行距离最多9%最大生命的魔法伤害";
            case "海克斯获取:经验":return "累计获得25级之后的升级所需经验x6获得海克斯秘卷";
            case "星界躯体":return "+150生命，-10%攻击伤害";
            case "海克斯获取:强制贸易":return "清空金币，每750获得一个海克斯秘卷";
            case "海克斯获取:强制炼金":return "清空能量，每75获得一个海克斯秘卷";
            case "海克斯获取:锻炼":return "获得力量/15数量的海克斯秘卷";
            case "海克斯获取:学习":return "获得魔力/15数量的海克斯秘卷";
            case "我让你饥饿":return "饥饿伤害为0";
            case "肉鸽:武器":return "拾取非武器的可装备的物品时，随机获得武器";
            case "虚空腐蚀":return "战斗状态全能吸血+7%，并且攻击伤害+10%";
            case "米4达":return "除了每第四攻击+44.44%伤害，除了每第四次防御+44.44%物理抗性";
            case "我的眼就算尺度":return "攻击范围为视野范围";
            case "万世催化石":return "受到的10%伤害使其法杖武器神器充能，武器法杖神器使用时恢复20生命";
            case "纯粹主义术师":return "法杖武器神器充能速度+攻速";
            case "穿山甲":return "穿甲+45%最大防御";
            case "连锁闪电":return "攻击回对视野内所有其他敌人造成50%最大攻击的魔法伤害";
            case "海克斯获取:贸易":return "新的商店将出售宝典";
            case "我不是人我只是个怪物":return "每回合1/7概率阅读恐惧卷轴";
            case "高级5阶武器库":return "随机+15等级的三选一5阶武器，可以让5阶武器库也是+15";
            case "健身":return "攻击永久+0.05力量";
            case "高级法杖库":return "随机+15等级的三选一法杖，可以让法杖库也是+15";
            case "高级戒指库":return "随机+15等级的三选一戒指，可以让戒指库也是+15";
            case "我是地牢大佬":return "综合属性+破碎挑战数量x15%+高玩禁止数量x30%-简易轻松数量x15%系统挂来数量x30%";
            case "修罗血场":return "+12%吸血，击杀获得的经验根据区域而定而不是怪物本身，刷怪数量+1倍和刷怪速度x3";
            case "飞机手":return "攻击+30%，但是副武器攻击效果-30%";
            case "没有魔力的魔法帝":return "法杖魔力收益仅0%，但是综合属性+275%";
            case "真以身做法":return "法杖魔力收益+2%生命";
            case "天材地宝":return "拾取物品会鉴定，并升级武器、防具、法杖、戒指1次";
            case "心寒":return "冻僵会每回合对目标造成15%生命的魔法伤害";
            case "附魔剑":return "攻击额外造成魔法伤害，该魔法伤害根据攻击伤害x附魔刻印强度倍";
            case "左撇子":return "副武器攻击效果+70%";
            case "炼狱之神":return "综合属性+炼狱数量x50%";
            case "挑战之神":return "综合属性+挑战数量x25%";
            case "短跑壮如牛长跑瘦如猴":return "饥饿速度x移速，力量/移速，最大生命/移速，大小/移速";
            case "你也不想被发现吧":return "惊醒之后会麻痹敌人5回合";
            case "谁说女子不如男":return "如果是女人总力量+50%";
            case "宝库":return "随机+18的5阶武器，法杖，戒指三选一";
            case "骷髅打金服":return "骷髅的掉率x10倍，并且不会降低概率，包括幸运之戒触发，循环播放专属BGM";
            case "刷新海克斯":return "海克斯秘卷刷新次数+5";
            case "不是哥们我海克斯呢":return "移除所有海克斯，并根据移除的海克斯数量获得双倍数量的随机海克斯";
            case "夺金":return "首次攻击额外造成40%最大攻击的魔法伤害，并获得金币";
            case "灵感咕力咕力咕力灵感菇":return "踩草必定随机额外获得一个红蓝绿其一蘑菇";
            case "青青子衿悠悠我心":return "最大生命x再生生命倍";
            case "嘟嘟哒嘟嘟哒":return "击杀骷髅会额外掉落2张魅音秘卷";
            case "友好老鬼":return "老鬼的攻击会使你恢复5%最大生命";
            case "护甲是生命":return "护甲恢复也能吃到200%的生命再生";
            case "伤害转嫁":return "你受到的攻击将给视野内所有敌人造成魔法伤害";
            case "海克斯获取:血祭":return "触发复活会获得海克斯秘卷";
            case "力量的护甲":return "最大护甲+力量";
            case "护甲的力量":return "力量+最大护甲";
            case "狂怒":return "你的暴击机制会判定两次";
            case "选牌":return "攻击选其中一张牌的效果，每张牌都是1/3概率，蓝牌(恢复30%已损失护甲)，红牌:炸弹爆炸(不过不会和炸弹一样炸弹英雄以及破坏物品，且伤害减半)，黄牌(施加4回合麻痹)";
            case "日蚀":return "吸血+5%攻速";
            case "眼球收集者":return "击杀区域的BOSS+10%攻击伤害(1~4区域)";
            case "暴伤暴伤":return "溢出的暴击率转暴击伤害100%";
            case "多克特":return "治疗护盾+60%";
            case "吞噬细胞":return "击杀最大生命小于你生命的敌人会永久+3%敌人最大生命的";
            case "腺上激素":return "生命值低于7.5%时，+350%综合属性";
            case "祖母辣椒油":return "火焰元素在接触敌人每回合造成英雄7.5%最大生命伤害，接触英雄则恢复生命";
            case "最后生还者":return "半血以下时，移速x1.25，闪避x1.45";
            case "全副武装":return "-70%最大生命，210%给到护甲";
            case "淬体":return "生命+1000%最大护甲，最大护甲为0";
            case "草木的宠爱":return "新楼层必定草木层，在草丛上综合属性+25%";
            case "轻音战士":return "综合属性+(音乐音量+音效音量)x0.5%";
            case "陷阱的宠爱":return "新楼层必定陷阱层，在陷阱上综合属性+60%";
            case "流水的宠爱":return "新楼层必定流水层，在水上综合属性+25%";
            case "深渊的宠爱":return "新楼层必定深渊层，在深渊上综合属性+45%";
            case "神殿的宠爱":return "新楼层必定为广阔层，综合属性+15%";
            case "范围的宠爱":return "攻击范围+武器等级";
            case "装备融合":return "武器，防具，法杖，戒指可以选择同种物品来融合，使其等级给予自身";
            case "起源:进食":return "击杀敌人获得其3%最大生命和最大攻击";
            case "防御转最大魔抗":return "元素抗性+最大防御/(2.5+最大防御)";
            case "魔抗转防御":return "防御+元素抗性";
            case "升级升级:吸血":return "+0.7%等级全能吸血";
            case "升级缝合像素地牢":return "总综合属性+15%";
            case "即死":return "攻击秒杀生命值低于25%的敌人";
            case "无休回复":return "根据移动距离每格，恢复0.5%最大生命";
            case "攻击Bug":return "攻击伤害+75%，7%概率崩溃并在崩溃前保存游戏";
            case "攻守兼备":return "防御能触发伤害x5的攻击特效";
            case "升级水袋":return "拾取露珠额外获得2露珠";
            case "死亡之环":return "获得治疗同时对2格内敌人造成100%治疗量的伤害";
            case "我的刀盾":return "发现豺狼类型的怪物会使其腐化";
            case "时间之神白野":return "时间停止时，总综合属性+200%";
            case "我不是药神":return "身上每个Buff都会为你提供10%综合属性";
            case "轻装上阵":return "总移速+30%，-20%最大护甲";
            case "巨人杀手":return "大小-0.15，根据与敌人大小差距最多+攻击伤害35%";
            case "混乱":return "攻击以及受到攻击，都会有1/5概率使敌人获得一个6回合的狂乱";
            case "真战士":return "+2%吸血+75最大生命";
            case "电火迸射":return "攻击伤害仅22.5%，但是攻击6次";
            case "临终轻语":return "+25%暴击率，攻击额外造成敌人9%已损生命值的魔法伤害";
            case "新命运":return "攻击+50%，但是你的攻击速度固定0.5，攻速也会增加攻击";
            case "防御转魔抗":return "元素抗性+最大防御/(2.5+最大防御)";
            case "暴击率的宠爱":return "暴击率+0.1%英雄攻击次数";
            case "吸血鬼":return "治疗护盾+吸血+全能吸血";
            case "渴血":return "+10%全能吸血";
            case "装备无穷饥渴":return "+3%全能吸血，连杀状态为+12%全能吸血";
            case "关键暴击":return "暴击率+50%";
            case "暴击律动":return "+25%暴击率，暴击时+6%攻速，最多60%";
            case "装备疾射火炮":return "+25%暴击率，+35%攻速，每10回合下次攻击的攻击范围+50%";
            case "砍伤":return "+50%攻速，攻击额外造成50%最大防御的魔法伤害";
            case "超级玻璃大炮":return "-30%最大生命，+40%攻击伤害";
            case "装备无终恨意":return "每5回合对2格敌人造成6%最大生命，并在造成伤害时每个敌人恢复12%最大生命，冷却从武器充能收益";
            case "慢炖":return "每回合对2格内敌人造成0.5%最大生命的无限叠加伤害";
            case "快炖":return "每回合损失1%生命，并对2格内敌人造成1%最大生命的无限叠加伤害";
            case "万用瞄准镜":return "攻击范围+4，如果攻击范围大于3则攻击范围+2";
            case "痛苦":return "攻击+死亡次数x50魔法伤害";
            case "重量级打击手":return "攻击伤害+5%最大生命";
            case "攻击转防御":return "50%此消(最大攻击)彼长(最大防御)";
            case "防御转攻击":return "50%此消(最大防御)彼长(最大攻击)";
            case "武器收集家":return "背包每把武器的阶级+等级，+5最大攻击";
            case "防具收集家":return "背包每件防具的阶级+等级，+3最大防御";
            case "法杖收集家":return "背包每把法杖1+等级，+10%法杖充能";
            case "神器收集家":return "背包每件神器的1+等级，+20%神器充能";
            case "击杀击杀":return "击杀敌人会额外触发一次击杀";
            case "献血":return "攻击消耗1.5%生命，同时攻击伤害+7.5%最大生命";
            case "???":return "使用放大镜消耗4回合，如果是敌人对进行攻击且为造成15%已损失生命的伤害，如果是友军，则恢复5%最大生命";
            case "!!!":return "惊醒敌人同时会对其造成攻速倍的必定攻击";
            case "草丛伦":return "在草丛时获得隐形，隐形时综合属性+10%";
            case "繁花的宠爱":return "踩草时必定额外获得回春草种子";
            case "叠角龙":return "击杀老鬼、傀儡也能触发死亡联动效果";
            case "闪电打击":return "总攻速+20%，攻击额外造成20魔法伤害";
            case "动物园园长":return "对动物的攻击伤害+45%";
            case "卧槽炫狗":return "对豺狼类敌人攻击伤害+75%";
            case "海妖杀手":return "对海妖类敌人攻击伤害+100%";
            case "终结者":return "对机械类敌人攻击伤害+75%";
            case "你肩上的恶魔":return "每回合损失0.5%生命，敌人受到的伤害+25%，击杀敌人会掉落治疗药剂，有敌人在视野内时提升至5%生命";
            case "强健体魄":return "最大生命+10倍力量";
            case "正义右拳":return "攻击伤害+3.5x力量";
            case "无极剑道":return "攻击额外造成20%最大攻击的魔法伤害";
            case "回归基本功":return "无法使用使用天狗的面具，治疗护盾+45%，攻击伤害+35%，法杖神器武器充能速度+165%";
            case "魄罗爆破手":return "攻击投掷魄罗，攻击伤害+1.5%敌人最大生命的魔法伤害";
            case "武器赌狗":return "随机阶级+8的武器";
            case "防具赌狗":return "随机阶级+8的防具";
            case "法杖赌狗":return "随机+8的法杖";
            case "戒指赌狗":return "随机+8的戒指";
            case "吃胀到了":return "吃饭超过450时，恢复等值饱腹的生命";
            case "海克斯赌狗":return "随机获得2个海克斯";
            case "升级等级":return "获得等级数量的升级卷轴，升级时会获得升级卷轴";
            case "生命的宠爱":return "最大生命+35%英雄防御次数";
            case "防御的宠爱":return "最大防御+7.5%英雄防御次数";
            case "攻击的宠爱":return "最大攻击+15%攻击次数";
            case "Man!":return "力量+80%";
            case "辐射":return "敌人在出生时都会赋予3+60%地牢层数伤害的中毒，如果分离时没有死亡，则该目标的攻击伤害+35%";
            case "升级海克斯":return "获得一个不能刷新的海克斯秘卷，并且海克斯的等级+1";
            case "台风":return "攻击额外投掷一个无视防御的魔法箭矢，造成30%攻击伤害";
            case "海克斯收集家":return "每有一个海克斯，综合属性+10%";
            case "魔法帝":return "魔力+35";
            case "III型药剂":return "潜力药剂50%概率+10力量";
            case "升级经验":return "获得的经验x0.35x等级";
            case "冥想":return "等待回合x4，但是恢复25%已损失生命，且期间所受伤害-50%";
            case "粘咕的宠爱":return "在水上时，每回合恢复2%最大生命";
            case "破败之王":return "腐化敌人不会每回合损失1%最大生命，并且每回合恢复5%最大生命";
            case "精巧狙击手":return "投掷敌人在攻击范围外时，花费的时间/3";
            case "命中的宠爱":return "攻击+0.5最大命中";
            case "暴击暴击":return "暴击伤害能再次暴击x暴击伤害";
            case "物理转魔法":return "50%此消(力量)彼长(魔力)";
            case "海克斯获取:卷轴转换":return "清空卷轴，每5个获得一个海克斯秘卷";
            case "海克斯获取:药剂转换":return "清空药剂，每5个获得一个海克斯秘卷";
            case "DM-300的宠爱":return "在每个区域的第1、4层获得无敌";
            case "不死意志":return "复活后回治疗护盾永久+5%";
            case "更多生命水晶和生命果":return "获得生命水晶x14个，19个生命果可以从草丛中获得";
            case "亮出你的剑":return "攻击范围固定为1，每点额外攻击范围+10%攻速，10%攻击，10%最大生命，5%吸血";
            case "传送":return "你的移动改成传送，但是传送距离为1+30%移速(Boss层仅1)，每次必定消耗1回合";
            case "我还以为减速带呢":return "如果你的移速比相邻敌人大于等于3倍(或者大小大于等于1.5倍)，则秒杀";
            case "贤者之石":return "获得贤者之石，无限使用嬗变卷轴";
            case "海克斯获取:任务":return "完成任务时，获得海克斯秘卷";
            case "海克斯获取:宝藏":return "打开宝藏10%概率获得海克斯秘卷";
            case "无形威胁":return "视野内没有敌人时，下次攻击额外造成50%最大攻击的魔法伤害";
            case "多重施法":return "法杖魔力收益50%概率+100%，25%概率+200%，12.5%概率+400%，6.25%概率+800%";
            case "双发快射":return "暴击时进行1次45%伤害连击，暴击率+25%";
            case "当头一棒":return "攻击1/3概率施加3回合麻痹";
            case "守护灵":return "10次受到伤害-50%。施法+10次";
            case "威慑纪元":return "攻击伤害+35%，但是敌人攻击伤害+15%";
            case "砍倒":return "+50%攻速，攻击额外造成10%最大攻击+最大防御的魔法伤害";
            case "多兰剑":return "最大攻击+10，最大生命+80，吸血+3%";
            case "多兰盔":return "最大防御和最大魔抗+15，最大生命+110";
            case "疾风步":return "闪避恢复5%最大生命";
            case "揠苗助攻":return "在草丛上攻击范围+4，攻击伤害+魔力的魔法伤害";
            case "守护天使":return "最大攻击和最大防御+40，死亡会以20%生命值复活，复活后冷却300回合，从武器充能收益";
            case "勤劳的一天":return "游戏时间1小时60回合改为10回合，并且开始新的一天时，会恢复50%最大生命、最大护甲和饥饿";
            case "帝星飘摇荧惑高":return "攻击伤害+50%，攻速+50%，物理抗性-50%";
            case "最终Boss":return "Boss层+45%攻击伤害";
            case "毒素":return "攻击对施加45%伤害的中毒";
            case "肉鸽:卷轴":return "获得药剂随机获得1个其他卷轴";
            case "肉鸽:药剂":return "获得卷轴时随机获得1个其他药剂";
            case "我不吃牛肉":return "拾取到生肉清空，永久+7.5力量";
            case "千咒卷轴":return "综合属性+20％x诅咒物品数量";
            case "还得是高玩":return "获得15张升级卷轴和10瓶潜力药剂";
            case "踢踏舞":return "攻速+15%移速，攻击+5%移速，可以无限叠加，脱离战斗状态会移除所有";
            //put3
            case "荣耀升级":return "武器、防具、法杖、戒指可以点荣耀升级按钮来麻痹15秒并升1次";
            case "鬼脑":return "击杀敌人，最大攻击永久+10%敌人最大攻击";
            case "海克斯获取:海克斯获取":return "获得海克斯时，50%概率获得海克斯秘卷";
            case "黑暗森林":return "每回合对可见的敌人造成敌人3%最大生命值的魔法伤害";
            case "鞭尸":return "击杀敌人会额外触发4次";
            case "经验地牢":return "根据获得的经验概率获得升级卷轴";
            case "Boss阴到没边但是我能回档":return "小老鬼和老鬼的综合属性x8，但是你死亡可以回到45回合之前";
            case "炒能力":return "综合属性+金币/600";
            case "囤囤鼠神召唤":return "获得仓鼠之戒，背包格子+100，最大攻击+30%背包格子";
            case "300颗够吗":return "获得300颗坠牢之星";
            case "一拳超人":return "不能装备武器，但是空手伤害x100";
            case "隐形人":return "一直隐形，但是受到的伤害x3";
            case "万流沧澜":return "受到的伤害-当前地牢的水格子数量";
            case "无情道":return "被魅惑时，最大攻击+30";
            case "波罗神盾":return "受到多少伤害获得多少护盾";
            case "梦中悟道":return "被催眠时，综合属性45%";
            case "马东锡":return "攻击在x10攻击伤害与麻痹1回合之间穿插";
            case "爆炸就是艺术":return "炸弹爆炸获得3个炸弹";
            case "亮出你的枪":return "攻击范围+6/攻击范围，每超过1攻击范围，则-5%最大生命，+15%攻击，10%攻速";
            case "双刀流":return "总攻速+20%，攻击额外投掷一个无视防御的魔法箭矢，造成40%攻击伤害";
            case "外交豁免":return "攻击目标会5回合内对目标之外的攻击+75%物理抗性，且对目标造成攻击+25%伤害，仅只能有一个目标";
            case "防具的宠爱":return "物理抗性+(防具等级+防具阶级)/((防具等级+防具阶级)+2)";
            case "我开挂了":return "攻击必定秒杀，但是受到伤害x3";
            case "坚固壁垒":return "超过10%生命的所受伤害将减少50%";
            case "恢复的宠爱":return "饮用永生秘药+25%治疗护盾";
            case "不详契约":return "根据已损失生命最多25%移速、20%全能吸血和+150魔力，且每次施法消耗3%生命";
            case "每日属性翻倍":return "总综合属性-45%，每天你的综合属性x2，最多1024倍";
            case "吸收痛苦":return "所有单位受到的伤害都能吸收使你下次攻击额外造成魔法伤害，并消耗25%痛苦";
            case "梦魇":return "恐惧一个敌人时，永久+45力量";
            case "秘术冲拳":return "攻击法杖神器武器充能0.625";
            case "区区致命伤":return "根据已损失生命，获得伤害减免，最多90%";
            case "至死方休:老婆":return "你将受老婆保护，老婆无限命中，无限闪避";
            case "太阳神":return "光照范围+7，击杀敌人1/3概率永久+1光照范围，攻击额外造成光照范围的魔法伤害";
            case "血之饥渴":return "攻击额外造成10%最大攻击的魔法伤害，在半血以下时候同时恢复伤害的生命，在残血以下时恢复的生命x2.5";
            case "孤注一掷":return "综合属性-45%，并随机获得5个海克斯";
            case "潘多拉魔盒":return "随机获得4个海克斯，但是海克斯组加入10个没啥用";
            case "当务之急安装洋柿子":return "随机获得3个海克斯";
            case "我秒升级":return "升级所需经验改为等级";
            case "越级挑战":return "敌人生命、攻击和防御、命中和闪避-25地牢层数计算";
            case "最大护甲转生命再生":return "生命再生+1%最大护甲";
            case "无限火力":return "法杖，神器，武器充能速度+350%，总攻速x2，但是治疗护盾-50%";
            case "暴击不暴击":return "未暴击也能+暴击伤害";
            case "装备星蚀":return "2回合内对攻击两次，则对敌人造成10%最大生命的伤害，并获得20%最大攻击护盾，之后需要冷却5回合，冷却从武器充能收益";
            case "物法皆修":return "战斗状态下攻击+0.5力量和魔力，脱离战斗状态移除所有";
            case "出售防具Bug":return "出售防具时，永久+防具的最大防御";
            case "出售武器Bug":return "出售武器时，永久+武器的最大攻击";
            case "千锤百炼":return "受到伤害时，+3%伤害的最大生命";
            case "闪避的宠爱":return "闪避时+0.5最大闪避";
            case "吞噬灵魂":return "敌人被施加负面效果时永久+3最大生命";
            case "衰退的堕落":return "升级武器、防具、法杖、戒指能够额外升级两次，获得150回合降级效果";
            case "科学狂人":return "攻击5%概率随机加或减0.3大小，+40%最大生命+30%主属性，+40%总移速";
            case "生命的祝福":return "饮用治疗药剂永久+5%最大生命";
            case "炼狱导管":return "每个单位受伤都会使法杖、神器、武器充能0.16，可叠加充能，并在结算时额外受到10%伤害";
            case "属性转换":return "最大命中+最大闪避，最大攻击+最大防御，攻速+移速";
            case "究极玻璃大炮":return "-40%最大生命，攻击伤害+60%";
            case "+10086":return "你的总综合属性减70%，但是获得一个超级升级符石可以选择一个武器或防具，法杖，戒指的等级固定在10086级";
            case "歌尽云梦":return "获得1张魅音秘卷，且魅音秘卷阅读75%概率获得2张魅音秘卷，否则获得1张催眠卷轴";
            case "大饥霸":return "力量+175%";
            case "重殇":return "攻击伤害+25%攻击次数";
            case "海克斯获取:掉落":return "击杀敌人有1/20概率掉落海克斯秘卷";
            case "你赢了老弟":return "获得Yendor护符";
            case "铜皮铁骨":return "最大防御+450%力量";
            case "飞身踢":return "攻击秒杀生命值低于20%自身最大生命的敌人，并恢复5%最大生命";
            case "红包":return "每回合1/240概率获得红包，红包使用同时会获得一个属性锻造器";
            case "缩小引擎":return "击杀敌人根据强度大小-0.02，以及移速+2%，法杖神器武器充能4%，死亡-65%效果";
            case "坦克引擎":return "击杀敌人根据强度大小+0.025，以及最大生命+5%，死亡-65%效果";
            case "均衡打击":return "攻击伤害减半，但是额外造成另一半的魔法伤害";
            case "战神":return "吸血+15%，最大生命+40%";
            case "法神":return "魔力+150%";
            case "魔法:神代回归":return "法杖魔力收益+350%";
            case "帝王引擎":return "受到严重伤害时恢复75%伤害的生命";
            case "我全都要":return "获得这次所有选项的海克斯";
            case "无敌左手":return "副武器攻击效果+170%";
            case "海克斯获取:真血祭":return "每累计受到225%生命上限，获得海克斯秘卷";
            case "海克斯获取:屠杀":return "每累计125个怪物死亡，获得海克斯秘卷";
            case "升级升级:综合":return "获得20%等级的综合属性";
            case "连拨击锤":return "攻击5次，但是仅50%伤害，上下左右4个方向，每个方向有8回合冷却";
            case "虚空裂隙":return "视野敌人受到伤害会标记6回合，视野内的敌人标记有2个时会消耗其标记，并造成10x(魔力+穿甲+法穿)x(1+护甲穿透+法术穿透)的魔法伤害，每个敌人有3回合冷却标记";
            case "拳拳叠加":return "空手的攻击伤害+35%攻击次数";
            case "我让你打我":return "防御所受伤害为5%，但是受到的伤害翻倍";
            case "战斗久":return "敌人最大生命值x2，但是攻击减半";
            case "无妨我已经看到了未来":return "发现敌人会获得10回合无敌";
            case "装备禁忌时机":return "最大攻击+55，没有战斗状态时，+35穿甲";
            case "升级进阶宝典":return "第1层额外+2天赋点，第2层额外+3天赋点，第三层额外+4天赋点，最大护甲+20%";
            case "量子计算":return "每30秒7格范围的150%最大魔法伤害，3格外的敌人额外造成敌人20%最大生命的魔法伤害，并恢复50%伤害的生命，冷却从神器充能收益";
            case "解除人体限制的诅咒":return "综合属性+每回合+0.1%，你的寿命只有6天，6天爆体而亡(不能复活)";
            case "超凡邪恶":return "击杀敌人时，+0.05魔力";
            case "人不犯我我不犯人":return "战斗状态时+45%综合属性";
            case "我等你":return "综合属性-50%，休息时获得无敌";
            case "升级升级":return "升级武器、防具、法杖、戒指能够额外升级2次";
            case "空手道":return "空手总攻速-50%，攻击+750%";
            case "升级天赋":return "天赋仅需升级一次即满级";
            case "属性叠属性叠":return "击杀敌人1/6概率获得一个属性锻造器";
            case "吸血习性":return "移除生命再生，+30%全能吸血";
            case "玄武": return "总移速-30%，防御+150%";
            case "当心小蛋糕":return "每回合5%概率获得蛋糕，蛋糕吃下会恢复已20%已损失生命，此外你任何治疗都会同时获得金币";
            case "作弊我能复活":return "综合属性-30%，死亡会复活，所有道具都会丢失，允许选择两件物品在本层某一处复活，其余物品掉落在死亡地点";
            case "我无限回档洞悉所有底牌":return "死亡会复活随机传送，但是地牢将有1/10概率生成的是隐形怪，且当你灵视发现时他们的攻击+5倍，受伤仅20%，命中闪避x5，攻速移速x5";
            case "歌利亚巨人":return "最大生命+60%，+15%主属性，+0.1大小";
            case "巨型坦克":return "最大生命+80%，+0.2大小";
            case "装备:狂徒铠甲":return "最大生命+1000，无连杀状态时每回合恢复3%最大生命";
            case "恶魔耀光":return "每回合对5格范围内敌人造成2%最大生命魔法伤害，并恢复1%最大生命";
            case "EX咖喱棒":return "满级时综合属性x7";
            case "装备:冰霜之心":return "最大防御+75，5格范围内敌人攻速-30%";
            case "命运之武器":return "击杀敌人1/6概率升级主武器";
            case "命运之防具":return "击杀敌人1/6概率升级主防具";
            case "命运之手套":return "击杀敌人1/3概率升级主手套";
            case "超级暴击":return "暴击率+100%，暴击伤害+30%";
            case "古神":return "+100%最大生命，+0.2大小，-15%总移速";
            case "蛋白粉奶昔":return "+17.5%治疗护盾，每2最大防御+1%治疗护盾";
            case "我独自升级":return "获得等级x1.5数量的升级卷轴，并升级至满级";
            case "内部恐怖":return "攻击对相邻敌人必定暴击，且额外55%暴击伤害，对非相邻敌人仅50%伤害";
            case "陨石":return "石头的攻击伤害x20";
            case "海克斯宝典":return "获得一个海克斯宝典";
            case "淬炼血液":return "永久+受伤的3%伤害最大生命";
            case "淬炼皮肤":return "永久+护甲减免的6%伤害最大护甲";
            case "狂食鸦群":return "击杀敌人永久+15最大生命";
            case "摸不着头脑":return "视野范围仅1，但是一直无敌";
            case "怪物猎人":return "击杀敌人永久+0.5%攻速和移速";
            case "万魂幡力":return "击杀敌人永久+0.5魔力";
            case "5号化合剂":return "饮用药剂，永久+1%综合属性";
            case "属性叠属性":return "获得3个属性锻造器，且属性锻造器必定锻出最高属性";
            case "牙仙子":return "击杀敌人永久+0.5穿甲和法穿";
            case "天命之子":return "综合属性+2.5倍幸运值";
            case "真连击":return "首次攻击伤害25%的7连击";
            case "广告双倍":return "可堆叠物品可以点击广告双倍按钮，麻痹15秒，并额外获得两份物品";
            case "心之抗":return "首次攻击+0.5最大防御和最大魔抗";
            case "地狱诅咒":return "击杀敌人永久+0.25魔力和最大防御";
            case "升级升级:等级":return "武器、防具、法杖、戒指+英雄等级";
            case "真灵魂虹吸":return "攻击恢复生命，恢复量为10%敌人最大生命";
            case "风雷翅:左风右雷随心意而动":return "总移速x4，移动时对相邻敌人造成移动距离x移速x2的魔法伤害";
            case "591铂金60金15银3铜":return "死亡时获得(591x100x100x100+60x100x100+15x100+3)/5金币";
            case "禁忌物001":return "每个禁忌物为你+20%综合属性x(1+等级)";
            case "芝诺龟":return "敌人与你相邻时，攻速和移速仅25%";
            case "无限材料":return "粘咕球、暗金矿、矮人徽章、邪能碎片物品数量不是0或1，且经过改变时，则该物品数量+2";
            case "阴得没边":return "防御后获得3回合隐形，并必定命中必定暴击";
            case "费米悖论":return "刷怪数量和刷怪速度仅20%，对老鬼+80%物理抗性，你每回合受到10%生命";
            case "海克斯获取:恢复":return "每恢复200%最大生命，获得海克斯秘卷";
            case "智慧末刃:医学奇迹":return "攻击额外造成魔力的魔法伤害，半血以下时攻击恢复魔力的生命";
            case "属性买买买":return "商店出售属性锻造器";
            case "智慧的宠爱":return "消耗能量x12倍，炼金第一次之后的合成不消耗材料";
            case "杀戮之神":return "对非BOSS+50%攻击伤害";
            case "恩赐解脱":return "攻击20%几率使其攻击伤害+4倍";
            case "暗黑破坏神":return "镐子破坏墙体时永久+0.45%综合属性";
            case "沃尔夫冈":return "根据150以内弱小-25%力量，中间总移速+10%，300以上强大+100%力量，大小+0.1，生命+50%";

        }
    }
    public void 海克斯触发(String 选择){
        羁绊海克斯();
        switch(选择){
            default:
                
                return;
            case "原初海克斯":
                if(lvl==1||lvl==6||lvl==11||lvl==16||lvl==21){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "一拳超人":
                belongings.weapon.collect();
                belongings.weapon=null;

                belongings.secondWep.collect();
                belongings.secondWep=null;
                return;
            case "囤囤鼠神召唤":
                    new 仓鼠之戒().collect();
                return;
            case "飞升":
                if(lvl==最大等级){
                    new 海克斯秘卷(true).collect();
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "月影神读":
                Buff.affect(this,月影神读.class,10 );
                return;
            case "不再错过海克斯":

                for(String s:海克斯表.keySet()){
                    if(!符文(s)&&删除(s)){
                        权重2海克斯(s);
                    }
                }
                return;
            case "动漫量":
                new LiquidMetal().quantity(25).collect();
                return;
            case "海克斯宝典":
                new 海克斯宝典().collect();
                return;
            case "远航":
                if(lvl!=1)return;

                new ScrollOfUpgrade().quantity(15).collect();
                new PotionOfStrength().quantity(10).collect();
                new Food().quantity(25).collect();
                return;
            case "还得是高玩":
                new ScrollOfUpgrade().quantity(15).collect();
                new PotionOfStrength().quantity(10).collect();
                return;
            case "炸死这群王八蛋":
                new Bomb().quantity(25).collect();
                return;
            case "蜂后":
                new Honeypot().quantity(25).collect();
                return;
            case "超级海克斯秘卷":
                for(String s:海克斯表.keySet()){
                    if(海克斯表.containsKey(s)){
                        Notes.remove(Notes.findCustomRecord(s));
                    }
                }
                return;
            case "民以食为天":
                for(int x=1;x<=20;x++){
                    Item f=Generator.random(Generator.Category.FOOD);
                    f.collect();
                }
                return;
            case "海克斯获取:强制贸易":
                for(int x=1;x<=Dungeon.gold/750;x++){
                    new 海克斯秘卷(true).collect();
                }
                Dungeon.gold=0;
                return;
            case "海克斯获取:强制炼金":
                for(int x=1;x<=Dungeon.energy/75;x++){
                    new 海克斯秘卷(true).collect();
                }
                Dungeon.energy=0;
                return;
            case "海克斯获取:卷轴转换":
                int 卷轴数量=0;
                for(Item i: belongings.backpack){
                    if(i instanceof Scroll a){
                        卷轴数量+=a.quantity();
                        a.detachAll();
                    }
                }
                for(int x=1;x<=卷轴数量/5;x++){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "海克斯获取:药剂转换":
                int 药剂数量=0;
                for(Item i: belongings.backpack){
                    if(i instanceof Potion a){
                        药剂数量+=a.quantity();
                        a.detachAll();
                    }
                }
                for(int x=1;x<=药剂数量/5;x++){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "海克斯获取:锻炼":
                for(int x=1;x<=strength()/15;x++){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "海克斯获取:学习":

                for(int x=1;x<=魔力()/15;x++){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "贤者之石":
                new 贤者之石().collect();
                return;
            case "至死方休:老婆":
                Buff.affect(this,老婆保护.class);
                return;
            case "不是哥们我海克斯呢":
                int 数量=0;
                for(String s:海克斯表.keySet()){
                    if(海克斯表.containsKey(s)){
                        if(符文(s)){
                            删除海克斯(s);
                            数量++;
                        }
                    }
                }

                for(int x=1;x<=数量*2;x++){
                    选择随机海克斯();
                }
                return;
            case "歌尽云梦":
                new ScrollOfSirensSong().collect();
                return;
            case "实用海克斯移除器":
                new 海克斯移除器().quantity(4).collect();
                return;
            case "更多生命水晶和生命果":
                new 生命水晶().quantity(14).collect();
                return;
            case "300颗够吗":
                new 坠牢之星().quantity(300).collect();
                return;
            case "+10086":
                new 超级升级符石().collect();
                return;
            case "骷髅打金服":
                Dungeon.level.playLevelMusic();//刷新
                return;
            case "羽落的宠爱":
                    new ElixirOfFeatherFall().collect();
                return;
            case "5阶武器库":
            case "高级5阶武器库":
                Item wm1;
                    wm1=Generator.randomWeapon(4).升级(符文("高级5阶武器库")?15:5);
                Item wm2;
                do{
                    wm2=Generator.randomWeapon(4).升级(符文("高级5阶武器库")?15:5);
                }while(wm1==wm2);
                Item wm3;
                do{
                    wm3=Generator.randomWeapon(4).升级(符文("高级5阶武器库")?15:5);
                }while(wm1==wm3||wm2==wm3);
                Item finalIwm=wm2;
                Item finalwm1wm=wm3;
                Game.runOnRenderThread(()->{
                    GameScene.show(new Wnd选择物品(this,wm1,finalIwm,finalwm1wm));
                });
                return;
            case "法杖库":
            case "高级法杖库":
                Item w1;
                w1=Generator.randomWand().升级(符文("高级法杖库")?15:5);
                Item w2;
                do{
                    w2=Generator.randomWand().升级(符文("高级法杖库")?15:5);
                }while(w1==w2);
                Item w3;
                do{
                    w3=Generator.randomWand().升级(符文("高级法杖库")?15:5);
                }while(w1==w3||w2==w3);
                Item finalIw=w2;
                Item finalI1w=w3;
                Game.runOnRenderThread(()->{
                    GameScene.show(new Wnd选择物品(this,w1,finalIw,finalI1w));
                });
                return;
            case "戒指库":
            case "高级戒指库":
                Item r1;
                r1=Generator.randomRing().升级(符文("高级戒指库")?15:5);
                Item r2;
                do{
                    r2=Generator.randomRing().升级(符文("高级戒指库")?15:5);
                }while(r1==r2);
                Item r3;
                do{
                    r3=Generator.randomRing().升级(符文("高级戒指库")?15:5);
                }while(r1==r3||r2==r3);
                Item finalIr=r2;
                Item finalI1r=r3;
                Game.runOnRenderThread(()->{
                    GameScene.show(new Wnd选择物品(this,r1,finalIr,finalI1r));
                });
                return;
            case "宝库":
                Item i1;
                i1=Generator.randomWeapon(5).升级(18);
                Item i2;
                    i2=Generator.randomWand().升级(18);
                Item i3;
                    i3=Generator.randomRing().升级(18);
                Item finalI=i2;
                Item finalI1=i3;
                Game.runOnRenderThread(()->{
                    GameScene.show(new Wnd选择物品(this,i1,finalI,finalI1));
                });
                return;
            case "火把之神的馈赠":
                火把神+=4;
                return;
            case "豪赌":

                put1("没卵用1",2);
                put1("没卵用2",2);
                put1("没卵用3",2);
                put1("没卵用4",2);
                put1("没卵用5",2);
                选择随机海克斯();
                选择随机海克斯();
                选择随机海克斯();
                return;
            case "潘多拉魔盒":
                put1("没啥用1",2);
                put1("没啥用2",2);
                put1("没啥用3",2);
                put1("没啥用4",2);
                put1("没啥用5",2);
                put1("没啥用6",2);
                put1("没啥用7",2);
                put1("没啥用8",2);
                put1("没啥用9",2);
                put1("没啥用10",2);
                选择随机海克斯();
                选择随机海克斯();
                选择随机海克斯();
                选择随机海克斯();
                return;
            case "孤注一掷":
                选择随机海克斯();
                选择随机海克斯();
                选择随机海克斯();
                选择随机海克斯();
                选择随机海克斯();
                return;
            case "当务之急安装洋柿子":
                选择随机海克斯();
                选择随机海克斯();
                选择随机海克斯();
                return;
            case "海克斯赌狗":
                选择随机海克斯();
                选择随机海克斯();
                return;
            case "无法刷新海克斯":
                for(int x=1;x<=海克斯秘卷.使用上限();x++){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "升级等级":
                    new ScrollOfUpgrade().quantity(lvl).collect();
                return;
            case "全能石":
                    new ScrollOfMetamorphosis().quantity(10).collect();
                return;
            case "我独自升级":
                    new ScrollOfUpgrade().quantity(Math.round(lvl*1.5f)).collect();

                do
                {
                    升级(true);
                }while(lvl<最大等级);
                return;
            case "武器赌狗":
                Item w= Random.oneOf(Generator.randomWeapon(0),
                                     Generator.randomWeapon(1),
                                     Generator.randomWeapon(2),
                                     Generator.randomWeapon(3),
                                     Generator.randomWeapon(4));
                w.升级(8);
                w.identify().collect();
                return;
            case "防具赌狗":
                Item a= Random.oneOf(Generator.randomArmor(0),
                                     Generator.randomArmor(1),
                                     Generator.randomArmor(2),
                                     Generator.randomArmor(3),
                                     Generator.randomArmor(4));
                a.升级(8);
                a.identify().collect();
                return;
            case "法杖赌狗":
                Item wa= Generator.randomWand();
                wa.升级(8);
                wa.identify().collect();
                return;
            case "戒指赌狗":
                Item r= Generator.randomRing();
                r.升级(8);
                r.identify().collect();
                return;
            case "属性叠":
                new 属性锻造器().collect();
                new 属性锻造器().collect();
                return;
            case "属性叠属性":
                new 属性锻造器().collect();
                new 属性锻造器().collect();
                new 属性锻造器().collect();
                return;
            case "升级海克斯":
                海克斯秘卷 item=new 海克斯秘卷(true);
                item.用过();
                item.collect();
                return;
            case "任务:海克斯获取":
                海克斯秘卷 item2=new 海克斯秘卷(true);
                item2.用过();
                item2.collect();
                return;
            case "你赢了老弟":
                new 真正护符().collect();
                return;
            case "卷轴赌狗":
                for(int x=1;x<=45;x++){
                    Item s=Generator.randomUsingDefaults(Generator.Category.SCROLL);
                    Dungeon.level.drop(s,pos).sprite.drop();
                }
                return;
            case "药剂赌狗":
                for(int x=1;x<=45;x++){
                    Item s=Generator.randomUsingDefaults(Generator.Category.POTION);
                    Dungeon.level.drop(s,pos).sprite.drop();
                }
                return;
            case "物品赌狗":
                for(int x=1;x<=60;x++){
                    Item s=Generator.random();
                    Dungeon.level.drop(s,pos).sprite.drop();
                }
                return;
            case "解除人体限制的诅咒":
                Dungeon.地牢寿命=Dungeon.地牢天数+6;
                return;
            case "捐赠":
                Dungeon.gold(1000);
                Dungeon.energy(125);
                return;
        }
    }

    public void 权重4海克斯(String ss){//必刷
        if (海克斯表.containsKey(ss)&&!符文(ss)&&!删除(ss)){//没海克斯
            海克斯表.put(ss,百(海克斯表.get(ss))*100+
                            40+0);
        }
    }
    public void 权重3海克斯(String ss){//好刷
        if (海克斯表.containsKey(ss)&&!符文(ss)&&!删除(ss)){//没海克斯
            海克斯表.put(ss,百(海克斯表.get(ss))*100+
                            30+0);
        }
    }
    public void 权重2海克斯(String ss){//普通
        if (海克斯表.containsKey(ss)&&!符文(ss)&&!删除(ss)){//没海克斯
            海克斯表.put(ss,百(海克斯表.get(ss))*100+
                            20+0);
        }
    }
    public void 权重1海克斯(String ss){//伪删除
        if (海克斯表.containsKey(ss)&&!符文(ss)&&!删除(ss)){//没海克斯
            海克斯表.put(ss,百(海克斯表.get(ss))*100+
                            10+0);
        }
    }

    public void 删除海克斯(String ss){//不能刷到

        if (海克斯表.containsKey(ss)){
            Notes.remove(Notes.findCustomRecord(ss));
            海克斯表.put(ss,百(海克斯表.get(ss))*100+00+0);
        }
    }
    public void 选择海克斯(String ss){
        if(拥有海克斯()>=120){//最多120
            //海克斯限制
            GLog.红("地牢承受不住这么庞大的海克斯数量！" +
                     "\n会崩溃的！所以获得的海克斯未获得。");
            return;
        }
        if(符文("海克斯获取:海克斯获取")&&Random.Int(0,1)==0)
            new 海克斯秘卷(true).collect();

        if (海克斯表.containsKey(ss)&&!符文(ss)){//没海克斯
            海克斯表.put(ss,百(海克斯表.get(ss))*100+00+1);
        }
        if(符文(ss))
        海克斯触发(ss);
        Sample.INSTANCE.play(Assets.Sounds.海克斯);

        if(符文("好记性如烂笔头")||符文("超级海克斯秘卷")){
        }
        else {
            if(符文(ss)){
                Notes.备注(ItemSpriteSheet.海克斯秘卷,海克斯级(ss)+"级:"+ss,海克斯描述(ss));
                GLog.橙("你已备注了选择的海克斯(右上角自己找)。");
            }
        }
    }
    public List<String> 随机海克斯(int 数量){

        List<String> selectedKeys = new ArrayList<>();

        while (selectedKeys.size() < 数量) {
            String key=随机海克斯(false,-1);
            if(key.equals("")){
                GLog.橙("已没有可获取的海克斯！");//池子空了，只弹提示不再刷
                break;//无可获取的海克斯，避免死循环
            }
            if (!selectedKeys.contains(key)){//不相同
                selectedKeys.add(key);
            }
        }
        return selectedKeys;
    }

    public String 随机海克斯(){
        return 随机海克斯(false,-1);
    }
    public String 选择随机海克斯(){
        String s=随机海克斯(false, -1);
        选择海克斯(s);
        return s;
    }
    public String 选择随机海克斯1(){
        String s=随机海克斯(false, 1);
        选择海克斯(s);
        return s;
    }
    public String 选择随机海克斯2(){
        String s=随机海克斯(false, 2);
        选择海克斯(s);
        return s;
    }
    public String 选择随机海克斯3(){
        String s=随机海克斯(false, 3);
        选择海克斯(s);
        return s;
    }
    public String 随机海克斯(boolean 完全随机,int 随机等级){

            //region 海克斯等级随机


            int lvl=1;
            float 概率=幸运值();

            if(符文("太有用了"))
                概率*=4f;
            if(符文("豪赌"))
                概率/=4f;
            
            if(算法.概率学(60/概率)){
                lvl=1;
            }else if(算法.概率学(30*概率)){
                lvl=2;
            }else if(算法.概率学(10*概率)){
                lvl=3;
            }

            if(符文("升级海克斯"))
                lvl=Math.min(++lvl,3);


            if(随机等级!=-1)lvl=随机等级;
            //endregion

         ArrayList<String> 随机表 = new ArrayList<>();

            if(符文("只要1级海克斯")){
                for(String s: 海克斯表.keySet()){
                    if(海克斯权重(s)>=3)
                        随机表.add(s);
                    else if(海克斯级(s)==1)
                        随机表.add(s);
                }
            }else if(符文("标局")){
                for(String s: 海克斯表.keySet()){
                    if(海克斯权重(s)>=3)
                        随机表.add(s);
                    else if(海克斯级(s)!=1)
                        随机表.add(s);
                }
            }else{
                for(String s: 海克斯表.keySet()){

                    if(海克斯权重(s)>=3)
                        随机表.add(s);
                    else {
                        if(lvl==1&&海克斯级(s)==1){
                            随机表.add(s);
                        }
                        if(lvl==2&&海克斯级(s)==2){
                            随机表.add(s);
                        }
                        if(lvl==3&&海克斯级(s)==3){
                            随机表.add(s);
                        }
                    }
                }

            }


            String key="";
            if(完全随机){
                //最多尝试30次，随不到就返回空
                for(int 尝试=0;尝试<30&&key.equals("");尝试++){
                    String k=随机表.isEmpty()?"":Random.element(随机表);
                    if(!k.equals("")&&!符文(k)&&!不能海克斯(k))key=k;
                }
            }else {
                float[] 权重表=new float[随机表.size()];
                int 权重位=0;
                for(String s: 随机表){
                    权重表[权重位]=0;
                    if(海克斯权重(s)==0)//完全删除
                        权重表[权重位]=0;

                    if(海克斯权重(s)==1)//伪删除可以分配
                        权重表[权重位]=0;

                    if(海克斯权重(s)==2)
                        权重表[权重位]=0.01f;

                    if(海克斯权重(s)==3)//权重3
                        权重表[权重位]=随机表.size()/12f;

                    if(海克斯权重(s)==4)//权重4
                        权重表[权重位]=随机表.size();

                    权重位++;
                }
                //最多尝试30次，随不到就返回空
                for(int 尝试=0;尝试<30&&key.equals("");尝试++){
                    权重位=Random.chances(权重表);
                    if(权重位==-1)break;//权重全0/候选空
                    String k=随机表.get(权重位);
                    if(!符文(k)&&!不能海克斯(k))key=k;
                }
            }

        return key;
    }

    public void 羁绊海克斯(){

    }

    // 1. 定义两两配对的符文集合（每一组是互斥配对）
    private static final List<Set<String>> 不能海克斯= List.of(
            Set.of("亮出你的枪", "亮出你的剑"),
            Set.of("肉鸽:卷轴", "肉鸽:药剂"),
            Set.of("灵魂虹吸", "会心治疗"),
            Set.of("作弊我能复活", "我无限回档洞悉所有底牌"),
            Set.of("防御转魔抗", "魔抗转防御"),
            Set.of("不全能吸血", "升级全能吸血"),
            Set.of("蛋白粉奶昔", "风语者的祝福"),
            Set.of("护甲的力量", "力量的护甲"),
            Set.of("淬体", "全副武装")

                                                              );


    public boolean 不能海克斯(String 随到){
        if(subClass(HeroSubClass.NONE)&&随到.equals("回归基本功"))
            return true;

        for (Set<String> pair : 不能海克斯) {
            List<String> pairList = new ArrayList<>(pair);
            String a = pairList.get(0);
            String b = pairList.get(1);
            if ((符文(a) && 随到.equals(b)) || (符文(b) && 随到.equals(a))) {
                return true;
            }
        }
        //内部任意两个不同符文都互斥
        Set<String> 不能广告= new HashSet<>() {{
            add("广告复活");
            add("广告双倍");
            add("荣耀升级");
        }};
        for (String 广告 : 不能广告) {
            //我有这个海克斯 随机到了冲突的 随到了不冲突的
            if (符文(广告) && 不能广告.contains(随到) && !广告.equals(随到)) {
                return true;
            }
        }

        //内部任意两个不同符文都互斥
        Set<String> 不能螺旋= new HashSet<>() {{
            add("武器>防具");
            add("进攻是最好的防御");
            add("属性转换");
        }};
        for (String 螺旋 : 不能螺旋) {
            //我有这个海克斯 随机到了冲突的 随到了不冲突的
            if (符文(螺旋) && 不能螺旋.contains(随到) && !螺旋.equals(随到)) {
                return true;
            }
        }

        //内部任意两个不同符文都互斥
        Set<String> 不能宠爱= new HashSet<>() {{
            add("神殿的宠爱");
            add("草木的宠爱");
            add("流水的宠爱");
            add("深渊的宠爱");
            add("陷阱的宠爱");
        }};
        for (String loveRune : 不能宠爱) {
            //我有这个海克斯 随机到了冲突的 随到了不冲突的
            if (符文(loveRune) && 不能宠爱.contains(随到) && !loveRune.equals(随到)) {
                return true;
            }
        }
        return false;

    }
    public boolean 是海克斯(String s){
        if(s.equals(""))return false;
        return 海克斯级(s)!=0;
    }
    public int 海克斯级(String sl){
        if(sl.equals(""))return 0;
        if(海克斯表.containsKey(sl))return 百(海克斯表.get(sl));

        return 0;
    }

    public static int 百(int x){

        return x / 100;
    }
    public static int 十(int x){

        return x / 10 % 10;
    }
    public static int 个(int x){

        return x % 10;
    }

    public int 海克斯权重(String sl){
        if(sl.equals(""))return 0;
        if(海克斯表.containsKey(sl)){
            return 十(海克斯表.get(sl));
        }
        return 0;
    }

    public int 拥有海克斯(){

        int 海克斯数量=0;
        for(String s:海克斯表.keySet()){
            if(符文(s))海克斯数量++;
        }
        return 海克斯数量;
    }

    public boolean 符文(String sn){
        if(sn.equals(""))return false;

        if(海克斯表.containsKey(sn))
        return 个(海克斯表.get(sn))==1;

        return false;
    }
    public boolean 删除(String sn){
        if(sn.equals(""))return false;

        if(海克斯表.containsKey(sn))
        return 十(海克斯表.get(sn))==0;

        return false;
    }
    public boolean 伪删除(String sn){
        if(sn.equals(""))return false;

        if(海克斯表.containsKey(sn))
        return 十(海克斯表.get(sn))==1;

        return false;
    }
    public boolean 权重2(String sn){
        if(sn.equals(""))return false;

        if(海克斯表.containsKey(sn))
        return 十(海克斯表.get(sn))==2;

        return false;
    }
    public boolean 权重3(String sn){
        if(sn.equals(""))return false;

        if(海克斯表.containsKey(sn))
        return 十(海克斯表.get(sn))==3;

        return false;
    }
    public boolean 权重4(String sn){
        if(sn.equals(""))return false;

        if(海克斯表.containsKey(sn))
        return 十(海克斯表.get(sn))==4;

        return false;
    }
	//endregion

    public float 科学狂人= 0.3f;
    public float 幸运值(){
        if(幸运属性()>1)return 1+幸运属性()/12f;
        if(幸运属性()==0)return 1;
        if(幸运属性()<1)return Math.max(1/12,1+幸运属性()/12f);
        return 幸运属性();
    }
    public float 幸运属性(){

        float Lucky=幸运值;
//        if(Rankings.INSTANCE.totalNumber<=1)幸运++;
//        if(Dungeon.daily&&!Dungeon.dailyReplay)幸运++;

        if(belongings.weapon(Evan破碎之刃.class))Lucky++;
        if(subClass(HeroSubClass.幸运之子))
            Lucky++;
        if(subClass(HeroSubClass.幸运之子)&&职业精通())
            Lucky++;
        Lucky+=pointsInTalent(Talent.天命之赐);

        if(Dungeon.简易轻松(简易轻松.欧皇附体))Lucky++;
        if(subClass(HeroSubClass.刑天化身)){
            Lucky--;
            if(职业精通())Lucky+=2;
        }
        if(Dungeon.更改玩法(更改玩法.规则怪谈)){
            if(belongings.weapon!=null&&belongings.weapon.cursed)
                Lucky++;
            else Lucky--;
            if(belongings.secondWep!=null&&belongings.secondWep.cursed)
                Lucky++;
            else Lucky--;

            if(belongings.armor1()!=null&&belongings.armor1().cursed)
                Lucky++;
            else Lucky--;

            if(belongings.armor2()!=null&&belongings.armor2().cursed)
                Lucky++;
            else Lucky--;

            if(belongings.misc!=null&&belongings.misc.cursed)
                Lucky++;
            else Lucky--;

            if(belongings.misc2!=null&&belongings.misc2.cursed)
                Lucky++;
            else Lucky--;

            if(belongings.misc3!=null&&belongings.misc3.cursed)
                Lucky++;
            else Lucky--;
            if(belongings.misc4!=null&&belongings.misc4.cursed)
                Lucky++;
            else Lucky--;
            if(belongings.misc5!=null&&belongings.misc5.cursed)
                Lucky++;
            else Lucky--;
            if(belongings.misc6 != null && belongings.misc6.cursed)
                Lucky++;
            else Lucky--;

            if(belongings.misc7 != null && belongings.misc7.cursed)
                Lucky++;
            else Lucky--;

            if(belongings.misc8 != null && belongings.misc8.cursed)
                Lucky++;
            else Lucky--;

            if(belongings.misc9 != null && belongings.misc9.cursed)
                Lucky++;
            else Lucky--;

            if(belongings.misc10 != null && belongings.misc10.cursed)
                Lucky++;
            else Lucky--;
        }
        if(符文("未知防御"))Lucky+=2;

        if(符文("升级升级:幸运"))Lucky+=lvl*0.15f;
        if(符文("时来运转"))Lucky+=Random.Int(-1,2);
        if(符文("算你倒霉"))Lucky--;
        if(符文("幸运"))Lucky++;
        if(符文("地牢原点")&&Dungeon.相对层数()==13)Lucky+=3;



        if(算法.彩蛋("非酋"))Lucky--;

        if(算法.彩蛋("欧皇"))Lucky++;

        if(半血以上()){
            Lucky+=pointsInTalent(Talent.傲慢之虚);
        }else if(半血以下()){
            Lucky-=pointsInTalent(Talent.傲慢之虚);
        }
        return Lucky;
    }/** 幸运区间修正：幸运>1抬高roll下限，幸运<0压低roll上限，均以区间宽度为基数 */
    public static float[] 幸运修正区间(float min, float max){
        //只取一次幸运值，避免"时来运转"符文的随机数在同一次判定中漂移
        return Char.幸运修正区间(min, max, Dungeon.hero != null ? Dungeon.hero.幸运值() : 1f);
    }
    public String 种族天赋 = "";
    public String 重生怪物 = "";
    public int 点击位置 = -1;
    public int 攻击范围get = 0;
    public int 视野范围get = 0;
    public float 最大生命get = 0;
    public float 最大护甲get = 0;
    public float 攻速get = 0;
    public float 移速get = 0;
    public float 命中get = 0;
    public float 闪避get = 0;
    public float 攻击get = 0;
    public float 防御get = 0;
    //防止「镜魔：防御+12%攻击」在 属性转换 符文下 max()->drRoll()->max() 无限递归
    private boolean 攻击计算中 = false;
    public float 力量get = 0;
    public float 魔力get = 0;
    public int 死亡次数 = 0;
    public int 破坏物体 = 0;
    public int 化合剂 = 0;
    public float 生命成长 = 0;
    public float 护甲成长 = 0;
    public float 再生成长 = 0;
    public float 攻击成长 = 0;
    public float 防御成长 = 0;
    public float 魔抗成长 = 0;
    public float 攻速成长 = 0;
    public float 移速成长 = 0;
    public float 命中成长 = 0;
    public float 闪避成长 = 0;
    public float 暴伤成长= 0;
    public float 吸血成长 = 0;
    public float 属性成长 = 0;
    public float 暴率成长 = 0;
    public float 治疗成长 = 0;
    public float 穿甲成长 = 0;
    public float 穿透成长 = 0;
    public float 法穿成长 = 0;
    public float 法术成长 = 0;
    public float 增加攻击的攻速 = 1;
    public float 增加闪避的移速 = 1;

    public boolean ready = false;
    public boolean damageInterrupt = true;
    public HeroAction curAction = null;
    public HeroAction lastAction = null;

    //reference to the enemy the hero is currently in the process of attacking
    private Char attackTarget;

    public boolean resting = false;

    public Belongings belongings;

    public float strength;
    public float 敏捷;
    public float 魔力;
    public float 磨刀= 0;
    public float 武器力量= 0;
    public int 根骨 = 0;
    public int 火把神 = 0;
    public int 暴刹 = 0;
    public int Combo = 0;
    public float 护甲力量= 0;
    public int 投机之剑= 0;
    public int 英精英雄= -1;
    public float 英精英雄成长= 0;
    public float 蛇皮走位=0;

    public int lvl = 1;
    public int 经验= 0;

    public int HTBoost = 0;

    private ArrayList<Mob> visibleEnemies;

    //This list is maintained so that some logic checks can be skipped
    // for enemies we know we aren't seeing normally, resulting in better performance
    public ArrayList<Mob> mindVisionEnemies = new ArrayList<>();

    public Hero() {
        super();
        HP=HT= 1;
        护甲 = 最大护甲 = 1;
        strength = 10;
        敏捷 = 10;
        魔力 = 10;

        belongings = new Belongings(this);

        visibleEnemies = new ArrayList<>();
    }
    @Override
    protected synchronized void onRemove() {
        //same as super, except we retain charger for rankings purposes
        for (Buff buff : buffs()) {
//            if (buff instanceof MeleeWeapon.Charger){
//                Actor.remove(buff);
//            } else {
                buff.detach();//排名可能显示充能数量
//            }
        }
    }

	//region 生命护甲
	public void 更新数据(){

        if(heroClass(HeroClass.来世)){
            Dungeon.gold=Rankings.INSTANCE.来世金币;
            Dungeon.energy=Rankings.INSTANCE.来世能量;
        }


        更新生命();
        更新护甲();
        Dungeon.observe();
        Item.updateQuickslot();
        GameScene.updateFog();
    }
    public void 更新生命() {
        if(Dungeon.更改玩法(更改玩法.塔防地牢)){
            HT=150;
            return;
        }
        if(符文("俺的血条")){
            HT=200;
            return;
        }
        HT=1+(符文("升级升级:生命")?2:1)*(lvl-1);
        if(lvl==最大等级)
            HT+=(符文("升级升级:生命")?2:1);
        /** 100

         1

         35
         12每级1+1满级+10进阶


         25
         20生命果+5生命果

         40
         20力量+20满级力量
        */
        if(进阶)
            if(Dungeon.更改玩法(更改玩法.简单模式))
            HT+=20;
            else
                HT+=10;
        if(Dungeon.更改玩法(更改玩法.简单模式))
            HT+=20;
            else
        HT+=strength()*2-1;

        HT+=HTBoost;
        HT+=生命成长;
        HT+=根骨*5;
        if(符文("多兰剑"))
            HT+=80;
        if(符文("多兰盔"))
            HT+=110;
        if(符文("幸不辱命"))
            HT+=幸运值()*100;
        if(符文("生命的宠爱"))
            HT+=第x次防御*0.35f;
        if(符文("装备黄金之心"))
            HT+=25;
        if(符文("强健体魄"))
            HT+=strength()*10f;
        if(符文("真战士"))
            HT+=75;
        if(符文("星界躯体"))
            HT+=150;
        if(符文("淬体"))
            HT+=最大护甲get*10;
        if(符文("装备:狂徒铠甲"))
            HT+=1000;

        //*************************
        if(种族天赋.equals("猩人"))
            HT*=1.3f;
        if (belongings.armorDR(巫服.class)) {
            HT*=1.15f;
        }
        HT*= 耐力叶子.耐力();
        if(符文("十指连心")&&(
                belongings.misc instanceof Ring&&
                        belongings.misc2 instanceof Ring&&
                        belongings.misc3 instanceof Ring&&
                        belongings.misc4 instanceof Ring&&
                        belongings.misc5 instanceof Ring&&
                        belongings.misc6 instanceof Ring&&
                        belongings.misc7 instanceof Ring&&
                        belongings.misc8 instanceof Ring&&
                        belongings.misc9 instanceof Ring&&
                        belongings.misc10 instanceof Ring
        ))
            HT*=10;

        if(符文("沃尔夫冈")&&hasbuff(Hunger.class)){
            if(buff(Hunger.class).level<150)
                HT*=1.5f;
        }
        if(英精英雄==2)
            HT*=2;
        if(英精英雄==3)
            HT*=5;

        HT*=强健之戒.HT(this);
        HT*=本命玉佩.生命();
        if(glyphLevel(臃肿.class)>=0)
            HT*=1+glyphLevel(臃肿.class)*0.2f;

        if(符文("你才是老鬼"))
            HT*=10;
        if(符文("科学狂人")&&科学狂人==0.3f)
            HT*=1.4f;
        if(符文("战神"))
            HT*=1.4f;
        if(符文("歌利亚巨人"))
            HT*=1.6f;
        if(符文("坦克引擎"))
            HT*=1+0.05f*坦克引擎;
        if(符文("古神"))
            HT*=2;
        if(符文("巨型坦克"))
            HT*=1.8f;

        if(符文("亮出你的枪"))
            HT*=1-(攻击范围()-1)*0.05f;
        if(subClass(HeroSubClass.血法师)&&职业精通())
            HT*=1.35f;

        if(符文("玻璃大炮"))
            HT*=0.8f;
        if(符文("究极玻璃大炮"))
            HT*=0.6f;
        if(符文("超级玻璃大炮"))
            HT*=0.7f;
        HT*=1+英精英雄成长;
        if(符文("青青子衿悠悠我心"))
            HT*=1+buff(Regeneration.class).再生生命();
        if(符文("亮出你的剑"))
            HT*=1+0.1f*攻击范围get;
        if(符文("小源魔力"))
            HT*=0.85;

        if(belongings.技能(生命力.class))
            HT*=1.05f+0.05f*belongings.技能等级(生命力.class);

        HT*=1+pointsInTalent(Talent.勇武之志,0.04f);
        HT*=角斗链枷.减少();
        HT*=1+pointsInTalent(Talent.心肌强大,0.25f/3);
        HT*=1+pointsInTalent(Talent.心灵之力,0.15f);
        HT*=综合属性()*(1+pointsInTalent(Talent.躯体强化,0.1f)+pointsInTalent(Talent.纯极密度,0.15f));

        HT*=1+0.2f*巨物;
        HT*=Dungeon.难度生命护甲();

        if(符文("全副武装")){
            最大生命get=HT;
            if(符文("全副武装"))
                HT*=0.3f;
        }
        HT=GameMath.gate(算法.最小数值,HT,算法.最大数值);

//        生命 = Math.min(生命, 最大生命);//取消生命更新变动
    }

    @Override
    public float 更新护甲(){
        最大护甲=1+0.5f*(lvl-1);
        if(lvl==最大等级)最大护甲++;

        if(进阶)最大护甲+=7;
        /** 50
         1

         13
         12每级0.5+1满级

         17
         7进阶+10神盾果

         20
         10敏捷+10满级敏捷
         */
        //
        最大护甲+=敏捷()*1-1;
        最大护甲+=护甲成长;
        最大护甲+=暗影飞刀.护甲();


        if(符文("超强大脑"))最大护甲+=魔力()*3;
        if(符文("力量的护甲"))最大护甲+=strength();
        if(符文("全副武装"))最大护甲+=最大生命get*0.7f*3;

        if(符文("钢铁意志"))最大护甲*=1+根据已损失生命()*3;
        if(符文("轻装上阵"))最大护甲*=1.2f;

        if(进阶&&符文("升级进阶宝典"))最大护甲*=1.2F;
        最大护甲*=水晶碎块.护甲();
        最大护甲*=1+pointsInTalent(Talent.铁血硬抗,0.125f);
        最大护甲*=钢壁之戒.最大护甲(this);
        最大护甲*=综合属性()*(1+pointsInTalent(Talent.躯体强化,0.1f)+pointsInTalent(Talent.纯极密度,0.15f));

        最大护甲*=Dungeon.难度生命护甲();
        if(符文("淬体")){
            最大护甲get=最大护甲;
            最大护甲=0;
        }
        最大护甲 =GameMath.gate(算法.最小数值,最大护甲,算法.最大数值);
        return 最大护甲;
    }
	//endregion

	//region 力量敏捷魔力
	public float 魔力() {
        if(符文("AI脑"))return 20;
        float m=魔力;
        if(奥术)m++;
        m+=pointsInTalent(Talent.全能天才,0.5f);
        m += pointsInTalent(Talent.聪慧过人);
        m-=桃木剑.减少();
        if(符文("巫妖大脑"))m+=HT/20f;
        if(符文("不详契约")){
            m+= 根据已损失生命()*150;
        }
        if(符文("小源魔力")){
            m+= HT(0.09f);
        }
        if(符文("升级升级:魔力"))m+=0.5f*lvl;
        if(符文("真以身做法")){
            m+= HT(0.02f);
        }


        if(符文("巫师式思考")){
            m+= 15;
        }
        if(符文("得劲儿魔法")){
            m+= Dungeon.depth*1.5f;
        }
        if(符文("魔法帝")){
            m+= 35;
        }
        m+=所有属性();
        if(符文("丘比")){
            m+= 80;
            if(hasbuff(击杀累计.class)) m-=buff(击杀累计.class).丘比;
        }
        if(符文("物法皆修")&&hasbuff(战斗状态.class)&&hasbuff(物法皆修.class)){
            m+= buff(物法皆修.class).count/2f;
        }
        m+=魔攻之戒.魔力(this);
        m+=pointsInTalent(Talent.以身做法,0.02f)*HT;
        if(subClass(HeroSubClass.魔法灵枢))m+=Dungeon.energy*0.03f;
        if(subClass(HeroSubClass.符文法师)&&职业精通()){

                int 符石数量=0;
                for(Item i: belongings.backpack){
                    if(i instanceof Runestone r)
                        符石数量+=r.quantity()/2f;
                }
                m+=符石数量;
        }
        if(符文("虚空灌注"))m+=HT(0.075f);

        if(主属性("魔力"))m+=主属性();
        else m+=其他属性();


        float mx=1;
        if(符文("法神")){
            mx+=1.5f;
        }
        if(belongings.armorDR(魔披.class)){
            mx+=0.15f;
        }
        if(subClass(HeroSubClass.符文法师))
            mx+=0.25f;

        if(符文("动力法术学")&&半血以下())mx+=0.2f;

        mx+=pointsInTalent(Talent.奥术专精,0.1f);
        if(种族天赋.equals("巨灵"))mx+=0.25f;
        mx+=魔法飞刀.魔力();

        m*=mx;



        if(heroClass(HeroClass.HUNTRESS))m*=1-0.15f;

        m*=所有属性倍();
        if(主属性("魔力"))
            m*=主属性倍();
        else m*=其他属性倍();

        if(符文("魔法转物理"))m/=2f;
        if(符文("物理转魔法"))m*=1.5f;
        if(符文("魔术回路"))m=Random.NormalFloat(m*0.75f,m*1.25f);
        if(符文("投影魔术"))m*=0.9f;

        魔力get=m;
        return GameMath.gate(算法.最小数值,m,算法.最大数值);
    }
    public float 魔力(Object o,float x) {
        if(o instanceof 火球术||
           o instanceof 火墙术){
            if(belongings.hasItem(四叶草法典.class))
                x*=belongings.getItem(四叶草法典.class).魔力收益;
        }
        if(o instanceof 圣光||
           o instanceof 赐福){
            if(belongings.hasItem(HolyTome.class))
                x*=belongings.getItem(HolyTome.class).魔力收益;
        }
        if(o instanceof 痛命||
           o instanceof 死血){
            if(belongings.hasItem(灵月法杖.class))
                x*=belongings.getItem(灵月法杖.class).魔力收益;
        }
        if(o instanceof 符咒||
           o instanceof 掌心雷){
            if(belongings.hasItem(鬼帝钟.class))
                x*=belongings.getItem(鬼帝钟.class).魔力收益;
        }
        if(o instanceof 风刃||
           o instanceof 木遁||
           o instanceof 土遁||
           o instanceof 尘遁){
            if(belongings.hasItem(叛忍护额.class))
                x*=belongings.getItem(叛忍护额.class).魔力收益;
        }
        if(o instanceof Item i){
            x*=i.魔力收益;
        }
        return 魔力()*x;
    }
    public float 魔力(float x) {
        return 魔力()*x;
    }
    public float 敏捷(float x) {

        return 敏捷()*x;
    }
    public float 敏捷() {
        float x =敏捷 + 0.2f* (lvl - 1);
        if(lvl==最大等级)x+=0.2f;
        if(进阶)x+=2;
        if(符文("生命跃动"))x+=0.03f*HT;
        if(符文("神速力"))x+=15;
        x +=身法之戒.敏捷(this);
        x += pointsInTalent(Talent.机敏之姿);
        x+=所有属性();
        if(主属性("敏捷"))x+=主属性();
        else x+=其他属性();
        x+=pointsInTalent(Talent.全能天才,0.5f);
        x+=断魂佛珠.敏捷();

        float x2=1;
        if(符文("敏敏敏敏敏敏敏"))x2++;


        x*=x2;

        if(heroClass(HeroClass.HUNTRESS))x*=1.15f;

        if(主属性("敏捷"))
            x*=主属性倍();
        else x*=其他属性倍();

        x*=所有属性倍();


        return GameMath.gate(算法.最小数值,x,算法.最大数值);
    }
    public float strength(float x) {

        return strength()*x;
    }
    public float strength() {

        if(符文("人工肌肉"))return 20;
        float str =strength+RingOfMight.strengthBonus(this);
        if(主属性("力量"))str+=主属性();
        else str+=其他属性();
        str+= 锁精环.strength();

        str+=pointsInTalent(Talent.强健体魄);
        str+=pointsInTalent(Talent.全能天才,0.5f);

        AdrenalineSurge buff = buff(AdrenalineSurge.class);
        if (buff != null) {
            str += buff.boost();
        }
        if(符文("物法皆修")&&hasbuff(战斗状态.class)&&hasbuff(物法皆修.class)){
            str+= buff(物法皆修.class).count/2f;
        }
        str+=HT(pointsInTalent(Talent.兽性之力,0.025f));
        if(符文("升级升级:力量"))str+=0.5f*lvl;
        if(符文("专横"))str+=HT(0.15f);

        str+=所有属性();

        float strx=1;
        if(符文("护甲的力量"))strx+=最大护甲;
        if(符文("失败的Man"))strx+=0.4f;
        if(符文("Man!"))strx+=0.8f;
        if(符文("大饥霸"))strx+=1.75f;
        if(符文("沃尔夫冈")&&hasbuff(Hunger.class)){
            if(buff(Hunger.class).level<150)
            strx-=0.25;
            if(buff(Hunger.class).level>300)
            strx+=1;
        }

        if((Holiday.getCurrentHoliday()==Holiday.妇女节||
        符文("043809438"))
           &&女人()){
            strx+=0.1f;
        }

        if(种族天赋.equals("猩人"))strx+=0.3f;
        if (buff(PotionOfStrength.HTBoost.class)!=null) {
            strx+=9f;
        }

        if(符文("谁说女子不如男")){
            if(女人())strx*=1.4f;
        }


        str*=strx;

        str*=所有属性倍();
        if(主属性("力量"))
            str*=主属性倍();
        else str*=其他属性倍();

        if(符文("魔法转物理"))str*=1.5f;
        if(符文("物理转魔法"))str/=2f;
        if(男人())
            str*=男人国徽章.strength();
        if(符文("短跑壮如牛长跑瘦如猴"))
            str /=speed();


        if(Dungeon.hero.subClass(HeroSubClass.先天饭桶))
            str*=GameMath.gate(1,1+buff(Hunger.class).饥饿状态(),2);

        //最后结算
        力量get=str;
        return GameMath.gate(算法.最小数值,str,算法.最大数值);
    }
    public void 主属性增加(float 增加){
        if(主属性("力量"))strength+=增加;
        if(主属性("敏捷"))敏捷+=增加;
        if(主属性("魔力"))魔力+=增加;
    }
    public void 其他属性增加(float 增加){
        if(!主属性("力量"))strength+=增加;
        if(!主属性("敏捷"))敏捷+=增加;
        if(!主属性("魔力"))魔力+=增加;
    }
    public float 主属性(){
        float x=0;
        if(符文("泰坦的坚决")&&hasbuff(泰坦的坚决.class)){
            x+= buff(泰坦的坚决.class).count/10f;
        }
        if(满天赋(Talent.后起之秀)&&lvl>6){
            x+=pointsInTalent(Talent.后起之秀);

        }else if(天赋(Talent.后起之秀)&&lvl>11)
            x+=pointsInTalent(Talent.后起之秀);

        if(满天赋(Talent.后期有为)&&lvl>11){
            x+=pointsInTalent(Talent.后期有为);

        }else if(天赋(Talent.后期有为)&&lvl>21)
            x+=pointsInTalent(Talent.后期有为);

        x+=心源芯片.主要();
        x+=动力之靴.增加();
        x-=pointsInTalent(Talent.死板愚钝);
        x+=pointsInTalent(Talent.专精精通);
        return x;
    }
    public void 其他属性(float 增加){
        if(!主属性("力量"))strength+=增加;
        if(!主属性("敏捷"))敏捷+=增加;
        if(!主属性("魔力"))魔力+=增加;
    }
    public float 其他属性(){
        float x=0;
        x+=动力之靴.减少();
        x+=心源芯片.其他();
        x+=pointsInTalent(Talent.死板愚钝);
        return x;
    }
    public float 主属性倍(){
        float x=1;
        if(符文("歌利亚巨人"))x+=0.15f;

        if(符文("科学狂人")&&科学狂人==0.3f)x+=0.3f;

        if(天赋(Talent.任督二脉)&&综合属性()>1)x*=1+(综合属性()-1)*pointsInTalent(Talent.任督二脉,0.25f);

        return x;
    }
    public float 其他属性倍(){
        float x=1;

        return x;
    }
    public float 所有属性(){
        float x=0;
        if(算法.isDebug())x+=10;
        return x;
    }
    public float 所有属性倍(){
        float x=1;
        x+=pointsInTalent(Talent.全能属性,0.075f);
        return x;
    }
    public boolean 主属性(String s){

        if(s.equals("力量")){
            if(
            heroClass(HeroClass.WARRIOR)||
            heroClass(HeroClass.重武)||
            heroClass(HeroClass.行僧)||
            heroClass(HeroClass.近卫)||

            heroClass(HeroClass.兽灵)||
            heroClass(HeroClass.逐姝)||
            heroClass(HeroClass.血鬼)||
            heroClass(HeroClass.来世)
            ){

                return true;
            }
        }
        if(s.equals("敏捷")){
            if(
                    heroClass(HeroClass.盗贼)||
                    heroClass(HeroClass.HUNTRESS)||
                    heroClass(HeroClass.DUELIST)||
                    heroClass(HeroClass.镜魔)||

                    heroClass(HeroClass.女忍)||
                    heroClass(HeroClass.狼卜)||
                    heroClass(HeroClass.灵猫)||
                    heroClass(HeroClass.鼠弟)
            ){

                return true;
            }
        }
        if(s.equals("魔力")){
            if(
                    heroClass(HeroClass.MAGE)||
                    heroClass(HeroClass.CLERIC)||
                    heroClass(HeroClass.巫女)||
                    heroClass(HeroClass.道士)||

                    heroClass(HeroClass.机器)||
                    heroClass(HeroClass.戒老)||
                    heroClass(HeroClass.学士)||
                    heroClass(HeroClass.凌云)
            ){
                return true;
            }
        }
        return false;
    }
	//endregion

	//region 存储
	private static final String CLASS = "class";
    private static final String heroClass蜕变x = "heroClass蜕变";
    private static final String SUBCLASS = "subClass";
    private static final String ABILITY = "armorAbility";

    private static final String LEVEL = "lvl";
    private static final String 力量x = "力量";
    private static final String 敏捷x = "敏捷";
    private static final String 魔力x = "魔力";
    private static final String 磨刀x= "磨刀";
    private static final String 武器力量x= "武器力量";
    private static final String 根骨x = "根骨";
    private static final String 火把神x = "火把神";
    private static final String 暴刹x = "暴刹";
    private static final String 连击x = "Combo";
    private static final String 护甲力量x= "护甲力量";
    private static final String 投机之剑x= "投机之剑";
    private static final String 英精英雄x= "英精英雄";
    private static final String 英精英雄成长x= "英精英雄成长";

    private static final String 蛇皮走位x= "蛇皮走位";

    private static final String 自升x= "自升";
    private static final String 之前健身x= "之前健身";
    private static final String 现在健身x= "现在健身";
    private static final String 大小成长x= "大小成长";
    private static final String 缩小引擎x= "缩小引擎";
    private static final String 坦克引擎x= "坦克引擎";
    private static final String 巨物x= "巨物";
    private static final String 击杀数量x= "击杀数量";
    private static final String 属性翻倍x= "属性翻倍";
    private static final String 寸止x= "寸止";
    private static final String 进阶x = "进阶";
    private static final String 奥术x = "奥术";
    private static final String 生化x = "生化";
    private static final String 适应性头盔x = "适应性头盔";
    private static final String 备注x = "备注";
    private static final String 名字x = "名字";
    private static final String 第1层天赋x = "第1层天赋";
    private static final String 第2层天赋x = "第2层天赋";
    private static final String 幸运值x = "幸运值";
    private static final String 科学狂人x= "科学狂人";
    private static final String 重生怪物x = "重生怪物";
    private static final String 种族天赋x = "种族天赋";
    private static final String 天赋x = "天赋";
    protected static final String 点击位置x    = "点击位置";
    protected static final String 攻击范围getx    = "攻击范围get";
    protected static final String 视野范围getx    = "视野范围get";
    protected static final String 最大生命getx    = "最大生命get";
    protected static final String 最大护甲getx    = "最大护甲get";
    protected static final String 攻速getx    = "攻速get";
    protected static final String 移速getx    = "移速get";
    protected static final String 命中getx    = "命中get";
    protected static final String 闪避getx    = "闪避get";
    protected static final String 攻击getx    = "攻击get";
    protected static final String 防御getx    = "防御get";
    protected static final String 力量getx    = "力量get";
    protected static final String 魔力getx    = "魔力get";
    protected static final String 死亡次数x    = "死亡次数";
    protected static final String 破坏物体x    = "破坏物体";
    protected static final String 化合剂x    = "化合剂";
    protected static final String 生命成长x    = "生命成长";
    protected static final String 护甲成长x    = "护甲成长";
    protected static final String 再生成长x    = "再生成长";
    protected static final String 攻击成长x    = "攻击成长";
    protected static final String 防御成长x    = "防御成长";
    protected static final String 魔抗成长x    = "魔抗成长";
    protected static final String 攻速成长x    = "攻速成长";
    protected static final String 移速成长x    = "移速成长";
    protected static final String 命中成长x    = "命中成长";
    protected static final String 闪避成长x    = "闪避成长";
    protected static final String 暴伤成长x= "暴伤成长";
    protected static final String 吸血成长x    = "吸血成长";
    protected static final String 属性成长x    = "属性成长";
    protected static final String 暴率成长x    = "暴率成长";
    protected static final String 治疗成长x    = "治疗成长";
    protected static final String 穿甲成长x    = "穿甲成长";
    protected static final String 穿透成长x    = "穿透成长";
    protected static final String 法穿成长x    = "法穿成长";
    protected static final String 法术成长x    = "法术成长";
    protected static final String 增加攻击的攻速x    = "增加攻击的攻速";
    protected static final String 增加闪避的移速x    = "增加闪避的移速";
    private static final String EXPERIENCE = "exp";
    private static final String HTBOOST = "htboost";
    private static final String 击杀表x = "击杀表";

	@Override
    public void storeInBundle(Bundle bundle) {

        super.storeInBundle(bundle);

        bundle.put(CLASS, heroClass);
        bundle.put(heroClass蜕变x, heroClass蜕变);
        bundle.put(SUBCLASS, subClass);
        bundle.put(ABILITY, armorAbility);
        Talent.storeTalentsInBundle(bundle, this);

        bundle.put(LEVEL, lvl);
        bundle.put(力量x, strength);
        bundle.put(敏捷x, 敏捷);
        bundle.put(魔力x, 魔力);
        bundle.put(磨刀x,磨刀);
        bundle.put(武器力量x,武器力量);
        bundle.put(根骨x, 根骨);
        bundle.put(火把神x, 火把神);
        bundle.put(暴刹x, 暴刹);
        bundle.put(连击x, Combo);
        bundle.put(护甲力量x,护甲力量);
        bundle.put(投机之剑x,投机之剑);
        bundle.put(英精英雄x,英精英雄);
        bundle.put(英精英雄成长x,英精英雄成长);
        bundle.put(蛇皮走位x,蛇皮走位);

        bundle.put(自升x,自升);
        bundle.put(之前健身x,之前健身);
        bundle.put(现在健身x,现在健身);
        bundle.put(大小成长x,大小成长);
        bundle.put(缩小引擎x,缩小引擎);
        bundle.put(坦克引擎x,坦克引擎);
        bundle.put(巨物x,巨物);
        bundle.put(击杀数量x,击杀数量);
        bundle.put(属性翻倍x,属性翻倍);
        bundle.put(寸止x,寸止);
        bundle.put(进阶x, 进阶);
        bundle.put(奥术x, 奥术);
        bundle.put(生化x, 生化);
        bundle.put(适应性头盔x, 适应性头盔);
        bundle.put(备注x, 备注);
        bundle.put(名字x, 名字);
        bundle.put(第1层天赋x, 第1层天赋);
        bundle.put(第2层天赋x, 第2层天赋);
        bundle.put(幸运值x, 幸运值);
        bundle.put(科学狂人x,科学狂人);
        bundle.put(重生怪物x, 重生怪物);
        bundle.put(种族天赋x, 种族天赋);
        bundle.put(天赋x, 天赋);
        bundle.put( 点击位置x, 点击位置);
        bundle.put( 攻击范围getx, 攻击范围get);
        bundle.put( 视野范围getx, 视野范围get);
        bundle.put( 最大生命getx, 最大生命get);
        bundle.put( 最大护甲getx, 最大护甲get);
        bundle.put( 攻速getx, 攻速get);
        bundle.put( 移速getx, 移速get);
        bundle.put( 命中getx, 命中get);
        bundle.put( 闪避getx, 闪避get);
        bundle.put( 攻击getx, 攻击get);
        bundle.put( 防御getx, 防御get);
        bundle.put( 力量getx, 力量get);
        bundle.put( 魔力getx, 魔力get);
        bundle.put( 死亡次数x, 死亡次数);
        bundle.put( 破坏物体x, 破坏物体);
        bundle.put( 化合剂x, 化合剂);

        bundle.put( 生命成长x, 生命成长);
        bundle.put( 护甲成长x, 护甲成长);
        bundle.put( 再生成长x, 再生成长);
        bundle.put( 攻击成长x, 攻击成长);
        bundle.put( 防御成长x, 防御成长);
        bundle.put( 魔抗成长x, 魔抗成长);
        bundle.put( 攻速成长x, 攻速成长);
        bundle.put( 移速成长x, 移速成长);
        bundle.put( 命中成长x, 命中成长);
        bundle.put( 闪避成长x, 闪避成长);
        bundle.put(暴伤成长x,暴伤成长);
        bundle.put( 吸血成长x, 吸血成长);
        bundle.put( 属性成长x, 属性成长);
        bundle.put( 暴率成长x, 暴率成长);
        bundle.put( 治疗成长x, 治疗成长);
        bundle.put( 穿甲成长x, 穿甲成长);
        bundle.put( 穿透成长x, 穿透成长);
        bundle.put( 法穿成长x, 法穿成长);
        bundle.put( 法术成长x, 法术成长);

        bundle.put( 增加攻击的攻速x, 增加攻击的攻速);
        bundle.put( 增加闪避的移速x, 增加闪避的移速);
        bundle.put(EXPERIENCE,经验);

        bundle.put(HTBOOST, HTBoost);


        Bundle 海克斯表r = new Bundle();
        for(String s:海克斯表.keySet()){
            海克斯表r.put(s, 海克斯表.get(s));
        }
        bundle.put("海克斯表", 海克斯表r);


        bundle.put(击杀表x, 击杀表.toArray(new Class[0]));


        belongings.storeInBundle(bundle);

    }

    @Override
    public void restoreFromBundle(Bundle bundle) {

        lvl = bundle.getInt(LEVEL);
        strength = bundle.getFloat(力量x);
        敏捷 = bundle.getFloat(敏捷x);
        魔力 = bundle.getFloat(魔力x);
        磨刀= bundle.getFloat(磨刀x);
        武器力量= bundle.getInt(武器力量x);
        根骨 = bundle.getInt(根骨x);
        火把神 = bundle.getInt(火把神x);
        暴刹 = bundle.getInt(暴刹x);
        Combo = bundle.getInt(连击x);
        护甲力量= bundle.getInt(护甲力量x);
        投机之剑= bundle.getInt(投机之剑x);
        英精英雄= bundle.getInt(英精英雄x);
        英精英雄成长= bundle.getFloat(英精英雄成长x);
        蛇皮走位= bundle.getInt(蛇皮走位x);

        自升= bundle.getInt(自升x);
        之前健身= bundle.getFloat(之前健身x);
        现在健身= bundle.getFloat(现在健身x);
        大小成长= bundle.getFloat(大小成长x);
        缩小引擎= bundle.getFloat(缩小引擎x);
        坦克引擎= bundle.getFloat(坦克引擎x);
        巨物= bundle.getFloat(巨物x);
        击杀数量= bundle.getFloat(击杀数量x);
        属性翻倍= bundle.getFloat(属性翻倍x);
        寸止= bundle.getFloat(寸止x);
        进阶 = bundle.getBoolean(进阶x);
        奥术 = bundle.getBoolean(奥术x);
        生化 = bundle.getBoolean(生化x);
        适应性头盔 = bundle.getClass(适应性头盔x);
        备注 = bundle.getString(备注x);
        名字 = bundle.getString(名字x);
        第1层天赋 = bundle.getBoolean(第1层天赋x);
        第2层天赋 = bundle.getBoolean(第2层天赋x);
        幸运值 = bundle.getFloat(幸运值x);
        科学狂人= bundle.getFloat(科学狂人x);
        重生怪物 = bundle.getString(重生怪物x);
        种族天赋 = bundle.getString(种族天赋x);
        天赋 = bundle.getBooleanArray(天赋x);
        点击位置 = bundle.getInt( 点击位置x );
        攻击范围get = bundle.getInt( 攻击范围getx );
        视野范围get = bundle.getInt( 视野范围getx );
        最大生命get = bundle.getFloat( 最大生命getx );
        最大护甲get = bundle.getFloat( 最大护甲getx );
        攻速get = bundle.getFloat( 攻速getx );
        移速get = bundle.getFloat( 移速getx );
        命中get = bundle.getFloat( 命中getx );
        闪避get = bundle.getFloat( 闪避getx );
        攻击get = bundle.getFloat( 攻击getx );
        防御get = bundle.getFloat( 防御getx );
        力量get = bundle.getFloat( 力量getx );
        魔力get = bundle.getFloat( 魔力getx );
        死亡次数 = bundle.getInt( 死亡次数x );
        破坏物体 = bundle.getInt( 破坏物体x );
        化合剂 = bundle.getInt( 化合剂x );

        生命成长 = bundle.getFloat( 生命成长x );
        护甲成长 = bundle.getFloat( 护甲成长x );
        再生成长 = bundle.getFloat( 再生成长x );
        攻击成长 = bundle.getFloat( 攻击成长x );
        防御成长 = bundle.getFloat( 防御成长x );
        魔抗成长 = bundle.getFloat( 魔抗成长x );
        攻速成长 = bundle.getFloat( 攻速成长x );
        移速成长 = bundle.getFloat( 移速成长x );
        命中成长 = bundle.getFloat( 命中成长x );
        闪避成长 = bundle.getFloat( 闪避成长x );
        暴伤成长= bundle.getFloat(暴伤成长x);
        吸血成长 = bundle.getFloat( 吸血成长x );
        属性成长 = bundle.getFloat( 属性成长x );
        暴率成长 = bundle.getFloat( 暴率成长x );
        治疗成长 = bundle.getFloat( 治疗成长x );
        穿甲成长 = bundle.getFloat( 穿甲成长x );
        穿透成长 = bundle.getFloat( 穿透成长x );
        法穿成长 = bundle.getFloat( 法穿成长x );
        法术成长 = bundle.getFloat( 法术成长x );
        增加攻击的攻速 = bundle.getFloat( 增加攻击的攻速x );
        增加闪避的移速 = bundle.getFloat( 增加闪避的移速x );
        经验= bundle.getInt(EXPERIENCE);

        HTBoost = bundle.getInt(HTBOOST);


        if (bundle.contains("海克斯表")){
            Bundle replacements = bundle.getBundle("海克斯表");
            for (String s : replacements.getKeys()){
                Integer i = replacements.getInt(s);
                try {
                    海克斯表.put(s, i);
                } catch (Exception e) {
                }
            }
        }

        击杀表.clear();
        Collections.addAll(击杀表, bundle.getClassArray(击杀表x));

        super.restoreFromBundle(bundle);

        heroClass = bundle.getEnum(CLASS, HeroClass.class);
        heroClass蜕变 = bundle.getEnum(heroClass蜕变x, HeroClass.class);
        subClass = bundle.getEnum(SUBCLASS, HeroSubClass.class);
        armorAbility = (ArmorAbility) bundle.get(ABILITY);
        Talent.restoreTalentsFromBundle(bundle, this);


        belongings.restoreFromBundle(bundle);
    }

    public static void preview(GamesInProgress.Info info, Bundle bundle) {
        info.level = bundle.getInt(LEVEL);
        info.exp = bundle.getInt(EXPERIENCE);
        info.heroClass = bundle.getEnum(CLASS, HeroClass.class);
        info.备注 = bundle.getString(备注x);
        info.名字 = bundle.getString(名字x);
        info.heroClass蜕变 = bundle.getEnum(heroClass蜕变x, HeroClass.class);
        info.subClass = bundle.getEnum(SUBCLASS, HeroSubClass.class);
        Belongings.preview(info, bundle);
    }
	//endregion

    public boolean hasTalent(Talent talent) {
        return 天赋(talent);
    }

    public void updateHT( boolean boostHP ){
        float curHT = HT;

        更新生命();

        if (boostHP){
            HP += Math.max(HT - curHT, 0);
        }
        HP = Math.min(HP, HT);
    }

    public int STR() {
        return (int)strength;
    }

    public boolean 天赋(Talent talent) {
        return pointsInTalent(talent) > 0;
    }

    public int pointsInTalent(Talent talent) {
        for (LinkedHashMap<Talent, Integer> tier : talents) {
            for (Talent f : tier.keySet()) {
                if (f == talent) return 天赋上限校验(tier.get(f),f.最大点数());
            }
        }
        return 0;
    }

    //4.0.3 静态版：英雄伤害随机范围
    public static int heroDamageIntRange(int min, int max) {
        return com.watabou.utils.Random.NormalIntRange(min, max);
    }

    public int 天赋上限校验(int value,int max) {
        return GameMath.gate(0,value,max);
    }

    public float 天赋生命力(Talent talent) {
        return 生命力(pointsInTalent(talent));
    }

    public float 天赋生命力(Talent talent, float x) {
        return 生命力(pointsInTalent(talent, x));
    }

    public boolean 满天赋(Talent talent) {
        for (LinkedHashMap<Talent, Integer> tier : talents) {
            for (Talent f : tier.keySet()) {
                if (f == talent) return 天赋上限校验(tier.get(f),f.最大点数()) >= f.最大点数();
            }
        }
        return false;
    }

    public boolean 天赋概率(Talent talent, int x) {
        return 算法.概率学(pointsInTalent(talent,x));
    }

    public int pointsInTalent(Talent talent, int x) {
        for (LinkedHashMap<Talent, Integer> tier : talents) {
            for (Talent f : tier.keySet()) {
                if (f == talent) {
//                    if (f.最大点数() == 2) {
//                        if (天赋点数修正(tier.get(f),f.最大点数()) == 1) {
//                            return x;
//                        } else if (天赋点数修正(tier.get(f),f.最大点数()) == 2) {
//                            return Math.round(x * 1.5f);
//                        }
//                    }
                    if (f.最大点数() >= 1) {
                        return 天赋上限校验(tier.get(f),f.最大点数()) * x;
                    }
                }
            }
        }
        return 0;
    }

    public float 魔力天赋点数(Talent talent, float x) {
        return 魔力(pointsInTalent(talent,x));
    }
    public float pointsInTalent(Talent talent, float x) {
        for (LinkedHashMap<Talent, Integer> tier : talents) {
            for (Talent f : tier.keySet()) {
                if (f == talent) {
//                    if (f.最大点数() == 2) {
//                        if(x==0.66f){
//                            if (天赋点数修正(tier.get(f),f.最大点数()) == 1) {
//                                return x;
//                            } else if (天赋点数修正(tier.get(f),f.最大点数()) == 2) {
//                                return 1.5f * x+0.01f;
//                            }
//                        }else{
//                            if (天赋点数修正(tier.get(f),f.最大点数()) == 1) {
//                                return x;
//                            } else if (天赋点数修正(tier.get(f),f.最大点数()) == 2) {
//                                return 1.5f * x;
//                            }
//                        }
//                    }
                    if (f.最大点数() == 3) {
                        if(x==0.33f)
                        return 天赋上限校验(tier.get(f),f.最大点数()) * x+0.01f;
                        else
                        return 天赋上限校验(tier.get(f),f.最大点数()) * x;
                    }
                    if (f.最大点数() >= 1) {
                        return 天赋上限校验(tier.get(f),f.最大点数()) * x;
                    }
                }
            }
        }
        return 0;
    }

    public void upgradeTalent(Talent talent) {
        for (LinkedHashMap<Talent, Integer> tier : talents) {
            for (Talent f : tier.keySet()) {
                if (f == talent) tier.put(talent, tier.get(talent) + 1);
            }
        }
        Talent.onTalentUpgraded(this, talent);
    }

    public int talentPointsSpent(int tier) {
        int total = 0;
        for (int i : talents.get(tier - 1).values()) {
            total += i;
        }
        return total;
    }

    public int talentPointsAvailable(int tier) {
        if (lvl < (Talent.天赋解锁[tier] - 1)
                || (tier == 3 && subClass == HeroSubClass.NONE)
                || (tier == 4 && armorAbility == null)) {
            return 0;
        } else if (lvl >= Talent.天赋解锁[tier + 1]) {
            return Talent.天赋解锁[tier + 1] - Talent.天赋解锁[tier] - talentPointsSpent(tier) + bonusTalentPoints(tier);
        } else {
            return 1 + lvl - Talent.天赋解锁[tier] - talentPointsSpent(tier) + bonusTalentPoints(tier);
        }
    }

    public int bonusTalentPoints(int tier) {
        int x=0;
        if(天赋[tier]){
            x++;
        }
        if(tier==2){

            if(符文("主角模板"))x+=4;
            if(进阶&&符文("升级进阶宝典"))
                x+=2;
        }
        if(tier==2){
            if(符文("升级进阶宝典"))
            x+=3;

            if(进阶&&符文("主角模板"))x+=6;
            x+=3;
        }
        if(tier==3){
            if(符文("主角模板"))x+=8;

            if(进阶&&符文("升级进阶宝典"))
                x+=4;
        }
        if (buff(PotionOfDivineInspiration.DivineInspirationTracker.class) != null
             && buff(PotionOfDivineInspiration.DivineInspirationTracker.class).isBoosted(tier)) {
            x++;
        }

        if (lvl < (Talent.天赋解锁[tier] - 1)
                || (tier == 3 && subClass == HeroSubClass.NONE)
                || (tier == 4 && armorAbility == null)) {
            return x;
        } else {
            return x;
        }
    }

    public String className() {
        if(heroClass蜕变==HeroClass.NONE){
            return subClass == null || subClass == HeroSubClass.NONE ? heroClass.title() : subClass.title();
        }
        return subClass == null || subClass == HeroSubClass.NONE ?
                heroClass.title()+"\n"+heroClass蜕变
                : subClass.title()+"\n"+heroClass蜕变;
    }

    @Override
    public String name() {
        if (buff(HeroDisguise.class) != null) {
            return buff(HeroDisguise.class).getDisguise().title();
        } else {
            return className();
        }
    }

    @Override
    public void hitSound(float pitch) {
        if (!空手()) {
            if(belongings.投掷物品()!=null)
            belongings.投掷物品().hitSound(pitch);
            else{
                if(belongings.weapon1()!=null)
                    belongings.weapon1().hitSound(pitch);

                if(belongings.weapon2()!=null)
                    belongings.weapon2().hitSound(pitch);
            }

        } else if (RingOfForce.getBuffedBonus(this,RingOfForce.Force.class)>0) {
            //pitch deepens by 2.5% (additive) per point of strength, down to 75%
            super.hitSound(pitch * GameMath.gate(0.75f,1.25f-0.025f*strength(),1f));
        } else {
            super.hitSound(pitch * 1.1f);
        }
    }

    @Override
    public boolean blockSound(float pitch) {
        if (belongings.weapon1() != null &&belongings.weapon1().最大防御(this)>0) {
            Sample.INSTANCE.play(Assets.Sounds.攻击格挡,1,pitch);
            return true;
        }
        if (belongings.weapon2() != null &&belongings.weapon2().最大防御(this)>0) {
            Sample.INSTANCE.play(Assets.Sounds.攻击格挡,1,pitch);
            return true;
        }
        return super.blockSound(pitch);
    }

	public void live() {
        for (Buff b : buffs()) {
//            if (!b.revivePersists) b.detach();
        }
        Buff.affect(this, Regeneration.class);
        Buff.affect(this, Hunger.class);

    }

    public static int tier(HeroClass heroClass,Armor armor) {
        if (armor instanceof ClassArmor) {
            return 6;
        }
        if(heroClass==HeroClass.灵猫||heroClass==HeroClass.鼠弟){
            if(armor!=null)
                return 1;
            return 0;
        }
        if (armor != null&&armor.专属) {
            return 6;
        } else if (armor != null) {
            return armor.tier;
        } else {
            return 0;
        }
    }

    public int tier() {
        Armor armor = belongings.armor1();
        if (armor instanceof ClassArmor) {
            return 6;
        }
        if(heroClass(HeroClass.灵猫)||heroClass(HeroClass.鼠弟)){
            if(armor!=null){
                return 1;
            }
            return 0;
        }
        if (armor != null&&armor.专属) {
            return 6;
        } else if (armor != null) {
            return armor.tier;
        } else {
            return 0;
        }
    }

    public static int tier(HeroClass hs) {
        if(hs==HeroClass.灵猫||hs==HeroClass.鼠弟){
            return 1;
        }
        if(hs==HeroClass.血鬼||hs==HeroClass.来世||hs==HeroClass.狼卜||hs==HeroClass.凌云){
            return 0;
        }
        return 6;
    }

    @Override
    public String defenseVerb() {
//        回百分比血(0.05f);
        if(符文("疾风步"))回百分比血(0.05f);
        Combo.ParryTracker parry = buff(Combo.ParryTracker.class);
        if (parry != null) {
            parry.parried = true;
            if (buff(Combo.class).getComboCount()<9||!职业精通()) {
                parry.detach();
            }
            return Messages.get(Monk.class, "parried");
        }


        if (buff(MonkEnergy.MonkAbility.Focus.FocusBuff.class) != null) {
            buff(MonkEnergy.MonkAbility.Focus.FocusBuff.class).detach();
            if (sprite != null && sprite.visible) {
                Sample.INSTANCE.play(Assets.Sounds.攻击格挡,1,Random.Float(0.96f,1.05f));
            }
            return Messages.get(Monk.class, "parried");
        }

        return super.defenseVerb();
    }

    @Override
    public float 最小防御() {
        float dr =0;
        
        if (belongings.armor1() != null) {
            float armDr = belongings.armor1().最小防御();
//            if (力量() < belongings.armor1().力量() && !heroClass(HeroClass.重武)) {
//                armDr -= 2 * (belongings.armor1().力量() - 力量());
//            }
            if (armDr > 0) dr += armDr;
        }
        if (belongings.armor2() != null) {
            float armDr = belongings.armor2().最小防御()*副防具效果();
//            if (力量() < belongings.armor2().力量() && !heroClass(HeroClass.重武)) {
//                armDr -= 2 * (belongings.armor2().力量() - 力量());
//            }
            if (armDr > 0) dr += armDr;
        }
        if (belongings.weapon1() != null) {
            float wepDr = belongings.weapon1().最小防御(this);
            
//            if (力量() < ((Weapon) belongings.weapon1()).力量() && !heroClass(HeroClass.重武)) {
//                wepDr -= 2 * (((Weapon) belongings.weapon1()).力量() - 力量());
//            }
            if (wepDr > 0) dr += wepDr;
        }
        if (belongings.weapon2()!=null) {
            float wepDr =belongings.weapon2().最小防御(this)*副武器效果();

//            if (力量() < ((Weapon) belongings.weapon2()).力量()&&!heroClass(HeroClass.重武)) {
//                wepDr -= 2 * (((Weapon) belongings.weapon2()).力量()-力量());
//            }
            if (wepDr > 0) dr += wepDr;
        }
        if (buff(HoldFast.class) != null) {
            dr += buff(HoldFast.class).armorBonus();
        }
        if(符文("进攻是最好的防御"))dr+=max();
        if(heroClass(HeroClass.镜魔))dr+=min()*0.12f;
        
        dr*=增加防御();
        return dr;
    }
    
    @Override
    public float 增加防御(){
        float x=1;
        if (hasbuff(战斗状态.class)&&heroClass(HeroClass.WARRIOR)) {
            x+=0.15f;
        }
        if(符文("龟息法")&&残血())
            x+=0.5f;

        if(天赋(Talent.杞人忧天))
            x+=pointsInTalent(Talent.杞人忧天,0.15f)*根据生命();
        if(belongings.weapon(阴阳棋子.class)){

            for (int n : PathFinder.NEIGHBOURS4)
                if(Actor.findChar(pos+n)==null)
                    x+=0.25;
        }
        if(nobuff(战斗状态.class)&&heroClass(HeroClass.近卫)){
            x+=0.45f;
        }
        if(天赋(Talent.以攻为守))
            x+=增加攻击()*(pointsInTalent(Talent.以攻为守,0.1f));

        if(符文("花岗岩护盾"))x+=GameMath.百分之内(0.1f,根据护甲(),0.9f);
        if(符文("坚定风采"))x+=残血()?0.4f:0.2f;
        if(符文("进攻是最好的防御"))x+=增加攻击();
        if(裸衣()&&女人())
            if(符文("玉足"))x+=6;

        x+=pointsInTalent(Talent.全副武装,0.2f);
        if(天赋(Talent.神圣领域)&&hasbuff(赐福.效果.class)){
            x+=pointsInTalent(Talent.神圣领域,0.3f);
        }
        if(天赋(Talent.砂之守护)){
            int 墙体数量=0;
            for (int i : PathFinder.NEIGHBOURS8){
                if(Dungeon.level.在墙体(i+pos))墙体数量++;
            }
            x+=pointsInTalent(Talent.砂之守护,0.1f)*墙体数量;
        }
        x-=虚无透纱.减少();

        if(符文("魔抗转防御"))
        x+=1/RingOfElements.抗性(this,Dungeon.class);

        if(符文("乌龟")) x+=0.5f;
        if(符文("玄武")) x+=1.5f;
        if(符文("血气方刚"))x+=吸血()+全能吸血();
        if(符文("风语者的祝福")) x+=治疗护盾()*1.5f;
        if(符文("站在布隆后面")&&
           ((belongings.weapon!=null&&belongings.weapon.盾())
            ||(belongings.secondWep!=null&&belongings.secondWep.盾()))) x+=0.5f;
        if(belongings.armorDR(ClothArmor.class)&&符文("铁布衫")) x+=5.5;
        if(belongings.armorDR(ScaleArmor.class)&&符文("龙鳞甲")) x+=2;


        if(符文("真我的刀盾")&&
           ((belongings.weapon!=null&&belongings.weapon.刀()
             &&belongings.secondWep!=null&&belongings.secondWep.盾())
            ||(belongings.weapon!=null&&belongings.weapon.盾()
               &&belongings.secondWep!=null&&belongings.secondWep.刀()))) x+=2f;
        if(天赋(Talent.戒护环法)){
            int 戒指数量=1;
            for(Item i: belongings.backpack){
                if(i instanceof Ring r)
                    戒指数量+=r.强化等级();
            }
            x+=戒指数量*pointsInTalent(Talent.戒护环法,0.1f);
        }
        if(天赋(Talent.任督二脉)&&综合属性()>1)x*=1+(综合属性()-1)*pointsInTalent(Talent.任督二脉,0.25f);
        if(天赋(Talent.自然之护)){
            if(在草丛())
            x*=1+pointsInTalent(Talent.自然之护,0.05f);

            if(belongings.weapon1()!=null&&belongings.weapon.涂药种类!=null)
            x*=1+pointsInTalent(Talent.自然之护,0.05f);

            if(belongings.weapon2()!=null&&belongings.secondWep.涂药种类!=null)
            x*=1+pointsInTalent(Talent.自然之护,0.05f)*副武器效果();

            if(belongings.armor1()!=null&&belongings.armor.涂药种类!=null)
            x*=1+pointsInTalent(Talent.自然之护,0.05f);

            if(belongings.armor2()!=null&&belongings.armor2.涂药种类!=null)
            x*=1+pointsInTalent(Talent.自然之护,0.05f)*副防具效果();
        }

        if(belongings.技能(防御力.class)) x*=1.05f+0.05f*belongings.技能等级(防御力.class);
        if(符文("爬楼"))x*=1+Dungeon.depth*0.5f;
        x*=水晶碎块.防御();
        x*=妖精粉尘.减少();
        return x;
    }
    
    //变相削弱
    @Override
    public float drRoll() {
        float dr =0;


        if(符文("泰坦的坚决")&&hasbuff(泰坦的坚决.class)){
            dr+= buff(泰坦的坚决.class).count;
        }
        if(符文("升级升级:防御"))dr+=lvl;
        dr+=防御成长;
        if(天赋(Talent.双武格挡)){

            dr+=pointsInTalent(Talent.双武格挡,0.25f)*
                ((belongings.weapon1()!= null?belongings.weapon1().tier():0)
                 +(belongings.weapon2()!= null?belongings.weapon2().tier():0))*

                ((belongings.weapon1()!= null?belongings.weapon1().强化等级():0)
                 +(belongings.weapon2()!= null?belongings.weapon2().强化等级():0));

        }
        if (belongings.armor1() != null) {
            float armDr = belongings.armor1().最大防御();
//            if (力量() < belongings.armor1().力量() && !heroClass(HeroClass.重武)) {
//                armDr -= 2 * (belongings.armor1().力量() - 力量());
//            }
            if (armDr > 0) dr += armDr;
        }
        if (belongings.armor2() != null) {
            float armDr = belongings.armor2().最大防御();
//            if (力量() < belongings.armor2().力量() && !heroClass(HeroClass.重武)) {
//                armDr -= 2 * (belongings.armor2().力量() - 力量());
//            }
            if (armDr > 0) dr += armDr;
        }
        if (belongings.weapon1()!=null) {
            float wepDr =belongings.weapon1().最大防御(this);
//            if (力量() < belongings.weapon1().力量() && !heroClass(HeroClass.重武)) {
//                wepDr -= 2 * (belongings.weapon1().力量() - 力量());
//            }
            if (wepDr > 0) dr += wepDr;
        }
        if (belongings.weapon2()!=null) {
            float wepDr =belongings.weapon2().最大防御(this)*副武器效果();
//            if (力量() < belongings.weapon2().力量()&&!heroClass(HeroClass.重武)) {
//                wepDr -= 2 * (belongings.weapon2().力量()-力量());
//            }
            if (wepDr > 0) dr += wepDr;
        }

        if (buff(HoldFast.class) != null) {
            dr += buff(HoldFast.class).armorBonus();
        }

        if (heroClass(HeroClass.行僧)&&裸衣()) {
            dr+=0.25f*strength();
        }
        if(符文("孤勇者")){
            int d=0;
            for (Mob mob : Dungeon.level.mobs) {
                if(mob.alignment==Alignment.ENEMY&&mob.distance(this)<=6)
                    d++;
            }
            dr+=d*10;
        }
        CapeOfThorns.Thorns thorns = buff(CapeOfThorns.Thorns.class);
        if(符文("升级荆棘斗篷"))
        if (thorns != null) {
            dr+=(thorns.itemLevel()+1)/3f*最大护甲;
        }
        if(符文("灵能投射器"))dr+=魔力(0.4f);
        if(符文("进攻是最好的防御"))dr+=max();
        if(符文("升级防具:护甲"))dr+=3*最大护甲;
        if(符文("真穿甲流"))dr+=穿甲();
        if(符文("铁板鞋"))dr+=25;
        if(符文("多兰盔"))dr+=15;
        if(符文("坚固"))dr+=15;
        if(符文("荣耀升级"))dr+=lvl/2f;
        if(符文("守护天使"))dr+=40;
        if(符文("防御的宠爱"))dr+=第x次防御*0.075f;
        if(符文("装备黄金之心"))dr+=10;
        if(符文("铜皮铁骨"))dr+=strength()*4.5f;
        if(符文("装备:冰霜之心"))dr+=75;

        if(符文("防具收集家")){
            int 防具数量=0;
            for(Item i: belongings.backpack){
                if(i instanceof Armor a)
                    防具数量+=a.tier()+a.强化等级();
            }
            dr+=防具数量*3;
        }
        if (heroClass(HeroClass.血鬼)) {
            dr+=HT(0.05f);
        }
        if (heroClass(HeroClass.镜魔) && !攻击计算中) {
            攻击计算中 = true;
            dr+=max()*0.12f;
            攻击计算中 = false;
        }

        if(hasbuff(装甲之戒.装甲.class)){
            dr+=装甲之戒.max();
        }

        if(符文("防御转攻击"))dr/=2f;
        if(符文("攻击转防御"))dr*=1.5f;
        dr*=1+pointsInTalent(Talent.钢铁甲胄,0.4f);
        dr*=增加防御();
        防御get=dr;
        return GameMath.gate(算法.最小数值,dr,算法.最大数值);
    }

    public float 副防具效果(){
        float x=1;//0.45f
        if(符文("装备大师"))
            x+=0.15f;
        x+=pointsInTalent(Talent.防御具铠,0.075f);

        x+=pointsInTalent(Talent.叠穿防具,0.05f);
        return x;
    }
    @Override
    public float 最小魔抗(){
        float x=super.最小魔抗();
        x*=增加魔抗();
        return x;
    }
    public float 增加魔抗(){
        float x=1;
        if(符文("坚定风采"))x+=残血()?0.4f:0.2f;
        return x;
    }
    @Override
    public float 最大魔抗(){
        float x=super.最小魔抗();
        x+=魔力()-10;
        x+=魔抗成长;
        if (glyphLevel(元法.class)!=-1)
            x+=4 * Armor.Glyph.genericProcChanceMultiplier(this)*
               glyphLevel(元法.class);

        if(符文("孤勇者")){
            int d=0;
            for (Mob mob : Dungeon.level.mobs) {
                if(mob.alignment==Alignment.ENEMY&&mob.distance(this)<=6)
                    d++;
            }
            x+=d*10;
        }

        if(符文("灵能投射器"))x+=魔力(0.4f);
        if(符文("泰坦的坚决")&&hasbuff(泰坦的坚决.class)){
            x+= buff(泰坦的坚决.class).count;
        }
        if(符文("多兰盔"))x+=15;
        if(符文("坚固"))x+=15;
        if(符文("一剑破万法")){
            for(Item i: belongings){
                if(i instanceof Weapon w&&w.剑())
                    x+=max()*0.15f;
            }
        }
        if(符文("勇气")){
            if(hasbuff(连杀状态.class))
                x+=25;
            if(hasbuff(战斗状态.class))
                x+=25;
        }
        x*=增加魔抗();
        return x;
    }
    public boolean 空手(){
        if(subClass(HeroSubClass.冰魄剑神))return true;
        return RingOfForce.空手(this);
    }
    public boolean 裸衣(){
        return belongings.armor==null&&belongings.armor2==null;
    }
    public boolean 女人(){
        if(符文("雌雄同体"))return true;
        if(符文("043809438"))return true;
        return heroClass(HeroClass.HUNTRESS)||
               heroClass(HeroClass.DUELIST)||
               heroClass(HeroClass.巫女)||
               heroClass(HeroClass.女忍)||
               heroClass(HeroClass.逐姝)
                ;
    }
    public boolean 男人(){
        if(符文("雌雄同体"))return true;
        return !女人();
    }
    @Override
    public float speed() {

        float speed = super.speed();
        if (belongings.armor1() != null) {
            speed = belongings.armor1().speedFactor(this, speed);
        }
        if (belongings.armor2() != null) {
            speed = belongings.armor2().speedFactor(this, speed);
        }
        //region +
        float 移速=1;

        if(天赋(Talent.无声突袭)){
            boolean 未惊醒=false;
            for(Mob m:getVisibleEnemies()){
                if(m.surprisedBy(this)){
                    未惊醒=true;
                    break;
                }
            }
            if(未惊醒)移速+=pointsInTalent(Talent.无声突袭,0.1f);
        }

        if(hasbuff(战斗状态.class))
            移速+=pointsInTalent(Talent.迅捷步伐,0.05f);

        if(种族天赋.equals("半人马"))移速+=0.5f;
        if(符文("小猫咪找爸爸")&&heroClass(HeroClass.灵猫)){
            for (Mob m : Dungeon.level.mobs){
                if (m instanceof 白猫){
                    移速+=0.35f;
                }
            }
        }
        if(天赋(Talent.窄区突围)){
            int 墙体数量=0;
            for(int i: PathFinder.NEIGHBOURS8){
                if(Dungeon.level.在墙体(i+pos))
                    墙体数量++;
            }
            if(墙体数量>5)移速+=pointsInTalent(Talent.窄区突围,0.15f);
        }
        if(天赋(Talent.快速布阵)){
            移速+=(strength()-10)*属性增幅()/2f*(pointsInTalent(Talent.快速布阵,0.25f));
        }
        if(裸衣()){
            移速+=0.5f+(strength()-10)*属性增幅()/2f;
        }
        if(符文("升级狂妄皇冠")&&hasbuff(狂妄皇冠.class)&&hasbuff(连杀状态.class))移速+=0.25f;
        if(符文("刃下生风")){
            移速+=0.1f*穿甲()+护甲穿透();
            移速+=0.1f*法穿()+法术穿透();
        }

		移速+=阴阳猫袜.移速();
        if(符文("罪恶快感")&&hasbuff(罪恶快感.class)&&hasbuff(战斗状态.class)) 移速+=0.5f*buff(罪恶快感.class).count;

        if(符文("鬼影迷踪"))
            移速+= 0.015f*魔力();

        if(符文("不详契约"))
            移速+= Math.min(0.25f,根据已损失生命()*0.25f);


        if(符文("死腿快跑啊"))移速+=根据已损失生命()*0.7f;
        if(符文("铁板鞋"))移速+=0.3f;
        if(符文("缩小引擎"))移速+=0.02f*缩小引擎;
        if(天赋(Talent.浮石冲浪)){
            int 墙体数量=0;
            for (int i : PathFinder.NEIGHBOURS8){
                if(Dungeon.level.在墙体(i+pos))墙体数量++;
            }
            移速+=pointsInTalent(Talent.浮石冲浪,0.06f)*墙体数量;
        }
        if(符文("逃脱者")){
            int b1=0;
            int b2=0;
            for(Mob m: getVisibleEnemies()){
                if(m.NEIGHBOURS8(m)){
                    b1++;
                }else b2++;
            }

            if(b2>0)
            if(b1<b2)
            移速+= 0.35f;
        }
        if(符文("踢踏舞")&&hasbuff(踢踏舞.class)){
            移速+= buff(踢踏舞.class).count/10f/2f;
        }
        if(符文("登神长阶"))
        if(lvl>=22||(hasbuff(登神长阶.class)&&buff(登神长阶.class).max())){
            移速+= 0.1f;
        }
        if(hasbuff(Invisibility.class))
            移速+=pointsInTalent(Talent.偷袭姿态,0.15f);

        if(符文("嗜血")){
            for (Mob mob : Dungeon.level.mobs.toArray( new Mob[0] )) {
                if (mob.alignment == Alignment.ENEMY && Dungeon.level.heroFOV[mob.pos]) {
                    if(!mob.满血())
                        移速+=0.1f;
                }
            }
        }
        移速+=移速成长;

        if(subClass(HeroSubClass.神兽之灵)&&职业精通()){
            boolean 移速提升=false;
            for(Mob m: getVisibleEnemies()){
                if(m.distance(this)>1){
                    移速提升=true;
                    break;
                }
            }
            if(移速提升)移速+=.3f;
        }
        移速+=pointsInTalent(Talent.猫反应7,0.175f)*根据已损失生命();
        if(天赋(Talent.追捕猎物)){
            boolean 残血=false;
            boolean 半血=false;
            for(Mob m:getVisibleEnemies()){
                if(m.残血()){
                    残血=true;
                    break;
                }
                if(m.半血()){
                    半血=true;
                    break;
                }
            }
            if(残血)
                移速+=pointsInTalent(Talent.追捕猎物,0.3f)/2f;
            else if(半血)
                移速+=pointsInTalent(Talent.追捕猎物,0.15f)/2f;
        }
        if(nobuff(战斗状态.class)&&符文("家园卫士"))移速+=0.5f;
        if(符文("草上飞")&&在草丛()){
            flying=true;
            移速+=0.25f;
        }

        if (belongings.armorDR(忍服.class)) {
            移速+= .03f;
        }
        if(符文("龟息法")&&残血())
            移速+=0.5f;
        if (heroClass(HeroClass.女忍)) {
            移速+=.15f*根据已损失生命();
        }
        //endregion


        //region x
        speed*=移速;
        speed*=AscensionChallenge.modifyHeroSpeed(this);
        if(belongings.armor12()){
            speed*=0.85f;
        }
        if(在水中())
        speed*=绿箭口香糖.移速();

        speed*=1+pointsInTalent(Talent.快步流星,0.12f/3);
        speed*=丢失纹理.移速();
        speed*= 闪亮石.移速();
        speed*=世界时表.移速();

        speed*=阴阳丝袜.移速();

        if(女人())
        speed*=红色高跟.移速();

//            if(垂直移动||水平移动)speed*=2;
            if(符文("人皇步")&&!垂直移动&&!水平移动)speed*=2;
        if (在水中()) {
            if (heroClass(HeroClass.机器)) {
                speed*= 0.7f;
            }
            speed*=1+pointsInTalent(Talent.水中漫步,0.125f);
        }

        if (belongings.armorDR(披风.class)) {
            speed*=1.05f;
        }
        if(符文("鞋底抹油"))
            speed*=1.25f;

        if(Dungeon.hero.重生怪物.equals("下水道螃蟹")){
            if (水平移动)
                speed*=3;
        }
        if(符文("风雷翅:左风右雷随心意而动"))speed*=4;
        if(符文("爬楼"))speed/=1+Dungeon.区域()*0.25f;
        if(符文("行万里路"))speed*=0.8f;
        if(符文("苦行僧"))speed*=0.85f;
        if(!符文("走完红色路线"))
            speed*=中国国旗.移速();

        if(hasbuff(鬼刀.class))speed*=3;

        speed *= Swiftness.speedBoost(this,glyphLevel(Swiftness.class));
        speed *= 涌流.speedBoost(this,glyphLevel(涌流.class));
        speed *= RingOfHaste.speedMultiplier(this);

        speed*=1+pointsInTalent(Talent.诡异身法,0.075f);

        if(符文("急急小子")){
            speed*=1+(RingOfEnergy.weaponChargeMultiplier(this)-1)*0.75f;
            speed*=1+(RingOfEnergy.wandChargeMultiplier(this)-1)*0.75f;
            speed*=1+(RingOfEnergy.artifactChargeMultiplier(this)-1)*0.75f;
        }

        speed*=1+pointsInTalent(Talent.舞动身法,0.08f);
        speed*= 综合属性()*(1+pointsInTalent(Talent.下肢强化,0.075f));
        if(符文("科学狂人")&&科学狂人==-0.3f)
            speed*=1.4f;


        speed*=巨大蟹钳.减少();


        if(hasbuff(Invisibility.class)){
            if(belongings.weapon instanceof 变态刀&&!符文("升级变态刀"))
                speed*=0.75f;
        }
        if(符文("古神"))speed*=0.85f;
        if(符文("乌龟"))speed*=0.9f;
        if(符文("玄武"))speed*=0.7f;
        if(符文("最后生还者")&&半血以下())speed*=1.25f;

        if(符文("沃尔夫冈")&&hasbuff(Hunger.class)){
            if(buff(Hunger.class).level>150&&buff(Hunger.class).level<300)
                speed*=1.1f;
        }
        if(符文("轻装上阵"))speed*=1.3f;
        //endregion

        if(speed>=2){
            Badges.解锁行僧();
        }


        speed=GameMath.gate(算法.小数值,speed,算法.大数值);
        Momentum momentum = buff(Momentum.class);
        if(sprite!=null){
            if(momentum!=null){
                ((HeroSprite)sprite).sprint(momentum.freerunning()?
                                                    momentum.speedMultiplier():
                                                    1f);
                speed*=momentum.speedMultiplier();
            }else{
                ((HeroSprite)sprite).sprint(speed);
            }
        }
        if (SPDSettings.固定移速() == 5) {

            移速get=speed;
            return speed;
        }
        if (SPDSettings.固定移速() == 4) {
            增加闪避的移速=speed >= 4 ? speed-4 : speed;
            移速get=speed;
            return speed >= 4 ? 4 : speed;
        }
        if (SPDSettings.固定移速() == 3||Dungeon.跟随强度) {
            增加闪避的移速=speed >= 3 ? speed-3 : speed;
            移速get=speed;
            return speed >= 3 ? 3 : speed;
        }
        if (SPDSettings.固定移速() == 2) {
            增加闪避的移速=speed >= 2 ? speed-2 : speed;
            移速get=speed;
            return speed >= 2 ? 2 : speed;
        }
        if (SPDSettings.固定移速() == 1) {
            增加闪避的移速=speed;
            移速get=speed;
            return speed >= 1 ? 1 : speed;
        }
        移速get=speed;
        //护符正在_使你减速_，并阻止了一切加速效果！
//        speed = AscensionChallenge.modifyHeroSpeed(speed);
        return speed;

    }

    @Override
    public boolean canSurpriseAttack() {
        if(hero.belongings.weapon(Evan破碎之刃.class))return true;
        if(hero.belongings.weapon(隐名刀.class))return true;

        Item i=belongings.投掷物品();
        if(i instanceof Weapon w){
            if(strength()<w.strength())
                return false;
        }
        if(subClass(HeroSubClass.武器大师))
            return true;
        if(空手())
            return true;
        Weapon w1 = belongings.weapon1();
        Weapon w2 = belongings.weapon2();
        if(w1==null){
            if(belongings.weapon1()!=null)
            w1=belongings.weapon1();

            if(belongings.weapon2()!=null)
            w2=belongings.weapon2();
        }
        if(w1!=null&&w2!=null){
            if(!(w1 instanceof Weapon||w2 instanceof Weapon))
                return true;
            if(strength()<w1.strength()||strength()<w2.strength())
                return false;
        }else{

            if(!(w1 instanceof Weapon))
                return true;
            if(strength()<w1.strength())
                return false;
        }
        return super.canSurpriseAttack();
    }

    public boolean canAttack(Char enemy) {
        if(hero.belongings.weapon(Evan破碎之刃.class))return true;

        if (enemy == null || pos == enemy.pos || !Actor.chars().contains(enemy)) {
            return false;
        }
        if(enemy.hasbuff(Invisibility.class))
            return false;

        if (NEIGHBOURS8(enemy)) {
            return true;
        }
        if (belongings.weapon1() != null) {

            if (belongings.weapon2() != null) {
                if(belongings.weapon2().reachFactor(this)>
                   belongings.weapon1().reachFactor(this))
                return belongings.weapon2().canReach(this, enemy.pos);
            }

            return belongings.weapon1().canReach(this, enemy.pos);
        }else if (belongings.weapon2() != null) {

            return belongings.weapon2().canReach(this, enemy.pos);
        }
            return canReach(this, enemy.pos);
//        //can always attack adjacent enemies
//        if (Dungeon.level.相邻(pos,enemy.pos)) {
//            return true;
//        }
//
//        if (enemy.hasbuff(TalismanOfForesight.CharAwareness.class)) {
//            return true;
//        }
//        return false;
//        return 攻击范围(enemy);
    }

    public boolean canReach( Char owner, int target){
        //直线距离先筛，再用弹道射线判定：射线被石墙(MINE_BOULDER)/挡路角色截断则不可达
        if (Dungeon.level.distance(owner.pos,target)>owner.攻击范围()) return false;
        Ballistica route = new Ballistica( owner.pos, target, Ballistica.MAGIC_BOLT );
        return route.collisionPos == target;
    }
    @Override
    public void spend(float time) {

        time*=世界时表.时间();

        super.spend(time);
    }

    @Override
    public void spendConstant(float time) {
        super.spendConstant(time);
    }

    public void spendAndNextConstant(float time) {
        busy();
        spendConstant(time);
        next();
    }

    public void spendAndNext(float time) {
        busy();
        spend(time);
        next();
    }

    @Override
    public float 抗性计算(Class effect){
        HashSet<Class> 抗性表x = new HashSet<>(抗性表);
        return super.抗性计算(effect);
    }

    @Override
    public float 害怕计算(Class effect){
        HashSet<Class> 害怕表x = new HashSet<>(害怕表);
        if (heroClass(HeroClass.灵猫)||heroClass(HeroClass.鼠弟)) {
            害怕表x.addAll(Property.动物.害怕());
        }
        return super.害怕计算(effect);
    }

    @Override
    public boolean isImmune(Class effect) {
        HashSet<Class> immunes = new HashSet<>(immunities);
        
        if (heroClass(HeroClass.机器)||种族天赋.equals("机器")) {
            immunes.addAll(Property.机械.immunities());
            immunes.addAll(Property.INORGANIC.immunities());
            immunes.addAll(Property.电.immunities());
        }
        if (heroClass(HeroClass.重武)) {
            immunes.add(Chill.class);
            immunes.add(Frost.class);
        }
        if (belongings.armorDR(铠甲.class)) {
            immunes.add(Chill.class);
        }
        if (subClass(HeroSubClass.冰魄剑神)
       		||glyphLevel(同位素.class)>=0
            ||belongings.weapon(寒冰镖.class)
            ||英精英雄==6) {
            immunes.add(Chill.class);
            immunes.add(Frost.class);
        }
        if (belongings.armorDR(风衣.class)) {
            immunes.add(ToxicGas.class);
        }
        if (belongings.armorDR(祭服.class)) {
            immunes.add(Degrade.class);
        }
        if(belongings.armorDR(训服.class)){
            immunes.add(Cripple.class);
            immunes.add(Vulnerable.class);
        }
        if(belongings.weapon(闪电双截棍.class)){
            immunes.add(WandOfLightning.class);
            immunes.add(潮霆法杖.class);
            immunes.add(Shocking.class);
            immunes.add(Electricity.class);
            immunes.add(电击药物.class);
            immunes.add(Elemental.ShockElemental.class);
        }
        if(belongings.armorDR(连裙.class)){
            immunes.add(Charm.class);
        }

        if (belongings.armorDR(法袍.class)||
            glyphLevel(同位素.class)>=0||
            (belongings.weapon(下界合金剑.class))) {
            immunes.add(Burning.class);
        }

        for (Property p : properties()) {
            immunes.addAll(p.immunities());
        }
        for (Buff b : buffs()) {
            immunes.addAll(b.immunities());
        }

        for (Class c : immunes) {
            if (c.isAssignableFrom(effect)) {
                return true;
            }
        }
        return false;
    }
    @Override
    public float 大小(){
        float 大小=super.大小();
        大小+=大小成长;
        if(符文("泰坦的坚决")&&hasbuff(泰坦的坚决.class)){
            大小+= buff(泰坦的坚决.class).count/100f;
        }
        if(符文("科学狂人"))大小+=科学狂人;
        if(符文("歌利亚巨人"))大小+=0.1f;
        if(符文("古神"))大小+=0.3f;
        if(符文("巨型坦克"))大小+=0.2f;
        if(符文("巨人杀手"))大小-=0.15f;
        if(符文("沃尔夫冈")&&hasbuff(Hunger.class)){
            if(buff(Hunger.class).level<150)
                大小+=0.1f;
        }
        if(女人())大小-=0.05f;

        if(男人())大小+=0.05f;
        if(符文("缩小引擎"))大小-=0.02f*缩小引擎;
        if(符文("坦克引擎"))大小+=0.025f*坦克引擎;
        if(belongings.hasItem(心之钢.class))大小+=(1+belongings.getItem(心之钢.class).level())*0.075f;

        if(glyphLevel(臃肿.class)>=0)
            大小+=glyphLevel(臃肿.class)*0.02f;
        大小+=0.2f*巨物;
        return 大小;
    }

    public String 英雄台词(){
        switch (heroClass){
            case WARRIOR: return Random.element(new String[]{
                    "地牢还是不如雪山有趣。在地牢这里没人给我荣誉！",
                    "想当年在雪山，我一杆长枪镇守边疆。",
                    "荣誉！我的剑为荣誉而挥！",
                    "打了半辈子仗，肚子反而更容易饿了。",
                    "在雪山，来的敌人至少是成建制的。",
                    "这身铠甲，比风雪还磨人。",
                    "荣誉纹章还在胸口，剑就不能停。",
                    "雪山的老伙计们要是看到我，肯定笑我。",
                    "我一点也不牢！除非我在破碎像素地牢。",
                    "这地牢里，连片像样的雪都找不着。"});
            case MAGE: return Random.element(new String[]{
                    "年迈才学魔法怎么了？天赋和年纪无关。",
                    "这地牢的魔力真浑浊。",
                    "魔杖在手中嗡鸣，它在渴望战斗。",
                    "法杖又满了充能，经验果然是最好的教材。",
                    "年轻人靠体力，老头子靠魔力。",
                    "这把年纪还能进步，这就是天赋。",
                    "当年老师说我学不成了，现在整座塔都闭嘴了。",
                    "这层楼的元素波动不太对劲。",
                    "即使年迈，我依然魔力充沛！",
                    "魔力在流动……附近有法杖的碎片。"});
            case 盗贼: return Random.element(new String[]{
                    "博物馆那件神器还没出手，先来地牢顺点别的。",
                    "这地牢的机关比我偷过的锁都精密。",
                    "顺手牵羊，职业习惯。",
                    "捡东西不费时间，这是我的看家本领。",
                    "我可是去过很多密室。",
                    "这件宝贝要是挂进博物馆，得单独一厅。",
                    "这扇锁……三秒，最多三秒。",
                    "我刚偷的英雄断剑，就突然消失。",
                    "斗篷一披，我就是这里最安静的人。",
                    "地牢的宝物，属于有本事的那个。"});
            case HUNTRESS: return Random.element(new String[]{
                    "森率里连狼都不敢惹我，地牢的怪物算什么。",
                    "高草丛里有东西在动……我听得见。",
                    "箭在弦上，心在林间。",
                    "猎人从不践踏高草，这是规矩。",
                    "森林教我的第一课：永远留一支箭。",
                    "这附近有浆果……还有蘑菇的味道。",
                    "风里有野兽的味道，不止一只。",
                    "在这地下，弓比剑好使。",
                    "猎杀，轻轻松松。",
                    "稳住呼吸，一箭一个。"});
            case DUELIST: return Random.element(new String[]{
                    "好想找个人痛痛快快打一场！",
                    "勇猛无匹？那是自然。",
                    "谁敢与我决斗！",
                    "越打越有劲，血都热了！",
                    "剑钝了就磨，我闲不下来。",
                    "下一场，更痛快点。",
                    "充能满了！来啊！",
                    "这地牢的武器大部分都比我手上的好。",
                    "打架还能回血，这买卖划算。",
                    "输了算我的，赢了算剑的。"});
            case CLERIC: return Random.element(new String[]{
                    "愿圣光净化这地牢的污秽。",
                    "恶魔与亡灵，无处可逃。",
                    "光明所至，黑暗退散。",
                    "这里的黑暗，需要更多的光。",
                    "净化它们，也是慈悲。",
                    "邪恶之物……我的权杖在震颤。",
                    "光愈之处，即是圣殿。",
                    "恶魔的嚎叫，是它们心虚。",
                    "咒文要念对，净化才有效。"});
            case 巫女: return Random.element(new String[]{
                    "魔法塔的老师看到我背一包诅咒，怕是要气晕。",
                    "诅咒也是力量的一部分。",
                    "这地牢的诅咒浓度……让我如鱼得水。",
                    "又收了一件诅咒，充能速度谢谢它。",
                    "别人怕诅咒，我收藏诅咒。",
                    "塔里教的防护咒，看来白学了。",
                    "黑魔导的力量，在指尖发痒。",
                    "曾经我是个牧师，你信吗？",
                    "诅咒取下来了，这就是我的特权。",
                    "塔里的禁书……其实我全看过。"});
            case 重武: return Random.element(new String[]{
                    "符文大陆的风，比这地牢冷多了。",
                    "盾在，人在。",
                    "雪球我都扛得住，还怕这些家伙？",
                    "冻僵？我老家冬天比这冷多了。",
                    "盾越重，心里越稳。",
                    "可惜我的伙伴们都不在我的身后了。",
                    "符文大陆的怪物，比这凶多了。",
                    "冰门重盾一横，谁也过不去。",
                    "扔雪球，是符文大陆的童年必修课。",
                    "免冻体质，怕过谁。"});
            case 镜魔: return Random.element(new String[]{
                    "镜子里的自己，也想活下去。",
                    "一位英雄最后的祈愿，由我来实现。",
                    "击杀……不消耗回合的感觉，真轻。",
                    "镜中影，镜外人，一起活下去。",
                    "这具身体，承载着两个人的份。",
                    "每面碎镜子背后，都有一句遗言。",
                    "英雄的意志，仍在我这继承。",
                    "又干掉一个，镜子里的我笑了。",
                    "护甲碎了可以再攒，遗愿不能等。",
                    "镜像一开，谁是真身都未必。"});
            case 道士: return Random.element(new String[]{
                    "此地阴气极重，需谨慎行事。",
                    "恶鬼亡灵，见钟回避。",
                    "本命玉佩在发烫……有邪祟。",
                    "掐指一算……前方有煞。",
                    "亡灵见我，如灯见风。",
                    "以鬼养人，梦魇作粮。",
                    "呆！",
                    "鬼帝钟轻响……有东西在靠近。",
                    "一柄铜钱剑，斩尽邪祟。",
                    "道可道，非常道；这地牢的地，非常地。"});
            case 行僧: return Random.element(new String[]{
                    "苦行即是修行，地牢亦是道场。",
                    "一无所有，反而轻松。",
                    "步子不停，道心不灭。",
                    "饿一顿不算苦，心里不苦就行。",
                    "身无长物，走得飞快。",
                    "这条路，我走我的。",
                    "长路漫漫。",
                    "白带一束，天下我有。",
                    "净化之力护体，邪祟退散。",
                    "流浪四海，何处不是家。"});
            case 近卫: return Random.element(new String[]{
                    "为皇室而战！哪怕在地下。",
                    "近卫军没有逃跑的传统。",
                    "我的长矛，曾护卫过王座。",
                    "王座之后，无人可撼。",
                    "养精蓄锐，一击必杀。",
                    "站着不动就好。",
                    "宫廷阴谋我见多了，地牢算温和的。",
                    "皇室佩剑在鞘里响……它想出鞘了。",
                    "阵列不乱，近卫不倒。",
                    "当年站岗的宫殿，比这亮堂。"});
            case 兽灵: return Random.element(new String[]{
                    "我能听见这地牢里生灵的低语。",
                    "连老鼠都在害怕什么东西……",
                    "万物有灵，与我共鸣。",
                    "这附近有野兽的气息，暂无敌意。",
                    "生灵的低语，比人话真诚。",
                    "我的护甲，是大地给的。",
                    "断魂佛珠又亮了一颗。",
                    "能和生灵说话，就不算孤单。",
                    "狼群会懂的，我是个好邻居。"});
            case 机器: return Random.element(new String[]{
                    "核心信号……就在更深处。",
                    "检测到：湿度超标，不适合人类。",
                    "电量充足，目标明确。",
                    "扫描完毕：前方威胁等级中等。",
                    "核心能量读数正在增强。",
                    "核能丢失，错误。",
                    "人类为什么要进食？效率太低。",
                    "检测到地下迷宫结构……正在建模。",
                    "扳手在手，什么都能修，包括自己。",
                    "核心，我找了你很久。"});
            case 女忍: return Random.element(new String[]{
                    "叛逃者的字典里没有回头。",
                    "影子是最可靠的同伴。",
                    "伤越重，我越快。",
                    "额饰还戴着，说明仇还没报完。",
                    "苦无出手的瞬间，最安静。",
                    "叛忍的日子，我无法忘却。",
                    "他们抓不回我，一次都没有。",
                    "忍服换了一件又一件，仇一直没换。",
                    "越危险的地方，越适合潜行。",
                    "心越静，刀越快。"});
            case 戒老: return Random.element(new String[]{
                    "神戒啊神戒，你到底藏在哪里？",
                    "我看不见路，但感觉得到暗流。",
                    "指环会指引我的手。",
                    "别出声，让我用耳朵看。",
                    "第二枚神戒就在地牢，我能感觉得到。",
                    "黑暗对盲人来说，不过是老朋友。",
                    "六神之戒微微发热……有指引。",
                    "我才没有胡言乱语！",
                    "都说我老年痴呆，明明我手却稳得很。",
                    "看不见的路，才最好走。"});
            case 逐姝: return Random.element(new String[]{
                    "放逐就放逐，厄运而已，我习惯了。",
                    "这把灵鞭，抽过比地牢可怕的东西。",
                    "厄运缠身？那我就把厄运打趴下。",
                    "又活了一天，厄运先记账上。",
                    "王国的告示榜上，我的画像还挂着呢。",
                    "鞭子响处，无厄可近。",
                    "我本该是幸运的！",
                    "放逐令上的墨迹，早该褪了。",
                    "厄运之女？我倒觉得自己挺幸运。",
                    "灵鞭一甩，连运气都跟着好。"});
            case 狼卜: return Random.element(new String[]{
                    "狼卜在此。头颅已断，骑枪未落。",
                    "无头的骑士，依旧听得见狼群的呼唤。",
                    "谁夺走了我的头？我会用铁蹄问遍整片荒野。",
                    "铠甲里没有脸，只有不死的誓言。",
                    "狼首虽失，狼心仍在胸腔里嚎叫。",
                    "别盯着我的脖颈看，那只是风穿过的地方。",
                    "我骑马而来，不为荣耀，只为找回我的头。",
                    "狼卜不死，只是无首。",
                    "让开。无头者不绕路。",
                    "没有眼睛，也能看见你们的恐惧。"
            });
//                return Random.element(new String[]{
//                    "狼卜在此。头颅已断，骑枪未落。",
//                    "无头的骑士，依旧听得见狼群的呼唤。",
//                    "谁夺走了我的头？我会用铁蹄问遍整片荒野。",
//                    "铠甲里没有脸，只有不死的誓言。",
//                    "狼首虽失，狼心仍在胸腔里嚎叫。",
//                    "别盯着我的脖颈看，那只是风穿过的地方。",
//                    "我骑马而来，不为荣耀，只为找回我的头。",
//                    "狼卜不死，只是无首。",
//                    "让开。无头者不绕路。",
//                    "没有眼睛，也能看见你们的恐惧。",
//                    "颈上空空，誓言沉沉。",
//                    "若你拾到一颗狼首，那或许是我的。",
//                    "我的坐骑不认缰绳，只认血。",
//                    "骑士不死，狼魂不散。",
//                    "我以断颈起誓，此路不通。"
//            });
            case 学士: return Random.element(new String[]{
                    "军训都没这么累，早知道报摄影课了。",
                    "这地牢，够我写三篇论文。",
                    "这些卷轴比水课有意思。",
                    "喝药读卷轴不花时间，就是这天赋。",
                    "毕业论文题目定了：《地牢生态考察》。",
                    "卷轴看多了，字都认识我了。",
                    "这里比军训教官可怕多了。",
                    "这药水的成分，回去得写进实验报告。",
                    "干饭的时候谁都打不到我，这很合理。",
                    "随机药剂喝出什么，全看运气，这很科学。"});
            case 灵猫: return Random.element(new String[]{
                    "喵~",
                    "生与死同行，阴阳双生。",
                    "警觉四周！",
                    "喵喵拳！",
                    "喵呜~（白猫蹭了蹭你）",
                    "一猫两命，轮流值日。",
                    "老鼠见了我，连洞都不敢回。",
                    "合作不错！",
                    "白猫巡逻，黑猫补觉，分工明确。",
                    "猫的第九条命，借你用用。"});
            case 鼠弟: return Random.element(new String[]{
                    "吱————！",
                    "城市的下水道可比这脏多了。",
                    "我早就想谋权了。",
                    "弩已上弦，吱吱！",
                    "吱吱~（下水道的兄弟们还等我回去吹牛）",
                    "变异使我强大，城市使我机灵。",
                    "这些老鼠，得给我上供，而不是鼠王！",
                    "吱！（翻译：那箱子我能开）",
                    "地下室的奶酪味……不对，是毒药味。",
                    "城市鼠的生存法则：先跑，再想。"});
            case 凌云: return Random.element(new String[]{
                    "云漂浮着挺好，就是脚下没个实底。",
                    "诅咒？我现在就是诅咒本身。",
                    "低头看看，这云下风景还行。",
                    "可恶的诅咒！",
                    "风往哪吹，我往哪飘。",
                    "没有脚踏实地的烦恼，只有高高在上的孤独。",
                    "云不吃饭，云只吸天地的灵气。",
                    "我的意思是：你们打不到我。",
                    "被诅咒那天下了雨，现在我就在云里。",
                    "说人话就是：打我的，都疼。"});
            case 血鬼: return Random.element(new String[]{
                    "血的味道……地牢里也很新鲜。",
                    "实验室的门锁，不如这里的结实。",
                    "每滴血，都是我的力量。",
                    "鲜血在流淌。",
                    "伤口不愈合也好，正好提醒我活着。",
                    "实验室的编号，不配再叫我的名字。",
                    "新鲜的血，最好是热的。",
                    "实验室想研究我？他们研究不明白。",
                    "吸血刀越用越顺手，像老朋友。",
                    "别靠近我，除非你想捐点血。"});
            case 来世: return Random.element(new String[]{
                    "那个机器人……就藏在这条时间线的深处。",
                    "时间不多了，跑起来。",
                    "3，2，1。",
                    "未来的风景，也没这里刺激。",
                    "时间线稳定，追捕继续。",
                    "它以为躲进过去就安全了。",
                    "在这里花的金币，别的来世也看得见。",
                    "未来的档案里有这个地牢，我没细看，怕剧透。",
                    "时间刺客的时间，最值钱。",
                    "每层楼都留了记号，方便下一个我。"});
            default: return null;
        }
    }

    @Override
    public void 每回合(){

        //        if(Dungeon.更改玩法(更改玩法.海克斯乱斗)&&算法.isDebug()){
        //            if(Random.Int(44)==0)
        //            选择随机海克斯();
        //
        //            int x1=0;
        //            int x2=0;
        //            int x3=0;
        //            for(String s:海克斯表.keySet()){
        //                if(海克斯级(s)==1){
        //                    if(!符文(s))
        //                    x1++;
        //                }
        //                if(海克斯级(s)==2){
        //                    if(!符文(s))
        //                    x2++;
        //                }
        //                if(海克斯级(s)==3){
        //                    if(!符文(s))
        //                    x3++;
        //                }
        //            }
        ////            算法.调试("海克斯1级还剩"+x1+"个");
        ////            算法.调试("海克斯2级还剩"+x2+"个");
        ////            算法.调试("海克斯3级还剩"+x3+"个");
        //        }


        //        GLog.p(Random.chances(new float[]{
        //                200000,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //                2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,
        //
        //        })+"");
        //休息时挨打：自动反击可攻击(相邻且可见)的敌人
        //        if (resting){
        //            Char enemy = null;
        //            if (enemy == null){
        //                //打不着来源时，反击相邻可见的最近敌人
        //                for (Mob m : Dungeon.level.mobs.toArray(new Mob[0])){
        //                    if (enemy==null&&m.alignment == Alignment.ENEMY && m.isAlive()
        //                        && fieldOfView[m.pos]
        //                        && canAttack(m)){
        //                        enemy = m;
        //                    }
        //                }
        //            }
        //            if (enemy != null){
        //                //                resting = false;
        //                attack(enemy);
        //                resting=true;
        //            }
        //        }

        if(Dungeon.区域()==1&&在水中()&&Dungeon.bossLevel())
            if(Random.Int(15)==0)
                Buff.affect(this,Ooze.class).set(Ooze.DURATION);

        if(Dungeon.区域()==5&&在水中())
            if(Random.Int(15)==0)
                Buff.affect(this,燥热.class,燥热.DURATION);

        if(Dungeon.区域()==1&&相邻装饰()&&!Dungeon.bossLevel())
            if(Random.Int(31)==0){
                Dungeon.level.装饰墙刷怪(pos);
//                new SummoningTrap().set(pos).activate();
            }

        //        if(Dungeon.区域()==4&&相邻木桶())
        //            if(Random.Int(15)==0)
        //                new SummoningTrap().set(pos).activate();


//        if(Random.Int(67)==0&&Random.Int(2)==0) {
//            String 台词 = 英雄台词();
//            //            if (台词 != null) sprite.绿说(台词);
//            GLog.绿(heroClass.title()+":"+台词);
//        }

        sprite.remove(CharSprite.State.领域);

        if(黑桃印记.概率()>0&&nobuff(Charm.class))
            sprite.add(CharSprite.State.DARKENED);


        if(紫色心情.概率()>0&&算法.概率学(紫色心情.概率())){
            if(女人())
                Dungeon.level.dropRandomCell(new Dewdrop(),pos);
            if(男人())
                Dungeon.level.dropRandomCell(new LiquidMetal(),pos);
        }
        if(符文("时间就是金钱")) {
            Dungeon.gold(1);
            Dungeon.energy(1);
        }
        if(符文("叶绿体"))buff(Hunger.class).吃饭(2);
        if(subClass(HeroSubClass.真人)){
            for(int n: PathFinder.范围3){

                if(Actor.hasfindChar(pos+n)&&pos+n==pos+PathFinder.八卦开门){
                    PointF p = DungeonTilemap.raisedTileCenterToWorld(pos+n);
                    FloatingText.show(p.x, p.y, pos+n, "开门物品", CharSprite.警告橙);
                }
                if(Actor.hasfindChar(pos+n)&&pos+n==pos+PathFinder.八卦休门){
                    PointF p = DungeonTilemap.raisedTileCenterToWorld(pos+n);
                    FloatingText.show(p.x, p.y, pos+n, "休门冻结", CharSprite.警告橙);
                }
                if(Actor.hasfindChar(pos+n)&&pos+n==pos+PathFinder.八卦生门){
                    PointF p = DungeonTilemap.raisedTileCenterToWorld(pos+n);
                    FloatingText.show(p.x, p.y, pos+n, "生门回血", CharSprite.警告橙);
                }
                if(Actor.hasfindChar(pos+n)&&pos+n==pos+PathFinder.八卦伤门){
                    PointF p = DungeonTilemap.raisedTileCenterToWorld(pos+n);
                    FloatingText.show(p.x, p.y, pos+n, "伤门魔法", CharSprite.警告橙);
                }
                if(Actor.hasfindChar(pos+n)&&pos+n==pos+PathFinder.八卦杜门){
                    PointF p = DungeonTilemap.raisedTileCenterToWorld(pos+n);
                    FloatingText.show(p.x, p.y, pos+n, "杜门隐形", CharSprite.警告橙);
                }
                if(Actor.hasfindChar(pos+n)&&pos+n==pos+PathFinder.八卦景门){
                    PointF p = DungeonTilemap.raisedTileCenterToWorld(pos+n);
                    FloatingText.show(p.x, p.y, pos+n, "景门灵视", CharSprite.警告橙);
                }
                if(Actor.hasfindChar(pos+n)&&pos+n==pos+PathFinder.八卦死门){
                    PointF p = DungeonTilemap.raisedTileCenterToWorld(pos+n);
                    FloatingText.show(p.x, p.y, pos+n, "死门秒杀", CharSprite.警告橙);
                }
                if(Actor.hasfindChar(pos+n)&&pos+n==pos+PathFinder.八卦惊门){
                    PointF p = DungeonTilemap.raisedTileCenterToWorld(pos+n);
                    FloatingText.show(p.x, p.y, pos+n, "惊门恐惧", CharSprite.警告橙);
                }
            }
        }

        if (丢失纹理.概率() > 0
            && 算法.概率学(丢失纹理.概率())){
            for(int n: PathFinder.NEIGHBOURS8){
                //贴边时 pos+n 会越界（负数或超长），先过滤
                if (Dungeon.level.在陷阱(pos+n)||
                    Dungeon.level.在深渊(pos+n)){

                    Level.set(pos+n, Terrain.EMPTY);

                    GameScene.updateMap(pos+n);
                }
            }
        }

        if(算法.海克斯()&&nobuff(调试海克斯.class)){
            选择海克斯(SPDSettings.customSeed());
            Buff.affect(this,调试海克斯.class);
        }
        if(subClass(HeroSubClass.冰魄剑神)){
            int x=Math.round(5*(1+pointsInTalent(Talent.寒冰之境,0.25f)));
            GameScene.add(Blob.seed(pos,x,Freezing.class));
            if(职业精通())
                for (int n : PathFinder.NEIGHBOURS4)
                    if(Actor.findChar(pos+n)==null||!(Actor.findChar(pos+n) instanceof NPC))
                        GameScene.add(Blob.seed(pos+n,x, Freezing.class));
        }
        if(Dungeon.更改玩法(更改玩法.生化模式)){
            if(Dungeon.地牢时间==时间(9)){
                SPDSettings.music(true);
                SPDSettings.musicVol(10);
                Music.INSTANCE.enable(SPDSettings.music());
                Music.INSTANCE.volume(SPDSettings.musicVol()*SPDSettings.musicVol()/100f);


                Music.INSTANCE.play(Assets.Music.生化模式,false);
            }
            if(生化&&!Music.INSTANCE.isPlaying()){
                生化=false;
                for(Mob mob: Dungeon.level.mobs){
                    if(mob.paralysed<=0&&mob.state!=mob.HUNTING){
                        mob.beckon(pos);
                    }
                }
                Dungeon.level.playLevelMusic();//刷新
            }
        }


        if(在水中()&&hasbuff(Hunger.class)&&绿箭口香糖.不饿()>0)buff(Hunger.class).吃饭(绿箭口香糖.不饿());
        if(符文("还是躲在水里最自在")&&在水中()){
            回百分比血(0.02f);
            回百分比护甲(0.02f);
        }
        if(符文("过敏性鼻炎")&&算法.概率学(2)){
            strength+=0.02f;
            SPDSettings.震屏强度(4);
            PixelScene.shake( 3, 1 );
            Sample.INSTANCE.play(Assets.Sounds.ROCKS);
        }

        if (符文("隐形人"))算法.修复效果(()->{
            Buff.affect(this,Invisibility.class,2);
        });
        if (符文("暴雨")){
            if(在水中())
                Buff.affect(this,暴雨层.class).set(1);
            else if(hasbuff(暴雨层.class))Buff.affect(this,暴雨层.class).clearCount();
        }
        if (符文("自然即是治愈")&&在草丛())回百分比血(0.05f);
        if (符文("野火烧不尽")){
            for(int n: PathFinder.NEIGHBOURS8){
                if (!Dungeon.level.insideMap(pos+n)) continue;
                if (Dungeon.level.在余烬(pos+n))
                    Level.set(pos+n, Terrain.HIGH_GRASS);
                GameScene.updateMap(pos+n);
            }
        }
        if (符文("黑暗森林"))
            for(Mob m:getVisibleEnemies())
                if(m.alignment==Alignment.ENEMY){
                    m.damage(m.HT(0.03f));
                }


        if (符文("无形威胁")&&!visibleEnemy())
            Buff.affect(this,无形威胁.class);

        if (符文("最终祝福")&&lvl >= 最大等级)
            Buff.prolong(this, Bless.class, 1);


        if(在水中()&&符文("升级水:纯水")&&算法.概率学(1/10f))
            Dungeon.level.drop(new Dewdrop(), pos).sprite().drop();

        if(符文("DM-300的宠爱")&&(Dungeon.区域层数(1)||Dungeon.区域层数(2)))
            Buff.affect(this,Invulnerability.class,1);

        if(符文("神圣干预冷却")&&nobuff(神圣干预冷却.class)){
            Buff.prolong(this,Invulnerability.class,3);
            Buff.affect(this,神圣干预冷却.class,25/RingOfEnergy.artifactChargeMultiplier(this));
        }
        if(符文("任务:病毒")){
            damage(1,Dungeon.class);
            Buff.affect(this,任务病毒.class).set(1);
            if(buff(任务病毒.class).max()){
                属性成长+=0.05f;
                buff(任务病毒.class).clearCount();
            }
        }

        if(符文("回力OK标")&&visibleEnemy()&&nobuff(回力OK标冷却.class)){
            if(visibleEnemy(0)!=null){
                扔出(visibleEnemy(0).pos,new HeavyBoomerang(),()->{
                    if (Actor.hasfindChar(pos)&&Actor.findChar(pos).isAlive())
                        Actor.findChar(pos).damage(0.5f*max(),this);
                });
                Buff.affect(this,回力OK标冷却.class,10/RingOfEnergy.artifactChargeMultiplier(this));
            }
        }
        if(符文("摸不着头脑"))
            new Berry().collect();

        if(符文("没事就吃浆果")&&算法.概率学(1/150f))
            Buff.刷新(this,Invulnerability.class,1);

        if(符文("太阳神"))
            sprite.aura( 0xFFFF00, 11 );

        if(符文("粘咕的宠爱")&&在水中())回百分比血(0.02f);
        if(符文("装备黄金之心")&&Random.Int(0,1)==0)Dungeon.gold(1);
        if(符文("你肩上的恶魔")){
            if(visibleEnemy())
                damage(生命(0.05f));
            else
                damage(生命(0.005f));
        }

        if(符文("湿了")){
            if(
                    Dungeon.level.map[pos]==Terrain.EMPTY||
                    Dungeon.level.map[pos]==Terrain.EMPTY_DECO||
                    Dungeon.level.map[pos]==Terrain.EMBERS||
                    Dungeon.level.map[pos]==Terrain.EMPTY_SP||
                    Dungeon.level.map[pos]==Terrain.GRASS
            ){
                Level.set(pos,Terrain.WATER);
                GameScene.updateMap(pos);
            }
        }

        if(符文("费米悖论")){
            damage(生命(0.1f));
        }

        if(belongings.weapon instanceof 大肉棒 x){
            x.保鲜--;
            if(x.保鲜==0){
                belongings.weapon=null;
            }
        }
        if (Dungeon.地牢时间>=时间(19.5f)||Dungeon.地牢时间<=时间(4.5f)) {
            //            if(true){
            if(算法.概率学(1/450f)&&Dungeon.LimitedDrops.坠牢之星.count<45){
                Dungeon.LimitedDrops.坠牢之星.count++;
                Sample.INSTANCE.play(Assets.Sounds.坠星);

                Dungeon.level.dropRandomCell(new 坠牢之星(),8,pos);
            }
        }
        if(符文("红包")&&算法.概率学(1/240f))
            new 红包().collect();


        if(符文("三人")){
            int x=0;
            for(int i: PathFinder.NEIGHBOURS8){
                if(Actor.findChar(pos+i)!=null){
                    x++;
                }
            }
            if(x>=2)Buff.affect(this,Invisibility.class,2);
        }
        if(符文("当心小蛋糕")&&算法.概率学(3/100f))
            new 蛋糕().collect();

        if(符文("我不是人我只是个怪物")&&算法.概率学(1/9f)){
            new Flare(5,32).color(0xFF0000,true).show(sprite,2f);

            int count=0;
            Mob affected=null;
            for(Mob mob: Dungeon.level.mobs.toArray(new Mob[0])){
                if(mob.alignment!=Char.Alignment.ALLY&&Dungeon.level.heroFOV[mob.pos]){
                    Buff.affect(mob,Terror.class,Terror.DURATION).object=id();

                    if(mob.buff(Terror.class)!=null){
                        count++;
                        affected=mob;
                    }
                }
            }
        }
        if(符文("我还以为减速带呢")){
            for (int n : PathFinder.NEIGHBOURS8){
                Char c= Actor.findChar(pos+n);
                if(c!=null&&c.alignment == Alignment.ENEMY&&Dungeon.level.heroFOV[c.pos]){
                    if(speed()>=c.speed()*3||大小>=c.大小*1.5f)
                        Buff.affect(c, Grim.GrimTracker.class).maxChance = 100f;
                }
            }
        }
        if(符文("装备无终恨意")&&visibleEnemy()){
            sprite.领域(0x8800FF,2);

            if(nobuff(无终恨意冷却.class))
                for (int n : PathFinder.范围2){
                    Char c= Actor.findChar(pos+n);
                    if(c!=null&&c.alignment == Alignment.ENEMY&&Dungeon.level.heroFOV[c.pos]){
                        c.damage(HT(0.05f));
                        回百分比血(0.12f);
                    }
                }
            Buff.affect(this,无终恨意冷却.class,5/RingOfEnergy.weaponChargeMultiplier(this));
        }
        if(符文("量子计算")&&visibleEnemy()){
            sprite.领域(0x8800FF,2);

            if(nobuff(量子计算冷却.class))
                for (int n : PathFinder.范围7){
                    Char c= Actor.findChar(pos+n);
                    if(c!=null&&c.alignment == Alignment.ENEMY&&Dungeon.level.heroFOV[c.pos]){
                        float d=1.5f*max()+(c.distance(this)>3?c.HT(0.2f):0);
                        c.damage(d);
                        回血(d*0.5f);
                    }
                }
            Buff.affect(this,量子计算冷却.class,30/RingOfEnergy.weaponChargeMultiplier(this));
        }
        if(符文("恶魔耀光")){
            for (int n : PathFinder.范围5){
                Char c= Actor.findChar(pos+n);
                if(c!=null&&c.alignment == Alignment.ENEMY){
                    c.damage(HT(0.02f));
                }
            }
            回百分比血(0.01f);
        }
        if(符文("快炖")||符文("慢炖")||符文("高压锅")){
            if(符文("快炖"))
                damage(生命(0.01f));

            if(符文("高压锅"))
                for (int n : PathFinder.NEIGHBOURS8){

                    Char c= Actor.findChar(pos+n);
                    if(c!=null&&c.alignment == Alignment.ENEMY&&Dungeon.level.heroFOV[c.pos]){
                        高压锅 buff = Buff.affect(c,高压锅.class);
                        //add(Buff)==false 的 boss 会让施加返回游离实例，避免对 null 读 count
                        if(buff == null) continue;
                        buff.set(1);
                        c.damage(HT(0.01f)*buff.count);
                    }
                }

            if(符文("快炖")||符文("慢炖"))
                for (int n : PathFinder.范围2){

                    Char c= Actor.findChar(pos+n);
                    if(c!=null&&c.alignment == Alignment.ENEMY&&Dungeon.level.heroFOV[c.pos]){
                        if(符文("快炖")){
                            快炖 layer = Buff.affect(c,快炖.class);
                            //add(Buff)==false 的 boss 会让施加返回游离实例，避免对 null 读 count
                            if(layer != null){
                                layer.set(1);
                                c.damage(HT(0.01f)*layer.count);
                            }
                        }
                        if(符文("慢炖")){
                            慢炖 layer = Buff.affect(c,慢炖.class);
                            if(layer != null){
                                layer.set(1);
                                c.damage(HT(0.005f)*layer.count);
                            }
                        }
                    }
                }
        }

        if(符文("草丛伦")&&在草丛())
            Buff.prolong(this,Invisibility.class,1);

        if (subClass == HeroSubClass.苦行者) {
            Buff.affect(this, Momentum.class).gainStack();
        }
        if (subClass == HeroSubClass.时间刺客&&nobuff(Swiftthistle.TimeBubble.class)) {
            Buff.affect(this, 时间能力.class).gainStack();
        }
        if (subClass == HeroSubClass.多面手) {
            Buff.affect(this, 多面手施法.class).gainStack();
        }
        if(visibleEnemies()>0){
            for(Mob m:getVisibleEnemies()){
                if (m.alignment == Alignment.ENEMY && m.nobuff(Invisibility.class)) {
                    //没隐形不是宝箱怪且宝箱怪打开了
                    if (!(m instanceof Mimic mimic) || mimic.state == mimic.PASSIVE) {
                        Buff.affect(m, 被发现.class, 1);
                    }
                }
            }
        }
        蛇皮走位=Math.min(100,蛇皮走位+2);


        if(++变脸>=3){
            变脸=0;
            sprite.hideEmo();
        }

        if(英精英雄==5)英精英雄成长+=0.01f/4f/8;

        if(heroClass(HeroClass.机器)&&在水中()){
            sprite.centerEmitter().burst(SparkParticle.FACTORY);
            sprite.flash();

            float x=-0.1f+pointsInTalent(Talent.防雨钢皮,0.15f);
            if(x>0)
                回血(x);
            else if(x<0)
                damage(-x,元素类型.水元素.class);
        }
        if(在水中()&&符文("水到渠成"))回血(HT(0.01f));
        if(符文("装备:狂徒铠甲")&&nobuff(连杀状态.class))回百分比血(0.03f);

        if(在水中()&&!Dungeon.bossLevel()&&Dungeon.branch==0){
            ArrayList<Item> bonus=镜钓之戒.tryForBonusDrop(this,
                                                           镜钓之戒.累计(this));
            if(bonus!=null&&Dungeon.level!=null&&!bonus.isEmpty()){
                for(Item b: bonus)
                    Dungeon.level.dropRandomCell(b,pos);

                Sample.INSTANCE.play(Assets.Sounds.钓鱼);

                if(sprite!=null)
                    镜钓之戒.showFlareForBonusDrop(sprite);
            }
        }
        if(在草丛()&&!Dungeon.bossLevel()&&Dungeon.branch==0){
            ArrayList<Item> bonus=丛林之戒.tryForBonusDrop(this,
                                                           丛林之戒.累计(this));
            if(bonus!=null&&Dungeon.level!=null&&!bonus.isEmpty()){
                for(Item b: bonus)
                    Dungeon.level.dropRandomCell(b,pos);

                int ofs = PathFinder.NEIGHBOURS8[Random.Int(8)];
                //                Dungeon.level.dropRandomCell(new 地牢浆果(),pos);
                //相邻存的是偏移量，必须加 pos；贴边时跳过，避免越界
                if(
                        Dungeon.level.map[pos + ofs] == Terrain.EMPTY||
                        Dungeon.level.map[pos + ofs] == Terrain.EMPTY_SP||
                        Dungeon.level.map[pos + ofs] == Terrain.WATER||
                        Dungeon.level.map[pos + ofs] == Terrain.GRASS||
                        Dungeon.level.map[pos + ofs] == Terrain.FURROWED_GRASS
                ){
                    Level.set(pos+ofs,Terrain.HIGH_GRASS);
                    GameScene.updateMap(pos+ofs);
                }


                Sample.INSTANCE.play(Assets.Sounds.拾荒);

                if(sprite!=null)
                    丛林之戒.showFlareForBonusDrop(sprite);
            }
        }

        if(在门上()&&!Dungeon.bossLevel()&&Dungeon.branch==0){
            ArrayList<Item> bonus=门神之戒.tryForBonusDrop(this,
                                                           门神之戒.累计(this));
            if(bonus!=null&&Dungeon.level!=null&&!bonus.isEmpty()){
                for(Item b: bonus)
                    Dungeon.level.dropRandomCell(b,pos);

                Dungeon.level.dropRandomCell(new Gold(),pos);

                Sample.INSTANCE.play(Assets.Sounds.GOLD);

                if(sprite!=null)
                    门神之戒.showFlareForBonusDrop(sprite);
            }
        }




        if(hasbuff(ElixirOfFeatherFall.FeatherBuff.class))
            for (int n : PathFinder.NEIGHBOURS8){
                if(nobuff(Levitation.class)||(hasbuff(Levitation.class)&&buff(Levitation.class).cooldown()<=2.5f)){
                    if(Dungeon.level.pit[pos+n]||
                       Dungeon.level.map[pos+n]==Terrain.CHASM||
                       Dungeon.level.map[pos+n]==Terrain.TRAP){
                        Buff.prolong(this,Levitation.class,5);
                    }
                }
            }
        if(subClass(HeroSubClass.猫头鹰)
           ||种族天赋.equals("巨灵"))flying=true;

        //        if (在草丛()&&天赋(Talent.自然丰收)) {
        //            Buff.施加(this, Hunger.class).吃饭(天赋点数(Talent.自然丰收, 0.37f));
        //        }

        if(SPDSettings.装备武器()){
            Heap heap = Dungeon.level.heaps.get(pos);
            if (heap != null && heap.type == Type.HEAP){
                Item item=heap.peek();
                if(belongings.weapon==null&&item instanceof Weapon w&&w.strength()<=strength()){
                    if(!w.cursed){
                        GameScene.pickUp(w,pos);
                        heap.pickUp();

                        Sample.INSTANCE.play(Assets.Sounds.ITEM);
                        w.doEquip(this);
                        Dungeon.quickslot.alphaItem(w,false);
                        w.updateQuickslot();
                    }
                }
            }
        }


        //背包鉴定加快
        //        for (Item item : belongings) {
        //            float x=Talent.鉴定速度(this,item);
        //            if (item instanceof Armor a) {
        //                a.usesLeftToID -= x;
        //                a.availableUsesToID -= x;
        //            }
        //            if (item instanceof Wand a) {
        //                a.usesLeftToID -= x;
        //                a.availableUsesToID -= x;
        //            }
        //            if (item instanceof Weapon a) {
        //                a.usesLeftToID -= x;
        //                a.availableUsesToID -= x;
        //            }
        //        }



        if(nobuff(战斗状态.class))
            护甲(护甲恢复());

        更新数据();
    }

    @Override
    public boolean act(){

        if(hasbuff(开局属性更新.class)){
            更新数据();

            if(Dungeon.更改玩法(更改玩法.简单模式)||Dungeon.更改玩法(更改玩法.塔防地牢)) 护甲= 0;
            
            Game.runOnRenderThread(()->
                                           GameScene.show(new 新手引导("如果你是第一次玩",
                                                                       "玩过破碎像素地牢，那就当这个是新游戏，很多机制都不太一样。并且这个游戏更适合非高手。","确定"){
                                                              @Override
                                                              protected void onSelect(int index){
                                                                  if(index==0){

                                                                      新手引导.显示("重要机制:护甲和防具",
                                                                                    "你身上穿的是防具，左上角蓝条是护甲值，相当于物理护盾。",
                                                                                    ()->新手引导.显示("拾取开箱挖矿等",
                                                                                                      "设置默认是开启自动拾取的，双击搜索可以在搜索范围内拾取、开箱、开锁、挖矿。",()->新手引导.显示("属性",
        "左上角英雄面板有不懂的，点击文本就可以弹出文本注解。",
        ()->新手引导.显示("其他问题",
                          "还有问题，右上角第1个图标，探险手册里面有备注，房间解密、怪物克制、炼金配方、地牢探索指南。",
                          ()->新手引导.显示("显示设置",
                                            "顾名思义就是跟显示有关的，开关就是开关，托条就是可以拖动的条。\n" +
                                            "这些设置你都可以看看，好用的功能别玩了几个月都不知道看设置找一下。",
                                            ()->新手引导.显示("游戏设置",
                                                              "游戏设置同理，就是可以调整游戏里面的各种设置。\n" +
                                                              "这些设置你都可以看看，好用的功能别玩了几个月都不知道看设置找一下。",
                                                              ()->新手引导.显示("引导结束",
                                                                                "好了，你可以去设置关闭新手引导。\n" +
                                                                                "右上角第2个图标->从上往下第1个设置->最下面的第二个手柄图标->第1个所有开关->简单开关/第一个新手引导",
                                                                                                                                                                                                                                                                        null)))))));
                                                                  }
                                                              }
                                                          }

                                                         ));

            if(算法.isDebug())
                earnExp( hero.升级所需()*(算法.isDebug()?200:1), getClass() );


            if(nobuff(调试物品.class)&&!SPDSettings.customSeed().replaceAll("调试","").isEmpty()){
                Item 生成物=算法.物品();
                if(生成物!=null){
                    生成物.collect();
                    GLog.黄("调试生成:"+生成物.name());
                }else{
                    GLog.红("调试物品未识别:"+SPDSettings.customSeed().replaceAll("调试", ""));
                }
                Buff.affect(this,调试物品.class);
            }
            if(算法.彩蛋("解锁全部英雄")){
                Badges.validateMageUnlock();
                Badges.displayBadge(Badges.Badge.解锁盗贼);
                Badges.displayBadge(Badges.Badge.UNLOCK_HUNTRESS);
                Badges.displayBadge(Badges.Badge.UNLOCK_DUELIST);
                Badges.validateClericUnlock();
                Badges.解锁巫女();
                Badges.displayBadge(Badges.Badge.解锁重武);
                Badges.解锁镜魔();
                Badges.解锁道士();
                Badges.解锁行僧();
                Badges.解锁近卫();
                Badges.解锁兽灵();
                Badges.解锁机器();
                Badges.解锁女忍();
                Badges.解锁戒老();
                Badges.解锁逐姝();
                Badges.解锁狼卜();
                Badges.解锁学士();
                Badges.解锁灵猫();
                Badges.解锁鼠弟();
                Badges.解锁凌云();
                Badges.解锁血鬼();
            }

            回满血();
            回满护甲();

            if(Dungeon.更改玩法(更改玩法.规则怪谈)){
                buff(Hunger.class).真吃饭(-600);
            }
            Buff.detach(this,开局属性更新.class);
        }

        if(SPDSettings.自动拾取()){
            Heap heap = Dungeon.level.heaps.get(pos);
            if (heap != null && heap.type == Type.HEAP) {
                //                Buff.施加(this, Hunger.class).吃饭(TIME_TO_SEARCH - HUNGER_FOR_SEARCH);
                Item item = heap.peek();
                if(!物品能自动拾取(item)){

                }else{
                    if(item.doPickUp(this)){

                        boolean important=item.isIdentified()&&(item instanceof Scroll||item instanceof Potion);
                        if(important){
                            GLog.绿(Messages.capitalize(Messages.get(this,"you_now_have",item.name())));
                        }else{
                            GLog.白(Messages.capitalize(Messages.get(this,"you_now_have",item.name())));
                        }
                        if(hasbuff(Hunger.class))
                            buff(Hunger.class).吃饭(attackDelay());

                        heap.pickUp();

                        //                    水袋 flask = belongings.getItem(水袋.class);
                        //                    if (item instanceof Dewdrop&&flask != null && !flask.isFull()){
                        //                        flask.collectDew((Dewdrop)item);
                        //                    }
                    }else{
                        heap.sprite().drop();
                    }
                }
            }
        }



        //calls to dungeon.observe will also update hero's local FOV.
        fieldOfView = Dungeon.level.heroFOV;

        if (!ready) {
            //do a full observe (including fog update) if not resting.
            if (!resting || buff(MindVision.class) != null || buff(Awareness.class) != null) {
                Dungeon.observe();
            } else {
                //otherwise just directly re-calculate FOV
                Dungeon.level.updateFieldOfView(this, fieldOfView);
            }
        }

        checkVisibleMobs();
        BuffIndicator.refreshHero();
        BuffIndicator.refreshBoss();

        if (paralysed > 0) {

            curAction = null;

            spendAndNext(TICK);
            return false;
        }

        boolean actResult;
        if (curAction == null) {

            if (resting) {

                if(Dungeon.更改玩法(更改玩法.塔防地牢))
                spend(TIME_TO_REST*SPDSettings.休息速度());//spendConstant
                else spendConstant(TIME_TO_REST*SPDSettings.休息速度());//spendConstant

                next();
            } else {
                ready();
            }

            //if we just loaded into a level and have a search buff, make sure to process them
            if (Actor.now() == 0) {
                if (buff(Foresight.class) != null) {
                    search(false);
                } else if (buff(TalismanOfForesight.Foresight.class) != null) {
                    buff(TalismanOfForesight.Foresight.class).checkAwareness();
                }
            }

            actResult = false;

        } else {

            resting = false;

            ready = false;

            if(Dungeon.更改玩法(更改玩法.塔防地牢))
                if(hasbuff(塔防波次.class))
                if(!buff(塔防波次.class).能切换楼层){
                    //Interact动作没有dst（默认0），用被点击角色的位置
                    int 放置位置= curAction.dst;
                    if (塔防阵法.塔防放置(放置位置)){
                        if(curAction instanceof HeroAction.Interact hi&&hi.ch!=null)
                            放置位置= hi.ch.pos;
                        塔防波次.结晶(放置位置);
                    }else
                        GLog.橙("不是放置阵法的绝佳地！");
                }

            if (curAction instanceof HeroAction.Move) {

                actResult = actMove((HeroAction.Move) curAction);

            } else if (curAction instanceof HeroAction.Interact) {
                actResult = actInteract((HeroAction.Interact) curAction);

            } else if (curAction instanceof HeroAction.Buy) {
                actResult = actBuy((HeroAction.Buy) curAction);

            } else if (curAction instanceof HeroAction.PickUp) {
                actResult = actPickUp((HeroAction.PickUp) curAction);

            } else if (curAction instanceof HeroAction.OpenChest) {
                actResult = actOpenChest((HeroAction.OpenChest) curAction);

            } else if (curAction instanceof HeroAction.Unlock) {
                actResult = actUnlock((HeroAction.Unlock) curAction);

            } else if (curAction instanceof HeroAction.Mine) {
                actResult = actMine((HeroAction.Mine) curAction);

            } else if (curAction instanceof HeroAction.LvlTransition) {
                actResult = actTransition((HeroAction.LvlTransition) curAction);

            } else if (curAction instanceof HeroAction.Attack) {
                actResult = actAttack((HeroAction.Attack) curAction);

            } else if (curAction instanceof HeroAction.Alchemy) {
                actResult = actAlchemy((HeroAction.Alchemy) curAction);

            } else {
                actResult = false;
            }
        }


        return actResult;
    }
    @Override
    public float 护甲恢复(){

        float 护甲恢复=1;

        if(Dungeon.更改玩法(更改玩法.简单模式)||Dungeon.更改玩法(更改玩法.塔防地牢)) return 0;
        if(符文("护甲是生命"))
            护甲恢复+=buff(Regeneration.class).再生生命()*2;

        if(subClass(HeroSubClass.皇室卫兵))
            护甲恢复*=5+(职业精通()?4:0);
        if(符文("恢复恢复"))护甲恢复*=3.5f;

        return 1/30f*护甲恢复;
    }
    public void busy() {
        ready = false;
    }

    //公开：Actor.process异常兜底需要在英雄回合被打断时强制恢复就绪，否则永久卡回合
    public void ready() {
        if (sprite.looping()) sprite.idle();
        curAction = null;
        damageInterrupt = true;
        waitOrPickup = false;
        ready = true;
        canSelfTrample = true;

        AttackIndicator.updateState();

        GameScene.ready();

        //check statistics to see if vault warned?
        //or just used shared prefs?
        if (Dungeon.level instanceof VaultLevel
            && HP < HT*0.334f
            && !Statistics.vaultInjureWarned
            && SPDSettings.vaultInjureWarns() < 3){
            SPDSettings.vaultInjureWarns(SPDSettings.vaultInjureWarns()+1);
            Statistics.vaultInjureWarned = true;
            ShatteredPixelDungeon.runOnRenderThread(new Callback(){
                @Override
                public void call(){
                    String text=Messages.get(EscapeCrystal.class,"injure_warning_1");

                }
            });
        }
    }
    public void interrupt() {
        if (isAlive() && curAction != null &&
                ((curAction instanceof HeroAction.Move && curAction.dst != pos) ||
                        (curAction instanceof HeroAction.LvlTransition))) {
            lastAction = curAction;
        }
        curAction = null;
        GameScene.resetKeyHold();
        resting = false;
    }

    public void resume() {
        curAction = lastAction;
        lastAction = null;
        damageInterrupt = false;
        next();
    }

    private boolean canSelfTrample = false;

    public boolean canSelfTrample() {
        return canSelfTrample && !rooted && !flying &&
                //standing in high grass
                (Dungeon.level.map[pos] == Terrain.HIGH_GRASS ||
                        //standing in furrowed grass and not huntress
                        (heroClass != HeroClass.HUNTRESS && Dungeon.level.map[pos] == Terrain.FURROWED_GRASS) ||
                        //standing on a plant
                        Dungeon.level.plants.get(pos) != null);
    }

	//region 行为动作
	private boolean actMove(HeroAction.Move action) {
//        if (Dungeon.level.map[action.dst] == Terrain.REGION_DECO||Dungeon.level.map[action.dst] == Terrain.REGION_DECO_ALT) {//木桶
//            Splash.at(action.dst, 0x555555, 5);
//            Sample.INSTANCE.play(Assets.Sounds.挖矿, 0.6f);
//            Level.set(action.dst, Terrain.EMPTY);
//            GameScene.updateMap(action.dst);
//        }

        if(action.dst!=-1)
            GameScene.examineCellinfo(action.dst);
            游戏日志.记录点击("移动",GameScene.examineCell);//Terrain.名(Dungeon.level.map[action.dst])
        if (getCloser(action.dst)) {
            canSelfTrample = false;
            return true;

            //Hero moves in place if there is grass to trample
        } else if (pos == action.dst && canSelfTrample()) {
            canSelfTrample = false;
            Dungeon.level.pressCell(pos);
            spendAndNext(1/speed());
            return false;
        } else {
            ready();
            return false;
        }
    }

    private boolean actInteract(HeroAction.Interact action) {

        Char ch = action.ch;

        游戏日志.记录行为("交互",ch.getClass().getSimpleName());

        if (ch.isAlive() && ch.canInteract(this)) {

            ready();
            sprite.turnTo(pos, ch.pos);
            return ch.interact(this);

        } else {
            if ((fieldOfView[ch.pos] || Char.hasProp(ch, Property.OBJECT)) && getCloser( ch.pos )) {

                return true;

            } else {
                ready();
                return false;
            }

        }
    }

    private boolean actBuy(HeroAction.Buy action) {
        int dst = action.dst;
        if (pos == dst) {

            ready();

            Heap heap = Dungeon.level.heaps.get(dst);
            if (heap != null && heap.type == Type.FOR_SALE && heap.size() == 1) {
                Game.runOnRenderThread(new Callback() {
                    @Override
                    public void call() {
                        GameScene.show(new WndTradeItem(heap));
                    }
                });
            }

            return false;

        } else if (getCloser(dst)) {

            return true;

        } else {
            ready();
            return false;
        }
    }

    private boolean actAlchemy(HeroAction.Alchemy action) {
        int dst = action.dst;
        if (Dungeon.level.distance(dst,pos)<=1) {

            ready();
            //允许炼金
            AlchemyScene.clearToolkit();
            ShatteredPixelDungeon.switchScene(AlchemyScene.class);
            return false;

        } else if (getCloser(dst)) {

            return true;

        } else {
            ready();
            return false;
        }
    }

    //USED TO KEEP TRACK IF THE WAIT/PICKUP ACTION WAS USED
    // SO THAT THE HERO SPENDS A TURN EVEN IF THE FAIL TO PICK UP AN ITEM
    public boolean waitOrPickup = false;

    private boolean actPickUp(HeroAction.PickUp action) {
        int dst = action.dst;
        if (pos == dst) {

            Heap heap = Dungeon.level.heaps.get(pos);
            if (heap != null){
                Item item=heap.peek();
                if(SPDSettings.自动拾取()&&物品能自动拾取(item)){

                    ready();
                    return false;
                }else{

                if(item.doPickUp(this)){
                    heap.pickUp();

                    if(item instanceof DarkGold){
                        DarkGold existing=belongings.getItem(DarkGold.class);
                        if(existing!=null){
                            GLog.绿(Messages.get(DarkGold.class,"you_now_have",existing.quantity()));
                        }
                    }else if(item instanceof DwarfToken){
                        DwarfToken existing=belongings.getItem(DwarfToken.class);
                        if(existing!=null){
                            GLog.绿(Messages.get(DwarfToken.class,"you_now_have",existing.quantity()));
                        }
                    }else if(item instanceof TengusMask){
                        GLog2.黄("使用天狗面具来转职！");
                        GLog.绿(Messages.get(this,"you_now_have",item.name()));

                    }else{

                        boolean important=item.isIdentified()&&(item instanceof Scroll||item instanceof Potion);

                        if(important){
                            GLog.绿(Messages.capitalize(Messages.get(this,"you_now_have",item.name())));
                        }else{
                            GLog.白(Messages.capitalize(Messages.get(this,"you_now_have",item.name())));
                        }

                    }

                    curAction=null;
                }else{

                    if(waitOrPickup){
                        spendAndNextConstant(attackDelay());
                        //                        spendAndNextConstant(TIME_TO_REST);
                    }

                    //allow the hero to move between levels even if they can't collect the item
                    if(Dungeon.level.getTransition(pos)!=null){
                        throwItems();
                    }else{
                        heap.sprite().drop();
                    }

                    GLog.newLine();
                    GLog.红(Messages.capitalize(Messages.get(this,"you_cant_have",item.name())));


                    ready();
                }
            }
            } else {
                ready();
            }

            return false;

        } else if (getCloser(dst)) {

            return true;

        } else {
            ready();
            return false;
        }
    }

    private boolean 物品能自动拾取(Item item){
        boolean ok=false;
        if (belongings.contains(item)){
            ok=true;
        }
        if (item instanceof 用品||
            item instanceof 弹药
        ){
            ok=true;
        }
        if (item instanceof Plant.Seed||
            item instanceof Runestone||

            item instanceof Scroll||
            item instanceof Potion||

            item instanceof Bomb||
            item instanceof Food)
            ok=true;

        if(item instanceof Key||
           item instanceof TimekeepersHourglass.sandBag||
           item instanceof DriedRose.Petal||
           item instanceof EnergyCrystal||
           item instanceof Gold||
           item instanceof 坠牢之星||
           item instanceof Stylus||
           item instanceof Guidebook
        )
            ok=true;

        if(item instanceof Dewdrop&&!满血())
            ok=true;

        if(item.丢过) ok=false;
        return ok;
    }

    private boolean actOpenChest(HeroAction.OpenChest action) {
        int dst = action.dst;
        if (Dungeon.level.adjacent(pos,dst)||pos==dst) {
            path = null;

            Heap heap = Dungeon.level.heaps.get(dst);
            if (heap != null && (heap.type != Type.HEAP && heap.type != Type.FOR_SALE)) {

                boolean noKey = false;
                if (heap.type == Type.LOCKED_CHEST){
                    noKey = Dungeon.branch != 0 || Notes.keyCount(new GoldenKey(Dungeon.depth)) < 1;
                } else if (heap.type == Type.CRYSTAL_CHEST){
                    noKey = Dungeon.branch != 0 || Notes.keyCount(new CrystalKey(Dungeon.depth)) < 1;
                }

                if (noKey){

                    GLog.橙(Messages.get(this,"locked_chest"));
                    ready();
                    return false;

                }

                switch (heap.type) {
                    case TOMB:
                        Sample.INSTANCE.play(Assets.Sounds.TOMB);
                        PixelScene.shake(1, 0.5f);
                        break;
                    case SKELETON:
                    case REMAINS:
                        break;
                    default:
                        Sample.INSTANCE.play(Assets.Sounds.UNLOCK);
                }

                sprite.operate(dst);

            } else {
                ready();
            }

            return false;

        } else if (getCloser(dst)) {

            return true;

        } else {
            ready();
            return false;
        }
    }

    private boolean actUnlock(HeroAction.Unlock action) {
        int doorCell = action.dst;
        if (Dungeon.level.adjacent(pos,doorCell)) {
            path = null;

            boolean hasKey = false;
            int door = Dungeon.level.map[doorCell];

            if (Dungeon.branch != 0) {

                //keys currently do not apply to sub-floors
                hasKey = false;

            } else if (door == Terrain.LOCKED_DOOR
                    && Notes.keyCount(new IronKey(Dungeon.depth)) > 0) {

                hasKey = true;
            } else if (door == Terrain.HERO_LKD_DR){
                
                if (belongings.getItem(骷髅钥匙.class) != null
                    && !belongings.getItem(骷髅钥匙.class).cursed){
                    GLog.白(Messages.get(骷髅钥匙.class,"locked_with_key"));
                    ready();
                    return false;
                } else {
                    hasKey = true;
                }
            } else if (door == Terrain.CRYSTAL_DOOR
                    && Notes.keyCount(new CrystalKey(Dungeon.depth)) > 0) {

                hasKey = true;

            } else if (door == Terrain.LOCKED_EXIT
                    &&Notes.keyCount(new SkeletonKey(Dungeon.depth))>0) {

                hasKey = true;

            }

            if (hasKey) {

                sprite.operate(doorCell);

                Sample.INSTANCE.play(Assets.Sounds.UNLOCK);

            } else {
                GLog.橙(Messages.get(this,"locked_door"));
                ready();
            }

            return false;

        } else if (getCloser(doorCell)) {

            return true;

        } else {
            ready();
            return false;
        }
    }

    private boolean actMine(HeroAction.Mine action) {
        if (Dungeon.level.adjacent(pos,action.dst)) {
            path = null;
            if (Dungeon.level.可挖矿(action.dst) && Dungeon.level.insideMap(action.dst)) {
                sprite.attack(action.dst, new Callback() {
                    @Override
                    public void call() {

                        挖矿处理(action.dst);
                    }
                });
            } else {
                ready();
            }
            return false;
        } else if (getCloser(action.dst)) {

            return true;

        } else {
            ready();
            return false;
        }
    }

    private void 挖矿处理(int dst){
        挖矿处理(dst,true);
    }

    private void transformMinedTile(int dst) {
        if (Dungeon.branch == 1) {
            Level.set(dst, 算法.概率学(1/4f) ? Terrain.EMPTY_DECO : Terrain.EMPTY);
        } else {
            if (算法.概率学(1/8f)) {
                Level.set(dst, Terrain.CHASM);
            } else if (算法.概率学(1/4f)) {
                Level.set(dst, Terrain.EMPTY_DECO);
            } else {
                Level.set(dst, Terrain.EMPTY);
            }
        }
    }
    private boolean 挖矿处理(int dst,boolean 单挖){
        boolean crystalAdjacent = false;
        for (int i : PathFinder.NEIGHBOURS8) {
            if (Dungeon.level.map[dst+i]==Terrain.MINE_CRYSTAL) {
                crystalAdjacent = true;
                break;
            }
        }


        if (Dungeon.区域() == 3) {
            int t = Dungeon.level.map[dst];
            if (t == Terrain.WALL_DECO) {
                // ----- 秘银/暗金拾取（仅 WALL_DECO）-----
                Item gold = (Dungeon.branch == 1) ? new DarkGold() : new 秘银();
                if (gold.doPickUp(Dungeon.hero)) {
                    Item existing = belongings.getItem(秘银.class);

                    if(Dungeon.branch == 1)existing = belongings.getItem(DarkGold.class);

                    if (existing != null) {
                        GLog.绿(Messages.get(Dungeon.branch == 1 ? DarkGold.class : 秘银.class,
                                             "you_now_have", existing.quantity()));
                    }
                    spend(-Actor.TICK); // 拾取不消耗回合
                } else {
                    Dungeon.level.drop(gold, pos).sprite().drop();
                }
                PixelScene.shake(0.5f, 0.5f);
                CellEmitter.center(dst).burst(Speck.factory(Speck.STAR), 7);
                Sample.INSTANCE.play(Assets.Sounds.挖爆);
                破坏物体++;
                transformMinedTile(dst);
                crystalAdjacent = false;

            } else if (t == Terrain.MINE_CRYSTAL) {
                Splash.at(dst, 0xFFFFFF, 5);
                Sample.INSTANCE.play(Assets.Sounds.水晶碎, 1, Random.Float(0.75f, 1.25f));
                transformMinedTile(dst);

            } else if (t == Terrain.MINE_BOULDER) {
                Splash.at(dst, 0x555555, 5);
                Sample.INSTANCE.play(Assets.Sounds.挖矿, 0.6f);
                transformMinedTile(dst);
            }else if (t == Terrain.WALL) {
                PixelScene.shake(0.5f, 0.5f);
                CellEmitter.get(dst).burst(Speck.factory(Speck.ROCK), 2);
                Sample.INSTANCE.play(Assets.Sounds.挖矿);
                破坏物体++;
                transformMinedTile(dst);
            }

        } else {
            int t = Dungeon.level.map[dst];
            if (t == Terrain.WALL_DECO || t == Terrain.WALL) {
                PixelScene.shake(0.5f, 0.5f);
                CellEmitter.get(dst).burst(Speck.factory(Speck.ROCK), 2);
                Sample.INSTANCE.play(Assets.Sounds.挖矿);
                破坏物体++;
                transformMinedTile(dst);
            }
        }

        for (int i : PathFinder.NEIGHBOURS9) {
            Dungeon.level.discoverable[dst+i] = true;
        }
        for (int i : PathFinder.NEIGHBOURS9) {
            GameScene.updateMap(dst+i);
        }

        final boolean[] 挖了={false};

        if (crystalAdjacent) {
            sprite.parent.add(new Delayer(0.2f) {
                @Override
                protected void onComplete() {
                    boolean broke = false;
                    for (int i : PathFinder.NEIGHBOURS8) {
                        if (Dungeon.level.map[dst+i]==Terrain.MINE_CRYSTAL) {
                            Splash.at(dst+i,0xFFFFFF,5);
                            if(Dungeon.branch==1){
                                if(算法.概率学(1/4f))
                                    Level.set(dst+i,Terrain.EMPTY_DECO);
                                else
                                    Level.set(dst+i,Terrain.EMPTY);
                            }
                            else{
                                if(算法.概率学(1/8f))
                                    Level.set(dst+i,Terrain.CHASM);
                                else if(算法.概率学(1/4f))
                                    Level.set(dst+i,Terrain.EMPTY_DECO);
                                else
                                    Level.set(dst+i,Terrain.EMPTY);
                            }
                            broke = true;
                        }
                    }
                    if (broke) {
                        Sample.INSTANCE.play(Assets.Sounds.水晶碎, 1, Random.Float(0.75f, 1.25f));
                    }

                    for (int i : PathFinder.NEIGHBOURS9) {
                        GameScene.updateMap(dst+i);
                    }
                    挖了[0]=true;
                    if(单挖)
                    spendAndNext(TICK);
                    ready();
                }
            });
        } else {
            挖了[0]=true;
            if(单挖)
            spendAndNext(TICK);
            ready();

        }

        Dungeon.observe();
        return 挖了[0];
    }

    private boolean actTransition(HeroAction.LvlTransition action) {
        int stairs = action.dst;
        LevelTransition transition = Dungeon.level.getTransition(stairs);
        if (rooted) {
            PixelScene.shake(1, 1f);
            ready();
            return false;

        } else if (!Dungeon.level.locked && transition != null && transition.inside(pos)) {

            if (Dungeon.level.activateTransition(this, transition)) {
                curAction = null;
            } else {
                ready();
            }

            return false;

        } else if (getCloser(stairs)) {

            return true;

        } else {
            ready();
            return false;
        }
    }

    private boolean actAttack(HeroAction.Attack action) {

        attackTarget = action.target;

        if (isCharmedBy(attackTarget)) {
            GLog.橙(Messages.get(Charm.class,"cant_attack"));
            ready();
            return false;
        }

        if (attackTarget.isAlive() && canAttack(attackTarget)) {

            //攻击动作
            //attack target cleared on onAttackComplete
            sprite.attack(attackTarget.pos);

            return false;

        } else {

            if (fieldOfView[attackTarget.pos] && getCloser(attackTarget.pos)) {

                attackTarget = null;
                return true;

            } else {
                ready();
                attackTarget = null;
                return false;
            }

        }
    }
	//endregion

    public Char attackTarget() {
        return attackTarget;
    }

    public void rest(boolean fullRest) {
        if(符文("冥想")){
            Buff.affect(this,冥想.class,4);
        spendAndNextConstant(TIME_TO_REST*4);
        回已损失血(0.25f);
        }
        else
        spendAndNextConstant(TIME_TO_REST);

        Talent.休息时(this,pos);
        if (!fullRest) {
            if (sprite != null) {
                sprite.showStatus(CharSprite.默认白,Messages.get(this,"wait"));
            }
        }
        resting = fullRest;
    }
    public int 惊醒距离(){
        int x =4;
        if(Dungeon.更改玩法(更改玩法.枪支弹药)){
            x=视野范围();
        }
		x+=阴阳猫袜.惊醒();
        x-=pointsInTalent(Talent.悄然静步);
        x+=狂妄皇冠.增加();
        return Math.max(1,x);
    }
    @Override
    public void 扔出(int to,Item item,Callback c){
        super.扔出(to,item,c);
    }

	//region 物理攻击

    //region 攻击动作
    public boolean shoot(Char enemy, Item wep) {

        attackTarget = enemy;
        boolean wasEnemy = enemy.alignment == Alignment.ENEMY
                           || (enemy instanceof Mimic && enemy.alignment == Alignment.NEUTRAL);

        //temporarily set the hero's weapon to the missile weapon being used
        //TODO improve this!
        belongings.thrown= wep;
        boolean hit = attack(enemy,0,
                             wep.扔出伤害时(this,enemy,
                        英雄伤害(wep.最小扔出伤害(),
                                  wep.最大扔出伤害())),
                             wep.adjacentAccFactor(this,enemy));
        Invisibility.notimedispel();
        belongings.thrown= null;

        if (hit&& subClass == HeroSubClass.角斗士&&wasEnemy) {
            Buff.affect(this, Combo.class).hit(enemy);
        }

        //        if (hit && heroClass(HeroClass.DUELIST) && wasEnemy) {
        //            Buff.施加(this, 双剑.ComboStrikeTracker.class).addHit();
        //        }

        attackTarget = null;
        return hit;
    }

    public void 做攻击和动画(Char enemy,float dmgMulti,float dmgBonus,float accMulti){
        sprite.attack(enemy.pos, new Callback() {
            @Override
            public void call() {
                AttackIndicator.target(enemy);
                if (attack(enemy,dmgMulti,dmgBonus,accMulti)) {
                    Sample.INSTANCE.play(Assets.Sounds.HIT);
                }
                Invisibility.notimedispel();
                spendAndNext(attackDelay());
            }
        });
    }
    public void 做攻击和动画(Char enemy,float dmgMulti,float dmgBonus){
        sprite.attack(enemy.pos, new Callback() {
            @Override
            public void call() {
                AttackIndicator.target(enemy);
                if (attack(enemy,dmgMulti,dmgBonus,1)) {
                    Sample.INSTANCE.play(Assets.Sounds.HIT);
                }
                Invisibility.notimedispel();
                spendAndNext(attackDelay());
            }
        });
    }
    public void 做攻击和动画(Char enemy,float dmgMulti){
        sprite.attack(enemy.pos, new Callback() {
            @Override
            public void call() {
                AttackIndicator.target(enemy);
                if (attack(enemy,dmgMulti,0,1)) {
                    Sample.INSTANCE.play(Assets.Sounds.HIT);
                }
                Invisibility.notimedispel();
                spendAndNext(attackDelay());
            }
        });
    }

    //endregion

    //region 命中
    @Override
    public int 最小命中(Char target ) {
        int x=0;

        x*=增加命中(target);

        if(符文("原神:不屈"))return attackSkill(target);
        return x;
    }
    @Override
    public float 增加命中(Char target) {
        float x=1;
        if(belongings.weapon12()){
            x*=0.8f;
        }
        if(belongings.手套12()){
            x*=0.8f;
        }
        if(target!=null&&max()>target.HP){
            x*=1+pointsInTalent(Talent.十足把握,0.15f);
        }
        x *= 综合属性()*(1+pointsInTalent(Talent.手臂强化,0.1f));
        x*=RingOfAccuracy.命中(this);
        x*=1+pointsInTalent(Talent.舞动身法,0.075f);
        if(符文("六脉神剑")&&
           ((belongings.weapon!=null&&belongings.weapon.剑())
            ||(belongings.secondWep!=null&&belongings.secondWep.剑()))) x*=1.65f;
        if(符文("太玄经")) x*=1.4f;
        if(符文("唯物主义者")&&target!=null&&target instanceof Wraith) x*=1.75f;
        if(heroClass(HeroClass.DUELIST)) x*=1.2f;


        if(天赋(Talent.无声突袭)){
            boolean 未惊醒=false;
            for(Mob m:getVisibleEnemies()){
                if(m.surprisedBy(this)){
                    未惊醒=true;
                    break;
                }
            }
            if(未惊醒)x*=1+pointsInTalent(Talent.无声突袭,0.2f);
        }


        if(belongings.投掷物品()!=null){
            if(belongings.投掷物品() instanceof 枪械 q)
                x*=q.accuracyFactor(this,target)*q.精度();
            else if(belongings.投掷物品() instanceof Weapon w)
                x*=w.accuracyFactor(this,target);

            if(belongings.手套1()!=null){
                x*=belongings.手套1().accuracyFactor(this,target);

            }
            if(belongings.手套2()!=null){
                x*=belongings.手套2().accuracyFactor(this,target)*副武器效果();
            }
        }else{
            if(belongings.weapon1()!=null){
                x*=belongings.weapon1().accuracyFactor(this,target);

            }
            if(belongings.weapon2()!=null){
                x*=belongings.weapon2().accuracyFactor(this,target)*副武器效果();
            }
            if(belongings.手套1()!=null){
                x*=belongings.手套1().accuracyFactor(this,target);

            }
            if(belongings.手套2()!=null){
                x*=belongings.手套2().accuracyFactor(this,target)*副武器效果();
            }
        }

        return x;
    }
    @Override
    public int attackSkill(Char target) {
        int 升级倍=heroClass(HeroClass.来世)?2:1;
        int accuracy=最大命中 + (lvl>=最大等级?
         (符文("升级升级:命中")?2:1)*(lvl+1)*升级倍:
                                         (符文("升级升级:命中")?2:1)*lvl*升级倍-1);
        accuracy+=敏捷();
        accuracy+=命中成长;

        accuracy+=pointsInTalent(Talent.顶福精华, 10);
        if(符文("属性转换"))accuracy+=defenseSkill(target);

        float accuracyx=1;
        if (belongings.armorDR(武服.class)) {
            accuracyx+=.15f;
        }
        accuracyx+= pointsInTalent(Talent.顶福精华, 0.13f);

        if(空手()&&belongings.手套1()==null&&belongings.手套2()==null){
            accuracyx+=0.25f+(strength()-10)*属性增幅();
        }

        accuracyx+=英精英雄成长;

        accuracy*=神圣之剑.减少();
        if(英精英雄==4)accuracyx*=4;

        accuracy*=accuracyx*增加命中(target);
        //precise assault and liquid agility
//        if (!(wep instanceof Weapon)) {
//            if (false//使用武技能命中+
//                //does not trigger on ability attacks
//                && belongings.abilityWeapon != wep && buff(MonkEnergy.MonkAbility.UnarmedAbilityTracker.class) == null) {
//
//                //non-duelist benefit for precise assault, can stack with liquid agility
//                if (heroClass != HeroClass.DUELIST) {
//                    //persistent +10%/20%/30% ACC for other heroes
//                    accuracy *= 2;
//                }
//                //                    if (wep instanceof 十字弩&&buff(十字弩.ChargedShot.class)!=null) {
//                //                    //do nothing, this is not a regular attack so don't consume talent fx
//                //                } else
//                if (buff(Talent.PreciseAssaultTracker.class) != null){
//                    // 2x/5x/inf. ACC for duelist if she just used a weapon ability、
//                    accuracy*=Float.POSITIVE_INFINITY;
//                }
//            }
//        }
        if (buff(Talent.LiquidAgilACCTracker.class) != null) {
            accuracy *= Float.POSITIVE_INFINITY;
            Talent.LiquidAgilACCTracker buff = buff(Talent.LiquidAgilACCTracker.class);
            buff.uses--;
        }

        //        if (buff(弯刀.SwordDance.class)!=null) {
        //            accuracy *= 1.50f;
        //        }


        命中get=accuracy;
        return GameMath.gate(算法.最小数值,accuracy,算法.最大数值);
    }
    //endregion

    @Override
    public float enchantmentlevel(Class<? extends Weapon.Enchantment> cls) {
        if (belongings.weapon1() != null && belongings.weapon1().hasEnchant(cls, this)) {
            return 1+0.03f*belongings.weapon.强化等级();
        }else if (belongings.weapon2() != null && belongings.weapon2().hasEnchant(cls, this)) {
            return 1+0.03f*belongings.secondWep.强化等级();
        } else {
            return super.enchantmentlevel(cls);
        }
    }

    @Override
    public float min() {
        float dmg=0;

        if (空手()) {
            dmg += RingOfForce.heromin();
        }else{
            if(belongings.weapon1()!=null){
                dmg+=belongings.weapon1().min();
            }else if(belongings.手套1()!=null){
                dmg+=belongings.手套1().min();
                dmg+=RingOfForce.heromin();

            }
            if(belongings.weapon2()!=null){
                dmg+=belongings.weapon2().min()*副武器效果();
            }else if(belongings.手套2()!=null){
                dmg+=belongings.手套2().min()*副武器效果();
                dmg+=RingOfForce.heromin()*副武器效果();
            }
        }

        dmg*=破损短剑.增加();
        dmg*=增加攻击();

        if(天赋(Talent.攻击技巧))
            dmg*=1+pointsInTalent(Talent.攻击技巧,0.15f);

        if (dmg < 0) dmg = 0;
        return dmg;
    }

    @Override
    public float 增加攻击(){
        float x=1;
        if(belongings.weapon(阴阳棋子.class)){

            for (int n : PathFinder.NEIGHBOURS4)
            if(Actor.findChar(pos+n)==null)
                x+=0.25;
        }
        if(belongings.weapon(炼狱铲.class)){
            x+=0.05f*Dungeon.相对层数();
        }
        if(hasbuff(连杀状态.class))
            x+=暴刹*0.15f;

        if(符文("真我的刀盾")&&
                ((belongings.weapon!=null&&belongings.weapon.刀()
                        &&belongings.secondWep!=null&&belongings.secondWep.盾())
                        ||(belongings.weapon!=null&&belongings.weapon.盾()
                        &&belongings.secondWep!=null&&belongings.secondWep.刀()))) x+=2f;
        if(hasbuff(Invisibility.class))
            x+=pointsInTalent(Talent.偷袭姿态,0.15f);

        if(英精英雄==0)x+=0.25f;

        if(英精英雄==1)x+=0.25f;

        if(英精英雄==7)x+=0.35f;


        if(职业精通()&&subClass(HeroSubClass.狂战士)){
            x+=(Buff.affect(this,怒气.class).怒气+根据已损失生命())*0.00075f;
        }
        if(符文("双手武器专家")&&belongings.weapon12())
            x+=0.15f;
        if(符文("什么档次也配跟我在草丛")){
            boolean 敌人在草丛=false;
            for(Mob m:getVisibleEnemies()){
                if(m.在草丛()){
                    敌人在草丛=true;
                    break;
                }
            }
            if(在草丛()&&敌人在草丛)
                x+=0.35f;
        }
        if(hasbuff(麒麟骨.class))
            x+=0.45f;
        if(符文("背包砸死他"))x+=背包格子();
        if(符文("持久战")){
            x-=0.2f;
            if(hasbuff(战斗状态.class))
                x+=0.2f;
            if(hasbuff(连杀状态.class))
                x+=0.2f;
        }
        if(符文("击暴"))
            x+=0.5f*暴击率();
        if(符文("大力"))
            x+=0.15f;
        if(符文("飞机手"))
            x+=0.3f;
        if(符文("右手麒麟臂"))
            x+=0.15f;
        if (hasbuff(战斗状态.class)&&heroClass(HeroClass.WARRIOR)) {
            x+=0.15f;
        }
        if(天赋(Talent.窄区突围)){
            int 墙体数量=0;
            for(int i: PathFinder.NEIGHBOURS8){
                if(Dungeon.level.在墙体(i+pos))
                    墙体数量++;
            }
            if(墙体数量>5)x+=pointsInTalent(Talent.窄区突围,0.1f);
        }
        征服 z=buff(征服.class);
        if(z!=null)x+=z.层数*pointsInTalent(Talent.战争热诚,0.5f);
        if(heroClass(HeroClass.行僧)){
            x+=speed()*0.15f;
        }
        if(符文("亮出你的枪"))x+=(攻击范围()-1)*0.15f;
        if(hasbuff(连杀状态.class))
            x+=狂妄皇冠.攻击();
        if(subClass(HeroSubClass.戏命师)&&职业精通())x+=暴击率()*0.45f+1f/attackDelay()*0.35f;
        if(subClass(HeroSubClass.灵月杀手)){
            x+=0.1f+(职业精通()?0.1f:0);
        }
        if (hasbuff(Momentum.class)){
            x += buff(Momentum.class).evasionBonus(this);
        }
        if(天赋(Talent.破刺戒冲)){
            int 戒指数量=1;
            for(Item i: belongings.backpack){
                if(i instanceof Ring r)
                    戒指数量+=r.强化等级();
            }
            x+=戒指数量*pointsInTalent(Talent.破刺戒冲,0.15f);
        }
        if(hasbuff(Invisibility.class))
            x+=pointsInTalent(Talent.蓄势待发,0.15f);
        x+=英精英雄成长;
        if(符文("空手道")&&空手())x+=7.5f;
        if(符文("大腕"))x+=0.35f;
        if(符文("亮出你的剑"))x+=0.1f*攻击范围get;
        if(符文("我身为汽车维修")&&belongings.weapon(修理扳手.class)) x+=4f;

        if(符文("道长")&&(belongings.weapon(铜钱剑.class))) x+=4f;
        if(符文("站在布隆后面")&&belongings.weapon盾()) x+=0.5f;
        if(符文("我有一剑")&&belongings.weapon剑()) x+=0.3f;
        if(符文("我懂个锤子")&&belongings.weapon锤()) x+=0.4f;
        if(符文("盘古开天")&&belongings.weapon斧()) x+=0.35f;
        if(符文("齐天大圣")&&belongings.weapon棍()) x+=0.45f;
        if(符文("闪电五连鞭")&&belongings.weapon鞭()) x+=0.5f;
        if(符文("磨刀霍霍向猪羊")&&belongings.weapon刀()) x+=磨刀;

        if(belongings.weapon(灵鞭.class)) x+=pointsInTalent(Talent.灵鞭强化,0.25f);


        if (SPDSettings.固定攻速() != 5||
                subClass(HeroSubClass.灵月杀手)||
                符文("一板一眼")||
                符文("新命运")) {
            x/=增加攻击的攻速;
        }
        if(天赋(Talent.任督二脉)&&综合属性()>1)x*=1+(综合属性()-1)*pointsInTalent(Talent.任督二脉,0.25f);

        if(belongings.技能(攻击力.class)) x*=1.05f+0.05f*belongings.技能等级(攻击力.class);
        if(符文("风暴")&&Combo>0)x*=2;
        if(符文("追上命都给你噢"))x*=speed();
        x*=世界标尺.减少();
        return x;
    }

    @Override
    public float max() {

        float dmg=0;



        if (空手()) {
            dmg += RingOfForce.heromax();
        }else{

            if(belongings.weapon1()!=null){
                dmg+=belongings.weapon1().max();

            }else if(belongings.手套1()!=null){
                dmg+=belongings.手套1().max();
                dmg+=RingOfForce.heromax();

            }

            if(belongings.weapon2()!=null){
                dmg+=belongings.weapon2().max()*副武器效果();
            }else if(belongings.手套2()!=null){
                dmg+=belongings.手套2().max()*副武器效果();
                dmg+=RingOfForce.heromax()*副武器效果();
            }

        }
        if(subClass(HeroSubClass.冰魄剑神))
            if(Dungeon.level!=null&&Dungeon.level.blobs!=null){
                Freezing freezing = (Freezing) Dungeon.level.blobs.get(Freezing.class);
                if (freezing != null && freezing.volume > 0)
                    dmg+=freezing.volume*pointsInTalent(Talent.冰魄成剑,0.1f);
            }


        if(符文("多兰剑"))dmg+=10;
        if(符文("宇宙安全声明"))dmg+=80f/视野范围();
        if(符文("荣耀升级"))dmg+=lvl;
        if(符文("装备禁忌时机"))dmg+=55;
        if(符文("武器收集家")){
            int 武器数量=0;
            for(Item i: belongings.backpack){
                if(i instanceof Weapon a)
                    武器数量+=a.tier()+a.强化等级();
            }
            dmg+=武器数量*5;
        }
        if(符文("囤囤鼠神召唤"))dmg+=Dungeon.背包格子()*0.3f;
        if(符文("攻击的宠爱"))dmg+=第x次攻击*0.15f;
        if(符文("守护天使"))dmg+=40;

        if(符文("升级升级:攻击"))dmg+=lvl(1.5f);
        if(符文("属性转换"))dmg+=drRoll();
        if(符文("残暴之力"))dmg+=16;

        征服 z=buff(征服.class);
        if(z!=null)dmg+=z.层数;

        dmg+=攻击成长;

        if(主属性("力量"))
            dmg+=strength()-10;
        if(主属性("敏捷"))
            dmg+=敏捷()-10;
        if(主属性("魔力"))
            dmg+=魔力()-10;




        if(符文("防御转攻击"))dmg*=1.5f;
        if(符文("攻击转防御"))dmg/=2f;
        dmg*=破损短剑.减少();
        dmg*=增加攻击();


        if (dmg < 0) dmg = 0;
        攻击get=dmg;
        return GameMath.gate(算法.最小数值,dmg,算法.最大数值);
    }

    @Override
    public float attackDelay() {
        if (buff(Talent.LethalMomentumTracker.class) != null) {
            buff(Talent.LethalMomentumTracker.class).detach();
            return 0;
        }

        float delay = 1;
        if(空手()){
            delay=0.5f;
        }
        if(belongings.投掷物品()!=null){
            if(belongings.投掷物品() instanceof 枪械 q)
                delay*=q.delayFactor(this)/q.射速();
            else if(belongings.投掷物品() instanceof Weapon w)
                delay*=w.delayFactor(this);

            if(belongings.手套1()!=null){
                delay*=belongings.手套1().delayFactor(this);
            }
            if(belongings.手套2()!=null){
                delay*=belongings.手套2().delayFactor(this)*副武器效果();
            }
        }else{

            if(belongings.weapon1()!=null){
                delay*=belongings.weapon1().delayFactor(this);
            }
            if(belongings.weapon2()!=null){
                delay*=belongings.weapon2().delayFactor(this)*副武器效果();
            }

            if(belongings.手套1()!=null){
                delay*=belongings.手套1().delayFactor(this);

            }
            if(belongings.手套2()!=null){
                delay*=belongings.手套2().delayFactor(this)*副武器效果();
            }
        }

        //region +
        float 攻速=1;

        if (heroClass(HeroClass.女忍)) {
            攻速+=.25f*根据已损失生命();
        }

        if(heroClass(HeroClass.DUELIST)){
            攻速+=0.25f;
        }

        if(符文("孤勇者")){
            int d=0;
            for (Mob mob : Dungeon.level.mobs) {
                if(mob.alignment==Alignment.ENEMY&&mob.distance(this)<=6)
                    d++;
            }
            攻速+=d*0.15f;
        }
        if(符文("屹立不倒"))
            攻速+=2*根据已损失生命();
        if(符文("登神长阶")){
            登神长阶 长阶=buff(登神长阶.class);
            if(lvl>=22||(长阶!=null&&长阶.max())){
                攻速+=登神长阶.满层*0.006f*魔力();
            }
        }
        if(符文("六脉神剑")&&
           ((belongings.weapon剑()))) 攻速+=0.45f;
        if(英精英雄==7)攻速+=0.5f;
        if(subClass(HeroSubClass.狂战士))攻速+=0.5f*根据已损失生命();
        if(符文("狂战之怒"))攻速+=1*根据已损失生命();
        if(符文("罪恶快感")&&hasbuff(罪恶快感.class)&&hasbuff(战斗状态.class)) 攻速+=0.3f*buff(罪恶快感.class).count;
        if(符文("砍倒")) 攻速+=0.5f;
        if(符文("丛刃")&&hasbuff(丛刃.class)) 攻速+=1.5f;

        if(hasbuff(暴击律动.class)) 攻速+=0.06f*buff(暴击律动.class).count;

        if(符文("狂热者")) 攻速+=0.03f*魔力();

        if(空手()){
            攻速+=(strength()-10)*属性增幅();
        }
        if(符文("嗜血")){
            for (Mob mob : Dungeon.level.mobs.toArray( new Mob[0] )) {
                if (mob.alignment == Alignment.ENEMY && Dungeon.level.heroFOV[mob.pos]) {
                    if(!mob.满血())
                        攻速+=0.3f;
                }
            }
        }
        if(符文("亮出你的枪"))攻速+=(攻击范围()-1)*0.1f;
        if(重生怪物.equals("矮人武僧"))
            攻速+=0.75;
        if(符文("装备疾射火炮"))攻速+=0.35f;
        if(符文("砍伤"))攻速+=0.5f;
        if(符文("帝星飘摇荧惑高"))攻速+=0.5f;
        if(符文("属性转换"))攻速+=speed();
        if(第x次攻击%2==0){
            if(符文("左拳伤害高右拳高伤害"))
                攻速+=0.15f;
        }

        if (天赋(Talent.连击强化)) {
            攻速+=Buff.affect(this, Combo.class).count*pointsInTalent(Talent.连击强化,0.05f);
        }

        if(符文("踢踏舞"))
            攻速+=speed()*0.15f;
        if(符文("灵巧"))
            攻速+=.6f;

        if(符文("亮出你的剑"))攻速+=0.1f*攻击范围get;
        if(符文("一板一眼"))攻速+=0.25f;

        攻速+=攻速成长;

        if (buff(PotionOfHaste.HTBoost.class)!=null) {
            攻速+= 2f;
        }
        if(天赋(Talent.追捕猎物)){
            boolean 残血=false;
            boolean 半血=false;
            for(Mob m:getVisibleEnemies()){
                if(m.残血()){
                    残血=true;
                    break;
                }
                if(m.半血()){
                    半血=true;
                    break;
                }
            }
            if(残血)
                攻速+=pointsInTalent(Talent.追捕猎物,0.3f);
            else if(半血)
                攻速+=pointsInTalent(Talent.追捕猎物,0.15f);
        }
        征服 z=buff(征服.class);
        if(z!=null)攻速+=z.层数*pointsInTalent(Talent.致命节奏,0.04f);

        if(天赋(Talent.兽性猎手)){
            boolean 残血=false;
            boolean 半血=false;
            for(Mob m:getVisibleEnemies()){
                if(m.残血()){
                    残血=true;
                    break;
                }
                if(m.半血()){
                    半血=true;
                    break;
                }
            }
            if(残血)
                攻速+=pointsInTalent(Talent.兽性猎手,0.4f);
            else if(半血)
                攻速+=pointsInTalent(Talent.兽性猎手,0.2f);
        }

        //endregion
        //region x
        delay*=super.attackDelay();
        delay/=攻速;

        delay/=综合属性()*(1+pointsInTalent(Talent.手臂强化,0.1f));

        if(天赋(Talent.符文势力)&&hasbuff(战斗状态.class))delay/=1+pointsInTalent(Talent.符文势力,0.2f);
        delay/=1+pointsInTalent(Talent.舞动身法,0.075f);
        if(符文("双刀流"))delay/=1.2f;
        if(符文("风暴")&&Combo>0)delay/=2;
        if(符文("闪电打击"))delay/=1.2f;
        if(符文("无限火力"))delay/=2;
        if(符文("空手道"))delay*=2;
        if(subClass(HeroSubClass.戏命师))delay/=0.65f;


        if(belongings.weapon12()){
            delay*=1/0.8f;
        }
        if(belongings.手套12()){
            delay*=1/0.8f;
        }
        delay/=RingOfFuror.attackSpeedMultiplier(this);
        if(天赋(Talent.无声突袭)){
            boolean 未惊醒=false;
            for(Mob m:getVisibleEnemies()){
                if(m.surprisedBy(this)){
                    未惊醒=true;
                    break;
                }
            }
            if(未惊醒)delay/=1+pointsInTalent(Talent.无声突袭,0.2f);
        }
        //endregion

        delay=GameMath.gate(算法.小数值,delay,算法.大数值);
        //ditto for furor + sword dance!
        //            if (buff(弯刀.SwordDance.class)!=null) {
        //                delay /= 1.6f;
        //            }

        if (符文("新命运")) {
            增加攻击的攻速=delay;

            攻速get=2/delay;
            return delay <= 2 ? 2 : delay;
        }
        if (SPDSettings.固定攻速() >= 5) {
            攻速get=1/delay;
            return delay;
        }
        if (SPDSettings.固定攻速() ==4) {
            增加攻击的攻速=delay <= 1/4f ? 1/4f-delay : delay;

            攻速get=1/delay;
            return delay <= 1/4f ? 1/4f : delay;
        }
        if (SPDSettings.固定攻速() ==3||Dungeon.跟随强度) {
            增加攻击的攻速=delay <= 1/3f ? 1/3f-delay : delay;

            攻速get=1/delay;
            return delay <= 1/3f ? 1/3f : delay;
        }
        if (SPDSettings.固定攻速() ==2) {
            增加攻击的攻速=delay <= 1 ? 1/2f-delay : delay;

            攻速get=1/delay;
            return delay <= 1/2f ? 1/2f : delay;
        }
        if (SPDSettings.固定攻速() == 1
                ||subClass(HeroSubClass.灵月杀手)||
                符文("一板一眼")||
                符文("大腕")
        ) {
            增加攻击的攻速=delay;

            攻速get=1/delay;
            return delay <= 1 ? 1 : delay;
        }
        攻速get=1/delay;
        return delay;
    }

    //damage rolls that come from the hero can have their RNG influenced by clover
    public static float 英雄伤害(float min,float max) {
        //只取一次幸运值，避免"时来运转"符文的随机数在同一次判定中漂移
        float[] r=幸运修正区间(min,max);
        min=r[0];max=r[1];

        if (Random.Float() < ThirteenLeafClover.alterHeroDamageChance()) {
            return ThirteenLeafClover.alterDamageRoll(min, max);
        } else {
            return Random.NormalFloat(min, max);
        }
    }
    public static float 英雄伤害() {
        return 英雄伤害(Dungeon.hero.min(),Dungeon.hero.max());
    }
    public static float 空手伤害() {
        return 英雄伤害(RingOfForce.heromin(),RingOfForce.heromax());
    }

    @Override
    public float 暴击率(){

        float 暴击率=super.暴击率();
        暴击率+=利害之戒.暴击率(this);
        暴击率+=0.004f*strength();

        if(英精英雄==8)暴击率+=0.3f;
        if(符文("迅雷不及掩耳"))暴击率+=0.01f*敏捷();
        if(符文("未知防御"))暴击率+=0.25f;
        if(符文("双手武器专家")&&belongings.weapon12())暴击率+=0.15f;

        if(heroClass(HeroClass.狼卜))暴击率+=0.2f*根据已损失生命();
        暴击率+=角斗链枷.暴击率()*根据已损失生命();
        if(种族天赋.equals("兽人"))暴击率+=0.2f;
        if(符文("升级升级:暴击")) 暴击率+=0.03f*lvl;
        if(符文("鹰头猫")) 暴击率+=0.04f*视野范围();
        if(符文("致命")) 暴击率+=0.1f;
        if(符文("狂怒攻击")) 暴击率+=0.25f;
        if(符文("双发快射")) 暴击率+=0.25f;
        if(符文("狂热者")) 暴击率+=0.03f*魔力();
        if(符文("暴击率的宠爱")) 暴击率+=第x次攻击*0.001f;
        if(符文("战斗狂怒")) 暴击率+=根据已损失生命()*1;
        if(符文("装备疾射火炮")) 暴击率+=0.25f;
        if(符文("浪客之道")) 暴击率+=0.25f;
        if(符文("暴击律动")) 暴击率+=0.25f;
        if(符文("临终轻语")) 暴击率+=0.25f;
        if(符文("关键暴击")) 暴击率+=0.5f;
        if(符文("会心治疗")) 暴击率+=0.25f;
        if(符文("会心闪避")) 暴击率+=0.25f;
        if(符文("灵魂虹吸")) 暴击率+=0.25f;
        if(符文("珠光护手")) 暴击率+=0.25f;
        if(符文("易损")) 暴击率+=0.25f;
        if(符文("会心防御")) 暴击率+=0.25f;
        if(符文("升级无尽之刃")) 暴击率+=0.25f;
        if(符文("超级暴击")) 暴击率+=1f;
        暴击率+=暴率成长;
        if (天赋(Talent.洪荒之怒)) {
            怒气 怒气= Buff.affect(this,怒气.class);
            暴击率+=怒气.怒气*pointsInTalent(Talent.洪荒之怒,0.0015f);
        }
        暴击率+=角斗链枷.暴击率()*根据已损失生命();
        暴击率+=pointsInTalent(Talent.看破敌绽,0.05f);
        暴击率+=pointsInTalent(Talent.战斗本能,0.075f);
        if(heroClass(HeroClass.近卫)){
            暴击率+=0.06f;
        }
        if(belongings.weapon(龙牙锤.class)){
            暴击率+=0.45f;
        }
        if(belongings.weapon(无尽之刃.class)){
            暴击率+=0.18f;
        }
        if (在草丛()) {
            暴击率+=pointsInTalent(Talent.丛林法则,0.12f);
        }

        if(符文("浪客之道")) 暴击率*=2.5f;
        if(符文("瞄准脑袋")) 暴击率=Math.min(0.5f,暴击率);
        return 暴击率;
    }
    @Override
    public float 暴击伤害(){
        float 暴击伤害=super.暴击伤害();

        float 暴击率判定=暴击率();
        if(暴击率判定>(符文("瞄准脑袋")?0.5f:1)){
            if(符文("暴伤暴伤"))
                暴击伤害+=暴击率判定;
            else 暴击伤害+=暴击率判定/3f;
        }

        if(heroClass(HeroClass.近卫))暴击伤害+=0.05f;
        if(符文("双手武器专家")&&belongings.weapon12())暴击伤害+=0.15f;
        if(符文("给我暴！")) 暴击伤害+=0.85f;
        if(符文("大腕")) 暴击伤害+=增加攻击的攻速*0.75f;
        if(符文("致命")) 暴击伤害+=0.1f;
        if(符文("原神:不屈")) 暴击伤害+=0.5f;
        if(符文("超级暴击")) 暴击伤害+=0.3f;
        if(hasbuff(战斗状态.class))
            暴击伤害+=pointsInTalent(Talent.嗜杀狼卫,0.25f);


        if(belongings.weapon(无尽之刃.class)){
            暴击伤害+=0.3f;
        }
        if(subClass(HeroSubClass.戏命师))
            暴击伤害-=0.1f;

        暴击伤害+= 暴伤成长;

        if(符文("严厉斥责"))暴击伤害+=Random.Float(暴击率判定);
        if(符文("升级无尽之刃")&&belongings.weapon(无尽之刃.class))暴击伤害+=暴击率判定/2f;

        if(hasbuff(Invisibility.class)){
            if(belongings.weapon(变态刀.class))
                暴击伤害*=1.2f;
            if(符文("升级变态刀"))
                暴击伤害*=1.2f;
        }

        if(符文("浪客之道"))
            暴击伤害*=0.9f;

        return 暴击伤害;
    }
    public boolean 暴击率判定(){
        return 暴击率判定(1);
    }
    public boolean 暴击率判定(float x){
        if(subClass(HeroSubClass.狙击手))return false;
        return (hasbuff(必定暴击.class)||算法.概率学(暴击率()*幸运值()*x));
    }
    public boolean 暴击了=false;
    @Override
    public float 暴击判定(final Char enemy,float dmg){
        if(暴击了)
        暴击了=false;

        if(enemy!=null){
            if(enemy.第x次防御<=神圣之剑.增加())
                Buff.affect(this,必定暴击.class);

            if(符文("交锋")&&enemy.满血())
                Buff.affect(this,必定暴击.class);
        }
        if(enemy!=null&&hasbuff(Invisibility.class)){
            if(belongings.weapon(变态刀.class))
                Buff.affect(this,必定暴击.class);
        }
        if(enemy!=null&&符文("内部恐怖")){
            if(enemy.NEIGHBOURS8(this)){
                dmg*=1.55f;
                Buff.affect(this,必定暴击.class);
            }else dmg/=2;
        }

        if(enemy!=null&&符文("狂怒")&&暴击率判定())
            dmg*=1+暴击伤害();
        //暴击
        if(enemy!=null){
            if(暴击率判定()){
                    dmg*=1+暴击伤害();

                if(符文("暴击暴击")&&暴击率判定())
                    dmg*=1+暴击伤害();

                if(subClass==HeroSubClass.狂战士){
                    Buff.affect(this,怒气.class).damage();
                }
                if(符文("2233暴击")){
                    if(暴击率判定(1/2f))
                        dmg*=1+暴击伤害()/2f;
                    if(暴击率判定(1/3f))
                        dmg*=1+暴击伤害()/2f;
                }

                if(符文("暴击不暴击"))
                    dmg*=1+暴击伤害();
                暴击了=true;
                Buff.detach(this,必定暴击.class);
                x次必暴=0;
            }else{
                x次必暴++;
                if(暴击率()!=0&&x次必暴>=600/暴击率()*幸运值()){
                    Buff.affect(this,必定暴击.class);
                    sprite.绿说("手感火热！");

                }
            }
        }

        if(暴击了){
            if (enemy!=null)
            if(sprite!=null&&dmg>enemy.HT(SPDSettings.数值显示()*0.02f)){
                sprite.绿说("暴击！");
                sprite.歪嘴();
            }

            if (enemy instanceof Mob && ((Mob) enemy).surprisedBy(hero))
                if(天赋(Talent.暗藏杀招))
                    dmg*=1+pointsInTalent(Talent.暗藏杀招,0.15f);

            if(空手()&&符文("认真的一拳"))dmg*=2;

            if(暴击率判定(1/2f)&&符文("双重暴击"))
                dmg*=1+暴击伤害();
            if(暴击率判定(1/3f)&&符文("三重暴击")){
                dmg*=1+暴击伤害();
                dmg*=1+暴击伤害();
            }
            if(符文("暴击律动")) Buff.affect(this,暴击律动.class).set(1);
            if(符文("灵魂虹吸")) 回血(dmg*0.125f);

            if(enemy!=null){
                if(符文("麒麟骨"))Buff.affect(this,麒麟骨.class,5);

                if(符文("爆伤"))new Bomb.ConjuredBomb().heroexplode(enemy.pos);

                if(subClass(HeroSubClass.戏命师)&&职业精通())Buff.affect(this,Haste.class,1f);

                if(符文("手银"))
                    new LiquidMetal().quantity(Math.round((strength()+敏捷())/10)).collect();

                if(符文("晶体护甲"))
                    回百分比护甲(0.45f);

                if(enemy.isAlive()){

                    if(符文("初生之誓"))enemy.damage(0.01f*魔力()*dmg);
                    if(符文("冰霜之书"))算法.修复效果(()->{
                        Buff.affect(enemy,Frost.class,Frost.DURATION);
                    });
                    if(符文("赐死剑气")){
                        if(hasbuff(赐死剑气冷却.class)){
                            buff(赐死剑气冷却.class).spendConstant(2);
                        }
                    }
                }
            }
        }


        return dmg;
    }

    public boolean 攻击范围(Char c) {
        return distance(c)<=攻击范围();
    }
    @Override
    public int 攻击范围(){
        int x =1;

        if(belongings.weapon范围()!=null)
        x=belongings.weapon范围().reachFactor(this);

        if(符文("登神长阶")&&lvl>=8)x+=5;
        if(符文("登神长阶")&&lvl>=22)x++;

        if (subClass(HeroSubClass.多面手)){
            x+=1;
        }
        x+=pointsInTalent(Talent.远程攻击,2);
        if (subClass(HeroSubClass.真人)){
            x++;
            if(职业精通())
                x++;
        }

        if(英精英雄==3)
            x++;
        if(英精英雄==1)
            x+=3;

        if(符文("六脉神剑")&&
           ((belongings.weapon剑())
            ||(belongings.weapon剑()))) x+=2;
        x+=世界标尺.范围();
        x+=RingOfAccuracy.getBuffedBonus(this,RingOfAccuracy.Accuracy.class);
        x+=pointsInTalent(Talent.控物术法,2);
        x+=pointsInTalent(Talent.杀意波动);
        if(符文("范围的宠爱")){
            if(belongings.weapon1()!=null)
            x+=belongings.weapon1().强化等级();

            if(belongings.weapon2()!=null)
            x+=belongings.weapon2().强化等级();
        }
        if(符文("血条剑"))
            x+=HT(0.015f);

        if(符文("虚空之眼")){
            x+=视野范围()/3;
        }
        if(符文("揠苗助攻")&&在水中()){
            x+=4;
        }
        if(符文("瞄准镜")){
            if(x>3)x+=1;
            else x+=2;
        }
        if(符文("万用瞄准镜")){
            if(x>3)x+=2;
            else x+=4;
        }
        if(符文("装备疾射火炮")&&nobuff(疾射火炮.class)){
            x*=1.5f;
        }
        if(符文("亮出你的剑")){
            攻击范围get=x;
            return 1;
        }
        if(符文("亮出你的枪")){
            return 6/x+1;
        }
        if(符文("我的眼就算尺度")){
            return 视野范围();
        }
        return x;
    }
	//每次对局每种怪只提示一次应对技巧备注
	public transient HashSet<Class> 已提示应对技巧 = new HashSet<>();
	@Override
    public float attackProc(final Char enemy, float damage) {
        if(enemy!=null)
        游戏日志.记录行为("攻击",enemy.getClass().getSimpleName());

        damage = super.attackProc(enemy, damage);
        damage = Talent.attackProc(this, enemy, damage);
//        if(enemy!=null)
//        sprite.parent.add(new TargetedCell(enemy.pos));

//        GameScene.flashForDocument(Document.ADVENTURERS_GUIDE, Document.GUIDE_INTRO);

        if(enemy!=null){
            //备注
            Notes.CustomRecord note = Notes.findCustomRecord(enemy);
            if (note != null && 已提示应对技巧.add(enemy.getClass())) {
                应对使用.快速显示(note.title(),note.desc());
            }
        }


        if(belongings.投掷物品()!=null){
            if(belongings.投掷物品() instanceof Weapon w)
            damage=w.attackProc(this,enemy,damage);
        }else{
            if(belongings.weapon1()!=null)
                damage=belongings.weapon1().attackProc(this,enemy,damage);

            if(belongings.weapon2()!=null)
                damage=belongings.weapon2().attackProc(this,enemy,damage);

            if(belongings.手套1()!=null)
                damage=belongings.手套1().attackProc(this,enemy,damage);

            if(belongings.手套2()!=null)
                damage=belongings.手套2().attackProc(this,enemy,damage);
        }

        if (enemy!=null)
        damage=攻击特效(enemy,damage);

        damage=攻击伤害(enemy,damage);

        CapeOfThorns.Thorns thorns = buff(CapeOfThorns.Thorns.class);
        if (thorns != null) {
            damage= thorns.proc(damage,enemy,this);
        }

        心之钢.心 钢 = buff(心之钢.心.class);
        if (钢!=null&&enemy!=null&&enemy.nobuff(心之钢冷却.class)) {//&&enemy.hasbuff(被发现.class)&&enemy.buff(被发现.class).visualcooldown()>=3
            damage= 钢.proc(damage,this,enemy);//&&enemy.第x次防御==1
            if(Dungeon.系统挂来(系统挂来.钢门联盟)){
                Buff.affect(enemy,心之钢冷却.class,10/RingOfEnergy.artifactChargeMultiplier(this));
            }else
                Buff.affect(enemy,心之钢冷却.class,30f/RingOfEnergy.artifactChargeMultiplier(this));
        }

        if(天赋(Talent.身经百战)&&enemy!=null)
        if(击杀表.contains(enemy.getClass()))
            回血(damage*pointsInTalent(Talent.身经百战,0.025f));

        return damage;
    }

    private float 攻击伤害(Char enemy,float damage){
        //region x
        float 伤害倍率=攻击效果();

        if(enemy!=null&&(enemy.老鬼()||enemy.小老鬼()))
            伤害倍率+=pointsInTalent(Talent.嫉妒全非,0.15f);
        if(enemy!=null&&符文("安内")){
            if(Dungeon.level.adjacent(this,enemy)){
                伤害倍率+=0.75f;
            }else 伤害倍率-=0.3f;
        }
            if(enemy!=null&&!攻击范围(enemy))
            伤害倍率+=RingOfSharpshooting.levelBonus(this);

//        if(heroClass(HeroClass.狼卜))
//                if(hasbuff(Hunger.class)){
//                if(buff(Hunger.class).饱腹()){
//                    伤害倍率+=0.3f;
//                }
//                if(buff(Hunger.class).饥饿()){
//                    伤害倍率-=0.3f;
//                }
//            }
        if(蛇皮走位==100&&符文("第一滴血"))伤害倍率+=0.45f;

        if(符文("恩赐解脱")&&算法.概率学(1/4f))伤害倍率+=4;

        if(符文("雷霆大A"))伤害倍率+=0.25f;

        if(enemy!=null&&符文("孤立无援")&&enemy.孤立无援())伤害倍率+=0.45f;

        if(enemy!=null&&belongings.充满技能(三重爪击.class))
            伤害倍率+=1+belongings.技能等级(三重爪击.class)*0.5f;

        if(enemy!=null){
            if(belongings.hasItem(风斩电刺.class)){
                if(belongings.充满技能(风斩电刺.class))
                    伤害倍率+=0.75f+belongings.技能等级(风斩电刺.class)*0.25f;
                else
                    伤害倍率+=-0.5f+belongings.技能等级(风斩电刺.class)*0.25f;
            }
        }

        if(enemy!=null&&enemy.恶魔()&&符文("黄金忍者")&&(
                belongings.hasItem(火焰剑.class)&&
                belongings.hasItem(地裂镰.class)&&
                belongings.hasItem(寒冰镖.class)&&
                belongings.hasItem(闪电双截棍.class)
        ))伤害倍率+=0.45f;

        if(符文("攻击Bug")){
            伤害倍率+=0.75f;
            if(enemy!=null&&算法.概率学(7)){
                Dungeon.保存游戏();
                throw new RuntimeException("攻击Bug");
            }
        }
        if(enemy!=null&&enemy.恶魔亡灵()){
            伤害倍率+=桃木剑.伤害();
        }
        if(enemy!=null&&enemy.第x次防御>1){
            伤害倍率+=pointsInTalent(Talent.花招佯攻,0.1f);
        }
        if(enemy!=null&&符文("高倍望远镜")){
            伤害倍率+=Math.min(0.4f,0.1f*distance(enemy));
        }
        if(enemy!=null&&enemy.第x次防御==1) 伤害倍率+=pointsInTalent(Talent.大猛攻,0.05f);
        if(符文("强攻")&&enemy!=null&&enemy.第x次防御>3) 伤害倍率+=0.1f;

        if(符文("英雄平衡性增益")) 伤害倍率+=0.4f*根据已损失生命();
        if(符文("虚空腐蚀")&&hasbuff(战斗状态.class)) 伤害倍率+=0.1f;
        if(符文("威慑纪元"))伤害倍率+=0.35f;
        if(符文("回归基本功"))伤害倍率+=0.3f;
        if(符文("眼球收集者")){
            if(Badges.local.contains(Badges.Badge.BOSS_SLAIN_1))伤害倍率+=0.1f;
            if(Badges.local.contains(Badges.Badge.BOSS_SLAIN_2))伤害倍率+=0.1f;
            if(Badges.local.contains(Badges.Badge.BOSS_SLAIN_3))伤害倍率+=0.1f;
            if(Badges.local.contains(Badges.Badge.BOSS_SLAIN_4))伤害倍率+=0.1f;
        }
        if(符文("来吧老弟"))伤害倍率+=0.2f;
        if(符文("战场Boss")&&Dungeon.bossLevel())伤害倍率+=0.2f;
        if(符文("最终Boss")&&Dungeon.bossLevel())伤害倍率+=0.45f;
        if(符文("星界躯体"))伤害倍率-=0.1f;
        if(符文("玩命")&&残血())伤害倍率+=0.45f;
        if(符文("狂暴")&&半血以下())伤害倍率+=0.2f;

        if (enemy!=null&&heroClass(HeroClass.HUNTRESS)&&视野范围(enemy)) {
            伤害倍率+=0.08f;
        }
        if(enemy!=null&&天赋(Talent.SEER_SHOT)&&感知范围(enemy)) {
            伤害倍率+=pointsInTalent(Talent.SEER_SHOT,0.05f);
        }
        if(符文("玻璃大炮"))伤害倍率+=0.2f;
        if(符文("超级玻璃大炮"))伤害倍率+=0.4f;
        if(符文("究极玻璃大炮"))伤害倍率+=0.6f;
        if(符文("猛攻"))伤害倍率+=0.5f*(吸血()+全能吸血());


        if(第x次攻击%4!=0){
            if(符文("米4达"))伤害倍率+=0.4444f;
        }
        伤害倍率+=攻击范围()*pointsInTalent(Talent.蛇腹剑刺,0.075f);
        if(enemy!=null&&subClass(HeroSubClass.猫头鹰)){
            if(感知范围(enemy))
                伤害倍率+=0.15f;
            if(视野范围(enemy))
                伤害倍率+=0.15f;
        }
        if(enemy instanceof Mob m&&符文("什么档次也配和我同等级")&&m.maxLvl==lvl){
            伤害倍率+=1f;
        }


        if(enemy!=null&&符文("专注")&&enemy.isAlive()){
            if(enemy.hasbuff(专注.class))
                伤害倍率+=0.15f;
            else
                Buff.affect(enemy,专注.class,3);
        }
        if(enemy!=null&&Dungeon.符文("怕光")&&视野范围(enemy)) 伤害倍率+=0.1f;
        if(enemy!=null&&符文("动物园园长")&&enemy.动物()) 伤害倍率+=0.45f;
        if(enemy!=null&&符文("海妖杀手")&&enemy.海妖()) 伤害倍率+=1f;
        if(enemy!=null&&符文("终结者")&&enemy.机械()) 伤害倍率+=0.75f;

        if(enemy!=null&&符文("佯攻")){
            if(enemy.第x次防御==1)
                伤害倍率=0;
            else 伤害倍率+=0.15f;
        }
        if(enemy!=null&&符文("卧槽炫狗")){
            if(enemy.豺狼()) 伤害倍率+=0.75;
        }

        if(符文("帝星飘摇荧惑高")){
            伤害倍率+=0.5f;
        }

        if(符文("背水一战")){
            伤害倍率+=吸血()+全能吸血();
        }


        伤害倍率+=pointsInTalent(Talent.致命华彩,0.075f)*攻击范围();
        if(enemy!=null&&符文("小怪猎手")&&(!enemy.老鬼()||!enemy.老鬼())) 伤害倍率+=.15f;
        if(enemy!=null&&符文("杀戮之神")&&(!enemy.老鬼()||!enemy.老鬼())) 伤害倍率+=.5f;
        if(enemy!=null&&符文("死神")&&enemy.残血()) 伤害倍率+=.3f;
        if(enemy!=null&&符文("唯快不破")&&(speed()-enemy.speed())>0) 伤害倍率+=(speed()-enemy.speed())/3f;
        if(符文("止戈"))伤害倍率+=.2f;

        if(第x次攻击%2==0){
            if(符文("左拳伤害高右拳高伤害"))伤害倍率+=.15f;
        }
        if(enemy!=null&&enemy.海妖()){
            伤害倍率+=pointsInTalent(Talent.捕鱼达人,0.4f);
        }

        if (enemy!=null&&enemy.恶魔亡灵()) {
            伤害倍率+=pointsInTalent(Talent.捉拿抓鬼,0.2f);
            if (heroClass(HeroClass.CLERIC)) {
                伤害倍率+=.2f;
            }
        }
        if (enemy!=null&&(enemy instanceof Rat||enemy instanceof Piranha)&&heroClass(HeroClass.灵猫)) {
            伤害倍率+=1f;
            Buff.detach(this,必定命中.class);
            Buff.detach(this,必定暴击.class);
        }
        if(enemy!=null&&天赋(Talent.波动印记)&&感知范围(enemy)){
            伤害倍率+=pointsInTalent(Talent.波动印记,0.1f);
        }
        if(enemy!=null&&天赋(Talent.狙击弱点)){
            伤害倍率+=distance(enemy)*pointsInTalent(Talent.狙击弱点,0.05f);
        }
        if(subClass(HeroSubClass.狙击手)){
            伤害倍率+=暴击率()/100f*暴击伤害();
        }


        伤害倍率*=火毒箭矢.减少();

        if(符文("均衡打击"))伤害倍率/=2f;
        if(enemy!=null&&符文("巨人杀手")) 伤害倍率*=Math.min(1.35f,Math.max(1,enemy.大小*enemy.sprite.width*enemy.sprite.height/
                                                                              sprite.width*sprite.height*大小));

        if(enemy!=null&&天赋(Talent.盈能打击)){

            float x=0;
            for(Item i: belongings.backpack){
                if(i instanceof Wand w){
                    x+=w.curCharges*pointsInTalent(Talent.盈能打击,0.25f)/10f;
                }
            }
            伤害倍率+=Math.min(pointsInTalent(Talent.盈能打击,0.25f),x);

        }
        //endregion

        //region +

        if(enemy!=null&&hasbuff(死亡荣耀.class))
            damage+=enemy.HT(0.1f);
        
        if(enemy!=null&&骸骨左轮.伤害()>0){
            damage+=enemy.HT(骸骨左轮.伤害());

            if(骸骨左轮.减少()<0){
                damage(生命(骸骨左轮.减少()),骸骨左轮.class);
            }
        }
        if (enemy!=null&&符文("纪元")&&hasbuff(被发现.class))
            damage+=enemy.buff(被发现.class).visualcooldown()*5;


        if(符文("黑暗收割")&&enemy!=null&&enemy.半血以下()&&nobuff(黑暗收割冷却.class)){
            Buff.affect(this,黑暗收割.class).set(5*攻击效果());
            Buff.affect(this,黑暗收割冷却.class,30);
            damage+=buff(黑暗收割.class).count;
        }
        if(符文("装甲冲击")&&hasbuff(装甲冲击.class)){
            damage+=3.5f*drRoll();
            Buff.detach(this, 装甲冲击.class);
        }
        if(符文("强攻")&&enemy!=null&&enemy.第x次防御==3){
            damage+=50f;
        }
        if(符文("高帧战士")){
            damage+=SPDSettings.游戏帧率()*30/2f;
        }
        if(符文("燃血法")){
            damage+=生命(0.1f);
        }
        if(符文("狂怒攻击")) damage+=暴击率()*100*暴击伤害();//攻击伤害改
        if(符文("神射法师")) damage+=魔力(0.75f);
        if(符文("重量级打击手")) damage+=HT(0.05f);

        if(符文("重殇"))
            damage+=第x次攻击*0.25f;
        if(空手()&&符文("拳拳叠加"))
            damage+=第x次攻击*0.35f;
        if(符文("献血")) {
            if(enemy!=null)
                damage(生命(0.015f*攻击效果()));

            damage+=HT(0.075f);
        }

        if(enemy!=null&&符文("科学狂人")&&算法.概率学(5)) 科学狂人=Random.oneOf(-0.3f,0.3f);
        if(符文("正义右拳"))
            damage+=strength()*3.5f;

        if(enemy!=null&&visibleEnemies()==1&&subClass(HeroSubClass.神兽之灵)){
            damage+=enemy.HT((0.1f+pointsInTalent(Talent.狂暴爪击,0.05f)));
        }


        if (heroClass(HeroClass.重武)) {
            damage+=drRoll();
        }
        if (heroClass(HeroClass.兽灵)) {
            damage+=HT(0.05f);
        }
        if(天赋(Talent.灵魂摄击))
            damage+=strength()*pointsInTalent(Talent.灵魂摄击,0.25f);

        if(天赋(Talent.响破云霄))
            damage+=drRoll()*pointsInTalent(Talent.响破云霄,0.35f);

        if (buff(Kinetic.ConservedDamage.class)!=null) {
            float conservedDamage = 0;
            conservedDamage = buff(Kinetic.ConservedDamage.class).damageBonus();
            if(enemy!=null){
                buff(Kinetic.ConservedDamage.class).detach();
                //use a tracker so that we can know the true final damage
                Buff.affect(this,Kinetic.KineticTracker.class).conservedDamage=conservedDamage;
            }
            damage+= conservedDamage;
        }

        if(第x次攻击%4==0||天赋概率(Talent.完美谢幕,25))
            if(enemy!=null&&subClass(HeroSubClass.戏命师)){
                Buff.affect(this,必定暴击.class);
                damage+=enemy.已损失生命(0.15f)+enemy.HT(pointsInTalent(Talent.完美谢幕,0.02f));
            }

        if(enemy!=null&&belongings.hasItem(无畏冲锋.class)&&enemy.第x次防御==1)
            Buff.affect(this, Swiftthistle.TimeBubble.class).reset(1+belongings.技能等级(无畏冲锋.class));

        if(enemy!=null&&belongings.hasItem(新月护卫.class)&&enemy.第x次防御==1)
            damage+=enemy.生命(0.1f+belongings.技能等级(新月护卫.class)*0.05f);

        //endregion

        return damage*伤害倍率;
    }

    public float 攻击效果() {
        float x=1;
        if(符文("燕返"))x+=1;
        if (SPDSettings.固定攻速() != 5||
                subClass(HeroSubClass.灵月杀手)||
                符文("新命运")||
                符文("大腕")||
                符文("一板一眼")) {
            x/=增加攻击的攻速;
        }
        if(x<1)x=1;
        return x;
    }
    public float 副武器效果(){
        float x=1;
        x+=pointsInTalent(Talent.复合损伤,0.1f);
        x+=pointsInTalent(Talent.干戚双持,0.15f);
        if(符文("左撇子"))
            x+=0.7f;
        if(符文("装备大师"))
            x+=0.15f;

        if(符文("飞机手"))
            x-=0.3f;
        if(符文("右手麒麟臂"))
            x-=0.15f;
        if(符文("双剑华斩"))
            x+=0.6f;
        if(符文("胡来的左手"))
            x+=Random.Float(-.3f,0.45f);
        if(符文("无敌左手"))
            x+=1.7f;
        if(subClass(HeroSubClass.武器大师)&&职业精通())
            x+=0.3f;
        return x;
    }

    private float 攻击特效(Char enemy,float damage){
        //已判!=null
        damage=蛇皮走位(enemy,damage);
        if (subClass == HeroSubClass.角斗士) {
            Buff.affect(this, Combo.class).hit(enemy);
        }
        if(enemy!=null){
            if(符文("马东锡"))
                if(第x次攻击%2==0)
            Paralysis.prolong(enemy, Paralysis.class, 1);
            else damage*=10;
        }

        if(天赋(Talent.错失良机)){
            算法.修复效果(()->{
                Buff.prolong(this,Invisibility.class,pointsInTalent(Talent.错失良机,2));
            });
        }
        if(女人())
        if(红色高跟.概率()>0&&Random.Int(7)<=红色高跟.概率()){
            Buff.affect(enemy,Charm.class,红色高跟.概率());
        }
        if(符文("Red之滚石")&&Random.Int(2)==0){
            float finalDamage1=damage;
            天降.落(enemy.pos,new ThrowingStone(),()->{
                for(int n: PathFinder.范围3){
                    Char c=Actor.findChar(enemy.pos+n);
                    if(c!=null&&c.alignment==Char.Alignment.ENEMY)
                        c.damage(finalDamage1/2f);

                    enemy.damage(finalDamage1/2f);
                }
            }).缩放(10);
        }
        if(belongings.weapon剑()&&符文("巨剑术")&&Random.Int(2)==0){
            float finalDamage1=damage;
            天降.落(enemy.pos,new Greatsword(),()->{
                for(int n: PathFinder.范围5){
                    Char c=Actor.findChar(enemy.pos+n);
                    if(c!=null&&c.alignment==Char.Alignment.ENEMY)
                        c.damage(finalDamage1);

                    enemy.damage(finalDamage1);
                }
            }).缩放(15);
        }
        if(符文("踢踏舞")&&hasbuff(战斗状态.class)){
            Buff.affect(this,踢踏舞.class).set(攻击效果());
        }
        if(符文("登神长阶")&&(lvl>=22||hasbuff(战斗状态.class))){
            Buff.affect(this,登神长阶.class).set(攻击效果());

            if(lvl>=8||buff(登神长阶.class).max()){
                for (int n : PathFinder.NEIGHBOURS8){
                    Char c= Actor.findChar(pos+n);
                    if(c!=null){
                        c.damage(damage*0.2f*攻击效果());
                    }
                }
            }
        }
        if(符文("不灭之握")&&enemy.isAlive()&&nobuff(不灭之握冷却.class)){
            Buff.affect(this,不灭之握冷却.class,5);
            生命成长+=5;
            enemy.damage(HT(0.04f));
            回百分比血(0.02f);
        }
        if(天赋(Talent.咒术之刃))
        enemy.damage(魔力(pointsInTalent(Talent.咒术之刃,0.33f))*攻击效果());

        if(神知之戒.范围(this)>0)
            enemy.damage(光照范围()*攻击效果());


        if(subClass(HeroSubClass.战斗法师)&&职业精通())
            Recharging.chargeWands(0.625f*攻击效果());

        if(天赋(Talent.充能护甲)){

            float x=0;
            for(Item i: belongings.backpack){
                if(i instanceof Wand w){
                    x+=w.curCharges*pointsInTalent(Talent.充能护甲,0.1f)/10f;
                }
            }
            回百分比护甲(Math.min(pointsInTalent(Talent.充能护甲,0.1f),x));

        }
        if(英精英雄==0)
            Buff.affect(enemy,火毒.class).reignite(enemy);

        if(英精英雄==6&&算法.概率学(15))
            算法.修复效果(()->{
                Buff.affect(enemy,Frost.class,Frost.DURATION*0.15f);
            });

        if(符文("邦！"))
            for(int i : PathFinder.NEIGHBOURS9){
                Char c=Actor.findChar(enemy.pos+i);
                if ( c!=null&&c.alignment==Alignment.ENEMY){
                    c.damage(damage*0.1f*攻击效果());
                    break;
                }
            }
        if(符文("暴击邦！"))
            for(int i : PathFinder.NEIGHBOURS9){
                Char c=Actor.findChar(enemy.pos+i);
                if ( c!=null&&c.alignment==Alignment.ENEMY){
                    c.damage(damage*0.45f*攻击效果());
                    break;
                }
            }

        if(符文("你好我能换个位置吗"))
            Actor.add( new Swap(this,enemy));

        if (符文("真灵魂虹吸")){
            回血(enemy.HT(0.1f*攻击效果()));
        }
        if (subClass(HeroSubClass.神兽之灵)){
            if(enemy.第x次防御==1){
                Buff.prolong(enemy,Paralysis.class,2);
            }
        }
        if (符文("贯穿星辰")){
            Ballistica b=new Ballistica(pos,enemy.pos,Ballistica.IGNORE_SOFT_SOLID);

            for (int i : b.subPath(2, b.dist)){
                Char ch = Actor.findChar( i );
                if (ch != null&&ch.isAlive())
                    ch.damage(damage*攻击效果(),this);
            }
        }
        if (subClass(HeroSubClass.不灭战士)&&hasbuff(战斗状态.class)) {
            生命成长+=pointsInTalent(Talent.不灭之魂,0.05f)*攻击效果();
            攻击成长+=pointsInTalent(Talent.怀恨在心,0.025f)*攻击效果();

        }

        if(符文("健身")) strength+=0.05f*攻击效果();
        if(符文("光盾打击")&&nobuff(光盾打击冷却.class)){
            Buff.affect(this,必定暴击.class);

            Buff.affect(this,光盾打击冷却.class,10f/RingOfEnergy.weaponChargeMultiplier(this) );
            回已损失血(0.15f);
        }
        if(符文("丛刃")&&nobuff(丛刃冷却.class)){
            Buff.affect(this,丛刃.class,12f );
            Buff.affect(this,丛刃冷却.class,12f );
        }
        if(distance(enemy)>3&&符文("要射金液了")){
            new LiquidMetal().quantity(Math.round(攻击效果())).collect();
        }
        if(符文("雷霆腰带")){
            防御成长+=0.075f*攻击效果();
            魔抗成长+=0.075f*攻击效果();
        }
        if(enemy.第x次防御==1&&符文("心之疗")){
            治疗成长+=0.3f;
        }
        if(enemy.第x次防御==1&&符文("心之力")){
            strength+=0.2f;
        }
        if(enemy.第x次防御==1&&符文("心之抗")){
            防御成长+=0.5f;
            魔抗成长+=0.5f;
        }
        if(enemy.第x次防御==1&&符文("给你打成折叠屏")){
            enemy.折叠屏=true;
        }


        if(符文("吸元秘术")){
            if(hasbuff(吸元秘术冷却.class)){
                buff(吸元秘术冷却.class).spendConstant(((enemy.老鬼()||enemy.小老鬼())?4.5f:3)*攻击效果());
            }else{
                Buff.affect(this,吸元秘术冷却.class,30);
                回血(HT(0.1f*攻击效果()));
            }
        }

        if(符文("赐死剑气")&&enemy.isAlive()){
            if(hasbuff(赐死剑气冷却.class)){
                buff(赐死剑气冷却.class).spendConstant(2*攻击效果());
            }else{
                Buff.affect(this,赐死剑气冷却.class,20);
                回血(enemy.HT(0.1f));
                enemy.damage(enemy.HT(0.1f));
            }
        }

        if(符文("揠苗助攻")&&在水中()){
            enemy.damage(魔力()*攻击效果());
        }
        if(符文("凡灵双剑")){
            enemy.damage(damage*0.25f*攻击效果());
        }

        if(符文("无形威胁")&&hasbuff(无形威胁.class)){
            enemy.damage(damage/2f);
            Buff.detach(this,无形威胁.class);
        }

        if(符文("智慧末刃:医学奇迹")){
            enemy.damage(魔力()*攻击效果());
            if(半血以下())回血(魔力()*攻击效果());
        }

        if(符文("丛刃")&&hasbuff(丛刃.class)){
            buff(丛刃.class).set(-1);
            enemy.damage(damage/10f);
        }

        if(符文("附魔剑")&&enemy.isAlive())
            enemy.damage(damage*RingOfArcana.enchantPowerMultiplier(this)*攻击效果());

        if(符文("砍倒")&&enemy.isAlive()) enemy.damage((0.1f*max()
                                                        +drRoll())*攻击效果());
        if(符文("痛苦")&&enemy.isAlive()) enemy.damage(50*死亡次数*攻击效果());

        if(belongings.充满技能(果决攻击.class))
            回百分比血((1+belongings.技能等级(果决攻击.class))*0.02f*攻击效果());

        if(符文("吸收痛苦"))
        if (buff(吸收痛苦.class)!=null) {
            if(enemy.isAlive())
                enemy.damage(buff(吸收痛苦.class).痛苦()*攻击效果(),吸收痛苦.class);
        }

        if (天赋(Talent.MYSTICAL_CHARGE)){
            ArtifactRecharge.chargeArtifacts(this,pointsInTalent(Talent.MYSTICAL_CHARGE,0.25f)*攻击效果());
            Weapon.chargeWeapons(pointsInTalent(Talent.MYSTICAL_CHARGE,0.25f)*攻击效果());
        }

        if(Dungeon.符文("装备星蚀")&&nobuff(星蚀冷却.class))Buff.affect(this,星蚀.class,2).set(攻击效果(),enemy);

        if(subClass(HeroSubClass.圣女))Buff.affect(enemy,仙法.class,3).set(攻击效果(),this);

        if(enemy.isAlive()&&符文("魄罗爆破手")){
            扔出(enemy.pos,new 魄罗(),()->{
                if (enemy.isAlive())
                    enemy.damage(enemy.HT(0.015f));
            });
        }
        if(enemy instanceof Mob m&&m.第x次防御==1&&符文("拿来吧你")){
            if(m.loot!=null){
                m.createLoot().quantity(Math.round(攻击效果())).collect();
            }
        }
        if(符文("秘术冲拳")){
            Weapon.chargeWeapons(0.625f*攻击效果());
            Recharging.chargeWands(0.625f*攻击效果());
            ArtifactRecharge.chargeArtifacts(this,0.625f*攻击效果());
        }

        if(符文("外交豁免")){
            for (Mob mob : Dungeon.level.mobs) {
                if(mob.hasbuff(外交豁免.class)){
                    Buff.detach(mob,外交豁免.class);

                }
            }
            if(enemy.isAlive())
            Buff.affect(enemy,外交豁免.class,5);
        }
        if(符文("装备疾射火炮")&&nobuff(疾射火炮.class)){
            Buff.affect(this,疾射火炮.class,10);
        }
        if((符文("飞身踢")||符文("即死"))){
            if(符文("飞身踢"))
            回百分比血(0.05f);

            if(enemy.HP<=
               (符文("即死")?
                        enemy.HT(0.25f):0)
               +(符文("飞身踢")?HT(0.2f):0))
                Buff.affect(enemy,Grim.GrimTracker.class).maxChance = 100f;
        }

        if(符文("连锁闪电")){

            for(Mob m:getVisibleEnemies()){
                if(m.alignment==Alignment.ENEMY&&m!=enemy){
                    m.damage(max()*0.5f*攻击效果());
                }
            }
        }
        if(符文("当头一棒")&&算法.概率学(1/3f))
            Buff.prolong(enemy,Paralysis.class,3);

        if(符文("我开挂了"))
            Buff.affect(enemy,Grim.GrimTracker.class).maxChance = 100f;

        if (subClass==HeroSubClass.征服者) {
            Buff.affect(this, 征服.class).叠层(攻击效果());
        }
        if (subClass(HeroSubClass.死灵术士)){
            SoulMark.prolong(enemy,SoulMark.class,SoulMark.DURATION+(Dungeon.hero.职业精通()?10:5));
        }

        if(天赋(Talent.荣耀之证)){
            回百分比护甲(pointsInTalent(Talent.荣耀之证,0.075f*攻击效果()));
        }
        if(天赋(Talent.荣耀之证)){
            回百分比护甲(pointsInTalent(Talent.荣耀之证,0.075f*攻击效果()));
        }
        if(天赋(Talent.杀意波动))回血(感知范围()*pointsInTalent(Talent.杀意波动,0.35f)*攻击效果());

        if(天赋概率(Talent.大暗黑天,10))
            Buff.affect(enemy,Blindness.class,4f);

        if(符文("台风")){
            float finalDamage=damage;
            扔出(enemy.pos,new 魔法箭矢(),()->{
                if (enemy.isAlive())
                    enemy.damage(finalDamage*0.3f);
            });
        }
        if(符文("双刀流")){
            float finalDamage=damage;
            扔出(enemy.pos,new 魔法箭矢(),()->{
                if (enemy.isAlive())
                    enemy.damage(finalDamage*0.4f);
            });
        }
        if(符文("选牌")){
            int x=Random.Int(2);
            if(x==0)护甲(已损失护甲(0.3f*攻击效果()));
            if(x==1)new Bomb.ConjuredBomb().heroexplode(enemy.pos);
            if(x==2)Buff.affect(enemy,Paralysis.class,4);
        }
        if(符文("屠夫")&&算法.概率学(1/8f))
            new MysteryMeat().quantity(Math.round(攻击效果())).collect();

        if(符文("混乱")&&算法.概率学(1/5f))
            Buff.affect(enemy,Amok.class,6);

        if(subClass(HeroSubClass.真人)){
            boolean 触发=false;
            if(enemy.pos==pos+PathFinder.八卦开门){
                Generator.random().collect();
                sprite.绿说("开门");
                触发=true;
            }
            if(enemy.pos==pos+PathFinder.八卦休门){
                算法.修复效果(()->{
                    Buff.affect(enemy,Frost.class,Frost.DURATION);
                });
                sprite.绿说("休门");
                触发=true;
            }
            if(enemy.pos==pos+PathFinder.八卦生门){
                回百分比血(0.45f*攻击效果());
                sprite.绿说("生门");
                触发=true;
            }
            if(enemy.pos==pos+PathFinder.八卦伤门){
                if(enemy.isAlive())
                    enemy.damage(damage/2f*攻击效果());
                damage/=2f;
                sprite.绿说("伤门");
                触发=true;
            }
            if(enemy.pos==pos+PathFinder.八卦杜门){
                算法.修复效果(()->{
                    Buff.prolong(this,Invisibility.class,Invisibility.DURATION);
                });
                sprite.绿说("杜门");
                触发=true;
            }
            if(enemy.pos==pos+PathFinder.八卦景门){
                Buff.prolong(this,MindVision.class,MindVision.DURATION);
                sprite.绿说("景门");
                触发=true;
            }
            if(enemy.pos==pos+PathFinder.八卦死门){
                Buff.affect(enemy,Grim.GrimTracker.class).maxChance=100f;
                sprite.绿说("死门");
                触发=true;
            }
            if(enemy.pos==pos+PathFinder.八卦惊门){

                new Flare(5,32).color(0xFF0000,true).show(sprite,2f);

                int count=0;
                Mob affected=null;
                for(Mob mob: Dungeon.level.mobs.toArray(new Mob[0])){
                    if(mob.alignment!=Alignment.ALLY&&Dungeon.level.heroFOV[mob.pos]){
                        Buff.affect(mob,Terror.class,Terror.DURATION).object=id();

                        if(mob.buff(Terror.class)!=null){
                            count++;
                            affected=mob;
                        }
                    }
                }
                sprite.绿说("惊门");
                触发=true;
            }
            if(触发&&天赋(Talent.金光护罩))Buff.affect(this,圣盾.class).增加(pointsInTalent(Talent.金光护罩));
        }
        if(符文("命中的宠爱")) 命中成长+=0.5f*攻击效果();
        if(符文("毒素"))
        Buff.affect(enemy,Poison.class).set(damage*0.45f);

        if(subClass(HeroSubClass.血法师))
            血魔法(this);

        if(visibleEnemies()>1&&subClass(HeroSubClass.神兽之灵)){
            int 最多攻击=0;
            for(Mob m:getVisibleEnemies()){
                if(m.alignment==Alignment.ENEMY&&m!=enemy){
                    最多攻击++;
                    if(最多攻击>1+pointsInTalent(Talent.极凌飓风))break;
                    if(m.isAlive())m.damage(damage*攻击效果()*(0.35f+pointsInTalent(Talent.极凌飓风,0.1f)));
                }
            }
        }

        if(重生怪物.equals("白化老鼠"))
            if (damage>0&&Random.Int(2)==0) {
                Buff.affect(enemy,Bleeding.class).set(damage);
            }
        if(subClass(HeroSubClass.盾之勇者)&&职业精通())
            if(enemy.第x次防御==1){
                Buff.prolong(enemy,Vertigo.class,1);
            }
        if(符文("致盲"))
            if(enemy.第x次防御==1){
                Buff.prolong(enemy,Blindness.class,5);
            }

        if(subClass(HeroSubClass.实验狂鼠)&&算法.概率学(20+pointsInTalent(Talent.鼠爪刺击,20)))
            Buff.affect(enemy,Bleeding.class).set(damage*(0.25f));

        if(算法.概率学(pointsInTalent(Talent.外交鼠段,15))){
            if(Char.hasProp(enemy,Char.Property.MINIBOSS)||Char.hasProp(enemy,Char.Property.BOSS)){

            }else{
                鼠化(this,enemy.pos);
            }
        }

        if(算法.概率学(pointsInTalent(Talent.灵魂烈焰,15)))
            Buff.affect(enemy,灵焰.class).reignite(enemy);

        if(enemy.isAlive()&&火毒箭矢.增加()>0){

            int effect=Random.Int(4)+火毒箭矢.增加();

            if(effect>=6&&enemy.buff(火毒.class)==null){
                Buff.affect(enemy,火毒.class).reignite(enemy);
            }else if(effect>=2){
                Buff.affect(enemy,Poison.class).set((effect-2));
            }
        }
        if(subClass(HeroSubClass.金刚独狼))
            回已损失血((0.005f+pointsInTalent(Talent.嗜血如故,0.005f)+(职业精通()?0.005f:0))*攻击效果());


        if ((enemy instanceof Rat||enemy instanceof Piranha)&&heroClass(HeroClass.灵猫)) {

            Buff.affect(this,必定命中.class);
            Buff.affect(this,必定暴击.class);
        }

        if (damage>0&&subClass==HeroSubClass.狂战士) {
           Buff.affect(this,怒气.class).damage(攻击效果());
        }

        PhysicalEmpower emp = buff(PhysicalEmpower.class);
        if (emp != null) {
            damage+= emp.dmgBoost;
            if(enemy!=null){
                emp.left--;
                if(emp.left<=0){
                    emp.detach();
                }
                Sample.INSTANCE.play(Assets.Sounds.攻击锤,0.75f,1.2f);
            }
        }

        if (enemy.isAlive()&&buff(赐福.效果.class)!=null) {
            if(enemy.恶魔亡灵())
                enemy.damage(魔力(HolyTome.class,0.4f*攻击效果()),赐福.INSTANCE);
            else
                enemy.damage(魔力(HolyTome.class,0.2f*攻击效果()),赐福.INSTANCE);
        }
        if(enemy.isAlive()&&符文("血之饥渴")){
            enemy.damage(0.1f*max()*攻击效果());
            if(半血以下())
                回血(0.1f*max()*攻击效果());
            else if(残血())
                回血(0.1f*max()*2.5f*攻击效果());
        }
        if(符文("附魔神剑")){
            for(Item i: belongings.backpack){
                if(i instanceof Weapon w&&w.hasEnchant()){
                    if(buff(MagicImmune.class)==null){
                        if(w.enchantment!=null){
                            damage=w.enchantment.proc(w,this,enemy,damage);
                        }
                    }
                }
            }
        }

        if(enemy.isAlive()&&符文("太阳神"))
            enemy.damage(光照范围()*攻击效果());

        if(enemy.isAlive()&&天赋(Talent.能量迸发))
            enemy.damage(pointsInTalent(Talent.能量迸发,0.125f)*Dungeon.energy*攻击效果());

        if(enemy.isAlive()&&符文("无极剑道"))
            enemy.damage(0.2f*max()*攻击效果());

        if(enemy.isAlive()&&符文("砍伤"))
            enemy.damage(0.5f*drRoll()*攻击效果());

        if(enemy.isAlive()&&符文("临终轻语"))
            enemy.damage(enemy.已损失生命(0.09f)*攻击效果());

        if(enemy.isAlive()&&符文("闪电打击")&&1f/attackDelay()>=1.5f)
            enemy.damage(20*攻击效果());


        if(第x次攻击%4==0){
            if(enemy.isAlive()&&符文("点亮他们"))
                enemy.damage(max()*攻击效果());
        }

        if(符文("万剑归宗")){
            int x=1;
            for(Item i: belongings){
                if(i instanceof Weapon w&&w.剑()){
                    if(万剑归宗.INSTANCE!=null)
                    万剑归宗.INSTANCE.更改贴图(w);

                    x++;
                }
            }
            if (万剑归宗.INSTANCE!=null) {
                万剑归宗.INSTANCE.设置总数量( x*10 );
                万剑归宗.INSTANCE.伤害( damage/10 );
            }
        }
        if(enemy.isAlive()&&enemy.第x次防御==1&&符文("夺金")){
            enemy.damage(damage*0.4f*攻击效果());
            Dungeon.gold(Math.round(new Gold().random().quantity()*攻击效果()));
        }
        if(enemy.isAlive()&&符文("均衡打击")){
            enemy.damage(damage*攻击效果());
        }
        if(enemy.isAlive()&&subClass(HeroSubClass.灵剪刺客)){
            enemy.damage(enemy.HT((0.001f*魔力())*攻击效果()*(1+pointsInTalent(Talent.六芒星针)+(第x次攻击%4==0&&职业精通()?
                                                                                              1:
                                                                                              0))));
        }
        if(enemy.isAlive()&&天赋(Talent.引针族射)){
            enemy.damage(damage*pointsInTalent(Talent.引针族射,0.1f)*攻击效果());
        }
        if(天赋(Talent.丝缕缠流)){
            if(hasbuff(Regeneration.class)){
                回血(buff(Regeneration.class).再生生命()*pointsInTalent(Talent.丝缕缠流)*攻击效果());
            }
            护甲(护甲恢复()*pointsInTalent(Talent.丝缕缠流)*攻击效果());
        }

        if(enemy.isAlive()&&Combo==0){

            if(第x次攻击%4==0)
                if(符文("双重打击")){
                    Combo+=攻击效果();
                    damage*=1.25f;
                }
            if(第x次攻击%3==0){
                if(符文("接二连三"))
                    Combo+=攻击效果();

                if(符文("农夫三拳"))
                    Combo+=攻击效果()*3;
            }

            if(符文("连拨击锤")){
                if(在上边(enemy.pos)&&nobuff(连拨击锤上冷却.class)){
                    Buff.affect(this,连拨击锤上冷却.class,8);
                    damage*=0.5f;
                    Combo+=5*攻击效果();
                }
                if(在下边(enemy.pos)&&nobuff(连拨击锤下冷却.class)){
                    Buff.affect(this,连拨击锤下冷却.class,8);
                    damage*=0.5f;
                    Combo+=5*攻击效果();
                }
                if(在左边(enemy.pos)&&nobuff(连拨击锤左冷却.class)){
                    Buff.affect(this,连拨击锤左冷却.class,8);
                    damage*=0.5f;
                    Combo+=5*攻击效果();
                }
                if(在右边(enemy.pos)&&nobuff(连拨击锤右冷却.class)){
                    Buff.affect(this,连拨击锤右冷却.class,8);
                    damage*=0.5f;
                    Combo+=5*攻击效果();
                }
            }
            if(暴击了&&符文("双发快射")){
                damage*=0.45f;
                Combo+=攻击效果();
            }


            if(符文("小型打击")){//1.2
                damage*=0.3f;
                Combo+=4*攻击效果();
            }
            if(符文("真连击")&&enemy.第x次防御==1){//1.25
                damage*=0.25f;
                Combo+=7*攻击效果();
            }

            if(符文("电火迸射")){//1.35
                damage*=0.225f;
                Combo+=6*攻击效果();
            }
            if(Combo>0)
                无动画连击(enemy,damage*攻击效果(),0,1);
        }

        if(enemy.第x次防御==1&&符文("先攻")){
            damage*=1.1f;
            Dungeon.gold(Math.round(damage*攻击效果()));
        }


        return damage;
    }

    private float 蛇皮走位(Char enemy,float damage){
            蛇皮走位=Math.min(100,蛇皮走位+6*攻击效果());

        if(蛇皮走位==100){
            SpellSprite.show(this, SpellSprite.HASTE, 1, 1, 0);
            蛇皮走位=0;

            if (!Document.ADVENTURERS_GUIDE.isPageRead(Document.走位)){
                GameScene.flashForDocument(Document.ADVENTURERS_GUIDE,Document.走位);
            }
            damage+=英雄伤害(最小防御(),drRoll())*pointsInTalent(Talent.步兵冲锋,0.25f);

            damage+=pointsInTalent(Talent.蓄意轰拳,0.5f)*strength();

            if (buff(Momentum.class)!=null&&buff(Momentum.class).freerunning()) {
                damage*=1+buff(Momentum.class).freerunTurns;
            }

            if(subClass(HeroSubClass.轻装步兵)&&职业精通()){
                damage*=speed()*1.45f;
            }
            if(subClass(HeroSubClass.苦行者))
                damage*=speed();

            if(enemy!=null){
                回血(speed());
//                Buff.施加(this, Swiftthistle.TimeBubble.class).reset(1);
            }
            if(符文("盈能攻击！")&&enemy.isAlive())
                enemy.damage(enemy.生命(0.2f));

            if(符文("额外闪现")&&!belongings.hasItem(StoneOfBlink.class))
                new StoneOfBlink().quantity(Math.round(攻击效果())).collect();


        }
        return damage;
    }
	//endregion


	//region 物理防御
    //region 闪避
    @Override
    public int 最小闪避(Char enemy ) {
        float evasion=0;

        if(heroClass(HeroClass.女忍)){
            evasion+=defenseSkill(enemy)*0.15f;
        }

        evasion*=增加闪避(enemy);
        return Math.round(evasion);
    }

    @Override
    public float 增加闪避(Char target) {
        float x=1;
        if(重生怪物.equals("下水道巨蛇"))x+=5f;

        if(belongings.armor12()){
            x*=0.85f;
        }
        if (belongings.armorDR(忍服.class)) {
            x*= 1.03f;
        }
        if (belongings.armorDR(风衣.class)) {
            x*=1.1f;
        }
        if(nobuff(静止状态.class))
        x+=pointsInTalent(Talent.蛇皮走位,0.15f);

        x+=pointsInTalent(Talent.避他锋芒,0.075f);
        x+=pointsInTalent(Talent.猫反应7,0.175f)*根据已损失生命();
        if(符文("最后生还者")&&半血以下())x*=1.45;
        if(符文("唯物主义者")&&target!=null&&target instanceof Wraith) x*=1.75f;
        if(符文("会心闪避"))x=暴击判定(null,x);
        x *= 综合属性()*(1+pointsInTalent(Talent.下肢强化,0.1f));
        x*=RingOfEvasion.evasionMultiplier(this);

        if(SPDSettings.固定移速()!=5)
            x*=增加闪避的移速;

        x*=1+pointsInTalent(Talent.舞动身法,0.08f);
        if(hasbuff(幽灵保护.class)) x*=1.3f;
        if (belongings.armor1() != null) {
            x = belongings.armor1().evasionFactor(this, x);
        }
        if (belongings.armor2() != null) {
            x = belongings.armor2().evasionFactor(this, x);
        }
        return x;
    }
    @Override
    public int defenseSkill(Char enemy) {

        if (buff(Combo.ParryTracker.class)!=null&&enemy!=null) {
            if (canAttack(enemy) && !isCharmedBy(enemy)) {
                Buff.affect(this, Combo.RiposteTracker.class).enemy = enemy;
            }
            return Char.INFINITE;
        }

        //        if (buff(圆盾.GuardTracker.class)!=null) {
        //            return Char.INFINITE_ACCURACY;
        //        }

        int 升级倍=heroClass(HeroClass.来世)?2:1;
        int evasion = 最大闪避 +(lvl>=最大等级?
(符文("升级升级:闪避")?2:1)*(lvl+1)*升级倍:
                                           (符文("升级升级:闪避")?2:1)*lvl*升级倍-1);
        if(heroClass(HeroClass.凌云)){
            evasion +=15;
        }
        evasion+=敏捷()/2f;
        evasion+=闪避成长;
        evasion += pointsInTalent(Talent.顶福精华, 5);

        float evasionx=1;
        evasionx+= pointsInTalent(Talent.顶福精华, 0.08f);
        evasionx+= pointsInTalent(Talent.遮云见日, 0.25f);

        if(天赋(Talent.快速布阵)){
            evasionx+=(strength()-10)*属性增幅()/2f*(pointsInTalent(Talent.快速布阵,0.25f));
        }
        if(裸衣()){
            evasionx+=(strength()-10)*属性增幅()/2f;
        }
        evasionx+=英精英雄成长;
        if(英精英雄==4)evasionx*=4;
        if (paralysed > 0) {
            evasionx /= 2;
        }
        evasion*=evasionx*增加闪避(enemy);

        闪避get=evasion;
        return GameMath.gate(算法.最小数值,evasion,算法.最大数值);
    }
    //endregion

    @Override
    public float glyphLevel(Class<? extends Armor.Glyph> cls) {
        if (belongings.armor1() != null && belongings.armor1().hasGlyph(cls, this)) {
            return 1+0.03f*belongings.armor.强化等级();
        }else if (belongings.armor2() != null && belongings.armor2().hasGlyph(cls, this)) {
            return 1+0.03f*belongings.armor2.强化等级();
        } else {
            return super.glyphLevel(cls);
        }
    }

    @Override
    public float 防御时(Char enemy, float damage) {

        if(enemy!=null){

            if(enemy instanceof 塔防史莱姆 t){

                if(!算法.isDebug())
                damage(1+(t.死亡分裂表==null?0:t.死亡分裂表.length));

                t.死亡分裂表=null;
                t.die(null);
            }
        }
        if(enemy!=null)
            游戏日志.记录行为("防御",enemy.getClass().getSimpleName());
//        if(算法.概率学(反击())){
//            attack(enemy);
//        }
        if(enemy!=null&&(heroClass(HeroClass.机器)||种族天赋.equals("机器")))
            Sample.INSTANCE.play(Assets.Sounds.金属受伤);
        else if(enemy!=null&&heroClass(HeroClass.灵猫)&&damage>=HT(0.25f))
            Sample.INSTANCE.play(Assets.Sounds.哈气猫);
        else if(enemy!=null&&男人())
                Sample.INSTANCE.play(Assets.Sounds.男人);
        else if(enemy!=null&&女人())
            Sample.INSTANCE.play(Assets.Sounds.女人);

        if(enemy!=null)
        Statistics.物理防御++;

        if(enemy!=null)
        Badges.解锁重武();


        damage=物理抗性(enemy,damage);

        damage=防御特效(enemy,damage);

        CapeOfThorns.Thorns thorns = buff(CapeOfThorns.Thorns.class);
        if (enemy!=null&&thorns!=null) {
            damage= thorns.proc(damage,enemy);
        }
        WandOfLivingEarth.RockArmor rockArmor = buff(WandOfLivingEarth.RockArmor.class);
        if (enemy!=null&&rockArmor!=null) {
            damage= rockArmor.absorb(damage);
        }

        if (belongings.armor1() != null) {
            damage= belongings.armor1().防御时(enemy,this,damage);
        }
        if (belongings.armor2() != null) {
            damage= belongings.armor2().防御时(enemy,this,damage);
        }
        if(belongings.armor12()){
            damage*=1.15f;
        }

        if(男人())
        damage+=男人国徽章.受伤();

        if(nobuff(战斗状态.class)&&heroClass(HeroClass.近卫)){
            damage-=3f;
        }
        if(符文("未知防御"))damage-=幸运值()*10;

        if(enemy!=null&&重生怪物.equals("史莱姆"))
            damage=算法.固衰(damage,5);

        return super.防御时(enemy, damage);
    }

    private float 防御特效(Char enemy,float damage){

        if(enemy!=null&&符文("攻守兼备"))
            攻击特效(enemy, damage*5);


        if(enemy!=null&&天赋(Talent.皇室传承)){
            Dungeon.gold(new Gold().random(pointsInTalent(Talent.皇室传承,0.15f)).quantity());
        }
        if(enemy!=null&&皇室佩剑.概率()>0&&算法.概率学(皇室佩剑.概率()))
            回血(皇室佩剑.回血());


        if(天赋(Talent.心惊肉跳)&&暴击率判定())
            回百分比血(pointsInTalent(Talent.心惊肉跳,0.05f)*暴击伤害());
        if(enemy!=null&&符文("忍者恢复")&&算法.概率学(10)){
            回百分比血(0.1f);
        }
        if (subClass == HeroSubClass.苦行者)
        Buff.affect(this, Momentum.class).gainStack(0.75f);
        if(enemy!=null&&符文("吸元秘术")){
            if(hasbuff(吸元秘术冷却.class)){
                buff(吸元秘术冷却.class).spendConstant((enemy.老鬼()||enemy.小老鬼())?4.5f:3);
            }
        }
        if(enemy!=null&&符文("阴得没边")){
            Buff.affect( this, Invisibility.class, 3 );
            Buff.affect(this,必定命中.class);
            Buff.affect(this,必定暴击.class);
        }
        if(符文("装备死亡之舞"))
            if(damage*0.3f>0){
                if(enemy!=null){
                    死舞 deferred=Buff.affect(this,死舞.class);
                    deferred.extend(damage*0.3f);

                    sprite.showStatus(CharSprite.警告橙,Messages.get(死舞.class,"deferred",damage*0.3f));
                }
                damage*=0.7f;
            }
        if(enemy!=null&&符文("混乱")&&算法.概率学(1/5f))
            Buff.affect(enemy,Amok.class,6);

        if(enemy!=null&&heroClass(HeroClass.鼠弟)){
            Sample.INSTANCE.play(Assets.Sounds.RAT);
            for (int n : PathFinder.NEIGHBOURS8){
                Char c= Actor.findChar(pos+n);
                if(c!=null&&c.alignment == Alignment.ENEMY&&Dungeon.level.heroFOV[c.pos]){

                    sprite.attack(enemy.pos,new Callback() {
                        @Override
                        public void call() {
                            AttackIndicator.target(enemy);
                            if (attack(enemy,pointsInTalent(Talent.灵动尾击,0.4f),英雄伤害(RingOfForce.heromin(),RingOfForce.heromax()),1)) {
                                Sample.INSTANCE.play(Assets.Sounds.HIT);
                            }
                            Invisibility.notimedispel();
                            spendAndNext(0);
                        }
                    });
                }
            }
        }
        if(enemy!=null&&heroClass(HeroClass.凌云)){
            enemy.damage(damage);
        }
        if(enemy!=null&&subClass(HeroSubClass.金刚独狼))回已损失血(0.005f+pointsInTalent(Talent.嗜血如故,0.005f)+(职业精通()?0.005f:0));
//        if(heroClass(HeroClass.狼卜))
//        if(hasbuff(Hunger.class)){
//            if(buff(Hunger.class).饱腹()){
//                damage*=0.7f;
//            }
//            if(buff(Hunger.class).饥饿()){
//                damage*=1.3f;
//            }
//        }
        if (enemy!=null&&subClass==HeroSubClass.狂战士) {
            Buff.affect(this,怒气.class).damage();
        }


        return damage;
    }

    private float 物理抗性(Char enemy,float damage){

        if(符文("我让你打我"))
            damage*=0.95f;

        if(heroClass(HeroClass.狼卜))damage*=0.7f;
        if(enemy!=null&&视野范围(enemy))
            damage*=1-pointsInTalent(Talent.戒备之心,0.05f);
        if(天赋(Talent.欧皇庇护))
            damage*=1-Random.Float(0,pointsInTalent(Talent.欧皇庇护,0.2f));
        if(enemy!=null&&符文("外交豁免")){
            if(enemy.nobuff(外交豁免.class))
                damage*=0.25f;
        }

        if(enemy!=null&&enemy.恶魔亡灵()){
            damage*=本命玉佩.防御();
        }
        if(第x次防御%4!=0){
            if(符文("米4达"))
                damage*=1-0.4444f;
        }
        if(符文("坚韧之躯"))
            damage*=1-0.2f*根据已损失生命();
        if(enemy!=null&&enemy.isAlive()&&符文("奉献"))
            enemy.damage(enemy.生命(0.3f));

        if(符文("铁板鞋"))
            damage*=0.9f;
        if(符文("会心防御"))
            damage*=1-暴击率()*0.2f;
        if (enemy!=null&&enemy.恶魔亡灵()&&heroClass(HeroClass.CLERIC)) {
            damage*=0.8f;
}
        damage*=中国国旗.受伤();
        if(符文("防具的宠爱")&&belongings.armor1()!=null)
            damage*=1-(belongings.armor.tier()+belongings.armor.强化等级())/
                      (2f+(belongings.armor.tier()+belongings.armor.强化等级()));


        if(符文("防具的宠爱")&&belongings.armor2()!=null)
            damage*=1-(belongings.armor.tier()+belongings.armor2().强化等级())/
                      (2f+(belongings.armor.tier()+belongings.armor2().强化等级()));


        if(符文("帝星飘摇荧惑高"))
            damage*=2;

        if(符文("走完红色路线")&&中国国旗.受伤()<1)
            damage*=0.8f;



        if(enemy!=null&&符文("伤害转嫁")){
            for (Mob mob : Dungeon.level.mobs.toArray( new Mob[0] )) {
                if (mob.isAlive()&&mob.alignment == Alignment.ENEMY && Dungeon.level.heroFOV[mob.pos]) {
                    mob.damage(damage);
                }
            }
        }
        damage*=巨大蟹钳.受到();
        damage*= RingOfTenacity.damageMultiplier(this);

        if(符文("止戈"))
            damage*=1.1f;

        if(enemy!=null&&enemy.NEIGHBOURS8(this))
            damage*=宝石肛塞.受伤();

        if(enemy!=null&&(老鬼()||小老鬼())&&符文("费米悖论")){
            damage*=0.8f;
        }

        if(enemy!=null&&belongings.weapon(联合盾.class)&&算法.概率学(15)){
            damage=0;
        }
        return damage;
    }
	//endregion

    @Override
    public void damage(float dmg, Object 来源) {


        if (buff(TimekeepersHourglass.timeStasis.class) != null
            || buff(TimeStasis.class) != null) {
            return;
        }

        //regular damage interrupt, triggers on any damage except specific mild DOT effects
        // unless the player recently hit 'continue moving', in which case this is ignored
        if (!(来源 instanceof Hunger||来源 instanceof Viscosity.DeferedDamage)&&damageInterrupt) {
            if(dmg>HT(SPDSettings.受伤打断()*0.15f)){
                Sample.INSTANCE.play(Assets.Sounds.HEALTH_CRITICAL,1);
                if(SPDSettings.打断英雄())
                        interrupt();
            }
        }

        if (this.buff(Drowsy.class) != null) {
            Buff.detach(this, Drowsy.class);
            GLog.橙(Messages.get(this,"pain_resist"));
        }
        if (!(来源 instanceof Hunger))
        dmg=受伤特效(dmg,来源);

        if (!(来源 instanceof Hunger))
        dmg=受伤抗性(dmg,来源);
        if(dmg<0)dmg=0;

        if(Dungeon.系统挂来(系统挂来.挨打就变强)){
            strength+=0.1f*dmg/20f;
        }

        //英雄受伤时
        float preHP =HP+shielding();

        if (来源 instanceof Hunger) preHP -= shielding();
        super.damage(dmg,来源);


        float postHP =HP+shielding();

        if (来源 instanceof Hunger) postHP -= shielding();
        float effectiveDamage = preHP - postHP;

        if (effectiveDamage <= 0) return;


        if (buff(Challenge.DuelParticipant.class) != null) {
            buff(Challenge.DuelParticipant.class).addDamage(effectiveDamage);
        }

        //if the intensity is very low don't flash at all
        if (effectiveDamage>HT(SPDSettings.受伤打断()*0.15f*1.68f)) {

            if (isAlive()) {//致命伤害
                if(天赋(Talent.狼怒之气))回血(pointsInTalent(Talent.狼怒之气,0.125f)*effectiveDamage);
                if(符文("士兵男孩"))
                    new Bomb().heroexplode(pos);

                if(belongings.weapon(末地烛剑.class))治疗成长+=0.03f;
                if(符文("我让你额啊"))
                    回百分比护甲(0.15f);

                if(!符文("我让你额啊")){
                    GameScene.flash(0xFF4444);

                    Sample.INSTANCE.play(Assets.Sounds.HEALTH_WARN,1);

                    //hero gets interrupted on taking serious damage, regardless of any other factor

                    if(SPDSettings.打断英雄())
                            interrupt();
                    damageInterrupt=true;
                }

                if(符文("帝王引擎"))
                    回血(dmg*0.75f);
            }
        }
    }

    private float 受伤抗性(float dmg,Object 来源){

        if (!(来源 instanceof Hunger)){
            if( HT(果刚之戒.isImmune(this))<dmg)dmg=0;
        }
        if(符文("倘若我说我绷住了呢")&&Random.Int(3)==0)
            dmg=0;

        if(来源 instanceof Hunger){
            if(符文("我让你饥饿"))
                dmg=0;
        }
        if(符文("三国杀:司马懿")&&来源 instanceof Mob mob){
            Item item= mob.createLoot();
            if(item!=null)
                if(!(item instanceof Gold)){
                    item.collect();
                    if(belongings.hasItem(item.getClass()))
                        dmg=0;
                }
        }

        if(符文("守护灵")&&hasbuff(守护灵次数.class)&&buff(守护灵次数.class).count>0){
            buff(守护灵次数.class).set(-1);
            dmg/=2;
        }

        if(Dungeon.系统挂来(系统挂来.拼多多系统))dmg*=0.01f;
        if (buff(ScrollOfChallenge.ChallengeArena.class)!=null){
            dmg*= 0.67f;
        }
        if (符文("隐形人"))dmg*=3;
        if(符文("我让你打我"))
            dmg*=2;
        if(belongings.weapon(诅咒之刃.class))dmg*=3;
        if(符文("伶俐斗士"))
            dmg*=1-魔力()*0.002f;
        if(符文("区区致命伤"))
            dmg*=1-根据已损失生命()*0.9f;
        if(符文("我开挂了"))
            dmg*=3;
        if(符文("末法"))
            dmg*=0.8f;

        if(hasbuff(冥想.class))
            dmg/=2f;

        if(符文("坚固壁垒")&&dmg>=生命(0.1f)){
            dmg/=2f;
        }

        if(天赋(Talent.意志坚定))
            dmg*=1-pointsInTalent(Talent.意志坚定,0.075f)*根据已损失生命();

        if(符文("万流沧澜")){
            int 水格=0;
            for(int x:Dungeon.level.map){
                if(x==Terrain.WATER)水格++;
            }
            dmg-=水格;
        }


        if(适应性头盔!=null&&符文("适应性头盔")){
            if(适应性头盔==来源) dmg*=0.8f;
        }
        适应性头盔=来源.getClass();

        Buff.affect(this,受伤累计.class).set(dmg);
        return dmg;
    }
    public void 击杀特效(){
        if(heroClass(HeroClass.巫女)){
            Recharging.chargeWands(1);
        }
    }

    private float 受伤特效(float dmg,Object 来源){

        if(heroClass(HeroClass.巫女)){
            回血(dmg*0.08f);
        }

        if(false&&dmg<=lvl(0.25f)){//波罗神盾
            Buff.affect(this,圣盾.class).增加(1);
        }
        if(dmg>0&&符文("波罗神盾"))
            Buff.affect(this,Barrier.class).增加(dmg);
        if(符文("苦行僧"))
            Buff.prolong(this,BlobImmunity.class,BlobImmunity.DURATION);


        if(符文("千锤百炼"))生命成长+=dmg*0.03f;
        if(符文("万世催化石")){
            Weapon.chargeWeapons(dmg*0.1f);
            Recharging.chargeWands(dmg*0.1f);
            ArtifactRecharge.chargeArtifacts(this,dmg*0.1f);
        }
        if(符文("血腥洞察")&&dmg>=HT(0.04f)){
            Buff.affect(this,必定暴击.class);
        }
        if(符文("淬炼血液")){
            生命成长+=dmg*0.03f;
        }


        return dmg;
    }

    public void checkVisibleMobs() {
        ArrayList<Mob> visible = new ArrayList<>();

        boolean newMob = false;

        Mob target = null;
        for (Mob m : Dungeon.level.mobs.toArray(new Mob[0])) {
            if(m.hasbuff(Invisibility.class))continue;//隐形切换不到目标
            if (fieldOfView[m.pos] && m.landmark() != null) {
                Notes.add(m.landmark());
            }

            if (fieldOfView[m.pos] && m.alignment == Alignment.ENEMY) {
                visible.add(m);
                if (!visibleEnemies.contains(m)) {
                    newMob = true;
                }

                //only do a simple check for mind visioned enemies, better performance
                if ((!mindVisionEnemies.contains(m) && QuickSlotButton.autoAim(m) != -1)
                        || (mindVisionEnemies.contains(m) && new Ballistica(pos, m.pos, Ballistica.PROJECTILE).collisionPos == m.pos)) {
                    if (target == null) {
                        target = m;
                    } else if (distance(target)>distance(m)) {
                        target = m;
                    }
                    if (m instanceof Snake &&Dungeon.level.distance(m.pos,pos)<=4
                            && !Document.ADVENTURERS_GUIDE.isPageRead(Document.GUIDE_EXAMINING)) {
                        GameScene.flashForDocument(Document.ADVENTURERS_GUIDE, Document.GUIDE_EXAMINING);
                        //we set to read here to prevent this message popping up a bunch
                        Document.ADVENTURERS_GUIDE.readPage(Document.GUIDE_EXAMINING);
                    }
                }
            }
        }

        Char lastTarget = QuickSlotButton.lastTarget;
        if (target != null && (lastTarget == null ||
                !lastTarget.isAlive() || !lastTarget.isActive() ||
                lastTarget.alignment == Alignment.ALLY ||
                !fieldOfView[lastTarget.pos])) {
            QuickSlotButton.target(target);
        }

        if (newMob) {
            if (resting) {
                Dungeon.observe();
            }

            if(target!=null&&target.alignment==Alignment.ENEMY&&target.isAlive()){
//                AttackIndicator.updateState();

                Mob finalTarget=target;

                if(belongings.weapon(神之放大镜.class))finalTarget.damage(max()*2.45f);

                if(符文("天狗的宠爱")){
                    扔出(target.pos,new 魔法箭矢(),()->{
                        if (finalTarget.isAlive())
                            finalTarget.damage(max()*0.5f);
                    });
                }

                if(天赋(Talent.乳目真视))
                    if (finalTarget.isAlive())
                        finalTarget.damage(max()*pointsInTalent(Talent.乳目真视,0.25f));


                if(符文("阿玛特拉斯"))
                    Buff.affect(target,火毒.class).reignite(target);

                if(符文("无妨我已经看到了未来"))
                    Buff.affect(this,Invulnerability.class,10);

                if(符文("你也不想被发现吧"))
                    Buff.prolong(target,Paralysis.class,5);

                if(符文("我的刀盾")&&target.豺狼())
                    Buff.affect(target, Corruption.class);

                if(符文("!!!"))
                    attack(target,1/attackDelay(),0,Char.INFINITE);
            }


            if(SPDSettings.打断英雄()&&nobuff(Invisibility.class)){//发现新敌人
                sprite.showAlert();//惊讶！
                interrupt();
            }
        }

        visibleEnemies = visible;

        //we also scan for blob landmarks here
        for (Blob b : Dungeon.level.blobs.values().toArray(new Blob[0])) {
            if (b.volume > 0 && b.landmark() != null && !Notes.contains(b.landmark())) {
                int cell;
                boolean found = false;
                //if a single cell within the blob is visible, we add the landmark
                for (int i = b.area.top; i < b.area.bottom; i++) {
                    for (int j = b.area.left; j < b.area.right; j++) {
                        cell = j + i * Dungeon.level.width();
                        if (fieldOfView[cell] && b.cur[cell] > 0) {
                            Notes.add(b.landmark());
                            found = true;
                            break;
                        }
                    }
                    if (found) break;
                }

                //Clear blobs that only exist for landmarks.
                // Might want to make this a properly if it's used more
                if (found && b instanceof WeakFloorRoom.WellID) {
                    b.fullyClear();
                }
            }
        }
    }

    public int visibleEnemies() {
        return visibleEnemies.size();
    }

    public boolean visibleEnemy() {
        return visibleEnemies.size() > 0;
    }
    public Mob visibleEnemy(int index) {
        try{
            return visibleEnemies.get(index % visibleEnemies.size());
        }catch(Exception e){
            return null;
        }
    }

    public ArrayList<Mob> getVisibleEnemies() {
        return new ArrayList<>(visibleEnemies);
    }

    private boolean walkingToVisibleTrapInFog = false;

    private boolean getCloser(final int target) {

        if(算法.isDebug()){
            boolean 红=false;
            Char c=Actor.findChar(target);
            if(c!=null){
                if(c!=this&&c.alignment==Alignment.ENEMY)
                    红=true;
            }
            if(Dungeon.level.在深渊(target))
                红=true;
            if(Dungeon.level.在陷阱(target))
                红=true;
//            if(红){
//                sprite.parent.add(new TargetedCell(target));
//            }else{
//                sprite.parent.add(new TargetedCell(target,0x44FF44));
//            }
        }

//        if(Dungeon.level.在陷阱(target)){
//            final boolean[] 不踩={false};
//            float 按时;
//            if(SPDSettings.安全行走())按时=1.6f;
//            else{
//                按时=0.2f;
//            }
//            interrupt();
//            Game.runOnRenderThread(new Callback() {
//                @Override
//                public void call() {
//                    ArrayList<Object> objects = getObjectsAtCell(target);
//                    if(objects.get(0) instanceof Trap trap)
//                    GameScene.show(
//                            new WndOptions(TerrainFeaturesTilemap.tile(trap.pos,Dungeon.level.map[trap.pos]),
//                                           trap.name(),
//                                           Messages.get(Trap.class, "goto"),
//                                           Messages.get(Trap.class, "yes"),
//                                           Messages.get(Trap.class, "no") ) {
//
//                                private float elapsed = 0f;
//
//                                @Override
//                                public synchronized void update() {
//                                    super.update();
//                                    elapsed += Game.elapsed;
//                                }
//
//                                @Override
//                                public void hide() {
//                                    if (elapsed > 按时){
//                                        super.hide();
//                                    }
//                                }
//
//                                @Override
//                                protected void onSelect( int index ) {
//                                    if (index == 0 && elapsed > 按时) {
//
//                                    }else 不踩[0]=true;
//
//                                }
//                            }
//                                  );
//                }
//            });
//
//            if(不踩[0])
//            return false;
//        }

        if (target == pos){
            if(Dungeon.level.pit[target] && !Dungeon.level.solid[target]){
                if (flying || buff(Levitation.class) != null) {
                    if (!Chasm.jumpConfirmed) {
                        移动处理(target);
                        Chasm.heroJump(this);
                        interrupt();
                    }
                }
            }
            return false;
        }

        if(符文("传送")||(符文("水之瞬移")||符文("草之瞬移")||符文("门之瞬移"))&&!Dungeon.bossLevel()||算法.isDebug()){
            int cs=Math.round(1+0.3f*speed());
            if(Dungeon.bossLevel())cs=1;
            if(算法.isDebug()||符文("水之瞬移")||符文("草之瞬移")||符文("门之瞬移"))cs=64;

            boolean 可传送 = Dungeon.level.passable[target];
            if(符文("水之瞬移"))可传送=可传送&&Dungeon.level.map[pos]==Terrain.WATER;
            else if(符文("草之瞬移"))可传送=可传送&&在草丛();
            else if(符文("门之瞬移"))可传送=可传送&&在门上();

            if(可传送&&distance(target)<=cs&&Actor.findChar(target)==null){
                移动处理(target);
                ScrollOfTeleportation.appear(Hero.this,target);
                spend(1);

                search(false);
                interrupt();
                return true;
            }
        }

        if (rooted||(!(Dungeon.level instanceof LastLevel)&&hasbuff(塔防波次.class)&&!buff(塔防波次.class).能切换楼层)) {
            PixelScene.shake(1, 1f);
            return false;
        }
        if (subClass == HeroSubClass.时间刺客&&hasbuff(TimekeepersHourglass.timeFreeze.class)&&天赋(Talent.穿越零界)) {
            if(Dungeon.level.solid[target]&&Dungeon.level.distance(pos,target)<=1&&实体墙(pointsInTalent(Talent.穿越零界))){

                float delay = 1;

                if (buff(GreaterHaste.class) != null) {
                    delay = 0;
                }
                移动处理(target);
                sprite.move(pos, target);

                move(target);

                spend(delay/speed());

                search(false);
                interrupt();
                return true;
            }
        }


        int step = -1;

        if (Dungeon.level.adjacent(pos,target)) {

            path = null;

            if (Actor.findChar(target) == null) {
                if (Dungeon.level.passable[target] || Dungeon.level.avoid[target]) {
                    step = target;
                }
                if (walkingToVisibleTrapInFog
                        && Dungeon.level.traps.get(target) != null
                        && Dungeon.level.traps.get(target).visible
                        && Dungeon.level.traps.get(target).active) {
                    return false;
                }
            }

        } else {

            boolean newPath = false;
            if (path == null || path.isEmpty() || !Dungeon.level.adjacent(pos,path.getFirst()))
                newPath = true;
            else if (path.getLast() != target)
                newPath = true;
            else {
                if (!Dungeon.level.passable[path.get(0)] || Actor.findChar(path.get(0)) != null) {
                    newPath = true;
                }
            }

            if(SPDSettings.安全行走())newPath=true;

            if (newPath) {

                int len = Dungeon.level.length();
                boolean[] p = Dungeon.level.passable;//通行
                boolean[] v = Dungeon.level.visited;//参观
                boolean[] m = Dungeon.level.mapped;
                boolean[] 搜索过 = Dungeon.level.搜索过;
                boolean[] passable = new boolean[len];
                for (int i = 0; i < len; i++) {
                    if(SPDSettings.安全行走())
                        passable[i] = p[i] && (搜索过[i]||v[i] || m[i]);
                    else
                        passable[i] = p[i] && (v[i] || m[i]);
                }

                PathFinder.Path newpath = Dungeon.findPath(this, target, passable, fieldOfView, true);
                if (newpath != null && path != null && newpath.size() > 2 * path.size()) {
                    path = null;
                } else {
                    path = newpath;
                }
            }

            if (path == null) return false;
            step = path.removeFirst();

        }

        if (step != -1) {
            float delay = 1;

            if (buff(GreaterHaste.class) != null) {
                delay = 0;
            }

            if (Dungeon.level.pit[step] && !Dungeon.level.solid[step]
                    && (!flying || buff(Levitation.class) != null && buff(Levitation.class).detachesWithinDelay(delay/speed()))) {
                if (!Chasm.jumpConfirmed) {

                    Chasm.heroJump(this);
                    interrupt();
                } else {
                    flying = false;
                    remove(buff(Levitation.class)); //directly remove to prevent cell pressing
                    Chasm.heroFall(target);
                }
                移动处理(target);
                canSelfTrample = false;
                return false;
            }

            if (buff(GreaterHaste.class) != null) {
                buff(GreaterHaste.class).spendMove();
            }

            移动处理(step);

            sprite.move(pos, step);

            move(step);

            spend(delay/speed());

            search(false);

            return true;

        } else {

            return false;

        }

    }
    public void 移动处理(int gopot){

        Dungeon.level.搜索过[gopot]=true;
        水平移动=水平移动(gopot);
        垂直移动=垂直移动(gopot);

        if(符文("无休回复"))回血(0.005f*distance(gopot));

        if(符文("追雷赶电靴")){
            for (int n : PathFinder.NEIGHBOURS8){
                Char c= Actor.findChar(pos+n);
                if(c!=null){
                    c.damage(speed()*敏捷()*distance(gopot));
                }
            }
        }
        if(符文("风雷翅:左风右雷随心意而动")){
            for (int n : PathFinder.NEIGHBOURS8){
                Char c= Actor.findChar(pos+n);
                if(c!=null){
                    c.damage(speed()*2*distance(gopot));
                }
            }
        }

    }

    //透视眼/塔防地牢全图视野会把全图怪都算成可见敌人，锁死上下楼；此时只看2格内是否有敌
    private boolean 楼梯可点() {
//        if (visibleEnemies.size() == 0) return true;
//        if (Dungeon.系统挂来(系统挂来.透视眼) || Dungeon.更改玩法(更改玩法.塔防地牢)) {
//            for (Mob m : visibleEnemies) {
//                if (Dungeon.level.distance(pos, m.pos) <= 2) return false;
//            }
//            return true;
//        }
        return true;//false;
    }

    public boolean handle(int cell) {

        if(符文("溜冰")){
            cell=溜冰(cell);
        }
        if (cell == -1) {
            return false;
        }

        //点击自身格子时，脚下没有物品堆就直接忽略，不触发act（楼梯/入口除外，否则无法上下楼）
        if (cell == pos && Dungeon.level.heaps.get(cell) == null
                && Dungeon.level.getTransition(cell) == null) {
            return false;
        }

        if (fieldOfView == null || fieldOfView.length != Dungeon.level.length()) {
            fieldOfView = new boolean[Dungeon.level.length()];
            Dungeon.level.updateFieldOfView(this, fieldOfView);
        }

        if (!Dungeon.level.visited[cell] && !Dungeon.level.mapped[cell]
                && Dungeon.level.traps.get(cell) != null
                && Dungeon.level.traps.get(cell).visible
                && Dungeon.level.traps.get(cell).active) {
            walkingToVisibleTrapInFog = true;
        } else {
            walkingToVisibleTrapInFog = false;
        }

        Char ch = Actor.findChar(cell);
        Heap heap = Dungeon.level.heaps.get(cell);

        if (Dungeon.level.map[cell] == Terrain.ALCHEMY && cell != pos) {

            curAction = new HeroAction.Alchemy(cell);

        } else if (fieldOfView[cell] && ch instanceof Mob) {

            if (((Mob) ch).heroShouldInteract()) {
                curAction = new HeroAction.Interact(ch);
            } else {
                curAction = new HeroAction.Attack(ch);
            }

            //TODO perhaps only trigger this if hero is already adjacent? reducing mistaps
        } else if (!Dungeon.bossLevel()&&
                   (Dungeon.区域()==3||Dungeon.level instanceof MiningLevel)&&
                   belongings.getItem(Pickaxe.class)!=null&&
                   Dungeon.level.可挖矿(cell)) {

            curAction = new HeroAction.Mine(cell);

        } else if (!Dungeon.bossLevel()&&
                   belongings.getItem(钻石镐.class)!=null&&
                   Dungeon.level.可挖矿(cell)) {
            curAction = new HeroAction.Mine(cell);

        } else if (heap != null
                //moving to an item doesn't auto-pickup when enemies are near...
                && (visibleEnemies.size() == 0 || cell == pos ||
                //...but only for standard heaps. Chests and similar open as normal.
                (heap.type != Type.HEAP && heap.type != Type.FOR_SALE))) {

            switch (heap.type) {
                case HEAP:
                    curAction = new HeroAction.PickUp(cell);
                    break;
                case FOR_SALE:
                    curAction = heap.size() == 1 && heap.peek().value() > 0 ?
                            new HeroAction.Buy(cell) :
                            new HeroAction.PickUp(cell);
                    break;
                default:
                    curAction = new HeroAction.OpenChest(cell);
            }
            
        } else if (Dungeon.level.map[cell] == Terrain.LOCKED_DOOR
                   || Dungeon.level.map[cell] == Terrain.HERO_LKD_DR
                   || Dungeon.level.map[cell] == Terrain.CRYSTAL_DOOR
                   || Dungeon.level.map[cell] == Terrain.LOCKED_EXIT) {

            curAction = new HeroAction.Unlock(cell);

        } else if (Dungeon.level.getTransition(cell) != null
                //moving to a transition doesn't automatically trigger it when enemies are near
                && (楼梯可点() || cell == pos)
                && !Dungeon.level.locked
                && !Dungeon.level.plants.containsKey(cell)
                && (
//                        Dungeon.depth < 26 || //26+不能上楼
                    Dungeon.level.getTransition(cell).type == LevelTransition.Type.REGULAR_ENTRANCE)) {
            
            curAction = new HeroAction.LvlTransition(cell);

        }  else if (Dungeon.level.getTransition(cell) != null
                && (楼梯可点() || cell == pos)
                && !Dungeon.level.locked
                && !Dungeon.level.plants.containsKey(cell)
                && (
                    Dungeon.level.getTransition(cell).type == LevelTransition.Type.REGULAR_EXIT)) {
            //Evan没设计下楼if？！
            curAction = new HeroAction.LvlTransition(cell);

        } else if (Dungeon.level.getTransition(cell) != null
                && (楼梯可点() || cell == pos)
                && !Dungeon.level.locked
                && !Dungeon.level.plants.containsKey(cell)
                && (
                    Dungeon.level.getTransition(cell).type == LevelTransition.Type.SURFACE)) {
            curAction = new HeroAction.LvlTransition(cell);

        }else if (Dungeon.level.getTransition(cell) != null
                && (楼梯可点() || cell == pos)
                && !Dungeon.level.locked
                && !Dungeon.level.plants.containsKey(cell)
                && (
                    Dungeon.level.getTransition(cell).type == LevelTransition.Type.BRANCH_ENTRANCE)) {
            curAction = new HeroAction.LvlTransition(cell);

        }else if (Dungeon.level.getTransition(cell) != null
                && (楼梯可点() || cell == pos)
                && !Dungeon.level.locked
                && !Dungeon.level.plants.containsKey(cell)
                && (
                    Dungeon.level.getTransition(cell).type == LevelTransition.Type.BRANCH_EXIT)) {
            curAction = new HeroAction.LvlTransition(cell);

        } else {

            curAction = new HeroAction.Move(cell);
            lastAction = null;

        }

        return true;
    }



    //region 护甲生命恢复
    @Override
    public void 护甲(float x){
        if(x>0&&妖精粉尘.获得()>0&&算法.概率学(1/10f/3f)){
            Dungeon.energy(Math.round(x*妖精粉尘.获得()));
        }
        if(x>0)
            x*=治疗护盾();

        if(x<0){
            if(符文("淬炼皮肤")){
                护甲成长+=x*0.06f;
            }
            x*=0.94f;

            x*=1-pointsInTalent(Talent.皮糙肉厚,0.05f);
            x*=1-pointsInTalent(Talent.元素掌控,0.0625f);//元素掌控金
            x*=1-pointsInTalent(Talent.镜板镀层,0.075f);

        }
        super.护甲(x);
        if(x!=0)
        更新护甲();
    }
    @Override
    public void 回血(float x){

        if(subClass(HeroSubClass.剑魔)&&职业精通())x*=1.45f;

        if(x>0){

            if(符文("死亡之环"))
                for(int n: PathFinder.范围2){
                    Char c=Actor.findChar(pos+n);
                    if(c!=null&&c.alignment==Alignment.ENEMY&&Dungeon.level.heroFOV[c.pos]){
                        c.damage(x);
                    }
                }
            if(天赋概率(Talent.贪欲燔祭,Math.round(x)))
                Generator.random().collect();

            Buff.affect(this,回血累计.class).set(x);
            if(符文("当心小蛋糕"))
                Dungeon.gold(Math.round(x));
        }
        super.回血(x);

        if(x!=0)
        更新生命();
    }
	//endregion

	//region 等级处理
    public void earnExp(int exp) {
        earnExp(exp, getClass());
    }
	public void earnExp(int exp,Class source) {
        earnExp(exp, source, true);
    }
	public void earnExp(int exp,Class source,boolean 符文生效) {
        if(符文生效){
            if(Dungeon.符文("修罗血场")){
                exp=Dungeon.区域();
            }
            if(符文("升级经验")){
                exp*=lvl*0.35;
            }


            if(符文("经验地牢")){
                if(算法.概率学(exp))new ScrollOfUpgrade().collect();
            }
        }

        Buff.affect(this,经验累计.class).set(exp);

        if (sprite!=null&&exp > 0) {
           sprite.showStatusWithIcon(CharSprite.增强绿,Integer.toString(exp),FloatingText.经验数值);
        }
        //xp granted by ascension challenge is only for on-exp gain effects
        if (source !=AscensionChallenge.class) {
            this.经验+= exp;

            if (subClass(HeroSubClass.战斗法师)) {
                回血(exp);
            }
        }
        float percent = exp / (float) 升级所需();

        EtherealChains.chainsRecharge chains = buff(EtherealChains.chainsRecharge.class);
        if (chains != null) chains.gainExp(percent);

        HornOfPlenty.hornRecharge horn = buff(HornOfPlenty.hornRecharge.class);
        if (horn != null) horn.gainCharge(percent);

        AlchemistsToolkit.kitEnergy kit = buff(AlchemistsToolkit.kitEnergy.class);
        if (kit != null) kit.gainCharge(percent);

        MasterThievesArmband.Thievery armband = buff(MasterThievesArmband.Thievery.class);
        if (armband != null) armband.gainCharge(percent);


        if (source != PotionOfExperience.class) {
            for (Item i : belongings) {
                i.onHeroGainExp(percent, this);
            }
            if (buff(Talent.RejuvenatingStepsFurrow.class) != null) {
                buff(Talent.RejuvenatingStepsFurrow.class).set(percent * 200f);
                if (buff(Talent.RejuvenatingStepsFurrow.class).count <= 0) {
                    buff(Talent.RejuvenatingStepsFurrow.class).detach();
                }
            }
            if (buff(ElementalStrike.ElementalStrikeFurrowCount.class)!=null) {
                buff(ElementalStrike.ElementalStrikeFurrowCount.class).set(percent*20f);
                if (buff(ElementalStrike.ElementalStrikeFurrowCount.class).count<=0) {
                    buff(ElementalStrike.ElementalStrikeFurrowCount.class).detach();
                }
            }
        }

        while (this.经验>=升级所需()) {
            this.经验-= 升级所需();

            if (buff(Talent.WandPreservationCount.class)!=null) {
                buff(Talent.WandPreservationCount.class).detach();
            }

            if (lvl < 最大等级) {
                升级(true);
            } else {
                升级(false);
                Buff.prolong(this, Bless.class, Bless.DURATION);
                this.经验= 0;

                GLog.newLine();
                GLog.绿(Messages.get(this,"level_cap"));
                Sample.INSTANCE.play(Assets.Sounds.LEVELUP);
            }

        }
    }

    public void 升级(boolean 未满级) {

        if(未满级){
            for(Item item: belongings){
                if(item instanceof 灵月法杖 x){
                    x.updateLevel();
                }
            }
            if(!Document.ADVENTURERS_GUIDE.isPageRead(Document.升级)){
                GameScene.flashForDocument(Document.ADVENTURERS_GUIDE,Document.升级);
            }
            if(未满级)
                lvl++;


            if(lvl==21&&职业精通()){
                职业精通提示();

            }

            if(符文("原初海克斯")&&(lvl==1||lvl==6||lvl==11||lvl==16||lvl==21)){
                new 海克斯秘卷(true).collect();
            }
            if(符文("飞升")){
                new 海克斯秘卷(true).collect();
                new 海克斯秘卷(true).collect();
            }

            if (sprite != null) {
                GLog.newLine();
                GLog.绿(Messages.get(this,"new_level"));
                sprite.showStatus(CharSprite.增强绿,Messages.get(Hero.class,"level_up"));
                Sample.INSTANCE.play(Assets.Sounds.LEVELUP);
                if (lvl < Talent.天赋解锁[Talent.MAX_TALENT_TIERS + 1]) {
                    GLog.newLine();
                    GLog.绿(Messages.get(this,"new_talent"));
                    StatusPane.talentBlink = 10f;
                    WndHero.lastIdx = 1;
                }
            }
            Badges.validateLevelReached();
        }else {
            if(符文("轮回")){
                生命成长+=3;
                命中成长+=1.2f;
                闪避成长+=1.2f;
            }
        }


        if(符文("升级等级"))new ScrollOfUpgrade().collect();

        if(符文("升级便无敌的我")){
            Buff.prolong(this,Invulnerability.class,lvl);
            SpellSprite.show(this,SpellSprite.ANKH);
            GameScene.flash(0x80FFFF40);
        }

        if(heroClass(HeroClass.学士)){
            回百分比血(0.12f);
        }
        if(符文("你已经是一名成熟的英雄了")){
            回满血();
            回满护甲();
            if(hasbuff(Hunger.class))
                buff(Hunger.class).吃饭(Hunger.STARVING);
        }

        
//        Dungeon.保存游戏();
    }

    public int 升级所需() {
        return 升级所需(lvl);
    }

    public int 升级所需(float x) {
        return Math.round(升级所需(lvl)*x);
    }

    public int 升级所需(int lvl) {
        if(符文("我秒升级"))return lvl;
        int x = 10;
        int y = 5 + 1;
        if(lvl%5==0&&lvl!=1&&lvl!=25){
            x*=1.25f;
            y*=1.25f;
        }
        if(符文("登神长阶")){
            x*=2;
            y*=2;
        }
        if(符文("神赐")){
            x*=3;
            y*=3;
        }
        if(lvl==25)y--;

        if(lvl==25)lvl--;

        if(lvl<25)
        lvl=Math.min(--lvl,25);
//        if (heroClass(HeroClass.CLERIC)) {
//            return Math.round((x + lvl * y) * 0.9f);
//        }
        return x + lvl * y;
    }
	//endregion

    public boolean isStarving() {
        return Buff.affect(this, Hunger.class).isStarving();
    }

    @Override
    public boolean add(Buff buff) {
        if (buff.type==Buff.buffType.NEGATIVE&&
            (buff(TimekeepersHourglass.timeStasis.class) != null || buff(TimeStasis.class) != null)) {
            return false;
        }

        boolean added = super.add(buff);

        if (sprite != null && added) {
            String msg = buff.heroMessage();
            if (msg != null) {
                GLog.橙(msg);
            }

            if (buff instanceof Paralysis || buff instanceof Vertigo) {
                interrupt();
            }

        }

        BuffIndicator.refreshHero();

        return added;
    }

    @Override
    public boolean remove(Buff buff) {
        if (super.remove(buff)) {
            BuffIndicator.refreshHero();
            return true;
        }
        return false;
    }

    @Override
    public void die(Object 来源) {
        Badges.解锁近卫();
        
        curAction = null;


        if(符文("饿啊"))
            new Food().quantity(15).collect();

        if(符文("无限变强"))
            选择随机海克斯();

        if(天赋(Talent.透支身体))
            主属性增加(pointsInTalent(Talent.透支身体,1.5f));

        if(符文("591铂金60金15银3铜"))
            Dungeon.gold((591*100*100*100+60*100*100+15*100+3)/5);

        if(符文("海克斯获取:血祭"))new 海克斯秘卷(true).collect();

        if(符文("自杀式攻击")){
            for (Mob mob : Dungeon.level.mobs.toArray( new Mob[0] )) {
                if (mob.alignment == Alignment.ENEMY && Dungeon.level.heroFOV[mob.pos]) {
                    if(mob.老鬼())
                    mob.damage(HT/4f);
                    else
                    mob.damage(HT);
                }
            }
        }
        if(符文("大难不死必有后福")){
            for(int x=1;x<=60;x++){
                Dungeon.level.drop(Generator.random(),pos).sprite.drop();
            }
        }
        if(符文("坦克引擎"))
        坦克引擎=Math.max(0,坦克引擎*0.35f);

        if(符文("缩小引擎"))
        缩小引擎=Math.max(0,缩小引擎*0.35f);

        if(subClass(HeroSubClass.不灭战士)){
            生命成长+=pointsInTalent(Talent.慷慨赴死,12);
            攻击成长+= pointsInTalent(Talent.慷慨赴死,6);

        }
        if(符文("这波不活了"))
            Buff.prolong(this,Invulnerability.class,150);

        if(符文("不死意志"))治疗成长+=0.05f;
        if(符文("魔术基盘"))魔力+=5;

        死亡次数++;
        if(来源==null)return;

        if(来源!=null){
            Ankh ankh = null;
            //look for ankhs in player inventory, prioritize ones which are blessed.
            for (Ankh i : belongings.getAllItems(Ankh.class)) {
                if (ankh == null || i.isBlessed()) {
                    ankh = i;
                }
            }
            if(heroClass(HeroClass.狼卜)){
                if(ankh!=null){
                    if(!ankh.isBlessed())
                    ankh=null;
                }
            }
            Weapon 玉龙=belongings.getItem(玉龙.class);
            if(ankh!=null
               ||(玉龙!=null&&玉龙.level()>0)
               ||符文("作弊我能复活")
               ||符文("我无限回档洞悉所有底牌")
               ||符文("我无限回档洞悉所有底牌")
               ||(符文("守护天使")&&nobuff(守护天使冷却.class))
               ||(符文("广告复活")&&nobuff(广告复活冷却.class))
            ){
                interrupt();
                Badges.解锁狼卜();

                if(符文("死亡荣耀"))
                Buff.affect(this, 死亡荣耀.class);

                if(玉龙!=null){
                    玉龙.降级();
                    回百分比血(0.05f);
                }else if(符文("广告复活")){
                    回满血();
                    Buff.affect(this,广告15秒.class);
                    Buff.affect(this,广告复活冷却.class,2400);
                }else if(符文("守护天使")){
                    回百分比血(0.2f);
                    Buff.affect(this,守护天使冷却.class,300/RingOfEnergy.weaponChargeMultiplier(this));
                }else if(符文("我无限回档洞悉所有底牌")){
                        回满血();
                        ScrollOfTeleportation.teleportPreferringUnseen(this);
                }else if(符文("作弊我能复活")){

                        //this is hacky, basically we want to declare that a wndResurrect exists before
                        //it actually gets created. This is important so that the game knows to not
                        //delete the run or submit it to rankings, because a WndResurrect is about to exist
                        //this is needed because the actual creation of the window is delayed here
                        WndResurrect.instance=
                                new Object();
                        Game.runOnRenderThread(()->GameScene.show(new WndResurrect()));

                        if(来源 instanceof Hero.Doom){
                            ((Hero.Doom)来源).onDeath();
                        }

                        SacrificialFire.Marked
                                sacMark=
                                buff(SacrificialFire.Marked.class);
                        if(sacMark!=null){
                            sacMark.detach();
                        }
                }else if(ankh!=null){
                    if(ankh.isBlessed())回满血();
                    else
                        回百分比血(0.25f);

                    if(ankh.isBlessed()){

                        PotionOfHealing.cure(this);
                        Buff.prolong(this,Invulnerability.class,Invulnerability.DURATION);
                        SpellSprite.show(this,SpellSprite.ANKH);
                        GameScene.flash(0x80FFFF40);
                    }

                    Sample.INSTANCE.play(Assets.Sounds.TELEPORT);
                    GLog.橙(Messages.get(this,"revive"));
                    Statistics.ankhsUsed++;
                    Catalog.countUse(Ankh.class);

                    ankh.detach(belongings.backpack);

                    for(Char ch: Actor.chars()){
                        if(ch instanceof DriedRose.GhostHero){
                            ((DriedRose.GhostHero)ch).sayAnhk();
                            return;
                        }
                    }
                }

                    //不死
                return;
            }
        }


        Actor.fixTime();
        super.die(来源);
        reallyDie(来源);
    }

    public static void reallyDie(Object cause) {

        int length = Dungeon.level.length();
        int[] map = Dungeon.level.map;
        boolean[] visited = Dungeon.level.visited;
        boolean[] discoverable = Dungeon.level.discoverable;

        for (int i = 0; i < length; i++) {

            int terr = map[i];

            if (discoverable[i]) {

                visited[i] = true;
                if ((Terrain.flags[terr] & Terrain.SECRET) != 0) {
                    Dungeon.level.discover(i);
                }
            }
        }

        Dungeon.observe();
        GameScene.updateFog();

        Dungeon.hero.belongings.identify();

        int pos = Dungeon.hero.pos;

        ArrayList<Integer> passable = new ArrayList<>();
        for (Integer ofs : PathFinder.NEIGHBOURS8) {
            int cell = pos + ofs;
            if ((Dungeon.level.passable[cell] || Dungeon.level.avoid[cell]) && Dungeon.level.heaps.get(cell) == null) {
                passable.add(cell);
            }
        }
        Collections.shuffle(passable);

        ArrayList<Item> items = new ArrayList<>(Dungeon.hero.belongings.backpack.items);
        for (Integer cell : passable) {
            if (items.isEmpty()) {
                break;
            }

            Item item = Random.element(items);
            Dungeon.level.drop(item, cell).sprite().drop(pos);
            items.remove(item);
        }

        for (Char c : Actor.chars()) {
            if (c instanceof DriedRose.GhostHero) {
                ((DriedRose.GhostHero) c).sayHeroKilled();
            }
        }

        Game.runOnRenderThread(()->{
			GameScene.gameOver();
			Sample.INSTANCE.play(Assets.Sounds.DEATH);
		});

        if (cause instanceof Hero.Doom) {
            ((Hero.Doom) cause).onDeath();
        }

        Dungeon.deleteGame(GamesInProgress.curSlot, true);
    }

    //effectively cache this buff to prevent having to call buff(...) a bunch.
    //This is relevant because we call isAlive during drawing, which has both performance
    //and thread coordination implications if that method calls buff(...) frequently
 
    @Override
    public boolean isAlive() {
        return super.isAlive();
    }

    @Override
    public void move(int step, boolean travelling) {
        boolean wasHighGrass = Dungeon.level.map[step] == Terrain.HIGH_GRASS;

        super.move(step, travelling);

        if (!flying && travelling) {
            if (Dungeon.level.water[pos]) {
                Sample.INSTANCE.play(Assets.Sounds.WATER, 1, Random.Float(0.8f, 1.25f));
            } else if (Dungeon.level.map[pos] == Terrain.REGION_DECO) {
                if(Dungeon.区域()==4){
                    Sample.INSTANCE.play(Assets.Sounds.地毯, 1, Random.Float(0.96f, 1.05f));
                }
            }else if (Dungeon.level.map[pos] == Terrain.EMPTY_SP) {
                if(Dungeon.区域()==5){
                    Sample.INSTANCE.play(Assets.Sounds.瓷砖, 0.8f, Random.Float( 1.16f, 1.25f ) );
                }else if(Dungeon.区域()==4){
                    Sample.INSTANCE.play(Assets.Sounds.瓷砖, 1, Random.Float(0.96f, 1.05f));
                }else if(Dungeon.区域()==3){
                    Sample.INSTANCE.play(Assets.Sounds.金属板,1,Random.Float(0.96f,1.05f));
                }else if(Dungeon.区域()==2){
                    Sample.INSTANCE.play(Assets.Sounds.金属网,1,Random.Float(0.96f,1.05f));
                }else
                    Sample.INSTANCE.play(Assets.Sounds.STURDY, 1, Random.Float(0.96f, 1.05f));
            } else if (Dungeon.level.map[pos] == Terrain.GRASS
                    || Dungeon.level.map[pos] == Terrain.EMBERS
                    || Dungeon.level.map[pos] == Terrain.FURROWED_GRASS) {
                if (step == pos && wasHighGrass) {
                    Sample.INSTANCE.play(Assets.Sounds.TRAMPLE, 1, Random.Float(0.96f, 1.05f));
                } else {
                    Sample.INSTANCE.play(Assets.Sounds.GRASS, 1, Random.Float(0.96f, 1.05f));
                }
            } else {
                Sample.INSTANCE.play(Assets.Sounds.STEP, 1, Random.Float(0.96f, 1.05f));
            }
        }
    }

    @Override
    public void onAttackComplete() {

        if (attackTarget == null) {
            curAction = null;
            super.onAttackComplete();
            return;
        }

        AttackIndicator.target(attackTarget);
        boolean wasEnemy = attackTarget.alignment == Alignment.ENEMY
                || (attackTarget instanceof Mimic && attackTarget.alignment == Alignment.NEUTRAL);

        boolean hit = attack(attackTarget);

        Invisibility.notimedispel();

        spend(attackDelay());

        curAction = null;
        attackTarget = null;

        super.onAttackComplete();
    }

    @Override
    public void onMotionComplete() {
        GameScene.checkKeyHold();
    }

    @Override
    public void onOperateComplete() {

        if (curAction instanceof HeroAction.Unlock) {

            int doorCell = ((HeroAction.Unlock) curAction).dst;
            int door = Dungeon.level.map[doorCell];
            骷髅钥匙.keyRecharge skele = buff(骷髅钥匙.keyRecharge.class);
            骷髅钥匙.KeyReplacementTracker keyUseTrack = buff(骷髅钥匙.KeyReplacementTracker.class);
            //允许开锁
            if (Dungeon.level.distance(pos,doorCell)<=1) {
                boolean hasKey = true;

                if (Dungeon.branch != 0){
                    hasKey = false; //keys currently do not work in sub-floors
                } else if (door == Terrain.LOCKED_DOOR) {
                    hasKey = Notes.remove(new IronKey(Dungeon.depth));
                    if (hasKey) {
                        if (keyUseTrack != null){
                            keyUseTrack.processIronLockOpened();
                        }
                        Level.set(doorCell, Terrain.DOOR);
                    }
                } else if (door == Terrain.HERO_LKD_DR) {
                    hasKey = true;
                    Level.set(doorCell, Terrain.DOOR);
                    GLog.白(Messages.get(骷髅钥匙.class,"force_lock"));
                } else if (door == Terrain.CRYSTAL_DOOR) {
                    hasKey = Notes.remove(new CrystalKey(Dungeon.depth));
                    if (hasKey) {
                        if (keyUseTrack != null){
							keyUseTrack.processCrystalLockOpened();
                        }
                        Level.set(doorCell, Terrain.EMPTY);
                        Sample.INSTANCE.play(Assets.Sounds.TELEPORT);
                        CellEmitter.get(doorCell).start(Speck.factory(Speck.DISCOVER), 0.025f, 20);
                        
                    }
                } else {
                    hasKey = Notes.remove(new SkeletonKey(Dungeon.depth));
                    if (hasKey) {
                        Level.set(doorCell, Terrain.UNLOCKED_EXIT);
                    }
                }

                if (hasKey) {
                    GameScene.updateKeyDisplay();
                    GameScene.updateMap(doorCell);
                    spend(Key.TIME_TO_UNLOCK);
                    Sample.INSTANCE.play( Assets.Sounds.OPEN );
                }
            }

        } else if (curAction instanceof HeroAction.OpenChest) {

            Heap heap = Dungeon.level.heaps.get(((HeroAction.OpenChest) curAction).dst);

            骷髅钥匙.keyRecharge skele = buff(骷髅钥匙.keyRecharge.class);
            骷髅钥匙.KeyReplacementTracker keyUseTrack = buff(骷髅钥匙.KeyReplacementTracker.class);
            
            //允许开锁
            if (Dungeon.level.distance(pos,heap.pos)<=1){
                boolean hasKey = true;
                if (heap.type == Type.SKELETON || heap.type == Type.REMAINS) {
                    Sample.INSTANCE.play(Assets.Sounds.BONES);
                } else if (heap.type == Type.LOCKED_CHEST) {
					//keys currently do not work in sub-floors
					hasKey = Dungeon.branch == 0 && Notes.remove(new GoldenKey(Dungeon.depth));
					if (hasKey && keyUseTrack != null){
						keyUseTrack.processGoldLockOpened();
                        Sample.INSTANCE.play( Assets.Sounds.打开箱子 );
					}
                } else if (heap.type == Type.CRYSTAL_CHEST) {
					//keys currently do not work in sub-floors
					hasKey = Dungeon.branch == 0 && Notes.remove(new CrystalKey(Dungeon.depth));
					if (hasKey && keyUseTrack != null){
						keyUseTrack.processCrystalLockOpened();
                        Sample.INSTANCE.play( Assets.Sounds.打开箱子 );
					}
                } else if (heap.type == Type.CHEST) {
                    Sample.INSTANCE.play( Assets.Sounds.打开箱子 );
                }

                if (hasKey) {
                    GameScene.updateKeyDisplay();
                    heap.open(this);
                    spend(Key.TIME_TO_UNLOCK);
                    Sample.INSTANCE.play( Assets.Sounds.OPEN );
                }
            }

        }
        curAction = null;

        if (!ready) {
            super.onOperateComplete();
        }
    }

	//region 范围
	public int 搜索范围() {
        int x = 1;

        if(heroClass(HeroClass.盗贼)){
            x++;
        }
        x += pointsInTalent(Talent.地牢探查);
        x+=遗失符石.减少();
        if(符文("橡皮长枪手"))x+=2*攻击范围();
        if (buff(Foresight.class) != null) {
            x = Foresight.DISTANCE;
        }
        return Math.max(1,x);
    }

    public boolean 感知范围(Char c) {
        return distance(c)<=感知范围();
    }
    public int 感知范围() {
        if(Dungeon.系统挂来(系统挂来.透视眼))return 64;
        int x =1;
        if(种族天赋.equals("汪星人"))x+=7;
        if(heroClass(HeroClass.戒老))x+=视野范围get;
        x += pointsInTalent(Talent.SEER_SHOT,2);
        x += pointsInTalent(Talent.精准感知,2);
        x += pointsInTalent(Talent.命运罗盘);
        x += pointsInTalent(Talent.敏锐感知,2);
        x += 神知之戒.范围(this);
        x += EyeOfNewt.mindVisionRange();
        if(subClass(HeroSubClass.阿修罗)){
            x+=攻击范围();
        }
        if(heroClass(HeroClass.狼卜)){
            x+=7;
        }
        if(符文("明牌"))x+=15;
        if(符文("独眼"))x+=4;
        if(符文("千里眼顺风耳"))x+=4;
        x*=1+pointsInTalent(Talent.猫反应7,0.175f)*根据已损失生命();
        return x;
    }
    
    public int 光照范围() {
        int x=火把神;
        if(belongings.weapon(圣剑.class)){
            x+=3;
        }
        x+=世界光源.光照();
        x+=神知之戒.范围(this);
        if (hasbuff(Light.class)) {
            x += Light.DISTANCE;
        }
        if (hasbuff(Burning.class)) {
            x += Light.DISTANCE;
        }
        if (heroClass(HeroClass.CLERIC)) {
            x += 3;
        }
        if(符文("大墟")&&大墟())x+=8;
        if(符文("太阳神"))x+=7;
        if (subClass(HeroSubClass.圣骑士)) {
            if(职业精通())x+=strength()*0.3f;
            x += 5;
        }
        if(Dungeon.isChallenged(Challenges.DARKNESS)){
            x/=3;
        }
        return x;
    }

    public boolean 视野范围(Char c){
        return Dungeon.level.heroFOV[c.pos];
    }
    @Override
    public int 视野范围() {
        if(Dungeon.更改玩法(更改玩法.塔防地牢)){
            return 64;
        }
        float x = super.视野范围();
        if(Dungeon.系统挂来(系统挂来.透视眼))return 64;
        if(符文("内部传感器"))return 1;
        if(符文("摸不着头脑"))return 1;
        if(Dungeon.真晚上())x--;
        x+=pointsInTalent(Talent.乳目真视,2);
		x +=pointsInTalent(Talent.精准感知,2);
		x +=pointsInTalent(Talent.命运罗盘);
		x +=pointsInTalent(Talent.洞察之眼);
        if(符文("紫极魔瞳"))x+=魔力()*0.35f;
        if(符文("千里眼顺风耳"))x+=4;
        if (hasbuff(MagicalSight.class)) {
            x+=MagicalSight.DISTANCE;
        }
        if(符文("远视人启动"))x+=5;
        if(heroClass(HeroClass.狼卜)){
            x/=3;
        }
        if(heroClass(HeroClass.戒老)){
            x/=3;
        }
        if(Dungeon.isChallenged(Challenges.DARKNESS)){
            x/=3;
        }
        x *= 1f + pointsInTalent(Talent.鹰眼远视,0.25f);
        x *= EyeOfNewt.visionRangeMultiplier();

        if(符文("独眼"))x*=2;
        x*=1+pointsInTalent(Talent.猫反应7,0.175f)*根据已损失生命();

        if(hasbuff(Blindness.class)){
            x=1;
        }
        if(hasbuff(Shadows.class)){
            x=1;
        }
        if(x<=1){
            Badges.解锁戒老();
        }
        视野范围get=Math.round(Math.max(1,x));
        return Math.round(x+光照范围());
    }
	//endregion


    //搜索拾取可达性：从英雄当前位置能否沿可通行路径走到目标格（含飞行/体型/占用判定）
    private boolean[] 能搜索拾取(){
        int len=Dungeon.level.length();
        int w=Dungeon.level.width(), h=Dungeon.level.height();
        boolean[] 可达=new boolean[len];
        java.util.ArrayDeque<Integer> 队列=new java.util.ArrayDeque<>();
        队列.add(pos);
        可达[pos]=true;
        while(!队列.isEmpty()){
            int 当前=队列.poll();
            int x=当前%w, y=当前/w;
            if(y>0){ int n=当前-w; if(!可达[n]&&cellIsPathable(n)){可达[n]=true; 队列.add(n);} }
            if(y<h-1){ int n=当前+w; if(!可达[n]&&cellIsPathable(n)){可达[n]=true; 队列.add(n);} }
            if(x>0){ int n=当前-1; if(!可达[n]&&cellIsPathable(n)){可达[n]=true; 队列.add(n);} }
            if(x<w-1){ int n=当前+1; if(!可达[n]&&cellIsPathable(n)){可达[n]=true; 队列.add(n);} }
        }
        return 可达;
    }


    public boolean search(boolean intentional) {

        if (!isAlive()) return false;

        boolean smthFound = false;

        boolean circular = false;//圆探索

        int distance = 搜索范围();
        boolean foresight = buff(Foresight.class) != null;
        if (foresight) {
            circular = true;
        }
        boolean foresightScan = buff(Foresight.class) != null && !Dungeon.level.mapped[pos];

        if (foresightScan) {
            Dungeon.level.mapped[pos] = true;
        }

        Point c = Dungeon.level.cellToPoint(pos);

        boolean[] 搜索可达阵 = 能搜索拾取();

        TalismanOfForesight.Foresight talisman = buff(TalismanOfForesight.Foresight.class);


        int[] rounding = ShadowCaster.rounding[distance];

        int left, right;
        int curr;
        float 搜索时间=(搜索范围()+1)*(搜索范围()+1)/2f;
        if(subClass(HeroSubClass.神偷无影)&&职业精通())搜索时间*=0.5f;
        搜索时间*=1-pointsInTalent(Talent.边搜边打,0.15f);
        if(搜索范围()<=1){
            搜索时间+=遗失符石.减少()*3;
        }

        for (int y = Math.max(0, c.y - distance); y <= Math.min(Dungeon.level.height() - 1, c.y + distance); y++) {
            if (!circular) {
                left = c.x - distance;
            } else if (rounding[Math.abs(c.y - y)] < Math.abs(c.y - y)) {
                left = c.x - rounding[Math.abs(c.y - y)];
            } else {
                left = distance;
                while (rounding[left] < rounding[Math.abs(c.y - y)]) {
                    left--;
                }
                left = c.x - left;
            }
            right = Math.min(Dungeon.level.width() - 1, c.x + c.x - left);
            left = Math.max(0, left);
            for (curr = left + y * Dungeon.level.width(); curr <= right + y * Dungeon.level.width(); curr++) {
                if (intentional){

                    if (Dungeon.level.可挖矿(curr)&& Dungeon.level.insideMap(curr)){
                        if(!Dungeon.bossLevel()&&(Dungeon.区域()==3||Dungeon.level instanceof MiningLevel)&&belongings.getItem(Pickaxe.class)!=null&&Dungeon.level.可挖矿(curr)){
                            if(挖矿处理(curr,false))
                                搜索时间++;
                        }else if(!Dungeon.bossLevel()&&belongings.getItem(钻石镐.class)!=null&&Dungeon.level.可挖矿(curr)){
                            if(挖矿处理(curr,false))
                            搜索时间++;
                        }
                    }
                    Dungeon.level.搜索过[curr]=true;
					//region 搜索拾取
					if((Dungeon.level.visited[curr]||Dungeon.level.mapped[curr])
                       &&搜索可达阵[curr])//参观了、可通行的路径
                    if(Dungeon.level.map[curr]!=Terrain.SECRET_TRAP&&//陷阱
                       Dungeon.level.map[curr]!=Terrain.TRAP){
                        Heap heap = Dungeon.level.heaps.get(curr);
                        if (heap != null && (heap.type == Heap.Type.HEAP
                                             || heap.type == Heap.Type.CHEST
                                             || heap.type == Heap.Type.SKELETON
                        )) {
                            if(heap.type == Heap.Type.LOCKED_CHEST||
                               heap.type == Heap.Type.CRYSTAL_CHEST||
                               heap.type == Heap.Type.CHEST
                            )
                                Sample.INSTANCE.play( Assets.Sounds.打开箱子 );

                            Item item = heap.peek();
                            
                            if (item.doPickUp(this)) {
                                搜索时间++;
                                heap.pickUp();
                            } else {
                                heap.sprite().drop();
                            }
                        }
                    }
					//endregion
                    
                    if(true){//踩踏草
                        Dungeon.level.pressCellgrasshero(curr);
                    }
                    if(Actor.hasfindChar(curr)&&Actor.findChar(curr)!=this){
                        if(Actor.findChar(curr) instanceof Mimic m){
                            m.interact(this);
                        }
                        if(subClass(HeroSubClass.神偷无影)){
                            attack(Actor.findChar(curr),0.45f+pointsInTalent(Talent.边搜边打,0.2f));
                        }
                    }
                }
                if ((foresight || fieldOfView[curr]) && curr != pos) {
                    if ((foresight && (!Dungeon.level.mapped[curr] || foresightScan))) {
                        GameScene.checkedCell(curr, foresightScan ? pos : curr);
                    } else if (intentional) {
                        GameScene.checkedCell(curr, pos);
                    }

                    if (foresight) {
                        Dungeon.level.mapped[curr] = true;
                    }

                    if (Dungeon.level.secret[curr]) {

                        Trap trap = Dungeon.level.traps.get(curr);
                        float chance;

                        //searches aided by foresight always succeed, even if trap isn't searchable
                        if (foresight) {
                            chance = 1f;

                            //otherwise if the trap isn't searchable, searching always fails
                        } else if (trap != null && !trap.canBeSearched) {
                            chance = 0f;

                            //intentional searches always succeed against regular traps and doors
                        } else if (intentional) {
                            chance = 1f;

                            //unintentional searches always fail with a cursed talisman
                        } else if (Dungeon.level.map[curr] == Terrain.SECRET_TRAP) {
                            chance = 0.4f - (Dungeon.depth / 250f);

                            //unintentional door detection scales from 20% at floor 0 to 0% at floor 20
                        } else {
                            chance = 0.2f - (Dungeon.depth / 100f);
                        }

                        //don't want to let the player search though hidden doors in tutorial
                        if (SPDSettings.intro()) {
                            chance = 0;
                        }

                        if (Random.Float() < chance*幸运值()) {
                            Dungeon.level.搜索过[curr]=true;

                            int oldValue = Dungeon.level.map[curr];

                            GameScene.discoverTile(curr, oldValue);

                            Dungeon.level.discover(curr);

                            ScrollOfMagicMapping.discover(curr);

                            if (fieldOfView[curr]) smthFound = true;

                            if (talisman != null) {
                                if (oldValue == Terrain.SECRET_TRAP) {
                                    talisman.charge(2);
                                } else if (oldValue == Terrain.SECRET_DOOR) {
                                    talisman.charge(10);
                                }
                            }
                        }
                    }
                }
            }
        }

        if (intentional) {
            sprite.showStatus(CharSprite.默认白,Messages.get(this,"search"));
            sprite.operate(pos);

            spendAndNext(搜索时间*attackDelay());
            if(遗失符石.增加()>0){
                int DIST=遗失符石.增加();
                boolean[] FOV = new boolean[Dungeon.level.length()];
                Point cc= Dungeon.level.cellToPoint(pos);
                ShadowCaster.castShadow(cc.x,cc.y,Dungeon.level.width(),FOV,Dungeon.level.losBlocking,DIST);
                
                int sX = Math.max(0,cc.x-DIST);
                int eX = Math.min(Dungeon.level.width()-1,cc.x+DIST);
                
                int sY = Math.max(0,cc.y-DIST);
                int eY = Math.min(Dungeon.level.height()-1,cc.y+DIST);
                
                ArrayList<Trap> disarmCandidates = new ArrayList<>();
                
                for (int y = sY; y <= eY; y++){
                    int curr2=y*Dungeon.level.width()+sX;
                    for (int xx=sX;xx<=eX;xx++){
                        
                        if (FOV[curr2]){
                            
                            Trap t = Dungeon.level.traps.get(curr2);
                            if (t != null && t.active){
                                disarmCandidates.add(t);
                            }
                            
                        }
                        curr2++;
                    }
                }
                
                Collections.shuffle(disarmCandidates);
                Collections.sort(disarmCandidates, new Comparator<Trap>() {
                    @Override
                    public int compare(Trap o1, Trap o2) {
                        float diff = Dungeon.level.trueDistance(pos, o1.pos) - Dungeon.level.trueDistance(pos, o2.pos);
                        if (diff < 0){
                            return -1;
                        } else if (diff == 0){
                            return 0;
                        } else {
                            return 1;
                        }
                    }
                });
                
                //disarms at most nine traps
                while (disarmCandidates.size() > 9){
                    disarmCandidates.remove(9);
                }
                
                for ( Trap t : disarmCandidates){
                    t.reveal();
                    t.disarm();
                    CellEmitter.get(t.pos).burst(Speck.factory(Speck.STEAM),6);
                }
                
                Sample.INSTANCE.play(Assets.Sounds.TELEPORT);
            }
        }

        if (smthFound) {
            sprite.showAlert();//惊讶！
            GLog.橙(Messages.get(this,"noticed_smth"));
            Sample.INSTANCE.play(Assets.Sounds.SECRET);
            interrupt();
            if (!Document.ADVENTURERS_GUIDE.isPageRead(Document.搜索)){
                GameScene.flashForDocument(Document.ADVENTURERS_GUIDE,Document.搜索);
            }
        }

        if (foresight) {
            GameScene.updateFog(pos, Foresight.DISTANCE + 1);
        }

        if (talisman != null) {
            talisman.checkAwareness();
        }

        return smthFound;
    }

    public void resurrect() {
        HP=HT;
        护甲=最大护甲;
        live();

        MagicalHolster holster = belongings.getItem(MagicalHolster.class);

        Buff.affect(this, LostInventory.class);
        Buff.affect(this, Invisibility.class, 3f);
        //lost inventory is dropped in interlevelscene

        //activate items that persist after lost inventory
        //FIXME this is very messy, maybe it would be better to just have one buff that
        // handled all items that recharge over time?
        for (Item i : belongings) {
            if(i instanceof 召唤物品){
                ((召唤物品) i).activate(this);
            }
            if (i instanceof EquipableItem && i.isEquipped(this)) {
                ((EquipableItem) i).activate(this);
            } else if (i instanceof 心之钢&&i.keptThroughLostInventory()&&Dungeon.系统挂来(系统挂来.钢门联盟)) {
                ((心之钢) i).activate(this);
            } else if (i instanceof CloakOfShadows&&i.keptThroughLostInventory()&&天赋(Talent.轻便斗篷)) {
                ((CloakOfShadows) i).activate(this);
            } else if (i instanceof HolyTome&&i.keptThroughLostInventory()&&天赋(Talent.轻量阅读)) {
                ((HolyTome) i).activate(this);
            } else if (i instanceof 鬼帝钟&&i.keptThroughLostInventory()&&天赋(Talent.轻便帝钟)) {
                ((鬼帝钟) i).activate(this);
            } else if (i instanceof 叛忍护额&&i.keptThroughLostInventory()&&天赋(Talent.轻便护额)) {
                ((叛忍护额) i).activate(this);
            } else if (i instanceof Wand && i.keptThroughLostInventory()) {
                if (holster != null && holster.contains(i)) {
                    ((Wand) i).charge(this, MagicalHolster.HOLSTER_SCALE_FACTOR);
                } else {
                    ((Wand) i).charge(this);
                }
            } else if (i instanceof MagesStaff && i.keptThroughLostInventory()) {
                ((MagesStaff) i).applyWandChargeBuff(this);
            }
        }
    }

    @Override
    public void next() {
        if (isAlive())
            super.next();
    }

    public static interface Doom {
        public void onDeath();
    }

    public boolean heroClass(HeroClass hc) {

        if(heroClass蜕变!=HeroClass.NONE){
            if(heroClass蜕变 == hc)return true;
        }
        if(种族天赋.equals("机器")&&hc==HeroClass.机器)return true;

        if(subClass(HeroSubClass.解咒真人)&&hc==HeroClass.凌云)return false;
        return heroClass == hc;
    }
    public boolean 真heroClass(HeroClass hc) {
        return heroClass == hc;
    }

    public boolean subClass(HeroSubClass sc) {
        return subClass == sc;
    }

    public int lvl(float x) {
        return Math.round(x * lvl);
    }

    @Override
    public float stealth() {
        float 隐匿= super.stealth();//6+
        隐匿+=晦暗.stealthBoost(this,glyphLevel(晦暗.class));
        隐匿+=虚无透纱.增加();
        if(符文("龟息法")&&残血())
            隐匿+=6;
        if(符文("树懒转世"))
            隐匿+=12;
        if(Dungeon.更改玩法(更改玩法.简单模式))隐匿+=6;

        return 隐匿*幸运值();
    }

	//region 杂项属性
    @Override
    public float 属性增幅(){
        float x=0.0005f*敏捷();
        x*=1+pointsInTalent(Talent.轻便装备,0.25f);
        return x;
    }
    public void 属性锻造(String s,float x){
        Sample.INSTANCE.play(Assets.Sounds.海克斯);

        switch(s){
            case "最大攻击":
                攻击成长+=x;
                break;
            case "最大防御":
                防御成长+=x;
                break;
            case "最大魔抗":
                魔抗成长+=x;
                break;
            case "最大生命":
                生命成长+=x;
                break;
            case "力量":
                strength+=x;
                break;
            case "魔力":
                魔力+=x;
                break;
            case "攻速":
                攻速成长+=x;
                break;
            case "移速":
                移速成长+=x;
                break;
            case "最大命中":
                命中成长+=x;
                break;
            case "最大闪避":
                闪避成长+=x;
                break;
            case "暴击伤害":
                暴伤成长+=x;
                break;
            case "全能吸血":
                吸血成长+=x;
                break;
            case "暴击率":
                暴率成长+=x;
                break;
            case "穿甲":
                穿甲成长+=x;
                break;
            case "护甲穿透":
                穿透成长+=x;
                break;
            case "法穿":
                法穿成长+=x;
                break;
            case "法术穿透":
                法术成长+=x;
                break;
            case "治疗护盾":
                治疗成长+=x;
                break;
        }
    }
    public float 治疗护盾(){
        float x=1;
        x-=0.1f;
        x+=0.01f*strength();
        x+=治疗成长;

        if (heroClass(HeroClass.狼卜)) x+=0.25f;
        if(符文("花岗岩护盾"))x+=GameMath.百分之内(0.1f,根据护甲(),0.9f)/3f;
        if(种族天赋.equals("恶魔"))x-=0.4f;
        if(subClass(HeroSubClass.祭司))x+=0.35f;
        if(符文("小猫咪找爸爸")&&heroClass(HeroClass.灵猫)){
            for (Mob m : Dungeon.level.mobs){
                if (m instanceof 白猫){
                    x+=1f;
                }
            }
        }
        if(符文("英雄平衡性增益"))x+=0.2f;
        if(符文("吸血鬼"))x+=吸血()+全能吸血();
        if(符文("真:吸血鬼")&&(吸血()+全能吸血())>0.25f)x+=2.5f;
        if(符文("无限火力"))x-=0.5f;
        if(符文("急救用具"))x+=0.25f;
        if(符文("回归基本功"))x+=0.45f;
        if(符文("多克特"))x+=0.60f;
        if(符文("蛋白粉奶昔"))x+=0.175f+drRoll()/200f;

        x+=pointsInTalent(Talent.天命眷顾,0.3f)*暴击率();
        x+=pointsInTalent(Talent.死亡抗拒,0.25f)*根据已损失生命();
        if(符文("猩红诅咒"))
            x+=2*根据已损失生命();

        if(符文("会心治疗")&&暴击判定(null,1)>1) x*=1.45f;

        if(符文("升级综合属性"))
            x*=综合属性()*1.15f;
        x*=恢复之戒.恢复(this);

        return x;
    }
	public float 综合属性() {
        float x =1;
        x+=Tmod.综合属性();

        if(符文("不是老弟你有石粒吗？"))
        if(belongings.hasItem(ThrowingStone.class)&&belongings.hasItem(岩砾.class)){
            x+=1.5f;
        }
        if(subClass(HeroSubClass.刑天化身))x+=0.25f;
        if(符文("黄金忍者")&&(
                belongings.hasItem(火焰剑.class)||
                belongings.hasItem(地裂镰.class)||
                belongings.hasItem(寒冰镖.class)||
                belongings.hasItem(闪电双截棍.class)
        ))x+=0.45f;
        if(belongings.hasItem(金铲铲.class))x+=0.2f;


        x+=pointsInTalent(Talent.女中豪杰,0.05f);
        if(hasbuff(暴雨层.class))x+=Buff.affect(this,暴雨层.class).count*0.05f;
        if(符文("禁忌物001")){
            int 禁忌物数量=0;
            for(Item i: belongings.backpack){
                if(i instanceof Trinket a)
                    禁忌物数量+=1+a.level();
            }
            x+=禁忌物数量*0.2f;
        }
        if(符文("我是Evan")&&belongings.weapon(Evan破碎之刃.class))
            x+=1.5f;
        if(符文("顺子")){
            int 顺子=0;
            int 顺子1=0;
            int 顺子2=0;
            int 顺子3=0;
            int 顺子4=0;
            int 顺子5=0;
            for(Item i: belongings.backpack){
                if(i instanceof Weapon w&&w.tier()==1)
                    顺子1++;
                if(i instanceof Weapon w&&w.tier()==2)
                    顺子2++;
                if(i instanceof Weapon w&&w.tier()==3)
                    顺子3++;
                if(i instanceof Weapon w&&w.tier()==4)
                    顺子4++;
                if(i instanceof Weapon w&&w.tier()==5)
                    顺子5++;
            }
            if(顺子1>0&&顺子2>0&&顺子3>0&&顺子4>0&&顺子5>0){
                do
                {
                    顺子1--;
                    顺子2--;
                    顺子3--;
                    顺子4--;
                    顺子5--;
                    顺子++;
                }while(顺子1>0&&顺子2>0&&顺子3>0&&顺子4>0&&顺子5>0);
            }
            x+=顺子*0.5f;
        }
        if(符文("千咒卷轴")){
            int 诅咒=0;
            for(Item i: belongings){
                if(i.cursed)诅咒++;
            }
            x+=诅咒*0.2f;
        }
        if(符文("露出癖")&&空手()&&裸衣())x+=2;
        if(符文("大墟")&&大墟())x+=0.65f;
        if(符文("天命之子"))x+=2.5f*幸运值();
        if(符文("抓住未来")&&belongings.hasItem(LiquidMetal.class))x+=belongings.getItem(LiquidMetal.class).quantity()*0.08f;
        if(符文("日月星辰"))
        x+=(GregorianCalendar.getInstance().get(Calendar.MONTH)+1)*
           GregorianCalendar.getInstance().get(Calendar.DAY_OF_MONTH)*0.01f;

        if(符文("腺上激素")&&HP<=HT(0.0075f)) x+=3.5f;
        if(符文("升级升级:综合"))x+=0.2f*lvl;
        if(符文("炒能力"))x+=Dungeon.gold/600f;
        x+=pointsInTalent(Talent.洗筋伐髓,0.075f)*根据已损失护甲();
        x+=pointsInTalent(Talent.八门遁甲,0.1f)*根据已损失生命();

        if(belongings.weapon(海神三叉戟.class)&&在水中()){
            x+=0.2f;
        }
        if(符文("俺是一个大信球")&&幸运值()<0) x-=幸运值();
        if(符文("泰君")){
            int tr=0;
            for(Item i: belongings){
                if(i.tr())
                    tr++;
            }
            x+=tr*0.02f;
        }
        if(符文("黄金幻影忍者")){
            if(belongings.hasItem(火焰剑.class)) x+=1;
            if(belongings.hasItem(地裂镰.class)) x+=1;
            if(belongings.hasItem(寒冰镖.class)) x+=1;
            if(belongings.hasItem(闪电双截棍.class)) x+=1;
        }
        if(符文("子时已到")){
            if(Dungeon.地牢时间>=时间(23)||Dungeon.地牢时间<=时间(1))x+=5;
        }
        if(Dungeon.地牢时间>=时间(18)||Dungeon.地牢时间<=时间(6))x+=pointsInTalent(Talent.夜行专精,0.15f);
        if(种族天赋.equals("人类"))x+=0.05f;
        if(种族天赋.equals("鲛人")&&在水中())x+=0.15f;
        if(种族天赋.equals("精灵")&&在草丛())x+=0.15f;
        if(符文("行万里路"))x+=0.25f;
        if(符文("没有魔力的魔法帝"))x+=2.75f;
        if(符文("每日属性翻倍"))x-=0.45f;
        if(符文("挑战之神"))
        x+=Challenges.activeChallenges()*0.25f;
        if(belongings.weapon(挑战奖杯.class))
        x+=Challenges.activeChallenges()*0.2f;
        if(符文("炼狱之神"))
        x+=高玩禁止.使用()*0.5f;

        if(符文("我是地牢大佬")){
            x+=Challenges.activeChallenges()*0.15f;
            x+=高玩禁止.使用()*0.3f;

            x-=简易轻松.使用()*0.15f;
            x-=系统挂来.使用()*0.3f;
        }
        if(subClass(HeroSubClass.指环王))x-=0.2f;
        if(符文("轻音战士")&&SPDSettings.music()&&SPDSettings.soundFx()){
            x+=0.5*SPDSettings.musicVol();
            x+=0.5*SPDSettings.SFXVol();
        }
        x+=真正护符.综合();
        if(符文("黑幕")){
            x+=0.3f;
        }
        if(符文("我不是药神")){
            x+=0.1f* buffs().size();
        }
        if(符文("海克斯收集家")){
            x+=拥有海克斯()*0.1f;
        }
        if(符文("5号化合剂"))x+=化合剂*0.01f;
        if(符文("暗黑破坏神"))x+=破坏物体*0.0045f;
        if(符文("陷阱的宠爱")&&在陷阱())x+=0.6f;
        if(符文("深渊的宠爱")&&在深渊())x+=0.45f;
        if(符文("神殿的宠爱"))x+=0.15f;
        if(符文("流水的宠爱")&&在水中())x+=0.25f;
        if(符文("草木的宠爱")&&在草丛())x+=0.25f;
        if(符文("草丛伦")&&hasbuff(Invisibility.class))
            x+=0.1f;
        x+=属性成长;
        if(符文("人不犯我我不犯人")){
            if(hasbuff(战斗状态.class))x+=0.45f;
        }

        if(符文("战斗爽")){
            if(hasbuff(战斗状态.class))x+=0.45f;
        }

        if (subClass(HeroSubClass.奇经八脉)) {
            x+=0.15f;
        }

        if(符文("作弊我能复活"))x-=0.3f;
        if(符文("我等你"))x-=0.5f;
        if(符文("孤注一掷"))x-=0.45f;

        if (subClass(HeroSubClass.不灭战士)&&hasbuff(战斗状态.class)) {
            x += 0.05f;
        }
        x+=pointsInTalent(Talent.黑猫主导,0.05f);
        if(hasbuff(Levitation.class))
        x+=pointsInTalent(Talent.燕飞云疾,0.1f);
        时间能力 s=buff(时间能力.class);
        if(s!=null)x+=s.综合属性();

        if (subClass(HeroSubClass.奇经八脉)) {
            if(职业精通())x*=1.15f;
        }
        if (subClass(HeroSubClass.机械教主)) {
            if(职业精通())x*=1.045f;
        }
        if(符文("+10086"))x*=0.3f;
        if(符文("时间之神白野"))
        if(hasbuff(Swiftthistle.TimeBubble.class)||hasbuff(TimekeepersHourglass.timeFreeze.class))x*=3f;
        x*=六神之戒.六神之力(this);
        if(符文("每日属性翻倍"))x*=属性翻倍;

        if(符文("升级缝合像素地牢"))x*=1.15f;
        if(符文("地牢原点")&&Dungeon.depth==13)x*=3;
        if(符文("神赐")&&hasbuff(Bless.class)) x*=3;

        if(符文("综合公式"))x*=2;
        if(hasbuff(替身保护.class)) x*=1.1f;
        if(符文("EX咖喱棒")&&lvl==最大等级)x*=7;

        return GameMath.gate(算法.小数值,x,算法.大数值);
    }

    @Override
    public float 吸血() {
        float 吸血 = 0;

        if (heroClass(HeroClass.血鬼)) {
            吸血 += 0.05f;
        }
        if(heroClass(HeroClass.狼卜))吸血+=0.08f*根据已损失生命();
        if(hasbuff(连杀状态.class))
        吸血+=暴刹*0.05f;
        if(hasbuff(死亡荣耀.class))
            吸血+=1;

        吸血+=汲取之戒.吸血(this);

        if(Dungeon.hero.种族天赋.equals("吸血鬼")){
            吸血+=Dungeon.真晚上()?0.08f:0.04f;
        }
        if(英精英雄==8)吸血+=0.1f;

        if(hasbuff(战斗状态.class)&&heroClass(HeroClass.WARRIOR))吸血+=0.03f;
        if(subClass(HeroSubClass.剑魔))吸血+=0.03f;
        if(符文("屹立不倒"))吸血+=0.35f*根据已损失生命();
        if(符文("日蚀"))吸血+=1f/attackDelay()*0.05f;
        if(符文("狂战之怒"))吸血+=0.1f*根据已损失生命();
        if(符文("不全能吸血"))吸血+=2*全能吸血();
        if(符文("背水一战"))吸血+=0.02f;
        if(符文("战神"))吸血+=0.15f;
        if(符文("真战士"))吸血+=0.02f;
        if(符文("升级饮血之剑"))吸血+=0.1f;
        if(符文("升级破败王剑"))吸血+=0.025f;
        if(符文("升级猩红散华"))吸血+=0.025f;
        if(符文("暴风吸入"))吸血+=0.1f*暴击伤害();
        if(符文("亮出你的剑"))吸血+=0.05f*攻击范围get;
        if(subClass(HeroSubClass.神兽之灵)){
            吸血+=0.015f+pointsInTalent(Talent.坚铁甲胄,0.015f);
        }
        if(重生怪物.equals("吸血蝙蝠"))吸血+=0.4f;
        if(符文("生命渗透压"))
            吸血 +=0.0007f*HT;

        if(符文("修罗血场"))
            吸血 += 0.12f;
        if(符文("多兰剑")) 吸血+=0.03f;
        吸血 += pointsInTalent(Talent.铁布回音, 0.015f);
        吸血 += pointsInTalent(Talent.生命汲取, 0.015f);
        if(belongings.weapon1()!=null){
            吸血 +=belongings.weapon1().吸血();
        }
        if(belongings.weapon2()!=null){
            吸血 +=belongings.weapon2().吸血()*副武器效果();
        }
        return 吸血+super.吸血();
    }
    @Override
    public float 全能吸血() {
        
        float 全能吸血 = 0;

        if(天赋(Talent.冰封领域))
            if(Dungeon.level!=null&&Dungeon.level.blobs!=null){
                Freezing freezing = (Freezing) Dungeon.level.blobs.get(Freezing.class);
                if (freezing != null && freezing.volume > 0)
                    全能吸血+=freezing.volume/(12500f-pointsInTalent(Talent.冰封领域,2500f));
            }

        if(符文("术士果汁盒"))全能吸血+=0.007f*魔力();
        if(符文("贪婪之握")){
            全能吸血+=0.01f;
            if(Badges.local.contains(Badges.Badge.BOSS_SLAIN_1))全能吸血+=0.01f;
            if(Badges.local.contains(Badges.Badge.BOSS_SLAIN_2))全能吸血+=0.01f;
            if(Badges.local.contains(Badges.Badge.BOSS_SLAIN_3))全能吸血+=0.01f;
            if(Badges.local.contains(Badges.Badge.BOSS_SLAIN_4))全能吸血+=0.01f;
        }
        if(符文("升级升级:吸血")) 全能吸血+=0.007f*lvl;
        if(符文("打野")) 全能吸血+=0.07f;
        if(符文("猩红之力")&&belongings.hasItem(MysteryMeat.class)) 全能吸血+=0.003f*belongings.getItem(MysteryMeat.class).quantity();

        if(符文("虚空腐蚀")&&hasbuff(战斗状态.class)) 全能吸血+=0.07f;
        if (subClass(HeroSubClass.解咒真人)&&职业精通())
            全能吸血 += 0.05f;

        if (subClass(HeroSubClass.黑魔导师)) {
            全能吸血 += 0.03f;
            if(职业精通())
            全能吸血 += 0.03f;
        }
        if(符文("不详契约")){
            全能吸血+= Math.min(0.2f,根据已损失生命()*0.2f);
        }
        征服 z=buff(征服.class);
        if(z!=null){
            if(职业精通())
                全能吸血+=(0.02f+pointsInTalent(Talent.征服之姿,0.01f)+(职业精通()?0.02f:0))/12f*z.层数;
            else if(z.满层())
                全能吸血+=0.02f+pointsInTalent(Talent.征服之姿,0.01f)+(职业精通()?0.02f:0);
        }
        if (subClass(HeroSubClass.不灭战士)&&hasbuff(战斗状态.class)&&职业精通()) {
            全能吸血 += 0.03f;
        }
        if(符文("吸吸物质为俊杰"))全能吸血+=0.03f;
        if(符文("渴血"))全能吸血+=0.10f;
        if(符文("装备无穷饥渴")){
            if(hasbuff(连杀状态.class))
            全能吸血+=0.12f;
            else
            全能吸血+=0.03f;
        }
        if(符文("升级全能吸血"))全能吸血+=2*吸血();
        if(符文("吸血习性"))全能吸血+=0.3f;
        全能吸血 += pointsInTalent(Talent.血饮狂舞, 0.004f)*攻击范围();
        全能吸血 += pointsInTalent(Talent.高级吸血, 0.0125f);
        全能吸血+=吸血成长;

        return 全能吸血;
    }
    @Override
    public float 穿甲() {

        float 穿甲 = 穿甲成长;

        穿甲+=破防之戒.破防(this);
        if(符文("升级狂妄皇冠")&&hasbuff(狂妄皇冠.class))穿甲+=20;
        if(符文("真穿甲流")) 穿甲+=最大护甲;
        if(符文("溺水之赠礼")) 穿甲+=HT/20;
        if(符文("装备禁忌时机")) 穿甲+=20;
        if(符文("装备禁忌时机")&&nobuff(战斗状态.class)) 穿甲+=15;
        if(符文("穿甲的宠爱"))穿甲+=drRoll()*0.15f;
        if(符文("穿山甲"))穿甲+=drRoll()*0.45f;
        if(符文("残暴之力"))穿甲+=8;

        return 穿甲;
    }
    @Override
    public float 护甲穿透() {

        float 护甲穿透 = 0;

        if (subClass==HeroSubClass.狙击手&&职业精通()){
            护甲穿透+= 0.35f;
        }

        if (heroClass(HeroClass.狼卜)) {
            护甲穿透+=0.25f;
        }
        if (heroClass(HeroClass.兽灵)) {
            护甲穿透+=0.35f;
        }
        if(符文("缚法宝珠"))护甲穿透+=0.45f;
        if(符文("穿针引线"))护甲穿透+=0.2f;
        if(符文("起源:切断与结合"))护甲穿透+=0.4f;
        护甲穿透+=穿透成长;
        return 护甲穿透;
    }

    @Override
    public float 法穿() {
        float 法穿 = 法穿成长;
        法穿+=法爆之戒.法爆(this);
        return 法穿;
    }
    @Override
    public float 法术穿透() {
        float 法术穿透 =0;

        if(符文("缚法宝珠"))法术穿透+=0.45f;
        if(符文("穿针引线"))法术穿透+=0.2f;
        if(种族天赋.equals("龙人"))法术穿透+=0.3f;
        法术穿透+=pointsInTalent(Talent.元素之力,0.075f);

        if(subClass(HeroSubClass.大魔法师)&&职业精通()) 法术穿透+=0.3f;
        法术穿透+=法术成长;
        return 法术穿透;
    }
	//endregion

	//region 其他函数
    public void 空间传送(Integer target) {
        if (target == null){
            return;
        }
        if (buff(WarpBeaconTracker.class)!=null){
            final WarpBeaconTracker tracker = buff(WarpBeaconTracker.class);

            GameScene.show( new WndOptions(
                    new Image(sprite),
                    Messages.titleCase(name()),
                    Messages.get(WarpBeaconTracker.class,"window_desc",tracker.depth),
                    Messages.get(WarpBeaconTracker.class, "window_tele"),
                    Messages.get(WarpBeaconTracker.class, "window_clear"),
                    Messages.get(WarpBeaconTracker.class, "window_cancel")){

                @Override
                protected void onSelect(int index) {
                    if (index == 0){

                        buff(Hunger.class).吃饭(-160+pointsInTalent(Talent.曲境折迁,40));
                        if (tracker.depth != Dungeon.depth &&false){//跨层
                            GLog.橙(Messages.get(WarpBeaconTracker.class,"depths"));
                            return;
                        }

                        if (tracker.depth == Dungeon.depth && tracker.branch == Dungeon.branch){
                            Char existing = Actor.findChar(tracker.pos);

                            if (existing != null && !(existing instanceof Hero)){
                                if (false){
                                    //                                    float heroHP = hero.生命 + hero.shielding();
                                    //                                    float heroDmg = 5 * hero.天赋点数(Talent.TELEFRAG);
                                    //                                    hero.受伤时(Math.min(heroDmg, heroHP-1), WarpBeacon.this);
                                    //
                                    //                                    float damage = Hero.heroDamage(10*hero.天赋点数(Talent.TELEFRAG),15*hero.天赋点数(Talent.TELEFRAG));
                                    //                                    existing.sprite.flash();
                                    //                                    existing.sprite.bloodBurstA(existing.sprite.center(), damage);
                                    //                                    existing.受伤时(damage, WarpBeacon.this);
                                    //
                                    //                                    Sample.INSTANCE.play(Assets.Sounds.HIT_CRUSH);
                                    //                                    Sample.INSTANCE.play(Assets.Sounds.HIT_STRONG);
                                }

                                if (existing.isAlive()){
                                    Char toPush = Char.hasProp(existing, Char.Property.IMMOVABLE) ? Hero.this : existing;

                                    ArrayList<Integer> candidates = new ArrayList<>();
                                    for (int n : PathFinder.NEIGHBOURS8) {
                                        int cell = tracker.pos + n;
                                        if (!Dungeon.level.solid[cell] && Actor.findChar( cell ) == null
                                            && (!Char.hasProp(toPush, Char.Property.LARGE) || Dungeon.level.openSpace[cell])) {
                                            candidates.add( cell );
                                        }
                                    }
                                    Random.shuffle(candidates);

                                    if (!candidates.isEmpty()){
                                        ScrollOfTeleportation.appear(Hero.this,tracker.pos);
                                        Actor.add( new Pushing(toPush,toPush.pos,candidates.get(0) ));

                                        toPush.pos = candidates.get(0);
                                        Dungeon.level.occupyCell(toPush);
                                        next();
                                    } else {
                                        GLog.橙(Messages.get(ScrollOfTeleportation.class,"no_tele"));
                                    }
                                } else {
                                    ScrollOfTeleportation.appear(Hero.this,tracker.pos);
                                }
                            } else {
                                ScrollOfTeleportation.appear(Hero.this,tracker.pos);
                            }

                            Invisibility.dispel();
                            Dungeon.observe();
                            GameScene.updateFog();
                            checkVisibleMobs();
                            AttackIndicator.updateState();

                        } else {

                            if (!Dungeon.interfloorTeleportAllowed()){
                                GLog.橙(Messages.get(ScrollOfTeleportation.class,"no_tele"));
                                return;
                            }

                            //transition before dispel, to cancel out trap effects
                            Level.beforeTransition();
                            Invisibility.dispel();
                            InterlevelScene.mode = InterlevelScene.Mode.RETURN;
                            InterlevelScene.returnDepth = tracker.depth;
                            InterlevelScene.returnBranch = tracker.branch;
                            InterlevelScene.returnPos = tracker.pos;
                            Game.switchScene( InterlevelScene.class );
                        }

                    } else if (index == 1){
                        buff(WarpBeaconTracker.class).detach();
                    }
                }
            } );

        } else {
            if (!Dungeon.level.mapped[target] && !Dungeon.level.visited[target]){
                return;
            }

            if (Dungeon.level.distance(pos,target)>4){
                GLog.橙(Messages.get(WarpBeaconTracker.class,"too_far"));
                return;
            }

            PathFinder.buildDistanceMap(target,BArray.or(Dungeon.level.passable,Dungeon.level.avoid,null));
            if (Dungeon.level.pit[target] ||
                (Dungeon.level.solid[target] && !Dungeon.level.passable[target]) ||
                !(Dungeon.level.passable[target] || Dungeon.level.avoid[target]) ||
                PathFinder.distance[pos] == Integer.MAX_VALUE){
                GLog.橙(Messages.get(WarpBeaconTracker.class,"invalid_beacon"));
                return;
            }

            WarpBeaconTracker tracker = new WarpBeaconTracker();
            tracker.pos = target;
            tracker.depth = Dungeon.depth;
            tracker.branch = Dungeon.branch;
            tracker.attachTo(this);

            sprite.operate(target);
            Sample.INSTANCE.play(Assets.Sounds.TELEPORT);
            Invisibility.dispel();
            spendAndNext(Actor.TICK);
        }
    }
	public void 血魔法(Hero hero) {
        Ballistica aim;
        //The direction of the aim only matters if it goes outside the map
        //So we try to aim in the cardinal direction that has the most space
        int x = hero.pos % Dungeon.level.width();
        int y = hero.pos / Dungeon.level.width();

        if (Math.max(x, Dungeon.level.width()-x) >= Math.max(y, Dungeon.level.height()-y)){
            if (x > Dungeon.level.width()/2){
                aim = new Ballistica(hero.pos, hero.pos - 1, Ballistica.WONT_STOP);
            } else {
                aim = new Ballistica(hero.pos, hero.pos + 1, Ballistica.WONT_STOP);
            }
        } else {
            if (y > Dungeon.level.height()/2){
                aim = new Ballistica(hero.pos, hero.pos - Dungeon.level.width(), Ballistica.WONT_STOP);
            } else {
                aim = new Ballistica(hero.pos, hero.pos + Dungeon.level.width(), Ballistica.WONT_STOP);
            }
        }

        int aoeSize = 1+pointsInTalent(Talent.血之潮汐);
        ConeAOE aoe = new ConeAOE(aim, aoeSize, 360, Ballistica.STOP_TARGET);

        for (Ballistica ray : aoe.outerRays){
            ((MagicMissile)hero.sprite.parent.recycle( MagicMissile.class )).reset(
                    MagicMissile.BLOOD_CONE,
                    hero.sprite,
                    ray.path.get(ray.dist),
                    null
                                                                                  );
        }

        ((MagicMissile)hero.sprite.parent.recycle( MagicMissile.class )).reset(
                MagicMissile.BLOOD_CONE,
                hero.sprite,
                aim.path.get(Math.min(aoeSize / 2, aim.path.size()-1)),
                new Callback() {
                    @Override
                    public void call() {
                        int charsHit=0;
                        for (int cell : aoe.cells) {
                            GameScene.targetedCell(cell);
                            Char mob = Actor.findChar(cell);
                            float damage = HT(0.03f+pointsInTalent(Talent.血色契约,0.015f));
                            if (mob != null && damage > 0 && mob.alignment != Char.Alignment.ALLY){
                                charsHit++;
                                mob.damage(damage);
                            }
                        }

                        if (charsHit > 0 && hero.天赋(Talent.鲜血转换)){
                            回百分比血(pointsInTalent(Talent.鲜血转换,0.005f)*charsHit);
                        }
                    }
                }
        );
        Invisibility.notimedispel();
    }

    public void 元素爆炸(Hero hero, Integer target) {
        Ballistica aim;
        //The direction of the aim only matters if it goes outside the map
        //So we try to aim in the cardinal direction that has the most space
        int x = hero.pos % Dungeon.level.width();
        int y = hero.pos / Dungeon.level.width();

        if (Math.max(x, Dungeon.level.width()-x) >= Math.max(y, Dungeon.level.height()-y)){
            if (x > Dungeon.level.width()/2){
                aim = new Ballistica(hero.pos, hero.pos - 1, Ballistica.WONT_STOP);
            } else {
                aim = new Ballistica(hero.pos, hero.pos + 1, Ballistica.WONT_STOP);
            }
        } else {
            if (y > Dungeon.level.height()/2){
                aim = new Ballistica(hero.pos, hero.pos - Dungeon.level.width(), Ballistica.WONT_STOP);
            } else {
                aim = new Ballistica(hero.pos, hero.pos + Dungeon.level.width(), Ballistica.WONT_STOP);
            }
        }

        Class<? extends Wand> wandCls = null;
        if (hero.belongings.getItem(MagesStaff.class) != null) {
            wandCls = hero.belongings.getItem(MagesStaff.class).wandClass();
        }

        if (wandCls == null){
            GLog.橙(Messages.get(this,"no_staff"));
            return;
        }

        int aoeSize = 1;

        int projectileProps = Ballistica.STOP_SOLID | Ballistica.STOP_TARGET;

        //### Special Projectile Properties ###
        //*** Wand of Disintegration ***
        if (wandCls == WandOfDisintegration.class){
            projectileProps = Ballistica.STOP_TARGET;

            //*** Wand of Fireblast ***
        } else if (wandCls == WandOfFireblast.class){
            projectileProps = projectileProps | Ballistica.IGNORE_SOFT_SOLID;

            //*** Wand of Warding ***
        } else if (wandCls == WandOfWarding.class){
            projectileProps = Ballistica.STOP_TARGET;

        }

       HashMap<Class<?extends Wand>, Integer>
                effectTypes = new HashMap<>();
        {
            effectTypes.put(WandOfMagicMissile.class,   MagicMissile.MAGIC_MISS_CONE);
            effectTypes.put(WandOfLightning.class,      MagicMissile.SPARK_CONE);
            effectTypes.put(WandOfDisintegration.class, MagicMissile.PURPLE_CONE);
            effectTypes.put(WandOfFireblast.class,      MagicMissile.FIRE_CONE);
            effectTypes.put(WandOfCorrosion.class,      MagicMissile.CORROSION_CONE);
            effectTypes.put(WandOfBlastWave.class,      MagicMissile.FORCE_CONE);
            effectTypes.put(WandOfLivingEarth.class,    MagicMissile.EARTH_CONE);
            effectTypes.put(WandOfFrost.class,          MagicMissile.FROST_CONE);
            effectTypes.put(WandOfPrismaticLight.class, MagicMissile.RAINBOW_CONE);
            effectTypes.put(WandOfWarding.class,        MagicMissile.WARD_CONE);
            effectTypes.put(WandOfTransfusion.class,    MagicMissile.BLOOD_CONE);
            effectTypes.put(WandOfCorruption.class,     MagicMissile.SHADOW_CONE);
            effectTypes.put(WandOfRegrowth.class,       MagicMissile.FOLIAGE_CONE);
        }
        ConeAOE aoe = new ConeAOE(aim, aoeSize, 360, projectileProps);

        for (Ballistica ray : aoe.outerRays){
            ((MagicMissile)hero.sprite.parent.recycle( MagicMissile.class )).reset(
                    effectTypes.get(wandCls),
                    hero.sprite,
                    ray.path.get(ray.dist),
                    null
                                                                                  );
        }

        final float effectMulti = 1f;

        //cast a ray 2/3 the way, and do effects
        Class<? extends Wand> finalWandCls = wandCls;
        ((MagicMissile)hero.sprite.parent.recycle( MagicMissile.class )).reset(
                effectTypes.get(wandCls),
                hero.sprite,
                aim.path.get(Math.min(aoeSize / 2, aim.path.size()-1)),
                new Callback() {
                    @Override
                    public void call() {

                        int charsHit = 0;
                        Freezing
                                freeze = (Freezing)Dungeon.level.blobs.get(Freezing.class);
                        Fire fire = (Fire)Dungeon.level.blobs.get( Fire.class );
                        for (int cell : aoe.cells) {

                            //### Cell effects ###
                            //*** Wand of Lightning ***
                            if (finalWandCls == WandOfLightning.class){
                                if (Dungeon.level.water[cell]){
                                    GameScene.add( Blob.seed( cell, 4, Electricity.class ) );
                                }

                                //*** Wand of Fireblast ***
                            } else if (finalWandCls == WandOfFireblast.class){
                                if (Dungeon.level.map[cell] == Terrain.DOOR){
                                    Level.set(cell, Terrain.OPEN_DOOR);
                                    GameScene.updateMap(cell);
                                }
                                if (freeze != null){
                                    freeze.clear(cell);
                                }
                                if (Dungeon.level.flamable[cell]){
                                    GameScene.add( Blob.seed( cell, 4, Fire.class ) );
                                }

                                //*** Wand of Frost ***
                            } else if (finalWandCls == WandOfFrost.class){
                                if (fire != null){
                                    fire.clear(cell);
                                }

                                //*** Wand of Prismatic Light ***
                            } else if (finalWandCls == WandOfPrismaticLight.class){
                                for (int n : PathFinder.NEIGHBOURS9) {
                                    int c = cell+n;

                                    if (Dungeon.level.discoverable[c]) {
                                        Dungeon.level.mapped[c] = true;
                                    }

                                    int terr = Dungeon.level.map[c];
                                    if ((Terrain.flags[terr] & Terrain.SECRET) != 0) {

                                        Dungeon.level.discover(c);

                                        GameScene.discoverTile(c, terr);
                                        ScrollOfMagicMapping.discover(c);

                                    }
                                }

                                //*** Wand of Regrowth ***
                            } else if (finalWandCls == WandOfRegrowth.class){
                                //TODO: spend 3 charges worth of regrowth energy from staff?
                                int t = Dungeon.level.map[cell];
                                if (Random.Float() < 0.33f*effectMulti) {
                                    if ((t == Terrain.EMPTY || t == Terrain.EMPTY_DECO || t == Terrain.EMBERS
                                         || t == Terrain.GRASS || t == Terrain.FURROWED_GRASS)
                                        && Dungeon.level.plants.get(cell) == null) {
                                        Level.set(cell, Terrain.HIGH_GRASS);
                                        GameScene.updateMap(cell);
                                    }
                                }
                            }


                            GameScene.targetedCell(cell);
                            //### Deal damage ###
                            Char mob = Actor.findChar(cell);
                            int damage = Math.round(Hero.英雄伤害(15,25)
                                                    * effectMulti);

                            if (mob != null && damage > 0 && mob.alignment != Char.Alignment.ALLY){
                                mob.damage(damage,Reflection.newInstance(finalWandCls));
                                charsHit++;
                            }

                            //### Other Char Effects ###
                            if (mob != null && mob != hero){
                                //*** Wand of Lightning ***
                                if (finalWandCls == WandOfLightning.class){
                                    if (mob.isAlive() && mob.alignment != Char.Alignment.ALLY) {
                                        Buff.affect( mob, Paralysis.class, effectMulti*Paralysis.DURATION/2 );
                                    }

                                    //*** Wand of Fireblast ***
                                } else if (finalWandCls == WandOfFireblast.class){
                                    if (mob.isAlive() && mob.alignment != Char.Alignment.ALLY) {
                                        Buff.affect( mob, Burning.class ).reignite( mob );
                                    }

                                    //*** Wand of Corrosion ***
                                } else if (finalWandCls == WandOfCorrosion.class){
                                    if (mob.isAlive() && mob.alignment != Char.Alignment.ALLY) {
                                        Buff.affect( mob, Corrosion.class).set(4,Math.round(6*effectMulti));
                                        charsHit++;
                                    }

                                    //*** Wand of Blast Wave ***
                                } else if (finalWandCls == WandOfBlastWave.class){
                                    if (mob.alignment != Char.Alignment.ALLY) {
                                        Ballistica aim = new Ballistica(hero.pos, mob.pos, Ballistica.WONT_STOP);
                                        int knockback = aoeSize + 1 - (int)Dungeon.level.trueDistance(hero.pos, mob.pos);
                                        knockback *= effectMulti;
                                        WandOfBlastWave.throwChar(mob,
                                                                  new Ballistica(mob.pos, aim.collisionPos, Ballistica.MAGIC_BOLT),
                                                                  knockback,
                                                                  true,
                                                                  true,
                                                                  this);
                                    }

                                    //*** Wand of Frost ***
                                } else if (finalWandCls == WandOfFrost.class){
                                    if (mob.isAlive() && mob.alignment != Char.Alignment.ALLY) {
                                        Buff.affect( mob, Frost.class, effectMulti*Frost.DURATION );
                                    }

                                    //*** Wand of Prismatic Light ***
                                } else if (finalWandCls == WandOfPrismaticLight.class){
                                    if (mob.isAlive() && mob.alignment != Char.Alignment.ALLY) {
                                        Buff.prolong(mob, Blindness.class, effectMulti*Blindness.DURATION/2);
                                        charsHit++;
                                    }

                                    //*** Wand of Warding ***
                                } else if (finalWandCls == WandOfWarding.class){
                                    if (mob instanceof WandOfWarding.Ward){
                                        ((WandOfWarding.Ward) mob).wandHeal(0, effectMulti);
                                        charsHit++;
                                    }

                                    //*** Wand of Transfusion ***
                                } else if (finalWandCls == WandOfTransfusion.class){
                                    if(mob.alignment == Char.Alignment.ALLY || mob.buff(Charm.class) != null){
                                        float healing = Math.round(10*effectMulti);
                                        float shielding =(mob.HP+healing)-mob.HT;
                                        if (shielding > 0){
                                            healing -= shielding;
                                            Buff.affect(mob, Barrier.class).设置(shielding);
                                        } else {
                                            shielding = 0;
                                        }
                                        mob.回血(healing);
                                        mob.sprite.emitter().burst(Speck.factory(Speck.HEALING), 4);

                                    } else {
                                        if (!mob.properties().contains(Char.Property.UNDEAD)) {
                                            Charm charm = Buff.affect(mob, Charm.class, effectMulti*Charm.DURATION/2f);
                                            charm.object = hero.id();
                                            charm.ignoreHeroAllies = true;
                                            mob.sprite.centerEmitter().start(Speck.factory(Speck.HEART), 0.2f, 3);
                                        } else {
                                            damage = Math.round(Hero.英雄伤害(15,25)*effectMulti);
                                            mob.damage(damage, Reflection.newInstance(finalWandCls));
                                            mob.sprite.emitter().start(ShadowParticle.UP,0.05f,10);
                                        }
                                    }
                                    charsHit++;

                                    //*** Wand of Corruption ***
                                } else if (finalWandCls == WandOfCorruption.class){
                                    if (mob.isAlive() && mob.alignment != Char.Alignment.ALLY) {
                                        Buff.prolong(mob,Amok.class,effectMulti*5f);
                                        charsHit++;
                                    }

                                    //*** Wand of Regrowth ***
                                } else if (finalWandCls == WandOfRegrowth.class){
                                    if (mob.alignment != Char.Alignment.ALLY) {
                                        Buff.prolong(mob,Roots.class,effectMulti*Roots.DURATION);
                                        charsHit++;
                                    }
                                }
                            }

                        }

                        //### Self-Effects ###
                        //*** Wand of Magic Missile ***
                        if (finalWandCls == WandOfMagicMissile.class) {
                            Buff.affect(hero, Recharging.class, effectMulti* Recharging.DURATION / 2f);
                            SpellSprite.show( hero, SpellSprite.CHARGE );

                            //*** Wand of Living Earth ***
                        } else if (finalWandCls == WandOfLivingEarth.class && charsHit > 0){
                            for (Mob m : Dungeon.level.mobs){
                                if (m instanceof WandOfLivingEarth.EarthGuardian){
                                    ((WandOfLivingEarth.EarthGuardian) m).setInfo(hero, 0, Math.round(effectMulti*charsHit*5));
                                    m.sprite.centerEmitter().burst(MagicMissile.EarthParticle.ATTRACT, 8 + charsHit);
                                    break;
                                }
                            }

                            //*** Wand of Frost ***
                        } else if (finalWandCls == WandOfFrost.class){
                            if ((hero.buff(Burning.class)) != null) {
                                hero.buff(Burning.class).detach();
                            }

                            //*** Wand of Prismatic Light ***
                        } else if (finalWandCls == WandOfPrismaticLight.class){
                                Buff.prolong(hero, Light.class, effectMulti * 50f);

                        }

                        charsHit = Math.min(4, charsHit);
                        if (charsHit > 0&&false){
                            float shielding = charsHit*2.5f;
                            Buff.affect(hero, Barrier.class).设置(shielding);
                        }

                        hero.spendAndNext(Actor.TICK);
                    }
                }
                                                                              );

//        hero.sprite.operate( hero.pos );
        Invisibility.notimedispel();
//        hero.busy();

//        Sample.INSTANCE.play( Assets.Sounds.CHARGEUP );

    }


    public void 召唤(Class m){

        ArrayList<Integer> spawnPoints = new ArrayList<>();

        for (int i=0; i < PathFinder.NEIGHBOURS8.length;i++) {
            int p = pos + PathFinder.NEIGHBOURS8[i];
            if (Actor.findChar( p ) == null && Dungeon.level.passable[p]) {
                spawnPoints.add( p );
            }
        }

        int ratsToSpawn = 1;

        while (ratsToSpawn > 0 && spawnPoints.size() > 0) {
            int index = Random.index( spawnPoints );

            Mob mob = (Mob)Reflection.newInstance(m);
            mob.alignment = Char.Alignment.ALLY;
            mob.state = mob.HUNTING;
            Buff.affect(mob, AscensionChallenge.AscensionBuffBlocker.class);
            GameScene.add( mob );
            ScrollOfTeleportation.appear(mob,spawnPoints.get(index));

            spawnPoints.remove( index );
            ratsToSpawn--;
        }

    }

    public void 鼠化(Hero hero,Integer target) {

        if (target == null){
            return;
        }

        Char ch = Actor.findChar(target);

        if (ch == null || !Dungeon.level.heroFOV[target]) {
            GLog.橙(Messages.get(this,"no_target"));
            return;
        } else if (ch.alignment != Char.Alignment.ENEMY||!(ch instanceof Mob)||ch instanceof 超级魔法绵羊||ch instanceof DM0||ch instanceof 毒气宝箱怪||ch instanceof NPC||ch instanceof Rat){
            GLog.橙(Messages.get(this,"cant_transform"));
            return;
        } else if (ch instanceof TransmogRat){
            if (((TransmogRat) ch).allied ){
                GLog.橙(Messages.get(this,"cant_transform"));
                return;
            } else {
                ((TransmogRat) ch).makeAlly();
                ch.sprite.emitter().start(Speck.factory(Speck.HEART), 0.2f, 5);
                Sample.INSTANCE.play(Assets.Sounds.TELEPORT);
            }
        } else if (Char.hasProp(ch, Char.Property.MINIBOSS) || Char.hasProp(ch, Char.Property.BOSS)){
            GLog.橙(Messages.get(this,"too_strong"));
            return;
        } else {
            TransmogRat rat = new TransmogRat();
            rat.setup((Mob)ch);
            rat.pos = ch.pos;

            //preserve some buffs
            HashSet<Buff> persistentBuffs = new HashSet<>();
            for (Buff b : ch.buffs()){
//                if (b.revivePersists){
                    persistentBuffs.add(b);
//                }
            }

            Actor.remove( ch );
            ch.sprite.killAndErase();
            Dungeon.level.mobs.remove(ch);

            for (Buff b : persistentBuffs){
                ch.add(b);
            }

            GameScene.add(rat);

            TargetHealthIndicator.instance.target(null);
            CellEmitter.get(rat.pos).burst(Speck.factory(Speck.WOOL), 4);
            Sample.INSTANCE.play(Assets.Sounds.PUFF);

            //for rare cases where a buff was keeping a mob alive (e.g. gnoll brute rage)
            if (!rat.isAlive()){
                rat.die(this);
            } else {
                Dungeon.level.occupyCell(rat);
            }
        }

        Invisibility.notimedispel();
    }
    public void 跳跃攻击( Hero hero, Integer target ) {
        if (target != null) {
            
            if (hero.rooted){
                PixelScene.shake( 1, 1f );
                return;
            }
            
            Ballistica route = new Ballistica(hero.pos, target,Ballistica.STOP_TARGET);
            int cell = route.collisionPos;
            
            //can't occupy the same cell as another char, so move back one.
            int backTrace = route.dist-1;
            while (Actor.findChar( cell ) != null && cell != hero.pos) {
                cell = route.path.get(backTrace);
                backTrace--;
            }
            if(!(Actor.findChar(cell) == null
                 && (Dungeon.level.passable[cell] &&!Dungeon.level.solid[cell]))){
                for(int i: PathFinder.NEIGHBOURS8){
                    if(Actor.findChar(cell+i)==null&&(Dungeon.level.passable[cell+i]&&!Dungeon.level.solid[cell+i])){
                        if(cell!=-1){
                            cell=cell+i;
                        }
                    }
                }
            }
            final int dest = cell;
            hero.busy();
            hero.sprite.jump(hero.pos, cell, new Callback() {
                @Override
                public void call() {
                    hero.move(dest);
                    Dungeon.level.occupyCell(hero);
                    Dungeon.observe();
                    GameScene.updateFog();
                    
                    Char ch = Actor.findChar(dest);
                    if (ch != null && ch.alignment != hero.alignment){
                        hero.attack(ch, 1, 0, Char.INFINITE);
                        hero.spendAndNext(0);
                    }
                    
                    Invisibility.notimedispel();
                    hero.spendAndNext(attackDelay());
                    
                }
            });
        }
    }
    
    public void 九头蛇( Hero hero, Integer target ) {
        if (target != null) {
            
            hero.busy();
            for (int i : PathFinder.NEIGHBOURS8) {

                GameScene.targetedCell(i);
                Char mob = Actor.findChar(hero.pos + i);
                if (mob != null && mob != hero && mob.alignment != Char.Alignment.ALLY) {
                    
                    hero.attack(mob, 1, 0, Char.INFINITE);
                    if (mob.pos == hero.pos + i && false){
                        Ballistica trajectory = new Ballistica(mob.pos, mob.pos + i, Ballistica.MAGIC_BOLT);
                        int strength = 0;//击退
                        WandOfBlastWave.throwChar(mob,trajectory,strength,true,true,this);
                    }
                }
                
            }
            WandOfBlastWave.BlastWave.blast(target);
            PixelScene.shake(2, 0.5f);
            
            Invisibility.notimedispel();
            hero.spendAndNext(Actor.TICK);
        }
    }
    
    public void 巨型九头蛇(Hero hero, Integer target) {
        if (target == null){
            return;
        }
        if (target == hero.pos){
            GLog.橙(Messages.get(this,"self_target"));
            return;
        }
        hero.busy();
        
        
        Ballistica aim = new Ballistica(hero.pos, target, Ballistica.WONT_STOP);
        
        int maxDist = 3;//格子
        int dist = Math.min(aim.dist, maxDist);
        
        ConeAOE cone = new ConeAOE(aim,
                                   dist,
                                   90,//角度
                                   Ballistica.STOP_SOLID | Ballistica.STOP_TARGET);
        
        //cast to cells at the tip, rather than all cells, better performance.
        for (Ballistica ray : cone.outerRays){
            ((MagicMissile)hero.sprite.parent.recycle(MagicMissile.class)).reset(
                    MagicMissile.FORCE_CONE,
                    hero.sprite,
                    ray.path.get(ray.dist),
                    null
                                                                                );
        }
        
        hero.sprite.zap(target);
        Sample.INSTANCE.play(Assets.Sounds.BLAST, 1f, 0.5f);
        PixelScene.shake(2, 0.5f);
        //final zap at 2/3 distance, for timing of the actual effect
        
        for (int cell : cone.cells){

            GameScene.targetedCell(cell);
            Char ch = Actor.findChar(cell);
            if (ch != null && ch.alignment != hero.alignment){
                hero.attack(ch, 1, 0, Char.INFINITE);
            }
        }
        MagicMissile.boltFromChar(hero.sprite.parent,
                                  MagicMissile.FORCE_CONE,
                                  hero.sprite,
                                  cone.coreRay.path.get(dist * 2 / 3),
                                  new Callback() {
                                      @Override
                                      public void call() {
                                          Invisibility.notimedispel();
                                          hero.spendAndNext(attackDelay());
                                      }
                                  });
    }

    public void 穿越攻击( Hero hero, Integer target ,float dmg) {
        if (target != null) {
            
            if (hero.rooted){
                PixelScene.shake( 1, 1f );
                return;
            }
            
            Ballistica route = new Ballistica(hero.pos, target,Ballistica.STOP_TARGET);
            int cell = route.collisionPos;
            
            //can't occupy the same cell as another char, so move back one.
            int backTrace = route.dist+1;
            while (Actor.findChar( cell ) != null && cell != hero.pos) {
                if (backTrace < 0 || backTrace >= route.path.size()){
                    break;
                }
                cell = route.path.get(backTrace);
                backTrace--;
            }
            if(!(Actor.findChar(cell) == null
                 && (Dungeon.level.passable[cell] &&!Dungeon.level.solid[cell]))){
                for(int i: PathFinder.NEIGHBOURS8){
                    int n = cell+i;
                    if(Dungeon.level.insideMap(n)
                       && Actor.findChar(n)==null
                       && Dungeon.level.passable[n]
                       && !Dungeon.level.solid[n]){
                        cell=n;
                        break;
                    }
                }
            }
            final int dest = cell;
            hero.busy();
            hero.sprite.jump(hero.pos, cell,0,0, new Callback() {
                @Override
                public void call() {
                    hero.move(dest);
                    Dungeon.level.occupyCell(hero);
                    Dungeon.observe();
                    GameScene.updateFog();
                    
                    Char ch = Actor.findChar(target);
                    if (ch != null && ch.alignment != hero.alignment){
                        hero.attack(ch, dmg, 0, Char.INFINITE);
                        hero.spendAndNext(0);
                    }
                     
                     Invisibility.notimedispel();
                      hero.spendAndNext(attackDelay());
                    
                }
            });
        }
    }
    
    public boolean 无动画连击(final Char enemy, float dmgMulti, float dmgBonus, float accMulti) {

        AttackIndicator.target(enemy);

        boolean wasAlly = enemy.alignment == alignment;
        boolean hit = hit(this,enemy);

        Invisibility.notimedispel();

        Combo--;
        //fury attacks as many times as you have combo count
        if (Combo > 0 && enemy.isAlive() && canAttack(enemy) &&
                (wasAlly || enemy.alignment != alignment)) {
                    Combo(enemy, dmgMulti, dmgBonus, accMulti);
        } else {
            Combo=0;
        }
        return hit;
    }
    public boolean Combo(final Char enemy, float dmgMulti, float dmgBonus, float accMulti) {

        AttackIndicator.target(enemy);

        boolean wasAlly = enemy.alignment == alignment;
        boolean hit = attack(enemy, dmgMulti, dmgBonus, accMulti);

        Invisibility.notimedispel();

        Combo--;
        //fury attacks as many times as you have combo count
        if (Combo > 0 && enemy.isAlive() && canAttack(enemy) &&
                (wasAlly || enemy.alignment != alignment)) {
            sprite.attack(enemy.pos, new Callback() {
                @Override
                public void call() {
                    Combo(enemy, dmgMulti, dmgBonus, accMulti);
                }
            });
        } else {
            Combo=0;
            spendAndNext(attackDelay());
        }
        return hit;
    }
	//endregion

	//region 职业精通
	public boolean 职业精通(){
        if(算法.isDebug()&&lvl>20)return true;
        return lvl>20&&Badges.local.contains(Badges.Badge.BOSS_SLAIN_4);
    }
    public String 职业精通提示(){
        return 职业精通提示(subClass,true,职业精通());
    }
    public static String 职业精通提示(HeroSubClass sc,boolean 提示,boolean 职业精通){
        String s="";
        if(职业精通){
            switch(sc){
                default:
                case 奇经八脉:
                    s+= "总综合属性+15%。";
                    break;
                case 多面手:
                    s+= "武器在非攻击范围不减少命中。";
                    break;
                case 战斗法师:
                    s+= "攻击会恢复所有法杖0.625充能。";
                    break;
                case 剑魔:
                    s+= "治疗护盾+45%。";
                    break;
                case 先天饭桶:
                    s+= "吃饭+1力量。";
                    break;
                case 冰魄剑神:
                    s+= "每回合在脚下和相邻位置生成冰霜。";
                    break;
                case 大魔法师:
                    s+= "+30%法术穿透。";
                    break;
                case 冥法刺客:
                    s+= "每回合隐形会额外获得1阶段潜伏。";
                    break;
                case 神偷无影:
                    s+= "搜索花费时间-50%。";
                    break;
                case 狙击手:
                    s+= "+35%护甲穿透。";
                    break;
                case 守望者:
                    s+= "踩踏植物会获得额外效果取代原本效果，所有植株对其无害。";
                    break;
                case 武器大师:
                    s+= "副武器攻击效果+30%。";
                    break;
                case 角斗士:
                    s+= "连击重置回合+5，6+连击时连击技获得强化。";
                    break;
                case 金刚独狼:
                    s+= "攻击和防御时额外恢复0.5%已损失生命。";
                    break;
                case 黑魔导师:
                    s+= "全能吸血+3%";
                    break;
                case 盾之勇者:
                    s+= "首次攻击施加1回合眩晕。";
                    break;
                case 轻装步兵:
                    s+= "蛇皮走位下次攻击伤害x移速x1.45。";
                    break;
                case 灵魂武者:
                    s+= "击杀敌人永久额外+0.1力量。";
                    break;
                case 内力武者:
                    s+= "最大内力+5。";
                    break;
                case 死灵术士:
                    s+= "灵魂标记+10回合。";
                    break;
                case 真人:
                    s+= "攻击范围+1。";
                    break;
                case 苦行者:
                    s+= "每点动能额外提供1逸动回合。";
                    break;
                case 符文法师:
                    s+= "魔力+背包符石50%数量。";
                    break;
                case 征服者:
                    s+= "征服者全能吸血无需满层也加，每层1/12效果，并且额外2%全能吸血。";
                    break;
                case 皇室卫兵:
                    s+= "护甲恢复速度+4倍。";
                    break;
                case 神兽之灵:
                    s+= "你与视野内的任意一个敌人距离大于1格，那么获得30%移速。";
                    break;
                case 养殖专家:
                    s+= "金色蜜蜂在击杀时会恢复至满血。";
                    break;
                case 机械教主:
                    s+= "总综合属性+4.5%。";
                    break;
                case 魔法灵枢:
                    s+= "能量获取+50%。";
                    break;
                case 灵月杀手:
                    s+= "+10%攻击。";
                    break;
                case 土影:
                    s+= "透视墙体。";
                    break;
                case 阿修罗:
                    s+= "视野范围+攻击范围。";
                    break;
                case 指环王:
                    s+= "戒指的结合等级x1.2。";
                    break;
                case 灵剪刺客:
                    s+= "每第四次攻击造成的额外魔法伤害x2。";
                    break;
                case 圣女:
                    s+= "满层的伤害和回血x3倍。";
                    break;
                case 不灭战士:
                    s+= "战斗状态时，获得3%全能吸血。";
                    break;
                case 刑天化身:
                    s+= "幸运值+2。";
                    break;
                case 幸运之子:
                    s+= "幸运值+1。";
                    break;
                case 图书管理员:
                    s+= "阅读卷轴会获得2回合时间气泡。";
                    break;
                case 黑白双子:
                    s+= "白猫受到伤害反馈-15%。";
                    break;
                case 猫头鹰:
                    s+= "一直飞行，且对视野范围、感知范围内的敌人的攻击伤害+15%。";
                    break;
                case 巫咒王鼠:
                    s+= "击杀掉落生肉概率为必定。";
                    break;
                case 实验狂鼠:
                    s+= "流血伤害+25%。";
                    break;
                case 圣骑士:
                    s+= "光照范围+30%力量";
                    break;
                case 祭司:
                    s+= "治疗护盾+35%";
                    break;
                case 解咒真人:
                    s+= "+全能吸血5%。";
                    break;
                case 吞噬云烟:
                    s+= "吞噬所得综合属性+25%。";
                    break;
                case 狂战士:
                    s+= "攻击+0.075%x(怒气+已损失生命系数)。";
                    break;
                case 血法师:
                    s+= "最大生命+35%。";
                    break;
                case 时间刺客:
                    s+= "时停额外提供25%。";
                    break;
                case 戏命师:
                    s+= "攻击暴击获得1回合极速，攻击+45%暴击率。";
                    break;
            }
        }
        if(提示){
            GLog.黄("你因为升到21级并击杀第四个Boss已职业精通！\n"+s);
        }
        return s;
    }
	//endregion

    public void 施法(){

        if(heroClass(HeroClass.MAGE)) earnExp(1,Hero.class,false);

        if(符文("守护灵"))Buff.affect(this,守护灵次数.class).set(10);
        if(符文("万世催化石"))回血(20);
        if(符文("不详契约"))damage(生命(0.03f));

        if(subClass(HeroSubClass.祭司))
            Buff.prolong(this,Bless.class,Bless.DURATION);
    }
}
