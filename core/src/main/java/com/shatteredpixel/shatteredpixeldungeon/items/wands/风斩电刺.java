

package com.shatteredpixel.shatteredpixeldungeon.items.wands;

import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 风斩电刺 extends 技能 {
	{
		image=ItemSpriteSheet.WEAPON_HOLDER;
	}

	@Override
	public int initialCharges() {
		return 2;
	}
	@Override
	public int chargesPerCast() {
		return 2;
	}
}
