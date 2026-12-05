package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;

/**
 * 金手指「透视眼」：英雄获得 64 格透视。
 * <p>两件事叠加实现：视野半径直接给到 64（ShadowCaster 的上限也是 64），
 * 并且墙、门、草丛这类遮挡全部失效，所以能隔着墙看到整层。
 * <p>只对英雄生效，怪物视野不受影响。
 */
public final class 透视眼 {

	/** 透视半径 */
	private static final int 格数 = 64;

	public static boolean 开启() {
		return 金手指.开启( 金手指.透视眼 );
	}

	/** 是不是开着透视眼的英雄 */
	private static boolean 生效( Char 角色 ) {
		return 开启() && 角色 != null && 角色 == Dungeon.hero;
	}

	/** 视野半径：开着透视眼时给 64 格 */
	public static int 视野( Char 角色 ) {
		if (角色 == null) return 0;
		return 生效( 角色 ) ? 格数 : 角色.视野范围();
	}

	/** 视线遮挡：开着透视眼时谁都不挡；其余角色原样返回 */
	public static boolean[] 遮挡( Char 角色, boolean[] 原遮挡 ) {
		if (!生效( 角色 )) return 原遮挡;
		return new boolean[原遮挡.length];
	}

	private 透视眼() {
	}
}
