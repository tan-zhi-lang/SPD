package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.Food;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.Spell;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.Runestone;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;

/**
 * 金手指「无限资源」：消耗品用掉后不会被消耗。
 * <p>所有「用掉一个」的流程都走 {@code Item.detach}，所以只在那里拦一次：
 * 受保护的物品留在背包里不动，交给调用方一份等价复制品去消耗。
 * <p>丢弃、出售、炼金投料走的是 {@code detachAll}，不受影响。
 */
public final class 无限物品 {

	public static boolean 开启() {
		return 金手指.开启( 金手指.无限资源 );
	}

	/** 用掉也不该消失的物品：药水、卷轴、食物、种子、符文、炸弹、法术 */
	public static boolean 受保护( Item 物品 ) {
		if (物品 == null || !开启()) return false;
		return 物品 instanceof Potion
				|| 物品 instanceof Scroll
				|| 物品 instanceof Food
				|| 物品 instanceof Plant.Seed
				|| 物品 instanceof Runestone
				|| 物品 instanceof Bomb
				|| 物品 instanceof Spell;
	}

	/** 给使用流程一份等价复制品；复制失败时退回原件 */
	public static Item 复制( Item 物品 ) {
		Item 复制 = 物品.duplicate();
		return 复制 != null ? 复制 : 物品;
	}

	private 无限物品() {
	}
}
