

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径50子弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 沙鹰 extends 枪械{
	
	{
		maximage = ItemSpriteSheet.maxitem.沙鹰;
		tier = 2;

		枪伤=3.25f;
		射速=2.7f;
		精度=0.65f;
		穿甲=0.6f;
		子弹=new 口径50子弹();
		maximage2 = ItemSpriteSheet.maxitem.口径50子弹;
		换弹声音 = Assets.Sounds.沙鹰换弹;
		hitSound2 = Assets.Sounds.沙鹰;
	}

	@Override
	public float 伤害(){
		return super.伤害()*阶2伤害;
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
