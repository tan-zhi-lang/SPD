

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.ElixirOfAquaticRejuvenation;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.刺击;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 蘑菇长矛 extends Weapon{
	
	{
		image = ItemSpriteSheet.蘑菇长矛;
		hitSound = Assets.Sounds.长枪;
		
		技能=new 刺击();
		
		蓝底色=true;
		延迟= 1.3f;
//		连招范围=2;
		范围 = 2;
		
		tier = 5;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{Trident.class,
					ElixirOfAquaticRejuvenation.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 蘑菇长矛.class;
			outQuantity = 1;
		}

	}
}
