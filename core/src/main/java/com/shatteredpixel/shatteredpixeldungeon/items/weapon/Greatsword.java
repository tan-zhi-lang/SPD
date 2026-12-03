

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.斩击;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Greatsword extends Weapon{

	{
		image = ItemSpriteSheet.GREATSWORD;
		hitSound = Assets.Sounds.Greatsword;
		
		技能=new 斩击();
		
		tier = 4;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{Longsword.class,
					秘银.class,};
			inQuantity = new int[]{1,1,};

			cost = 12;

			output = Greatsword.class;
			outQuantity = 1;
		}

	}
}
