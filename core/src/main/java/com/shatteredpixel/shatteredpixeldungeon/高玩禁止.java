

package com.shatteredpixel.shatteredpixeldungeon;

public class 高玩禁止{

	//常量=判定表下标(1~N)；MASKS 即常量表，存储为 boolean 表（见 SPDSettings/Dungeon）
	public static final int 潜力药剂禁止= 1;
	public static final int 升级卷轴禁止= 2;
	public static final int 天狗面具禁止= 3;
	public static final int 火把禁止= 4;
	public static final int 防具禁止= 5;
	public static final int 神器禁止= 6;
	public static final int 戒指禁止= 7;
	public static final int 法杖禁止= 8;
	public static final int 食物禁止= 9;
	public static final int MAX_CHALS           = 9;

	public static final String[] NAME_IDS = {
			"潜力药剂禁止",
			"升级卷轴禁止",
			"天狗面具禁止",
			"火把禁止",
			"防具禁止",
			"神器禁止",
			"戒指禁止",
			"法杖禁止",
			"食物禁止",
	};

	public static final int[] MASKS = {
			潜力药剂禁止,
			升级卷轴禁止,
			天狗面具禁止,
			火把禁止,
			防具禁止,
			神器禁止,
			戒指禁止,
			法杖禁止,
			食物禁止,
	};

	//数 Dungeon 判定表里开了几个
	public static int 使用(){
		int chCount = 0;
		for (int idx : MASKS){
			if (Dungeon.高玩禁止表[idx]) chCount++;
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
