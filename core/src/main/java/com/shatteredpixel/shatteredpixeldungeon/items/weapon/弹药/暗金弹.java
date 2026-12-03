package com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.quest.DarkGold;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 暗金弹 extends 石子{

	{
		image = ItemSpriteSheet.暗金弹;

	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null)defender.damage(damage*0.2f);
		return super.attackProc(attacker,defender,damage);
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{DarkGold.class,};
			inQuantity = new int[]{1,};

			cost = 1;

			output = 暗金弹.class;
			outQuantity = 5;
		}

	}
}
