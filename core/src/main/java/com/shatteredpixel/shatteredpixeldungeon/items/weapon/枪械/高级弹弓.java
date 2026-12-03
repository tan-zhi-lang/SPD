

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.items.LiquidMetal;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 高级弹弓 extends 弹弓{

	{
		image = ItemSpriteSheet.高级弹弓;

		tier = 3;
		枪伤 = 1;
	}

	@Override
	public int initialCharges() {
		return 3;
	}
	@Override
	public float 伤害(){
		return super.伤害()*阶3伤害;
	}
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{弹弓.class,
					LiquidMetal.class,
					秘银.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 9;

			output = 高级弹弓.class;
			outQuantity = 1;
		}

	}
}
