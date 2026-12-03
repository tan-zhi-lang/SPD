

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.ThrowingStone;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 石子 extends 弹药{

	{
		image = ItemSpriteSheet.石子;

	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{ThrowingStone.class,};
			inQuantity = new int[]{1,};

			cost = 1;

			output = 石子.class;
			outQuantity = 5;
		}

	}

}
