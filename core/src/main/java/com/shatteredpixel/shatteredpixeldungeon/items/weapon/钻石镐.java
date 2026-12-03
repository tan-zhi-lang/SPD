

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.镐击;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 钻石镐 extends Pickaxe {
	
	{
		image = ItemSpriteSheet.钻石镐;

		

		青光=true;
		青底色=true;
		技能=new 镐击();

		物品 = false;
		嬗变= true;

		tier = 5;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{Pickaxe.class,
					木棍.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 钻石镐.class;
			outQuantity = 1;
		}

	}
}
