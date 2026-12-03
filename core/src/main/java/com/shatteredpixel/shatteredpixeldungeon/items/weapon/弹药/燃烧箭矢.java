

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 燃烧箭矢 extends 箭矢{

	{
		image = ItemSpriteSheet.橙色箭矢;

	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null&&defender.第x次防御==0)
			Buff.affect(defender,Burning.class).reignite(defender);
		return super.attackProc(attacker,defender,damage);
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{箭矢.class,
					PotionOfLiquidFlame.class,};
			inQuantity = new int[]{5,1,};

			cost = 1;

			output = 燃烧箭矢.class;
			outQuantity = 5;
		}

	}
}
