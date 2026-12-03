

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.炮弹;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 火炮 extends 枪械{
	
	{
		maximage = ItemSpriteSheet.maxitem.火炮;
		横条右上角=true;
		范围=2;
		tier = 5;

		枪伤=10f;
		射速=1;
		精度=0.4f;
		爆炸效果=true;
		子弹=new 炮弹();
		image2 = ItemSpriteSheet.炮弹;
		换弹声音 = Assets.Sounds.火炮换弹;
		hitSound2 = Assets.Sounds.火炮;
	}
	@Override
	public float 伤害(){
		return super.伤害()*阶5伤害;
	}
	@Override
	public int initialCharges() {
		return 1;
	}

	@Override
	public float 换弹回合() {
		return 1;
	}

}
