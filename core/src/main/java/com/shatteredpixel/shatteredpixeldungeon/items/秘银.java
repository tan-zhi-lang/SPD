

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 秘银 extends Item {
	
	{
		image = ItemSpriteSheet.秘银;

		白底色=true;
		白金光=true;
		stackable= true;
		
		炼金全放=true;
		物品 = true;
	}
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{LiquidMetal.class,};
			inQuantity = new int[]{3,};

			cost = 6;

			output = 秘银.class;
			outQuantity = 1;
		}

	}
}
