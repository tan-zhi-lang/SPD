

package com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 巨物秘药 extends Elixir {

	{
		image = ItemSpriteSheet.巨物秘药;
		icon = ItemSpriteSheet.Icons.巨物;
		talentFactor = 2f;
	}
	@Override
	public int value() {
		return quantity * 120;
	}
	
	@Override
	public void apply( Hero hero ) {
		hero.巨物++;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {
		
		{
			inputs =  new Class[]{永生秘药.class,
					PotionOfStrength.class,};
			inQuantity = new int[]{1,1,};
			
			cost = 10;
			
			output = 巨物秘药.class;
			outQuantity = 1;
		}
		
	}
	
}
