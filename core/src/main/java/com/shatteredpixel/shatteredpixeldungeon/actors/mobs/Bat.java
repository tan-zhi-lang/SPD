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
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.sprites.BatSprite;
import com.watabou.noosa.audio.Sample;

public class Bat extends Mob {

	{
		spriteClass = BatSprite.class;

		HP=HT= Dungeon.老鼠蝙蝠?9:35;
		defenseSkill = Dungeon.老鼠蝙蝠?2:16;

		EXP= Dungeon.老鼠蝙蝠?1:8;
		maxLvl= Dungeon.老鼠蝙蝠?5:16;
		
		flying = true;
		
		loot = PotionOfHealing.class;
		lootChance = 0.1667f; //by default, see lootChance()
		properties.add(Property.动物);
	}
	
	@Override
	public float min() {
		return Dungeon.老鼠蝙蝠?1:5;
	}
	@Override
	public float max() {
		return Dungeon.老鼠蝙蝠?4:21;
	}
	
	@Override
	public int attackSkill(Char target) {
		return Dungeon.老鼠蝙蝠?8:18;
	}
	
	@Override
	public float drRoll() {
		return super.drRoll()+(Dungeon.老鼠蝙蝠?1:4);
	}
	
	@Override
	public float 吸血(){
		return super.吸血()+0.4f;
	}
	
	@Override
	public void die(Object 来源) {
		Sample.INSTANCE.play(Assets.Sounds.BAT);
		flying = false;
		super.die(来源);
	}
	
	@Override
	public float attackProc(final Char enemy, float damage ) {
		damage = super.attackProc( enemy, damage );
//		int reg = Math.min( damage - 4, 最大生命 - 生命);
//		回血(reg);
		return damage;
	}
	
	@Override
	public float lootChance(){
		if(Dungeon.老鼠蝙蝠){
			return 0;
		}
		return super.lootChance() * ((7f - Dungeon.LimitedDrops.BAT_HP.count) / 7f);
	}
	
	@Override
	public Item createLoot(){
		if(Dungeon.老鼠蝙蝠)
			return null;
		Dungeon.LimitedDrops.BAT_HP.count++;
		return super.createLoot();
	}
	
}
