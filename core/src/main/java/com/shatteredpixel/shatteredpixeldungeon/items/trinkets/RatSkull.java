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

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class RatSkull extends Trinket {

	{
		image = ItemSpriteSheet.RAT_SKULL;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(exoticChanceMultiplier(level())),kw2(弱(level())));
		} else {
			return Messages.get(this, "stats_desc",
								kw2(exoticChanceMultiplier(0)), kw2(弱(0)));
		}
	}

	public static float exoticChanceMultiplier(){
		return exoticChanceMultiplier(trinketLevel(RatSkull.class));
	}

	public static float exoticChanceMultiplier( int level ){
		if (level == -1){
			return 1f;
		} else {
			return 2.5f + 1.5f*level;
		}
	}
	public static float 弱(){
		return 弱(trinketLevel(RatSkull.class));
	} 

	public static float 弱( int level ){
		if (level == -1){
			return 1f;
		} else {
			return 0.75f - 0.25f*level;
		}
	}

}
