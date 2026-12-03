

package com.shatteredpixel.shatteredpixeldungeon.items.用品;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.精纯药液;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 进力药剂 extends 用品{
	
	
	{
		image = ItemSpriteSheet.进力药剂;
		药剂=true;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{PotionOfStrength.class,
					精纯药液.class,};
			inQuantity = new int[]{1,1,};

			cost = 8;

			output = 进力药剂.class;
			outQuantity = 1;
		}

	}
	@Override
	public void 使用(Hero hero){
		hero.strength+=2.5f;
		super.使用(hero);
	}

}
