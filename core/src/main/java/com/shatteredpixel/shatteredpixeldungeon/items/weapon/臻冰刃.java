

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfFrost;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.背刺;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 臻冰刃 extends Weapon {

	{
		image = ItemSpriteSheet.臻冰刃;
		hitSound = Assets.Sounds.攻击刺;

		延迟=0.8f;
		冻结=0.15f;
		
		技能=new 背刺();
		
		青底色=true;
		tier = 5;
	}
	
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null){
			if(defender.hasbuff(Chill.class)||defender.hasbuff(Frost.class)){
				damage*=1.75f;
			}
		}
			return super.attackProc( attacker, defender, damage );
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{锯齿匕首.class,
					PotionOfFrost.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 臻冰刃.class;
			outQuantity = 1;
		}

	}
}