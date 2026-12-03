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

/**
 * 海克斯系统。
 * <p>负责海克斯池的写入、权重调整、随机抽取与触发结算。
 * <p>数据(海克斯表 / 击杀表)仍由 {@link Hero} 持有,本类只承载逻辑。
 */
public class HextechSystem {

	/** 所属英雄,所有状态读写均经由它 */
	private final Hero owner;

	public HextechSystem(Hero owner) {
		this.owner = owner;
	}

    public void put1(String s,int 权重,int 获得){
        owner.海克斯表.put(s,100+权重*10+获得);
    }
    public void put1(String s,int 权重){
        owner.海克斯表.put(s,100+权重*10+0);
    }
    public void put2(String s,int 权重,int 获得){
        owner.海克斯表.put(s,200+权重*10+获得);
    }
    public void put2(String s,int 权重){
        owner.海克斯表.put(s,200+权重*10+0);
    }
    public void put3(String s,int 权重,int 获得){
        owner.海克斯表.put(s,300+权重*10+获得);
    }
    public void put3(String s,int 权重){
        owner.海克斯表.put(s,300+权重*10+0);
    }

	public void 海克斯重置(){
		for (海克斯 h : 海克斯.表) {
			if (h.等级 == 1) {
				put1(h.名字, h.权重);
			} else if (h.等级 == 2) {
				put2(h.名字, h.权重);
			} else if (h.等级 == 3) {
				put3(h.名字, h.权重);
			}
		}
	}

    public void 分配海克斯(){

        if(owner.belongings.hasItem(中国国旗.class))
            权重3海克斯("走完红色路线");

        if(owner.belongings.hasItem(CloakOfShadows.class))
            权重3海克斯("升级暗影斗篷");

        if(owner.belongings.hasItem(MagesStaff.class))
            权重3海克斯("升级法师魔杖");

        if(owner.belongings.hasItem(弹弓.class))
            权重3海克斯("升级弹弓");

        if(owner.belongings.hasItem(狂妄皇冠.class))
            权重3海克斯("升级狂妄皇冠");

        if(owner.belongings.hasItem(CapeOfThorns.class))
            权重3海克斯("升级荆棘斗篷");

        if(owner.belongings.hasItem(ChaliceOfBlood.class))
            权重3海克斯("升级蓄血圣杯");

        if(owner.belongings.hasItem(HornOfPlenty.class))
            权重3海克斯("升级丰饶之角");

        if(owner.belongings.hasItem(SandalsOfNature.class))
            权重3海克斯("升级自然之履");

        if(owner.belongings.hasItem(生命蜡烛.class))
            权重3海克斯("升级生命蜡烛");

        if(owner.belongings.hasItem(灵魂焰灯.class))
            权重3海克斯("升级灵魂焰灯");

        if(owner.belongings.hasItem(猩红散华.class))
            权重3海克斯("升级猩红散华");

        if(owner.belongings.hasItem(无影剑.class))
            权重3海克斯("升级无影剑");

        if(owner.belongings.hasItem(变态刀.class))
            权重3海克斯("升级变态刀");

        if(owner.belongings.hasItem(无尽之刃.class))
            权重3海克斯("升级无尽之刃");

        if(owner.belongings.hasItem(饮血之剑.class))
            权重3海克斯("升级饮血之剑");

        if(owner.belongings.hasItem(破败王剑.class))
            权重3海克斯("升级破败王剑");

        if(owner.belongings.hasItem(Waterskin.class))
            权重3海克斯("升级水袋");
        if(owner.belongings.armor1()!=null&&owner.belongings.armor1().专属)
            权重3海克斯("随行圣衣");
        if(owner.belongings.hasItem(九龙拉管.class))
            权重3海克斯("极限剂量");
        if(owner.belongings.hasItem(LiquidMetal.class)){
            权重3海克斯("金验");
            权重3海克斯("吃金液");
            权重3海克斯("圣水");
            权重3海克斯("要射金液了");
        }
        if(owner.belongings.hasItem(ThrowingStone.class)){
            权重3海克斯("升级石头");
            权重3海克斯("冰雹");
            权重3海克斯("圣石");
            权重3海克斯("碎石");
            权重3海克斯("石头剪刀布");
            权重3海克斯("巨石强森");
            权重3海克斯("陨石");
        }

        if(owner.belongings.hasItem(WandOfMagicMissile.class)||
           owner.belongings.hasItem(WandOfBlastWave.class)
        ){
            权重3海克斯("属性:空");
        }
        if(owner.belongings.hasItem(WandOfCorruption.class)||
           owner.belongings.hasItem(WandOfTransfusion.class)
        ){
            权重3海克斯("属性:虚");
        }
        if(owner.belongings.hasItem(WandOfFireblast.class)||
           owner.belongings.hasItem(烈焰法杖.class)
        ){
            权重3海克斯("属性:火");
        }
        if(owner.belongings.hasItem(冰海法杖.class)||
           owner.belongings.hasItem(WandOfFrost.class)
        ){
            权重3海克斯("属性:冰");
        }

        if(owner.belongings.hasItem(WandOfPrismaticLight.class)||
           owner.belongings.hasItem(棱镜法杖.class)
        ){
            权重3海克斯("属性:光");
        }
        if(owner.belongings.hasItem(WandOfDisintegration.class)||
           owner.belongings.hasItem(影织法杖.class)
        ){
            权重3海克斯("属性:暗");
        }
        if(owner.belongings.hasItem(WandOfLivingEarth.class)||
           owner.belongings.hasItem(落石法杖.class)
        ){
            权重3海克斯("属性:地");
        }
        if(owner.belongings.hasItem(心之钢.class)){
            权重3海克斯("钢化你心");
        }
        if(owner.belongings.hasItem(Evan破碎之刃.class)){
            权重3海克斯("我是Evan");
        }
        if(owner.belongings.hasItem(ThrowingStone.class)&&owner.belongings.hasItem(岩砾.class)){
            权重3海克斯("不是老弟你有石粒吗？");
        }
        if(owner.belongings.hasItem(铜钱剑.class)){
            权重3海克斯("道长");
        }
        if(owner.空手()){
            权重3海克斯("认真的一拳");
            权重3海克斯("拳拳叠加");
            权重3海克斯("空手道");
        }

        if(拥有海克斯()>0){
            权重3海克斯("不是哥们我海克斯呢");
        }
        if(
                owner.belongings.hasItem(火焰剑.class)||
                owner.belongings.hasItem(地裂镰.class)||
                owner.belongings.hasItem(寒冰镖.class)||
                owner.belongings.hasItem(闪电双截棍.class)
           ){
            权重3海克斯("黄金忍者");
        }
        if(
                owner.belongings.hasItem(Rapier.class)||
                owner.belongings.hasItem(Katana.class)
           ){
            权重3海克斯("猴子给给");
        }

        if(owner.belongings.hasItem(未来空间器.class)
           ){
            权重3海克斯("真未来空间器");
        }

        if(owner.belongings.hasItem(Bomb.class)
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
        if(owner.heroClass(HeroClass.灵猫))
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
		海克斯 h = 海克斯.查(选择);
		return h == null ? "What?" : h.描述;
	}
    public void 海克斯触发(String 选择){
        羁绊海克斯();
        switch(选择){
            default:
                
                return;
            case "原初海克斯":
                if(owner.lvl==1||owner.lvl==6||owner.lvl==11||owner.lvl==16||owner.lvl==21){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "一拳超人":
                owner.belongings.weapon.collect();
                owner.belongings.weapon=null;

                owner.belongings.secondWep.collect();
                owner.belongings.secondWep=null;
                return;
            case "囤囤鼠神召唤":
                    new 仓鼠之戒().collect();
                return;
            case "飞升":
                if(owner.lvl==Hero.最大等级){
                    new 海克斯秘卷(true).collect();
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "月影神读":
                Buff.affect(owner,月影神读.class,10 );
                return;
            case "不再错过海克斯":

                for(String s:owner.海克斯表.keySet()){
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
                if(owner.lvl!=1)return;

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
                for(String s:owner.海克斯表.keySet()){
                    if(owner.海克斯表.containsKey(s)){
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
                for(Item i: owner.belongings.backpack){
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
                for(Item i: owner.belongings.backpack){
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
                for(int x=1;x<=owner.strength()/15;x++){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "海克斯获取:学习":

                for(int x=1;x<=owner.魔力()/15;x++){
                    new 海克斯秘卷(true).collect();
                }
                return;
            case "贤者之石":
                new 贤者之石().collect();
                return;
            case "至死方休:老婆":
                Buff.affect(owner,老婆保护.class);
                return;
            case "不是哥们我海克斯呢":
                int 数量=0;
                for(String s:owner.海克斯表.keySet()){
                    if(owner.海克斯表.containsKey(s)){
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
                    GameScene.show(new Wnd选择物品(owner,wm1,finalIwm,finalwm1wm));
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
                    GameScene.show(new Wnd选择物品(owner,w1,finalIw,finalI1w));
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
                    GameScene.show(new Wnd选择物品(owner,r1,finalIr,finalI1r));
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
                    GameScene.show(new Wnd选择物品(owner,i1,finalI,finalI1));
                });
                return;
            case "火把之神的馈赠":
                owner.火把神+=4;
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
                    new ScrollOfUpgrade().quantity(owner.lvl).collect();
                return;
            case "全能石":
                    new ScrollOfMetamorphosis().quantity(10).collect();
                return;
            case "我独自升级":
                    new ScrollOfUpgrade().quantity(Math.round(owner.lvl*1.5f)).collect();

                do
                {
                    owner.升级(true);
                }while(owner.lvl<Hero.最大等级);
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
                    Dungeon.level.drop(s,owner.pos).sprite.drop();
                }
                return;
            case "药剂赌狗":
                for(int x=1;x<=45;x++){
                    Item s=Generator.randomUsingDefaults(Generator.Category.POTION);
                    Dungeon.level.drop(s,owner.pos).sprite.drop();
                }
                return;
            case "物品赌狗":
                for(int x=1;x<=60;x++){
                    Item s=Generator.random();
                    Dungeon.level.drop(s,owner.pos).sprite.drop();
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
        if (owner.海克斯表.containsKey(ss)&&!符文(ss)&&!删除(ss)){//没海克斯
            owner.海克斯表.put(ss,百(owner.海克斯表.get(ss))*100+
                            40+0);
        }
    }
    public void 权重3海克斯(String ss){//好刷
        if (owner.海克斯表.containsKey(ss)&&!符文(ss)&&!删除(ss)){//没海克斯
            owner.海克斯表.put(ss,百(owner.海克斯表.get(ss))*100+
                            30+0);
        }
    }
    public void 权重2海克斯(String ss){//普通
        if (owner.海克斯表.containsKey(ss)&&!符文(ss)&&!删除(ss)){//没海克斯
            owner.海克斯表.put(ss,百(owner.海克斯表.get(ss))*100+
                            20+0);
        }
    }
    public void 权重1海克斯(String ss){//伪删除
        if (owner.海克斯表.containsKey(ss)&&!符文(ss)&&!删除(ss)){//没海克斯
            owner.海克斯表.put(ss,百(owner.海克斯表.get(ss))*100+
                            10+0);
        }
    }

    public void 删除海克斯(String ss){//不能刷到

        if (owner.海克斯表.containsKey(ss)){
            Notes.remove(Notes.findCustomRecord(ss));
            owner.海克斯表.put(ss,百(owner.海克斯表.get(ss))*100+00+0);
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

        if (owner.海克斯表.containsKey(ss)&&!符文(ss)){//没海克斯
            owner.海克斯表.put(ss,百(owner.海克斯表.get(ss))*100+00+1);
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


            int 目标等级=1;
            float 概率=owner.幸运值();

            if(符文("太有用了"))
                概率*=4f;
            if(符文("豪赌"))
                概率/=4f;
            
            if(算法.概率学(60/概率)){
                目标等级=1;
            }else if(算法.概率学(30*概率)){
                目标等级=2;
            }else if(算法.概率学(10*概率)){
                目标等级=3;
            }

            if(符文("升级海克斯"))
                目标等级=Math.min(++目标等级,3);


            if(随机等级!=-1)目标等级=随机等级;
            //endregion

         ArrayList<String> 随机表 = new ArrayList<>();

            if(符文("只要1级海克斯")){
                for(String s: owner.海克斯表.keySet()){
                    if(海克斯权重(s)>=3)
                        随机表.add(s);
                    else if(海克斯级(s)==1)
                        随机表.add(s);
                }
            }else if(符文("标局")){
                for(String s: owner.海克斯表.keySet()){
                    if(海克斯权重(s)>=3)
                        随机表.add(s);
                    else if(海克斯级(s)!=1)
                        随机表.add(s);
                }
            }else{
                for(String s: owner.海克斯表.keySet()){

                    if(海克斯权重(s)>=3)
                        随机表.add(s);
                    else {
                        if(目标等级==1&&海克斯级(s)==1){
                            随机表.add(s);
                        }
                        if(目标等级==2&&海克斯级(s)==2){
                            随机表.add(s);
                        }
                        if(目标等级==3&&海克斯级(s)==3){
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
        if(owner.subClass(HeroSubClass.NONE)&&随到.equals("回归基本功"))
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
        if(owner.海克斯表.containsKey(sl))return 百(owner.海克斯表.get(sl));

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
        if(owner.海克斯表.containsKey(sl)){
            return 十(owner.海克斯表.get(sl));
        }
        return 0;
    }

    public int 拥有海克斯(){

        int 海克斯数量=0;
        for(String s:owner.海克斯表.keySet()){
            if(符文(s))海克斯数量++;
        }
        return 海克斯数量;
    }

    public boolean 符文(String sn){
        if(sn.equals(""))return false;

        if(owner.海克斯表.containsKey(sn))
        return 个(owner.海克斯表.get(sn))==1;

        return false;
    }
    public boolean 删除(String sn){
        if(sn.equals(""))return false;

        if(owner.海克斯表.containsKey(sn))
        return 十(owner.海克斯表.get(sn))==0;

        return false;
    }
    public boolean 伪删除(String sn){
        if(sn.equals(""))return false;

        if(owner.海克斯表.containsKey(sn))
        return 十(owner.海克斯表.get(sn))==1;

        return false;
    }
    public boolean 权重2(String sn){
        if(sn.equals(""))return false;

        if(owner.海克斯表.containsKey(sn))
        return 十(owner.海克斯表.get(sn))==2;

        return false;
    }
    public boolean 权重3(String sn){
        if(sn.equals(""))return false;

        if(owner.海克斯表.containsKey(sn))
        return 十(owner.海克斯表.get(sn))==3;

        return false;
    }
    public boolean 权重4(String sn){
        if(sn.equals(""))return false;

        if(owner.海克斯表.containsKey(sn))
        return 十(owner.海克斯表.get(sn))==4;

        return false;
    }
}
