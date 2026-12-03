

package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 胸铠 extends Armor {

	{
		image = ItemSpriteSheet.ARMOR_DUELIST;
		换甲=Assets.Sounds.板甲;
		嬗变= false;
		专属=true;
	}

	public 胸铠(){
		super(1);
	}
	@Override
	public float 最大防御(int lvl){
		return super.最大防御(lvl)+augment.defenseFactor(0.5f);
	}

}