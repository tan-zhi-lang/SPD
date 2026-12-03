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

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Cripple;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CrabSprite;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Random;

public class Crab extends Mob {

	{
		spriteClass = CrabSprite.class;
		HP=HT= 15;
		defenseSkill = 5;

		EXP= 4;
		maxLvl= 9;

		loot = new MysteryMeat(this);
		lootChance = 0.167f;
		properties.add(Property.海妖);
	}

	@Override
	public float speed() {
		if (水平移动) return super.speed()*2;
		else return super.speed();
	}
	@Override
	public float min() {
		return 1;
	}
	@Override
	public float max() {
		return 10;
	}
	
	@Override
	public float attackProc(Char enemy,float damage){
		if(Random.Int(2)==0)
			Buff.prolong(enemy,Cripple.class,2);
		Sample.INSTANCE.play(Assets.Sounds.螃蟹);
		return super.attackProc(enemy,damage);
	}
	@Override
	public int attackSkill(Char target) {
		return 14;
	}
	
	@Override
	public float drRoll() {
		return super.drRoll()+6;
	}
}
