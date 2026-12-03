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
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.sprites.SnakeSprite;
import com.watabou.noosa.audio.Sample;

public class Snake extends Mob {
	
	{
		spriteClass = SnakeSprite.class;

		HP=HT= 10;
		defenseSkill = 5;

		EXP= 2;
		maxLvl= 8;
		loot = Generator.Category.SEED;
		lootChance = 0.25f;
		properties.add(Property.动物);
	}

	@Override
	public float 暴击率(){
		return super.暴击率()+0.1f;
	}

	@Override
	public float max() {
		return 7;
	}
	
	@Override
	public int attackSkill( Char target ) {
		return 10;
	}
	@Override
	public float drRoll() {
		return super.drRoll()+1;
	}
	
	@Override
	public float attackProc(Char enemy,float damage){
		Sample.INSTANCE.play(Assets.Sounds.蛇叫);
		return super.attackProc(enemy,damage);
	}
}
