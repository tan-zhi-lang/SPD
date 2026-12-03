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

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.journal.Bestiary;
import com.watabou.utils.Bundle;

public abstract class NPC extends Mob {

	{
		HP=HT= 1;

		alignment = Alignment.NEUTRAL;
		state = PASSIVE;
	}

	public boolean 跟随英雄=false;
	public float 跟随强度=1;
	public Hero hero;

	public int heroID;
	private static final String HEROID	= "hero_id";

	@Override
	public void storeInBundle( Bundle bundle) {
		super.storeInBundle( bundle );
		bundle.put( HEROID, heroID );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		heroID = bundle.getInt( HEROID );
	}

	@Override
	protected boolean act() {
		if (Dungeon.level.heroFOV[pos]){
			Bestiary.setSeen(getClass());
		}
		return super.act();
	}

	@Override
	public void beckon( int cell ) {
	}

	@Override
	public float min() {
		if (跟随英雄&&hero != null) {
			return hero.min()*强度();
		}
		return super.min();
	}
	@Override
	public float max() {

		if (跟随英雄&&hero != null) {
			return hero.max()*强度();
		}
		return super.max();

	}

	@Override
	public float 最小防御() {
		float dr = super.最小防御();
		if (跟随英雄&&hero != null){
			return dr+hero.最小防御()/2f*强度();
		}
		return dr;

	}
	@Override
	public float drRoll() {
		float dr = super.drRoll();
		if (跟随英雄&&hero != null){
			return dr +hero.drRoll()/2f*强度();
		}
		return dr;

	}
	@Override
	public int 最小命中(Char target) {

		if (跟随英雄&&hero != null) {
			return Math.round(hero.最小命中(target)*强度());
		}
		return super.最小命中(target);

	}

	@Override
	public int attackSkill(Char target) {

		if (跟随英雄&&hero != null) {
			return Math.round(hero.attackSkill(target)*强度());
		}
		return super.attackSkill(target);

	}

	@Override
	public int 最小闪避(Char target ) {
		if (跟随英雄&&hero != null) {
			return Math.round(hero.最小闪避(enemy)*强度());
		}
		return super.最小闪避(enemy);

	}
	public int defenseSkill(Char enemy) {
		if (跟随英雄&&hero != null) {
			return Math.round(hero.defenseSkill(enemy)*强度());
		}
		return super.defenseSkill(enemy);

	}

	@Override
	public float attackDelay() {
		if (跟随英雄&&hero != null)
			return hero.attackDelay(); //handles ring of furor

		return super.attackDelay(); //handles ring of furor
	}

	@Override
	public float speed() {
		if (跟随英雄&&hero != null)
			return hero.speed()*强度(); //handles ring of furor

		return super.speed(); //handles ring of furor
	}

	@Override
	protected boolean canAttack(Char enemy) {
		if (跟随英雄&&hero != null)
			return hero.canAttack(enemy);

		return super.canAttack(enemy);
	}

	public float 强度(){
		return 跟随强度+Dungeon.hero.pointsInTalent(Talent.分身升力,0.1f);
	}
	@Override
	public float attackProc(final Char enemy, float damage ) {
		if(跟随英雄&&hero != null)damage=hero.attackProc(enemy,damage*强度());
		damage = super.attackProc( enemy, damage );

		return damage;
	}
	@Override
	public float 防御时(final Char enemy, float damage ) {
		if(跟随英雄&&hero != null)damage=hero.防御时(enemy,damage*强度());
		damage = super.防御时( enemy, damage );

		return damage;
	}
}