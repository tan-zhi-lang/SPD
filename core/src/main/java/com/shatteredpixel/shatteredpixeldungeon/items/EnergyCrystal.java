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

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.用品;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.Random;

public class EnergyCrystal extends 用品{

	{
		image = ItemSpriteSheet.ENERGY;

		stackable = true;
		物品 = true;
		蓝底色=true;
		蓝光=true;
	}

	public EnergyCrystal() {
		this(Random.IntRange(1,2));
	}

	public EnergyCrystal( int value ) {
		this.quantity = value;
	}


	@Override
	public boolean doPickUp(Hero hero, int pos) {

		Catalog.setSeen(getClass());
		Statistics.itemTypesDiscovered.add(getClass());

		Dungeon.energy(quantity);
		//TODO track energy collected maybe? We do already track recipes crafted though..

		GameScene.pickUp(this,pos);
		hero.spendAndNext( pickupDelay() );


		updateQuickslot();

		return true;
	}


	@Override
	public void 使用(Hero hero){

		Catalog.setSeen(getClass());
		Statistics.itemTypesDiscovered.add(getClass());

		Dungeon.energy(quantity);
		//TODO track energy collected maybe? We do already track recipes crafted though..

		GameScene.pickUp(this,hero.pos);
		hero.spendAndNext( pickupDelay() );


		updateQuickslot();


		super.使用(hero);
	}
}
