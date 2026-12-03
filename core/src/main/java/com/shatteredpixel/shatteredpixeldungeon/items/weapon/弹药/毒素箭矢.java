

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfToxicGas;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.算法;

public class 毒素箭矢 extends 箭矢{

	{
		image = ItemSpriteSheet.绿色箭矢;

	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null&&defender.第x次防御==0)
			算法.修复效果(()->{
				Buff.affect(defender,Poison.class).set(damage);
			});
		return super.attackProc(attacker,defender,damage);
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{箭矢.class,
					PotionOfToxicGas.class,};
			inQuantity = new int[]{5,1,};

			cost = 1;

			output = 毒素箭矢.class;
			outQuantity = 5;
		}

	}
}
