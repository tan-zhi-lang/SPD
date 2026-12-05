package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.TengusMask;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.missiles.MissileWeapon;

import java.util.ArrayList;

/**
 * 禁挑各开关的实际效果：被禁物品出现时换成随机物品。
 * <p>两个入口共用同一套判定：物品落到地牢时（{@code Level.drop}）、物品进背包时（{@code Item.collect}）。
 * <p>生成侧物品与玩家初始物品最终都会经由这两个入口出现，所以不按物品来源逐个打点。
 * <p>替换会保留原物品的等级与数量。
 */
public final class 禁挑效果 {

	//替换时最多重掷几次，避免开关开满后死循环
	private static final int 最多重掷次数 = 50;

	/** 该物品是否被某个开关禁用 */
	public static boolean 被禁( Item 物品 ) {
		if (物品 == null) return false;
		if (禁挑.开启( 禁挑.力量药剂禁止 ) && 物品 instanceof PotionOfStrength) return true;
		if (禁挑.开启( 禁挑.升级卷轴禁止 ) && 物品 instanceof ScrollOfUpgrade) return true;
		if (禁挑.开启( 禁挑.天狗面具禁止 ) && 物品 instanceof TengusMask) return true;
		if (禁挑.开启( 禁挑.火把禁止 ) && 物品 instanceof Torch) return true;
		if (禁挑.开启( 禁挑.防具禁止 ) && 物品 instanceof Armor) return true;
		if (禁挑.开启( 禁挑.神器禁止 ) && 物品 instanceof Artifact) return true;
		if (禁挑.开启( 禁挑.戒指禁止 ) && 物品 instanceof Ring) return true;
		if (禁挑.开启( 禁挑.法杖禁止 ) && 物品 instanceof Wand) return true;
		if (禁挑.开启( 禁挑.投掷禁止 ) && 物品 instanceof MissileWeapon) return true;
		return false;
	}

	/**
	 * 被禁就返回随机物品，否则原样返回（同一个实例）。
	 * 替换时保留原物品的等级与数量。
	 */
	public static Item 生成( Item 物品 ) {
		if (!被禁( 物品 )) return 物品;

		Item 新物 = 随机物品();
		if (新物 == null) return 物品;
		if (物品.isUpgradable()) {
			新物.level( 物品.level() );
		}
		if (新物.stackable) {
			新物.quantity( 物品.quantity() );
		}
		return 新物;
	}

	/**
	 * 开局收尾：初始防具、初始神器这类不经过背包的装备位也要换成随机物品，
	 * 并清掉指向已换掉物品的快捷栏。
	 */
	public static void 清理初始物品( Hero 英雄 ) {

		Belongings 随身 = 英雄.belongings;

		Item 武器 = 随身.weapon;
		Item 备用武器 = 随身.secondWep;
		Item 防具 = 随身.armor;
		Item 神器 = 随身.artifact;
		Item 饰品 = 随身.misc;

		if (被禁( 武器 )) {
			随身.weapon = null;
			补发( 武器, 随身 );
		}
		if (被禁( 备用武器 )) {
			随身.secondWep = null;
			补发( 备用武器, 随身 );
		}
		if (被禁( 防具 )) {
			随身.armor = null;
			补发( 防具, 随身 );
		}
		if (被禁( 神器 )) {
			随身.artifact = null;
			补发( 神器, 随身 );
		}
		if (被禁( 饰品 )) {
			随身.misc = null;
			补发( 饰品, 随身 );
		}

		for (Item 物品 : new ArrayList<>( 随身.backpack.items )) {
			if (被禁( 物品 )) {
				Item 新物 = 生成( 物品 );
				物品.detachAll( 随身.backpack );
				if (新物 != 物品) 新物.collect( 随身.backpack );
			}
		}

		//快捷栏里还指着已经被换掉的物品就清空，避免留下点不动的空槽
		for (int i = 0; i < QuickSlot.SIZE; i++) {
			Item 槽位物品 = Dungeon.quickslot.getItem( i );
			if (槽位物品 != null && 槽位物品.quantity() > 0 && !随身.contains( 槽位物品 )) {
				Dungeon.quickslot.clearSlot( i );
			}
		}
	}

	/** 把槽位上的被禁装备换成随机物品放进背包 */
	private static void 补发( Item 原物, Belongings 随身 ) {
		Item 新物 = 生成( 原物 );
		if (新物 != 原物) 新物.collect( 随身.backpack );
	}

	/** 随机一个不在禁用范围内的物品；连续命中禁用时退回食物 */
	private static Item 随机物品() {
		for (int i = 0; i < 最多重掷次数; i++) {
			Item 候选 = Generator.random();
			if (!被禁( 候选 )) {
				return 候选;
			}
		}
		return Generator.random( Generator.Category.FOOD );
	}

	private 禁挑效果() {
	}
}
