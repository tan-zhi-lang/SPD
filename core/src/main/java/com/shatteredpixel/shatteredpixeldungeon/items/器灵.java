

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

import java.util.ArrayList;

public class 器灵 extends Item {

	{
		image = ItemSpriteSheet.器灵;
		
		stackable= true;
		炼金全放=true;
		蓝光 = true;
		蓝底色 = true;
		物品 = true;


	}

	@Override
	public int value() {
		return 25*quantity();
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe {

		public boolean testIngredients(ArrayList<Item> ingredients) {
			if (ingredients.size() != 1) return false;

			if (ingredients.get(0) instanceof Weapon w&&w.tier()>=5){
				return true;
			}


			return false;
		}

		@Override
		public int cost(ArrayList<Item> ingredients) {
			return 10;
		}

		@Override
		public Item brew(ArrayList<Item> ingredients) {
			Item result = sampleOutput(ingredients);
			Weapon w = (Weapon)ingredients.get(0);

			result.quantity(resinQuantity(w));
			w.数量0();

			return result;
		}

		@Override
		public Item sampleOutput(ArrayList<Item> ingredients) {
			Weapon s = (Weapon)ingredients.get(0);

			return new 器灵().quantity(resinQuantity(s));
		}

		private int resinQuantity(Weapon s){
			return s.quantity;
		}
	}

}
