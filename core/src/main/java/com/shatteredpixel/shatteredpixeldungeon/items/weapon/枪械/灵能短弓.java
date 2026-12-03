

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.LiquidMetal;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.灵能箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 灵能短弓 extends 短弓{
	
	{
		image = ItemSpriteSheet.灵能短弓;

		枪伤= 1.35f;
		tier = 3;
		子弹 = new 灵能箭矢();
		image2 = ItemSpriteSheet.蓝色箭矢;
		hitSound2 = Assets.Sounds.攻击灵箭;
		无限子弹=true;
		掉落子弹=false;
	}

	@Override
	public float 伤害(){
		return super.伤害()*阶3伤害;
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{短弓.class,
					LiquidMetal.class,
					秘银.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 9;

			output = 灵能短弓.class;
			outQuantity = 1;
		}

	}
}
