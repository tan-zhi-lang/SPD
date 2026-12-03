

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.突刺;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 细剑 extends Weapon{

	{
		image = ItemSpriteSheet.细剑;
		hitSound = Assets.Sounds.攻击砍;

		延迟=1.2f;
		技能=new 突刺();
		
		tier = 2;
		延迟= 1.1f;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{Dagger.class,
					秘银.class,};
			inQuantity = new int[]{1,1,};

			cost = 9;

			output = 细剑.class;
			outQuantity = 1;
		}

	}
}
