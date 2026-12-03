

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.斩击;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Longsword extends Weapon{
	
	{
		image = ItemSpriteSheet.LONGSWORD;
		hitSound = Assets.Sounds.攻击砍;
		
		技能=new 斩击();

		tier = 3;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{Sword.class,
					秘银.class,};
			inQuantity = new int[]{1,1,};

			cost = 9;

			output = Longsword.class;
			outQuantity = 1;
		}

	}
}
