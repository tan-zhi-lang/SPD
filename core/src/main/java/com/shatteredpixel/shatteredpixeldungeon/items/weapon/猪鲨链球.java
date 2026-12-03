

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfAquaticRejuvenation;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.甩击;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 猪鲨链球 extends Weapon {

	{
		image = ItemSpriteSheet.猪鲨链球;
		hitSound = Assets.Sounds.锤打;
		
		技能=new 甩击();
		tier = 5;
//		连招范围=2;
		范围 = 2;
		延迟= 1.3f;
	}


	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{Flail.class,
					ElixirOfAquaticRejuvenation.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 猪鲨链球.class;
			outQuantity = 1;
		}

	}
	

}
