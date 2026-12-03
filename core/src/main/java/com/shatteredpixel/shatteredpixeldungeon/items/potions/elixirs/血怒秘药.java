

package com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 血怒秘药 extends Elixir {

	{
		image = ItemSpriteSheet.血怒秘药;
		icon = ItemSpriteSheet.Icons.血怒;
		
		

		talentFactor = 2f;
	}
	@Override
	public int value() {
		return quantity * 120;
	}

	@Override
	public void apply( Hero hero ) {
		hero.吸血成长+=0.005f;
		hero.暴伤成长+=0.15f;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{PotionOfStrength.class,
					PotionOfHealing.class,};
			inQuantity = new int[]{1,1,};

			cost = 15;
			
			output = 血怒秘药.class;
			outQuantity = 1;
		}
		
	}
	
}
