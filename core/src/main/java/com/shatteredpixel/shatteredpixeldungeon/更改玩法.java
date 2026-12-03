

package com.shatteredpixel.shatteredpixeldungeon;

public class 更改玩法{

	//常量=判定表下标(1~N)；MASKS 即常量表，存储为 boolean 表（见 SPDSettings/Dungeon）
	public static final int 简单模式				= 1;
	public static final int 鬼怨地牢= 2;
public static final int 英雄联盟				= 3;
	public static final int 循环周目				= 4;
	public static final int 规则怪谈= 5;
	public static final int 生化模式= 6;
	public static final int 塔防地牢		    = 7;
		public static final int 枪支弹药 	= 8;
		public static final int 即时策略 	= 10;
	public static final int MAX_CHALS           = 10;

	public static final String[] NAME_IDS = {
			"简单模式",
			"鬼怨地牢",
			"英雄联盟",
			"循环周目",
			"规则怪谈",
			"生化模式",
			"塔防地牢",
			"枪支弹药",
			"即时策略",
	};

	public static final int[] MASKS = {
			简单模式,
			鬼怨地牢,
			英雄联盟,
			循环周目,
			规则怪谈,
			生化模式,
			塔防地牢,
			枪支弹药,
			即时策略,
	};

	//数 Dungeon 判定表里开了几个
	public static int 使用(){
		int chCount = 0;
		for (int idx : MASKS){
			if (Dungeon.更改玩法表[idx]) chCount++;
		}
		return chCount;
	}

	//数任意 boolean 表里开了几个
	public static int 使用(boolean[] 表){
		int chCount = 0;
		for (int idx : MASKS){
			if (表[idx]) chCount++;
		}
		return chCount;
	}

}
