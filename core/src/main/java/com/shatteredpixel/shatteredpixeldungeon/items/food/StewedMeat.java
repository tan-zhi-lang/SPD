/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.items.food;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

import java.util.ArrayList;

public class StewedMeat extends Food {
	
	{
		image = ItemSpriteSheet.STEWED;
		energy = Hunger.HUNGRY/2f;
		炼金全放 = true;
	}
	
	@Override
	public int value() {
		return 8 * quantity;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe {

		@Override
		public boolean testIngredients(ArrayList<Item> ingredients) {
			return ingredients.size() == 1
					&& ingredients.get(0) instanceof MysteryMeat;
		}

		@Override
		public int cost(ArrayList<Item> ingredients) {
			MysteryMeat m = (MysteryMeat) ingredients.get(0);
			if(m!=null){
				return metalQuantity(m);
			}
			return 1;
		}

		@Override
		public Item brew(ArrayList<Item> ingredients) {
			Item result = sampleOutput(ingredients);
			MysteryMeat m = (MysteryMeat) ingredients.get(0);
			result.quantity(metalQuantity(m));
			m.数量0();
			return result;
		}

		@Override
		public Item sampleOutput(ArrayList<Item> ingredients) {
			MysteryMeat m = (MysteryMeat) ingredients.get(0);

			return new StewedMeat().quantity(metalQuantity(m));
		}

		private int metalQuantity(MysteryMeat m){
			int quantity = m.quantity();
			return quantity;
		}
	}

}
