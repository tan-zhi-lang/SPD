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

package com.shatteredpixel.shatteredpixeldungeon.items.scrolls;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Degrade;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndUpgrade;

import java.util.ArrayList;

public class ScrollOfUpgrade extends InventoryScroll {
	
	{
		icon = ItemSpriteSheet.Icons.SCROLL_UPGRADE;
		preferredBag = Belongings.Backpack.class;
		
		
		绿底色=isIdentified();
		talentFactor = 2f;
	}

	protected static final String AC_强化 = "强化";
	protected static final String AC_自升 = "自升";
	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions( hero );
		if(isIdentified()&&hero.subClass(HeroSubClass.机械教主))
		actions.add( AC_强化 );
		if(hero.符文("升级升级卷轴:自升"))
		actions.add( AC_自升 );
		return actions;
	}
	@Override
	public void execute( Hero hero, String action ) {

		super.execute( hero, action );

		if (action.equals(AC_强化)) {
			detach( curUser.belongings.backpack );
			hero.属性成长+=0.045f;
		}
		if (action.equals(AC_自升)) {
			detach( curUser.belongings.backpack );
			hero.自升++;
		}
	}
	@Override
	protected boolean usableOnItem(Item item) {
		if(Dungeon.符文("升级升级卷轴:武器专精")&&item instanceof Wand)return false;
		if(Dungeon.符文("升级升级卷轴:法杖专精")&&item instanceof Weapon)return false;
		return item.isUpgradable();
	}

	@Override
	protected void onItemSelected( Item item ) {
		
		GameScene.show(new WndUpgrade(this, item, identifiedByUse));

	}

	public void reShowSelector(boolean force){
		identifiedByUse = force;
		curItem = this;
		GameScene.selectItem(itemSelector);
	}

	public WndBag.ItemSelector getSelector(boolean force){
		identifiedByUse = force;
		curItem = this;
		return itemSelector;
	}

	public Item upgradeItem( Item item ){
		upgrade( curUser );
		Badges.解锁学士();
		Degrade.detach( curUser, Degrade.class );
		//logic for telling the user when item properties change from upgrades
		//...yes this is rather messy
		if(Dungeon.符文("自我改造"))Dungeon.hero.属性成长+=0.075f;
		if (item instanceof Weapon){
			Weapon w = (Weapon) item;
			item = w.升级();

			if(Dungeon.符文("升级升级卷轴:武器专精"))item.升级();


		} else if (item instanceof Armor){
			Armor a = (Armor) item;
			item = a.升级();

		} else if (item instanceof Wand || item instanceof Ring) {

			item = item.升级();
			if(item instanceof Wand&&Dungeon.符文("升级升级卷轴:武器专精")){
				item.升级(3);
			}

		} else {
			item = item.升级();
		}

		Badges.validateItemLevelAquired( item );
		Statistics.upgradesUsed++;

		Catalog.countUse(item.getClass());

		return item;
	}
	
	public static void upgrade( Hero hero ) {
		hero.sprite.emitter().start( Speck.factory( Speck.UP ), 0.2f, 3 );
	}
	
	@Override
	public int value() {
		return isKnown() ? 50 * quantity : super.value();
	}

	@Override
	public int energyVal() {
		return isKnown() ? 10 * quantity : super.energyVal();
	}
}
