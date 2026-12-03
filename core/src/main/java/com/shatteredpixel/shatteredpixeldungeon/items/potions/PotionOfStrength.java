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

package com.shatteredpixel.shatteredpixeldungeon.items.potions;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.Wnd选择主属性;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

public class PotionOfStrength extends Potion {

	{
		icon = ItemSpriteSheet.Icons.POTION_STRENGTH;
		
		
		橙底色=isIdentified();

		talentFactor = 2f;
	}
	
	@Override
	public void apply( Hero hero ) {
		identify();


			Game.runOnRenderThread(()->{
				GameScene.show(new Wnd选择主属性(hero));
			});

			if(hero.符文("地牢圈传来噩耗"))
				hero.strength++;
			if(hero.符文("III型药剂")&&Random.Int(0,1)==0)
				hero.strength+=10;
			if(hero.符文("力量的爆发"))
				Buff.affect(hero,HTBoost.class).add();

			hero.sprite.showStatusWithIcon(CharSprite.增强绿,"1",FloatingText.力量数值);

			GLog.绿(Messages.get(this,"msg",hero.strength()));

		Badges.validateStrengthAttained();
		Badges.validateDuelistUnlock();
	}

	@Override
	public int value() {
		return isKnown() ? 50 * quantity : super.value();
	}

	@Override
	public int energyVal() {
		return isKnown() ? 10 * quantity : super.energyVal();
	}

	public static class HTBoost extends Buff{

		{
			type = buffType.POSITIVE;
		}

		private int left;

		@Override
		public boolean act() {
			if (target.isAlive()) {
				if (left > 0) {
					left--;
					spend( TICK );
				} else {
					detach();
				}

			} else {
				detach();
			}
			return true;
		}

		@Override
		public void detach(){
			if(target instanceof Hero hero)
				if(hero.符文("力量的爆发"))
					hero.strength+=hero.strength()/10f;
			super.detach();
		}

		public void add(){
			left += 900;
		}

		@Override
		public int icon() {
			return BuffIndicator.UPGRADE;
		}

		@Override
		public void tintIcon(Image icon) {
			icon.hardlight(1f, 0.5f, 0f);
		}

		@Override
		public float iconFadePercent() {
			return (900f - left) / 900f;
		}

		@Override
		public String iconTextDisplay() {
			return Integer.toString(left);
		}

		private static String LEFT = "left";

		@Override
		public void storeInBundle(Bundle bundle) {
			super.storeInBundle(bundle);
			bundle.put( LEFT, left );
		}

		@Override
		public void restoreFromBundle(Bundle bundle) {
			super.restoreFromBundle(bundle);
			left = bundle.getInt(LEFT);
		}
	}
}
