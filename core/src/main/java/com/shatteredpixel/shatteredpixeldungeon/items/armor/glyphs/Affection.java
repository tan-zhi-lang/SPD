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

package com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor.Glyph;
import com.watabou.utils.Random;

public class Affection extends Glyph {

	@Override
	public float proc( Armor armor, Char attacker, Char defender, float damage) {
		if(defender!=null){
			float procChance=0.15f*procChanceMultiplier(defender)*defender.glyphLevel(Affection.class);
			if(Random.Float()<procChance){

			float powerMulti = Math.max(1f, procChance);

				Buff.affect(attacker,Charm.class,Charm.DURATION*powerMulti).object=defender.id();
				attacker.sprite.centerEmitter().start(Speck.factory(Speck.HEART),0.2f,5);

			}
		}
		return damage;
	}


}
