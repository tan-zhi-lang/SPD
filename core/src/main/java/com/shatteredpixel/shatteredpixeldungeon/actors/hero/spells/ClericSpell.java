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

package com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells;

import static com.shatteredpixel.shatteredpixeldungeon.items.Item.updateQuickslot;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bless;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.HolyTome;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.HeroIcon;

import java.util.ArrayList;

public abstract class ClericSpell {

	public abstract void onCast(HolyTome tome, Hero hero);

	public float chargeUse( Hero hero ){
		return 1;
	}

	public boolean canCast( Hero hero ){
		return true;
	}

	public String name(){
		return Messages.get(this, "name");
	}

	public String shortDesc(){
		return Messages.get(this, "short_desc") + " " + Messages.get(this, "charge_cost", chargeUse(Dungeon.hero));
	}

	public String desc(){
		return Messages.get(this, "desc") + "\n\n" + Messages.get(this, "charge_cost", chargeUse(Dungeon.hero));
	}

	public boolean usesTargeting(){
		return false;
	}

	public int targetingFlags(){
		return -1; //-1 for no targeting
	}

	public int icon(){
		return HeroIcon.NONE;
	}

	public void onSpellCast(HolyTome tome, Hero hero){
		Invisibility.notimedispel();
		//施法获得护盾
		if(hero.subClass(HeroSubClass.祭司))
			Buff.prolong(hero,Bless.class,Bless.DURATION);
//		if (hero.buff(Talent.SatiatedSpellsTracker.class) != null){
//			int amount = hero.天赋点数(Talent.,5);
//			Buff.施加(hero, Barrier.class).设置(amount);
//			Char ally = PowerOfMany.getPoweredAlly();
//			if (ally != null && ally.buff(LifeLinkSpellBuff.class) != null){
//				Buff.施加(ally, Barrier.class).设置(amount);
//			}
//			hero.buff(Talent.SatiatedSpellsTracker.class).detach();
//		}
		tome.spendCharge(chargeUse(hero));
		Talent.onArtifactUsed(hero);
		updateQuickslot();
		hero.施法();

	}

	public static ArrayList<ClericSpell> getSpellList(Hero cleric, int tier){
		ArrayList<ClericSpell> spells = new ArrayList<>();

		if (tier == 1) {

			spells.add(圣光.INSTANCE);

		} else if (tier == 2) {
			if(cleric.lvl>6&&Badges.local.contains(Badges.Badge.BOSS_SLAIN_1))
			spells.add(赐福.INSTANCE);
		} else if (tier == 3){

//			if(cleric.lvl>11&&Badges.local.contains(Badges.Badge.BOSS_SLAIN_2)&&Dungeon.hero.subClass!=HeroSubClass.NONE)
//				spells.add(赐福.INSTANCE);
		} else if (tier == 4){

		}

		return spells;
	}

	public static ArrayList<ClericSpell> getAllSpells() {
		ArrayList<ClericSpell> spells = new ArrayList<>();
		spells.add(圣光.INSTANCE);
		spells.add(赐福.INSTANCE);
		return spells;
	}
}
