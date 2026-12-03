

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.嗜血;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 饮血之剑 extends Weapon{
	{
		image = ItemSpriteSheet.饮血之剑;
		hitSound = Assets.Sounds.Greatsword;
		tier=5;
		伤害=0.8f;

		血光=true;
		红底色=true;
		技能=new 嗜血();
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{Greatsword.class,
					PotionOfHealing.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 饮血之剑.class;
			outQuantity = 1;
		}

	}
}
