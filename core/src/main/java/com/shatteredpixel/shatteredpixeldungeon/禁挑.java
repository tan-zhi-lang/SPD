package com.shatteredpixel.shatteredpixeldungeon;

/**
 * 禁挑：一组「禁用指定资源」的独立难度开关，和官方 Challenges 并列但分开存放。
 * <p>状态是一个位掩码，存在 {@link Dungeon#禁挑} 里，存档随游戏一起落盘。
 * <p>框架阶段：只做开关的存取、计数与说明文案；每一条的具体禁用效果按条目逐条回补。
 */
public class 禁挑 {

	public static final String 标题 = "禁挑";

	//位掩码，和 Challenges 一样每个开关占一位
	public static final int 力量药剂禁止 = 1;
	public static final int 升级卷轴禁止	= 2;
	public static final int 天狗面具禁止	= 4;
	public static final int 火把禁止		= 8;
	public static final int 防具禁止		= 16;
	public static final int 神器禁止		= 32;
	public static final int 戒指禁止		= 64;
	public static final int 法杖禁止		= 128;
	public static final int 投掷禁止		= 256;

	public static final int 全部开启值	= 511;
	public static final int 开关数		= 9;

	public static final int[] 掩码表 = {
			力量药剂禁止,
			升级卷轴禁止,
			天狗面具禁止,
			火把禁止,
			防具禁止,
			神器禁止,
			戒指禁止,
			法杖禁止,
			投掷禁止,
	};

	public static final String[] 名称表 = {
			"力量药剂禁止",
			"升级卷轴禁止",
			"天狗面具禁止",
			"火把禁止",
			"防具禁止",
			"神器禁止",
			"戒指禁止",
			"法杖禁止",
			"投掷禁止",
	};

	public static final String[] 描述表 = {
			"力量药剂生成随机物品。",
			"升级卷轴生成随机物品。",
			"天狗面具生成随机物品。",
			"火把生成随机物品。",
			"防具生成随机物品。",
			"神器生成随机物品。",
			"戒指生成随机物品。",
			"法杖生成随机物品。",
			"投掷武器生成随机物品。",
	};

	/** 单个开关是否开启 */
	public static boolean 开启( int mask ) {
		if (mask == 0) return false;
		return (Dungeon.禁挑 & mask) != 0;
	}

	/** 当前这一局开了几个 */
	public static int 数量() {
		return 数量( Dungeon.禁挑 );
	}

	/** 指定位掩码里开了几个 */
	public static int 数量( int mask ) {
		int 数 = 0;
		for (int 掩码 : 掩码表) {
			if ((mask & 掩码) != 0) 数++;
		}
		return 数;
	}

	private 禁挑() {
	}
}
