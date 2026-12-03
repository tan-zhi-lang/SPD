package com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 秘银弹 extends 石子{

	{
		image = ItemSpriteSheet.秘银弹;
		白金光=true;

	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		damage*=1.45f;
		return super.attackProc(attacker,defender,damage);
	}
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{秘银.class,};
			inQuantity = new int[]{1,};

			cost = 1;

			output = 秘银弹.class;
			outQuantity = 5;
		}

	}
}
