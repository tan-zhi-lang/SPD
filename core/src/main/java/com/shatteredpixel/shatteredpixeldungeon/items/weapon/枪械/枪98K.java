

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径300子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 枪98K extends 枪械{
	
	{
		maximage = ItemSpriteSheet.maxitem.枪98K;
		横条右上角=true;
		范围=2;
		tier = 4;
		枪伤=8;
		穿甲=1;
		子弹=new 口径300子弹();
		射速=0.5f;
		换弹声音 = Assets.Sounds.枪98K换弹;
		maximage2 = ItemSpriteSheet.maxitem.口径300子弹;
		hitSound2 = Assets.Sounds.枪98K;
	}
	@Override
	public float 伤害(){
		return super.伤害()*阶4伤害;
	}


	@Override
	public int initialCharges() {
		return 5;
	}

	@Override
	public float 换弹回合() {
		return 1;
	}
}
