

package com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 暴刹秘药 extends Elixir {

	{
		image = ItemSpriteSheet.暴刹秘药;
		icon = ItemSpriteSheet.Icons.暴刹;
		
		

		talentFactor = 2f;
	}
	@Override
	public int value() {
		return quantity * 120;
	}

	@Override
	public void apply( Hero hero ) {
		hero.暴刹+=1;

	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{PotionOfStrength.class,
			PotionOfToxicGas.class,};
			inQuantity = new int[]{1,1,};

			cost = 15;
			
			output = 暴刹秘药.class;
			outQuantity = 1;
		}
		
	}
	
}
