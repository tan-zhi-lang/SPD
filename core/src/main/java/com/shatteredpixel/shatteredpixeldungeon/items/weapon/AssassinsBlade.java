

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.背刺;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class AssassinsBlade extends Weapon {

	{
		image = ItemSpriteSheet.ASSASSINS_BLADE;
		hitSound = Assets.Sounds.攻击刺;

		延迟=0.8f;
		伏击=0.3f;
		
		
		靛底色=true;
		技能=new 背刺();

		tier = 5;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{锯齿匕首.class,
					PotionOfInvisibility.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = AssassinsBlade.class;
			outQuantity = 1;
		}

	}

}