

package com.shatteredpixel.shatteredpixeldungeon.items.wands;

import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 果决攻击 extends 技能 {
	{
		image=ItemSpriteSheet.WEAPON_HOLDER;
	}

	@Override
	public int initialCharges() {
		return 3;
	}
	@Override
	public int chargesPerCast() {
		return 3;
	}
}
