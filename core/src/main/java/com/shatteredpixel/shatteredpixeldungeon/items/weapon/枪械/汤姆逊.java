

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径50子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 汤姆逊 extends 枪械{

	{
		maximage = ItemSpriteSheet.maxitem.汤姆逊;
		tier = 2;
		枪伤=2f;
		射速=9f;
		精度=0.58f;
		穿甲=0.6f;
		三连发切换=true;
		子弹=new 口径50子弹();
		换弹声音 = Assets.Sounds.汤姆逊换弹;
		image2 = ItemSpriteSheet.口径9子弹;
		hitSound2 = Assets.Sounds.汤姆逊;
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
