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

package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.items.Dewdrop;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;

public class Challenges {

	//常量=判定表下标(1~N)；MASKS 即常量表，存储为 boolean 表（见 SPDSettings/Dungeon）
	public static final int NO_FOOD				= 1;
	public static final int NO_ARMOR			= 2;
	public static final int NO_HEALING			= 3;
	public static final int NO_HERBALISM		= 4;
	public static final int SWARM_INTELLIGENCE	= 5;
	public static final int DARKNESS			= 6;
	public static final int NO_SCROLLS		    = 7;
	public static final int CHAMPION_ENEMIES	= 8;
	public static final int STRONGER_BOSSES 	= 9;

	public static final int MAX_CHALS           = 9;

	public static final String[] NAME_IDS = {
			"champion_enemies",
			"stronger_bosses",
			"no_food",
			"no_armor",
			"no_healing",
			"no_herbalism",
			"swarm_intelligence",
			"darkness",
			"no_scrolls"
	};

	public static final int[] MASKS = {
			CHAMPION_ENEMIES, STRONGER_BOSSES, NO_FOOD, NO_ARMOR, NO_HEALING, NO_HERBALISM, SWARM_INTELLIGENCE, DARKNESS, NO_SCROLLS
	};

	//数 Dungeon 判定表里开了几个
	public static int activeChallenges(){
		return activeChallenges(Dungeon.挑战表);
	}

	public static int activeChallenges(int mask){
		int chCount = 0;
		for (int idx : MASKS){
			if (Dungeon.挑战表[idx]) chCount++;
		}
		return chCount;
	}

	//数任意 boolean 表里开了几个
	public static int activeChallenges(boolean[] 表){
		int chCount = 0;
		for (int idx : MASKS){
			if (表[idx]) chCount++;
		}
		return chCount;
	}

	public static boolean isItemBlocked( Item item ){

		if (Dungeon.isChallenged(NO_HERBALISM) && item instanceof Dewdrop){
			return true;
		}

		return false;

	}

}
