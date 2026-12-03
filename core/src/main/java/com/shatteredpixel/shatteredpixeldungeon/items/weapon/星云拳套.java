

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLevitation;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 星云拳套 extends 手套{
	{
		image = ItemSpriteSheet.星云拳套;
		hitSound = Assets.Sounds.攻击棍;
		技能=new 连击();
		延迟= 0.5f;
		魔法=0.15f;

		
		粉光=true;
		粉底色=true;
		tier=5;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe{

		{
			inputs=new Class[]{Gauntlet.class,
					PotionOfLevitation.class,
					器灵.class,};
			inQuantity=new int[]{1,
					1,1,};

			cost=15;

			output=星云拳套.class;
			outQuantity=1;
		}
	}
}
