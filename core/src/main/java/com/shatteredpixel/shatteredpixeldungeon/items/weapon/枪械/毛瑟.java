

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径762子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 毛瑟 extends 枪械{

	{
		maximage = ItemSpriteSheet.maxitem.毛瑟;
		tier = 2;

		枪伤=2.5f;
		射速=4;
		精度=0.6f;
		穿甲=0.6f;
		三连发切换=true;
		子弹=new 口径762子弹();
		maximage2 = ItemSpriteSheet.maxitem.口径50子弹;
		换弹声音 = Assets.Sounds.毛瑟换弹;
		hitSound2 = Assets.Sounds.毛瑟;
	}

	@Override
	public float 伤害(){
		return super.伤害()*阶2伤害;
	}
	@Override
	public int initialCharges() {
		return 20;
	}
}
