

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径9子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class UZI extends 枪械{
	
	{
		image = ItemSpriteSheet.UZI;
		tier = 1;
		枪伤= 1.25f;
		射速=7.75f;
		精度=0.65f;
		穿甲=0.6f;
		三连发切换=true;
		子弹=new 口径9子弹();
		换弹声音 = Assets.Sounds.UZI换弹;
		image2 = ItemSpriteSheet.口径9子弹;
		hitSound2 = Assets.Sounds.UZI;
	}
	@Override
	public int initialCharges() {
		return 20;
	}
}
