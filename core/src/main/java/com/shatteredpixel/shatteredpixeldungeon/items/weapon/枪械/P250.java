

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径2子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class P250 extends 枪械{
	
	{
		image = ItemSpriteSheet.P250;
		
		tier = 1;
		枪伤= 2.25f;
		射速=4.35f;
		精度=0.6f;
		穿甲=0.6f;
		子弹=new 口径2子弹();
		image2 = ItemSpriteSheet.口径2子弹;
		hitSound2 = Assets.Sounds.P250;
	}
	@Override
	public int initialCharges() {
		return 7;
	}
	@Override
	public float 换弹回合() {
		return 2;
	}
}
