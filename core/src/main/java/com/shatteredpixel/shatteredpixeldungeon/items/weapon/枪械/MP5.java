

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径9子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class MP5 extends 枪械{
	
	{
		maximage = ItemSpriteSheet.maxitem.MP5;
		横条右上角=true;
		三连发切换=true;
		tier = 1;
		枪伤= 1.25f;
		射速=7.25f;
		精度=0.65f;
		穿甲=0.6f;
		换弹声音 = Assets.Sounds.MP5;
		子弹=new 口径9子弹();
		image2 = ItemSpriteSheet.口径9子弹;
		hitSound2 = Assets.Sounds.MP5;
	}
	@Override
	public int initialCharges() {
		return 30;
	}
}
