

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.刺退;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Glaive extends Weapon{

	{
		image = ItemSpriteSheet.GLAIVE;
		hitSound = Assets.Sounds.长枪;
		
		技能=new 刺退();
		延迟=1.2f;
		tier = 4;
//		连招范围=2;
		范围 = 2;
	}
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{长矛.class,
					秘银.class,};
			inQuantity = new int[]{1,1,};

			cost = 12;

			output = Glaive.class;
			outQuantity = 1;
		}

	}
}
