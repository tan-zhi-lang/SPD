

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.箭矢;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 短弓 extends 枪械{
	
	{
		image = ItemSpriteSheet.短弓;

		
		专属=true;
		tier = 1;

		枪伤=1.08f;
		射速=1;
		子弹 = new 箭矢();
		image2 = ItemSpriteSheet.箭矢;
		hitSound2 = Assets.Sounds.攻击灵箭;
		换弹声音 = Assets.Sounds.拉弓;
		掉落子弹=true;
		箭矢发射=true;
		开火效果=false;
	}
	@Override
	public int initialCharges() {
		return 1;
	}

	@Override
	public float 换弹回合() {
		return 0;
	}
}
