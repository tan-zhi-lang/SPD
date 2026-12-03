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
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.永生秘药;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;

import java.util.ArrayList;

public class Ankh extends Item {

	public static final String AC_BLESS = "BLESS";
	public static final String AC_吃掉 = "吃掉";
	public boolean blessed = false;

	{
		image = ItemSpriteSheet.ANKH;
		物品=true;

	}

	@Override
	public boolean 黄底色(){
		return blessed;
	}
	@Override
	public boolean 金光(){
		return blessed;
	}

	@Override
	public float 扔出伤害时(Char attacker,Char defender,float damage){
		if(defender!=null&&defender.恶魔()){
			if(blessed)damage*=6;
			else damage*=3;
		}
		return super.扔出伤害时(attacker,defender,damage);
	}

	@Override
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = super.actions(hero);
		Waterskin Waterskin = hero.belongings.getItem(Waterskin.class);
		永生秘药 永生秘药 = hero.belongings.getItem(永生秘药.class);
		if (((Waterskin != null && Waterskin.isFull())||(永生秘药 != null)) && !blessed)
			actions.add( AC_BLESS );
		if(!blessed&&Dungeon.hero.heroClass(HeroClass.狼卜))
			actions.add( AC_吃掉 );

		return actions;
	}

	@Override
	public void execute( final Hero hero, String action ) {

		super.execute( hero, action );

		if (action.equals( AC_吃掉 )) {
			detach();
			new 永生秘药().apply(hero);
		}
		if (action.equals( AC_BLESS )) {

			Waterskin Waterskin = hero.belongings.getItem(Waterskin.class);
			永生秘药 永生秘药 = hero.belongings.getItem(永生秘药.class);
			if (Waterskin != null&&Waterskin.isFull()||永生秘药!=null){
				blessed = true;
				if(Waterskin != null&&Waterskin.isFull())
					Waterskin.empty();
				else if(永生秘药!=null)
					永生秘药.detach(hero.belongings.backpack);

				GLog.绿(Messages.get(this,"bless"));
				hero.spend( 1f );
				hero.busy();


				Sample.INSTANCE.play( Assets.Sounds.DRINK );
				CellEmitter.get(hero.pos).start(Speck.factory(Speck.LIGHT), 0.2f, 3);
				hero.sprite.operate( hero.pos );
			}
		}
	}
	
	@Override
	public String name(){
		if (blessed)
			return "祝福"+super.name();
		else
			return super.name();
	}
	
	@Override
	public String desc() {
		if (blessed)
			return Messages.get(this, "desc_blessed");
		else
			return super.desc();
	}

	public boolean isBlessed(){
		return blessed;
	}

	public void bless(){
		blessed = true;
	}


	private static final String BLESSED = "blessed";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( BLESSED, blessed );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		blessed	= bundle.getBoolean( BLESSED );
	}
	
	@Override
	public int value() {
		return 50;
	}
}
