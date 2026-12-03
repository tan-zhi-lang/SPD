

package com.shatteredpixel.shatteredpixeldungeon;

public class 简易轻松{

	//常量=判定表下标(1~N)；MASKS 即常量表，存储为 boolean 表（见 SPDSettings/Dungeon）
	public static final int 大背包= 1;
	public static final int 点石成金				= 2;
	public static final int 击杀掉升级= 3;
	public static final int 直接平推= 4;
	public static final int 击杀掉落= 5;
	public static final int 都找不到我= 6;
	public static final int 欧皇附体= 7;
	public static final int 健康饥饿= 8;
	public static final int 全知冒险家 	= 9;
	public static final int MAX_CHALS           = 9;

	public static final String[] NAME_IDS = {
			"大背包",
			"点石成金",
			"击杀掉升级",
			"直接平推",
			"击杀掉落",
			"都找不到我",
			"欧皇附体",
			"健康饥饿",
			"全知冒险家",
	};

	public static final int[] MASKS = {大背包,
			点石成金,
			击杀掉升级,
			直接平推,
			击杀掉落,
			都找不到我,
			欧皇附体,
			健康饥饿,
			全知冒险家,
	};

	//数 Dungeon 判定表里开了几个
	public static int 使用(){
		int chCount = 0;
		for (int idx : MASKS){
			if (Dungeon.简易轻松表[idx]) chCount++;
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
