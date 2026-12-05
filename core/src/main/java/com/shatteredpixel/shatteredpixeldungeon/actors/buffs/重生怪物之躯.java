package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.重生怪物;
import com.watabou.utils.Bundle;

/**
 * 「重生怪物」的载体：记录英雄变成了哪种生物，随存档保存。
 * 特性本身按生物名在 {@link 重生怪物} 里取值。
 */
public class 重生怪物之躯 extends Buff {

	{
		type = buffType.POSITIVE;
		announced = true;
	}

	/** 变成的生物名，空串表示还没变成 */
	public String 种类 = "";

	/** 上一步是不是水平移动，只给螃蟹的移速用，不入档 */
	public boolean 水平移动 = false;

	public void 变( String 生物 ) {
		种类 = 生物;
	}

	@Override
	public String name() {
		return 种类.isEmpty() ? "重生怪物" : 种类;
	}

	@Override
	public String desc() {
		switch (种类) {
			case 重生怪物.白化老鼠:
				return "攻击1/3几率施加100%伤害的流血。";
			case 重生怪物.下水道巨蛇:
				return "闪避x5。";
			case 重生怪物.下水道螃蟹:
				return "移速初始1倍，且水平移动速度x3倍。";
			case 重生怪物.史莱姆:
				return "获得史莱姆的减伤机制。";
			case 重生怪物.吸血蝙蝠:
				return "+40%吸血。";
			case 重生怪物.矮人武僧:
				return "+75%攻速。";
			default:
				return "随机变成另一种生物。";
		}
	}

	private static final String 种类键 = "种类";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( 种类键, 种类 );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		种类 = bundle.getString( 种类键 );
	}
}
