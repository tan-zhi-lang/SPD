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

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.永生秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.VialOfBlood;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;

import java.util.ArrayList;

public class Waterskin extends Item {

	private static final int MAX_VOLUME	= 20;

	private static final String AC_DRINK	= "DRINK";
	private static final String AC_DRINK_ALL	= "DRINK_ALL";
	private static final String AC_合成	= "合成";

	private static final float TIME_TO_DRINK = 1f;

	private static final String TXT_STATUS	= "%d/%d";

	{
		image = ItemSpriteSheet.Waterskin;
		
		嬗变= false;
		红底色=true;
	}
	@Override
	public String defaultAction(){
		if (volume == MAX_VOLUME) {
			return AC_CHOOSE;
		}
		return AC_DRINK;
	}
	public int volume = 0;

	private static final String VOLUME	= "volume";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( VOLUME, volume );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		volume	= bundle.getInt( VOLUME );
	}

	@Override
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = super.actions( hero );
		if (volume > 0) {
			actions.add( AC_DRINK );
			actions.add( AC_DRINK_ALL );
		}
		if (volume == MAX_VOLUME) {
			actions.add( AC_合成 );
		}
		return actions;
	}

	@Override
	public void execute( final Hero hero, String action ) {

		super.execute( hero, action );

		if (action.equals( AC_DRINK )||action.equals( AC_DRINK_ALL )) {

			if (volume > 0) {

				int dropsToConsume;
				if (action.equals( AC_DRINK )) {
					//普通喝水动作每次只喝当前水量的1/5
					dropsToConsume = (int)Math.ceil(volume / 4f);
				} else {
					float missingHealthPercent = 1f - (hero.HP/(float)hero.HT);

					//each drop is worth 5% of total health
					float dropsNeeded = missingHealthPercent / 0.05f;

					//we are getting extra heal value, scale back drops needed accordingly
					if (dropsNeeded > 1.01f && VialOfBlood.delayBurstHealing()){
						dropsNeeded /= VialOfBlood.totalHealMultiplier();
					}

					//trimming off 0.01 drops helps with floating point errors
					dropsToConsume = (int)Math.ceil(dropsNeeded - 0.01f);
				}
				dropsToConsume = (int)GameMath.gate(1,dropsToConsume,volume);

				if (Dewdrop.consumeDew(dropsToConsume, hero, true)){
					volume -= dropsToConsume;
					Catalog.countUses(Dewdrop.class, dropsToConsume);

					hero.spend(TIME_TO_DRINK);
					hero.busy();

					Sample.INSTANCE.play(Assets.Sounds.DRINK);
					hero.sprite.operate();

					updateQuickslot();
				}


			} else {
				GLog.w( Messages.get(this, "empty") );
			}

		}

		if (action.equals( AC_合成 )) {
			GLog.绿(Messages.get(this,"合成"));
			volume = 0;

			new 永生秘药().collect();

			hero.spend(TIME_TO_DRINK);
			hero.busy();

			hero.sprite.operate();
			updateQuickslot();
		}
	}

	@Override
	public String info() {
		String info = super.info();

		if (volume == 0){
			info += "\n\n" + Messages.get(this, "desc_water");
		} else {
			info += "\n\n" + Messages.get(this, "desc_heal");
		}

		if (isFull()){
			info += "\n\n" + Messages.get(this, "desc_full");
		}

		return info;
	}

	public void empty() {
		volume = 0;
		updateQuickslot();
	}

	@Override
	public boolean isUpgradable() {
		return false;
	}

	@Override
	public boolean isIdentified() {
		return true;
	}

	public boolean isFull() {
		return volume >= MAX_VOLUME;
	}

	public void collectDew( Dewdrop dew ) {

		GLog.i( Messages.get(this, "collected") );
		volume += dew.quantity;
		if(Dungeon.hero.符文("升级水袋"))volume+=dew.quantity*2;
		if (volume >= MAX_VOLUME) {
			volume = MAX_VOLUME;
			GLog.绿(Messages.get(this,"full"));
		}

		updateQuickslot();
	}

	public void fill() {
		volume = MAX_VOLUME;
		updateQuickslot();
	}

	@Override
	public String status() {
		return Messages.format( TXT_STATUS, volume, MAX_VOLUME );
	}

	@Override
	public int value() {
		return 35;
	}
}
