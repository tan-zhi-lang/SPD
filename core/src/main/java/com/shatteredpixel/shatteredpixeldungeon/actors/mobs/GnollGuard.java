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

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.长矛;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.GnollGuardSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

public class GnollGuard extends Mob {

	{
		spriteClass = GnollGuardSprite.class;

		HP=HT= 35;
		defenseSkill = 13;

		EXP = 7;
		maxLvl = -2;

		loot = 长矛.class;
		lootChance = 0.1f;

		WANDERING = new Wandering();
		properties.add(Property.动物);
	}

	private int sapperID = -1;

	public void linkSapper( GnollSapper sapper){
		this.sapperID = sapper.id();
		if (sprite instanceof GnollGuardSprite){
			((GnollGuardSprite) sprite).setupArmor();
		}
	}

	public boolean hasSapper(){
		return sapperID != -1
				&& Actor.findById(sapperID) instanceof GnollSapper
				&& ((GnollSapper)Actor.findById(sapperID)).isAlive();
	}

	public void loseSapper(){
		if (sapperID != -1){
			sapperID = -1;
			if (sprite instanceof GnollGuardSprite){
				((GnollGuardSprite) sprite).loseArmor();
			}
		}
	}

	@Override
	public void damage(float dmg, Object 来源) {
		if (hasSapper()) dmg /= 2;
		super.damage(dmg,来源);
	}

	@Override
	public float min() {
		if (enemy != null && !Dungeon.level.adjacent(pos,enemy.pos)){
			return 16;
		} else {
			return 6;
		}
	}
	@Override
	public float max() {
		if (enemy != null && !Dungeon.level.adjacent(pos,enemy.pos)){
			return 22;
		} else {
			return 12;
		}
	}

	@Override
	public float attackProc(final Char enemy, float damage) {

		float dmg = super.attackProc(enemy, damage);
		if (enemy == Dungeon.hero&&!Dungeon.level.adjacent(pos,enemy.pos)&&dmg>12){
			GLog.n(Messages.get(this,"spear_warn"));
		}
		return dmg;
	}

	@Override
	public int attackSkill(Char target) {
		return 18;
	}

	@Override
	public float drRoll() {
		return super.drRoll()+6;
	}

	@Override
	protected boolean canAttack( Char enemy ) {
		//cannot 'curve' spear hits like the hero, requires fairly open space to hit at a distance
		return Dungeon.level.distance(enemy.pos, pos) <= 2
				&& new Ballistica( pos, enemy.pos, Ballistica.PROJECTILE).collisionPos == enemy.pos
				&& new Ballistica( enemy.pos, pos, Ballistica.PROJECTILE).collisionPos == pos;
	}

	@Override
	public String description() {
		String desc = Messages.get(this, "desc",
				kw2(Dungeon.难度攻击(this, 16)), kw2(Dungeon.难度攻击(this, 22)),
				kw2(Dungeon.难度攻击(this, 6)), kw2(Dungeon.难度攻击(this, 12)));
		if (hasSapper()){
			desc += "\n\n" + Messages.get(this, "desc_armor");
		}
		return desc;
	}

	private static final String SAPPER_ID = "sapper_id";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(SAPPER_ID, sapperID);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		sapperID = bundle.getInt(SAPPER_ID);
	}

	public class Wandering extends Mob.Wandering {
		@Override
		protected int randomDestination() {
			if (hasSapper()){
				return ((GnollSapper)Actor.findById(sapperID)).pos;
			} else {
				return super.randomDestination();
			}
		}
	}

}
