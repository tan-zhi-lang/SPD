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

import static com.shatteredpixel.shatteredpixeldungeon.算法.金额;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.用品;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.Random;

public class Gold extends 用品{

	{
		image = ItemSpriteSheet.GOLD;

		stackable = true;
		物品 = true;
		黄底色=true;
		金光=true;
	}
	
	public Gold() {
		//英雄可能尚未初始化（如改动界面实例化怪物掉落物），此时按基础幸运1计算
		this(Math.round(Random.IntRange(Math.min(80,
				Math.round(40*(Dungeon.hero != null ? Dungeon.hero.幸运值() : 1f))), 80)/金额));
	}
	
	public Gold( int value ) {
		this.quantity = value;
	}
		@Override
	public boolean doPickUp(Hero hero, int pos) {

		Catalog.setSeen(getClass());
		Statistics.itemTypesDiscovered.add(getClass());

		Dungeon.gold(quantity);
		Badges.validateGoldCollected();

		GameScene.pickUp(this,pos);
		hero.spendAndNext( pickupDelay() );

		updateQuickslot();
		
		return true;
	}

	@Override
	public void 使用(Hero hero){
		Catalog.setSeen(getClass());
		Statistics.itemTypesDiscovered.add(getClass());

		Dungeon.gold(quantity);
		Badges.validateGoldCollected();

		GameScene.pickUp(this,hero.pos);
		hero.spendAndNext( pickupDelay() );

		updateQuickslot();

		super.使用(hero);
	}
	
	@Override
	public Item random() {
		quantity = Math.round(Random.IntRange(Math.min(80,
														Math.round(40*(Dungeon.hero != null ? Dungeon.hero.幸运值() : 1f))), 80)/金额);
//		quantity = Random.IntRange( 30 + Dungeon.depth * 10, 60 + Dungeon.depth * 20 );
		return this;
	}

	public Item random(float 倍) {
		quantity = Math.round(Random.IntRange(Math.min(80,
																  Math.round(40*(Dungeon.hero != null ? Dungeon.hero.幸运值() : 1f))), 80)/金额*倍);
		//		quantity = Random.IntRange( 30 + Dungeon.depth * 10, 60 + Dungeon.depth * 20 );
		return this;
	}
}
