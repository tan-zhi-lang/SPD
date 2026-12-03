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
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.SpellSprite;
import com.shatteredpixel.shatteredpixeldungeon.effects.Splash;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.MagicalHolster;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfExperience;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;
import com.watabou.noosa.audio.Sample;

import java.util.ArrayList;

//these aren't considered potions internally as most potion effects shouldn't apply to them
//mainly due to their high quantity
public class LiquidMetal extends Item {

	{
		image = ItemSpriteSheet.LIQUID_METAL;
		
		stackable= true;
		白底色 = true;
		物品 = true;

		defaultAction = AC_APPLY;
		

		炼金全放 = true;
	}

	private static final String AC_APPLY = "APPLY";
	private static final String AC_吃掉 = "吃掉";
	private static final String AC_圣水 = "圣水";
	private static final String AC_金验 = "金验";
	private static final String AC_隐晦 = "隐晦";

	@Override
	public float 扔出伤害(float damage){
		if(Dungeon.符文("喷射"))damage*=10;
		return super.扔出伤害(damage);
	}

	@Override
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = super.actions( hero );
		actions.add( AC_APPLY );

		if(hero.符文("吃金液"))
		actions.add( AC_吃掉 );

		if(hero.符文("圣水"))
		actions.add( AC_圣水 );

		if(hero.符文("金验"))
		actions.add( AC_金验 );

		if(hero.符文("隐晦"))
		actions.add( AC_隐晦 );

		return actions;
	}

	@Override
	public void execute( Hero hero, String action ) {

		super.execute( hero, action );

		if (action.equals(AC_APPLY)) {

			curUser = hero;
			GameScene.selectItem( itemSelector );

		}
		if (action.equals(AC_吃掉)) {

			hero.buff( Hunger.class).吃饭(Hunger.STARVING);
			detach(hero.belongings.backpack);
			hero.sprite.operate( hero.pos );
			hero.busy();
			hero.spend(3 );
			SpellSprite.show(hero,SpellSprite.FOOD);
			Sample.INSTANCE.play( Assets.Sounds.EAT );
		}
		if (action.equals(AC_圣水)) {
			if(hero.belongings.hasItem(Waterskin.class)){
				for(int x=0;x<=4;x++){
					Waterskin flask=hero.belongings.getItem(Waterskin.class);
					if(flask!=null&&!flask.isFull()){
						flask.collectDew(new Dewdrop());
					}else hero.回血(0.05f);
				}
			}else {
				hero.回血(0.2f);
			}

			detach(hero.belongings.backpack);
			hero.sprite.operate( hero.pos );
			hero.busy();
			hero.spend(1 );
			Sample.INSTANCE.play( Assets.Sounds.SHATTER );

		}
		if (action.equals(AC_金验)) {
			new PotionOfExperience().collect();
			detach(hero.belongings.backpack);
			hero.sprite.operate( hero.pos );
			hero.busy();
			hero.spend(1 );
			Sample.INSTANCE.play( Assets.Sounds.SHATTER );

		}
		if (action.equals(AC_隐晦)) {
			new PotionOfInvisibility().quantity(2).collect();
			detach(hero.belongings.backpack);
			hero.sprite.operate( hero.pos );
			hero.busy();
			hero.spend(1 );
			Sample.INSTANCE.play( Assets.Sounds.SHATTER );

		}
	}

	@Override
	protected void onThrow( int cell ) {
		if (Dungeon.level.map[cell] == Terrain.WELL || Dungeon.level.pit[cell]) {

			super.onThrow( cell );

		} else  {

			Dungeon.level.pressCell( cell );
			if (Dungeon.level.heroFOV[cell]) {
				GLog.i(Messages.get(Potion.class,"shatter"));
				Sample.INSTANCE.play( Assets.Sounds.SHATTER );
				Splash.at( cell, 0xBFBFBF, 5 );
			}

		}
	}

	@Override
	public int value() {
		return 10*quantity();
	}

	private final WndBag.ItemSelector itemSelector = new WndBag.ItemSelector(){
		
		@Override
		public String textPrompt(){
			return Messages.get(LiquidMetal.class,"prompt");
		}
		
		@Override
		public Class<? extends Bag> preferredBag(){
			return MagicalHolster.class;
		}
		
		@Override
		public boolean itemSelectable(Item item){
			return item instanceof Weapon;
		}
		
		@Override
		public void onSelect(Item item){
			if(item!=null&&item instanceof Weapon){
				Weapon m=(Weapon)item;
				
				int maxToUse=(1+m.tier()+m.level());
				if(!Dungeon.符文("升级金液"))
				maxToUse*=3;
				if(quantity()<maxToUse){
					GLog.w(Messages.get(LiquidMetal.class,"already_fixed"));
					return;
				}else if(quantity()>maxToUse){
					Catalog.countUses(LiquidMetal.class,maxToUse);
					quantity(quantity()-maxToUse);
					GLog.i(Messages.get(LiquidMetal.class,"apply",maxToUse));

					m.升级();
				}else{
					Catalog.countUses(LiquidMetal.class,quantity());
					GLog.i(Messages.get(LiquidMetal.class,"apply",quantity()));
					detachAll(Dungeon.hero.belongings.backpack);
					m.升级();
				}
				
				curUser.sprite.operate();
				Sample.INSTANCE.play(Assets.Sounds.DRINK);
				updateQuickslot();
				curUser.sprite.emitter().start(Speck.factory(Speck.LIGHT),0.1f,10);
			}
		}
	};

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe {

		@Override
		public boolean testIngredients(ArrayList<Item> ingredients) {
			return ingredients.size() == 1
				   && ingredients.get(0) instanceof Weapon w
				   && w.level+w.tier()>0
//				   && !w.cursed
					;
		}

		@Override
		public int cost(ArrayList<Item> ingredients) {
			return 5;
		}

		@Override
		public Item brew(ArrayList<Item> ingredients) {
			Item result = sampleOutput(ingredients);
			Weapon w = (Weapon)ingredients.get(0);

			if (!w.levelKnown){
				result.quantity(resinQuantity(w));
			}
			w.数量0();

			return result;
		}

		@Override
		public Item sampleOutput(ArrayList<Item> ingredients) {
			Weapon w = (Weapon)ingredients.get(0);

			if (w.levelKnown){
				return new LiquidMetal().quantity(resinQuantity(w));
			} else {
				return new LiquidMetal();
			}
		}

		private int resinQuantity(Weapon w){
			int level = w.level();
			int quantity = level+w.tier();
			return quantity;
		}
	}
}
