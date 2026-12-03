

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 种子吹管 extends 枪械{
	
	{
		image = ItemSpriteSheet.种子吹管;
		
		绿底色=true;
		tier = 5;

		枪伤= 阶5伤害;
		射速=1;
		子弹 = new Plant.Seed();
		image2 = ItemSpriteSheet.SEED_HOLDER;
		hitSound2 = Assets.Sounds.吹管;
		换弹声音 = null;
		掉落子弹=true;
		开火效果=false;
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
		return 0;
	}
}
