

package com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfParalyticGas;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 玄武秘药 extends Elixir {

	{
		image = ItemSpriteSheet.玄武秘药;
		icon = ItemSpriteSheet.Icons.玄武;
		
		

		talentFactor = 2f;
	}
	@Override
	public int value() {
		return quantity * 120;
	}

	@Override
	public void apply( Hero hero ) {
		hero.护甲成长+=5;
		hero.防御成长+=2;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{PotionOfToxicGas.class,
					PotionOfParalyticGas.class,};
			inQuantity = new int[]{1,1,};

			cost = 15;
			
			output = 玄武秘药.class;
			outQuantity = 1;
		}
		
	}
	
}
