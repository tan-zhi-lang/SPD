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
			怪物猎场,
			拼多多系统,
			挨打就变强,
	};

	public static final String[] 名称表 = {
			"海克斯乱斗",
			"钢门联盟",
			"透视眼",
			"无限资源",
			"英精英雄",
			"重生怪物",
			"无限回档",
			"怪物猎场",
			"拼多多系统",
			"挨打就变强",
	};

	public static final String[] 描述表 = {
			"开局获得1个海克斯移除器，在抵达1/6/11/16/21地牢层数时，随机获得1个海克斯秘卷(可刷新一次)。\n"
					+ "使用随机海克斯，10%3级，30%2级，60%1级。",
			"开局获得心之钢神器，无需装备也能充能使用。\n\n充能速度x3，每个目标冷却/3。",
			"获得64格透视。",
			"消耗品物品数量不是0或1，且经过改变时，则该物品数量+2。",
			"英精英雄有9种：\n"
					+ "嗜血(红)：暴击率+30%，吸血+10%\n"
					+ "噩梦(黑)：攻击+35%，攻速+50%\n"
					+ "冰寒(青)：攻击+25%，且攻击15%概率冻结1.5回合，免疫冻僵和冻结\n"
					+ "烈焰(橙)：攻击伤害+25%，攻击带有火毒效果\n"
					+ "索敌(紫)：攻击伤害+25%，近战范围+3\n"
					+ "元法(绿)：最大生命x2，100%元素抗性\n"
					+ "巨型(蓝)：最大生命x4，近战范围+1，进入门与过道花费回合x2\n"
					+ "天佑(黄)：最大命中与闪避x4\n"
					+ "成长(白)：最大命中和闪避、攻击和最大生命值+20%，且每回合会再增长1%/4/8",
			"随机变成另一种生物。\n\n"
					+ "白化老鼠，攻击1/3几率施加100%伤害的流血。\n\n"
					+ "下水道巨蛇，闪避x5。\n\n"
					+ "下水道螃蟹，移速初始1倍，且水平移动速度x3倍。\n\n"
					+ "史莱姆，获得史莱姆的减伤机制。\n\n"
					+ "吸血蝙蝠，+40%吸血。\n\n"
					+ "矮人武僧，+75%攻速。",
			"每次完全死亡可以回到150回合之前。",
			"累计击杀25个敌人获得1个属性锻造器。\n\n"
					+ "属性锻造器可以随机三选一永久+属性。\n"
					+ "(最大命中、最大闪避、攻速、移速、力量、法强、生命、最大攻击、最大防御、最大魔抗、暴击率、暴击伤害、全能吸血、治疗护盾、穿甲、护甲穿透、法穿、法术穿透)。",
			"受到的任何伤害-99%。",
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
