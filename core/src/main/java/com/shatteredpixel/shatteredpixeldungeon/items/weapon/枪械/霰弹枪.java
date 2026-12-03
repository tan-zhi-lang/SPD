

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径12号子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 霰弹枪 extends 枪械{
	
	{
		maximage = ItemSpriteSheet.maxitem.霰弹枪;
		横条右上角=true;
		tier = 4;

		枪伤=1f;
		精度=0.31f;
		射速=1;
		发射次数=9;

		穿甲=0.6f;
		霰弹效果=true;
		子弹=new 口径12号子弹();
		换弹声音 = Assets.Sounds.霰弹枪换弹;
		maximage2 = ItemSpriteSheet.maxitem.口径12号子弹;
		hitSound2 = Assets.Sounds.霰弹枪;
	}
	@Override
	public float 伤害(){
		return super.伤害()*阶4伤害;
	}
	@Override
	public int initialCharges() {
		return 7;
	}


}
