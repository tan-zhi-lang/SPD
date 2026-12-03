

package com.shatteredpixel.shatteredpixeldungeon;

public class 系统挂来{

	//常量=判定表下标(1~N)；MASKS 即常量表，存储为 boolean 表（见 SPDSettings/Dungeon）
	public static final int 海克斯乱斗=1;
	public static final int 钢门联盟=2;
	public static final int 透视眼=3;
	public static final int 无限资源=4;
	public static final int 英精英雄=5;
	public static final int 重生怪物=6;
	public static final int 种族天赋=7;
	public static final int 怪物猎场 =8;
	public static final int 拼多多系统 =9;
	public static final int 挨打就变强 =10;
	public static final int MAX_CHALS           = 10;

	public static final String[] NAME_IDS={
			"海克斯乱斗",
			"钢门联盟",
			"透视眼",
			"无限资源",
			"英精英雄",
			   "重生怪物",
			   "种族天赋",
			   "怪物猎场",
			   "拼多多系统",
			   "挨打就变强",
	};

	public static final int[] MASKS={
			海克斯乱斗,
			钢门联盟,
			透视眼,
			无限资源,
			英精英雄,
			重生怪物,
			种族天赋,
			怪物猎场,
			拼多多系统,
			挨打就变强,

	};

	//数 Dungeon 判定表里开了几个
	public static int 使用(){
		int chCount=0;
		for(int idx: MASKS){
			if(Dungeon.系统挂来表[idx]){
				chCount++;
			}
		}
		return chCount;
	}

	//数任意 boolean 表里开了几个
	public static int 使用(boolean[] 表){
		int chCount=0;
		for(int idx: MASKS){
			if(表[idx]){
				chCount++;
			}
		}
		return chCount;
	}


}
