

package com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfPurity;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 圣魄秘药 extends Elixir {

	{
		image = ItemSpriteSheet.圣魄秘药;
		icon = ItemSpriteSheet.Icons.圣魄;
		
		

		talentFactor = 2f;
	}
	@Override
	public int value() {
		return quantity * 120;
	}

	@Override
	public void apply( Hero hero ) {
		hero.火把神+=1;
		hero.魔抗成长+=2f;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{PotionOfPurity.class,
			PotionOfExperience.class,};
			inQuantity = new int[]{1,1,};

			cost = 15;
			
			output = 圣魄秘药.class;
			outQuantity = 1;
		}
		
	}
	
}
