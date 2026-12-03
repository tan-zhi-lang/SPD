

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.圣银箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 圣银十字弩 extends 十字弩{
	
	{
		image = ItemSpriteSheet.圣银十字弩;
		
		tier = 5;
		子弹 = new 圣银箭矢();
		image2 = ItemSpriteSheet.白色箭矢;

		
		白底色=true;
		白光=true;
		无限子弹=true;
		掉落子弹=false;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null)defender.damage(defender.HT(0.045f));
		return super.attackProc(attacker,defender,damage);
	}
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{炼金动力十字弩.class,
					秘银.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 圣银十字弩.class;
			outQuantity = 1;
		}

	}
}
