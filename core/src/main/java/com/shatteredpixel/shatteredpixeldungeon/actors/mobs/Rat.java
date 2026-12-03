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

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.RatKing;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.RatSprite;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;

public class Rat extends Mob {

	{
		spriteClass = RatSprite.class;

		HP=HT= Dungeon.老鼠蝙蝠?50:8;
		defenseSkill = Dungeon.老鼠蝙蝠?16:2;
		EXP=Dungeon.老鼠蝙蝠?8:1;
		speed= Dungeon.老鼠蝙蝠?1.5f:1;
		maxLvl= Dungeon.老鼠蝙蝠?16:5;
		properties.add(Property.动物);
	}

	@Override
	public String description() {
		return Messages.get(this,"desc",
							kw2(2.5f));
	}
	@Override
	public float attackDelay(){
		if(Dungeon.老鼠蝙蝠)
			return super.attackDelay()*0.5f;
		return super.attackDelay();
	}

	public boolean 普通=true;
	@Override
	protected boolean act() {
		if(普通){
		
		if(Dungeon.hero.heroClass(HeroClass.鼠弟)){
				if(Dungeon.level.heroFOV[pos]){
					if(alignment != Alignment.ALLY) {
						alignment=Alignment.NEUTRAL;
					}
					if (enemy == Dungeon.hero) enemy = null;
					if(state==SLEEPING)
						state=WANDERING;
				}
			}
		}else{
			alignment=Alignment.ENEMY;
		}
		
		if(!RatKing.库存){
			if(Dungeon.level.heroFOV[pos]){
				if(alignment != Alignment.ALLY) {
					alignment = Alignment.NEUTRAL;
				}
				if (enemy == Dungeon.hero) enemy = null;
				if (state == SLEEPING) state = WANDERING;
			}
		}

		return super.act();
	}
	
	@Override
	public float min() {
		return Dungeon.老鼠蝙蝠?5:1;
	}
	@Override
	public float max() {
		return Dungeon.老鼠蝙蝠?21:4;
	}

	@Override
	public float attackProc(Char enemy,float damage){
		if(enemy instanceof Hero hero){
			if(hero.hasbuff(Hunger.class))hero.buff(Hunger.class).吃饭(-2.5f);
		}
		return super.attackProc(enemy,damage);
	}

	@Override
	public void damage(float dmg,Object 来源){
		if(alignment != Alignment.ENEMY)
		alignment = Alignment.ENEMY;
		super.damage(dmg,来源);
	}

	@Override
	public void die(Object 来源){
		Sample.INSTANCE.play(Assets.Sounds.RAT);
		super.die(来源);
	}
	
	@Override
	public int attackSkill(Char target) {
		return Dungeon.老鼠蝙蝠?18:8;
	}
	
	@Override
	public float drRoll() {
		return super.drRoll()+(Dungeon.老鼠蝙蝠?4:1);
	}

	private static final String RAT_ALLY = "rat_ally";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		if (alignment == Alignment.ALLY) bundle.put(RAT_ALLY, true);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		if (bundle.contains(RAT_ALLY)) alignment = Alignment.ALLY;
	}
}
