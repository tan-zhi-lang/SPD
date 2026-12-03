

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 魔法弹弓 extends 弹弓{

	{
		image = ItemSpriteSheet.魔法弹弓;

		tier = 5;
		紫底色=true;
		无限子弹=true;
		掉落子弹=false;
	}

	@Override
	public float 伤害(){
		return super.伤害()*阶5伤害;
	}
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{高级弹弓.class,
					秘银.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 魔法弹弓.class;
			outQuantity = 1;
		}

	}
}
