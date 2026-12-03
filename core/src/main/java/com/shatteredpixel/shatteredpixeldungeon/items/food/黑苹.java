

package com.shatteredpixel.shatteredpixeldungeon.items.food;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 黑苹 extends Food {

	{
		image = ItemSpriteSheet.黑苹;
		energy = Hunger.STARVING/3f; //150 food value
		

	}

	@Override
	public int value() {
		return 8 * quantity;
	}

}
