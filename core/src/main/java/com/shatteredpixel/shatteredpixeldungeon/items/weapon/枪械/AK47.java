

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径762子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class AK47 extends 枪械{
	
	{
		maximage = ItemSpriteSheet.maxitem.AK47;
		横条右上角=true;
		tier = 3;
		枪伤=3.85f;
		射速=5.75f;
		精度=0.85f;
		穿甲=0.885f;
		子弹=new 口径762子弹();
		换弹声音 = Assets.Sounds.AK47换弹;
		maximage2 = ItemSpriteSheet.maxitem.口径762子弹;
		hitSound2 = Assets.Sounds.AK47;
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
