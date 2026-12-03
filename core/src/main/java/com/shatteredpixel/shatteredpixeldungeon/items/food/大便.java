

package com.shatteredpixel.shatteredpixeldungeon.items.food;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 大便 extends Food {

	{
		image = ItemSpriteSheet.大便;
		energy = Hunger.HUNGRY/6f; //50 food value
		

	}

	@Override
	public int value() {
		return 0;
	}

}
