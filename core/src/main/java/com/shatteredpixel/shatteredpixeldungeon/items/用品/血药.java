

package com.shatteredpixel.shatteredpixeldungeon.items.用品;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 血药 extends 用品{
	
	
	{
		icon = Dungeon.isChallenged(Challenges.NO_HEALING)?ItemSpriteSheet.Icons.毒粹:ItemSpriteSheet.Icons.POTION_HEALING;
		image = ItemSpriteSheet.血药;
		红底色=true;
		红光=true;
		药剂=true;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{PotionOfHealing.class,};
			inQuantity = new int[]{1,};

			cost = 1;

			output = 血药.class;
			outQuantity = 3;
		}

	}
	public static void pharmacophobiaProc( Hero hero ){
		// harms the hero for ~40% of their max HP in poison
		Buff.affect(hero,Poison.class).set(1+hero.lvl/8f);
	}

	@Override
	public void 使用(Hero hero){
		if (Dungeon.isChallenged(Challenges.NO_HEALING)){
			pharmacophobiaProc(hero);
		} else {
			hero.回百分比血(0.3f);
		}
		super.使用(hero);
	}

	@Override
	public int value() {
		return Math.round(10 * quantity*1.125f);
	}
}
