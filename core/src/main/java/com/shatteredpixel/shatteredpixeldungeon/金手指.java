package com.shatteredpixel.shatteredpixeldungeon;

/**
 * 金手指：一组「给英雄开挂」的独立开关，和官方 Challenges 并列但分开存放。
 * <p>状态是一个位掩码，存在 {@link Dungeon#金手指} 里，存档随游戏一起落盘。
 * <p>框架阶段：只做开关的存取、计数与说明文案；每一条的具体效果按条目逐条回补。
 */
public class 金手指 {

	public static final String 标题 = "金手指";

	//位掩码，和 Challenges 一样每个开关占一位
	public static final int 海克斯乱斗	= 1;
	public static final int 钢门联盟	= 2;
	public static final int 透视眼		= 4;
	public static final int 无限资源	= 8;
	public static final int 英精英雄	= 16;
	public static final int 重生怪物	= 32;
	public static final int 无限回档	= 64;
	public static final int 怪物猎场	= 128;
	public static final int 拼多多系统	= 256;
	public static final int 挨打就变强	= 512;

	public static final int 全部开启值	= 1023;
	public static final int 开关数		= 10;

	public static final int[] 掩码表 = {
			海克斯乱斗,
			钢门联盟,
			透视眼,
			无限资源,
			英精英雄,
			重生怪物,
			无限回档,
			拼多多系统,
			挨打就变强,
	};

	public static final String[] 名称表 = {
			"海克斯乱斗",
			"钢门联盟",
			"透视眼",//
			"无限资源",//
			"英精英雄",//
			"重生怪物",//
			"无限回档",//
			"拼多多系统",//
			"挨打就变强",
	};

	public static final String[] 描述表 = {
			"开局获得1个海克斯移除器，在抵达1/6/11/16/21地牢层数时，随机获得1个海克斯秘卷(可刷新一次)。\n"
					+ "使用随机海克斯，10%3级，30%2级，60%1级。",
			"开局获得心之钢神器，无需装备也能充能使用。\n\n充能速度x3，每个目标冷却/3。",
			"获得64格透视。",
			"无限物品，不会被消耗。",
			"英精英雄有6种：\n"
					+ "烈焰精英：造成25%额外近战伤害，会点燃攻击目标，免疫火焰，且会在死亡时引燃周遭。不过，它们的火焰无法向水上蔓延。\n"
					+ "索敌精英：拥有25%额外近战伤害，且拥有额外的3格近战攻击距离。\n"
					+ "敌法精英：拥有50%的伤害减免，且完全免疫所有魔法效果。\n"
					+ "巨型精英：拥有75%的伤害减免与额外的一格近战攻击距离，但无法进入狭窄的空间。\n"
					+ "天佑精英：拥有4倍精准与闪避。\n"
					+ "成长精英：可额外获得稳定增长的精准、闪避、物理伤害与伤害减免。",
			"随机变成另一种生物。\n\n"
					+ "白化老鼠，攻击1/3几率施加100%伤害的流血。\n\n"
					+ "下水道巨蛇，闪避x5。\n\n"
					+ "下水道螃蟹，移速初始1倍，且水平移动速度x3倍。\n\n"
					+ "史莱姆，获得史莱姆的减伤机制。\n\n"
					+ "吸血蝙蝠，+40%吸血。\n\n"
					+ "矮人武僧，+75%攻速。",
			"每次完全死亡可以回到150回合之前。",
			"受到的任何伤害-90%。",
			"受到伤害时按伤害量提升法强（每20点伤害+0.1法强）。",
	};

	/** 单个开关是否开启 */
	public static boolean 开启( int mask ) {
		if (mask == 0) return false;
		return (Dungeon.金手指 & mask) != 0;
	}

	/** 当前这一局开了几个 */
	public static int 数量() {
		return 数量( Dungeon.金手指 );
	}

	/** 指定位掩码里开了几个 */
	public static int 数量( int mask ) {
		int 数 = 0;
		for (int 掩码 : 掩码表) {
			if ((mask & 掩码) != 0) 数++;
		}
		return 数;
	}

	private 金手指() {
	}
}
