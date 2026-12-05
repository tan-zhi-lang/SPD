package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;

/**
 * 金手指「拼多多系统」：英雄受到的任何伤害砍 90%。
 * <p>挂在 {@code Char.damage} 的末尾结算点上，所以近战、法术、爆炸、中毒、
 * 流血这些走 damage 的伤害全都算，而且只对英雄生效。
 */
public final class 拼多多系统 {

	/** 实际吃到的伤害比例：砍掉 90% */
	private static final float 受伤系数 = 0.1f;

	public static boolean 开启() {
		return 金手指.开启( 金手指.拼多多系统 );
	}

	/** 伤害减免；至少留 1 点，避免高倍减伤变成完全免伤 */
	public static int 减伤( Char 角色, int 伤害 ) {
		if (伤害 <= 0 || 角色 == null || 角色 != Dungeon.hero || !开启()) return 伤害;
		return Math.max( 1, Math.round( 伤害 * 受伤系数 ) );
	}

	private 拼多多系统() {
	}
}
