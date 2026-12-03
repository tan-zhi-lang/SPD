

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径58子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class QBZ95 extends 枪械{
	
	{
		maximage = ItemSpriteSheet.maxitem.QBZ95;
		横条右上角=true;
		三连发切换=true;
		tier = 3;
		枪伤=3.35f;
		射速=6.5f;
		精度=0.82f;
		穿甲=0.83f;
		子弹=new 口径58子弹();
		换弹声音 = Assets.Sounds.QBZ95换弹;
		maximage2 = ItemSpriteSheet.maxitem.口径58子弹;
		hitSound2 = Assets.Sounds.QBZ95;
	}
	@Override
	public float 伤害(){
		return super.伤害()*阶3伤害;
	}
	@Override
	public int initialCharges() {
		return 30;
	}
}
