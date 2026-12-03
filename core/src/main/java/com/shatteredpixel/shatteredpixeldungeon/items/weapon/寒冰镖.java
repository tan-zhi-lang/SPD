

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 寒冰镖 extends Weapon{

	{
		image = ItemSpriteSheet.寒冰镖;
		hitSound = Assets.Sounds.攻击刺;
		circlingBack=true;
		延迟=0.8f;

		金光=true;
		冻结=0.15f;
		tier = 5;
		
		黄底色=true;
	}
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{手里剑.class,
					PotionOfFrost.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 寒冰镖.class;
			outQuantity = 1;
		}

	}
}
