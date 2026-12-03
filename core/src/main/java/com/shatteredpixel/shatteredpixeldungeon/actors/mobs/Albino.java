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

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.sprites.AlbinoSprite;
import com.watabou.utils.Random;

public class Albino extends Rat {

	{
		spriteClass = AlbinoSprite.class;

		HP=HT= Dungeon.老鼠蝙蝠?60:12;
		EXP= Dungeon.老鼠蝙蝠?8:2;
		普通=false;
		
		loot = new MysteryMeat(this);
		
		properties.add(Property.动物);
	}
	
	@Override
	public float attackProc(final Char enemy, float damage ) {
		damage = super.attackProc( enemy, damage );
		if (damage > 0 && Random.Int( 2 ) == 0) {
			float dmg= Random.NormalIntRange(Dungeon.老鼠蝙蝠?8:2, Dungeon.老鼠蝙蝠?12:3);
			dmg*=Dungeon.难度攻击(this);
			Buff.affect( enemy, Bleeding.class ).set(dmg);
		}
		
		return damage;
	}
	
	@Override
	public void die(Object 来源){
		
		Badges.解锁鼠弟();
		super.die(来源);
	}
}
