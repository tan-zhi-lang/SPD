

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径45子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 左轮 extends 枪械{
	
	{
		image = ItemSpriteSheet.左轮;
		tier = 1;

		射速=2.5f;
		枪伤= 2.35f;
		精度=0.65f;
		穿甲=0.6f;
		子弹=new 口径45子弹();
		image2 = ItemSpriteSheet.口径45子弹;
		换弹声音 = Assets.Sounds.左轮换弹;
		hitSound2 = Assets.Sounds.左轮;
	}

	@Override
	public int initialCharges() {
		return 6;
	}
}
