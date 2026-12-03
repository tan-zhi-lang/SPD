

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 虚哭神去 extends Weapon{
	{
		image = ItemSpriteSheet.虚哭神去;
		hitSound = Assets.Sounds.攻击砍;
		吸血=0.1f;
		伤害=0.8f;

		血光 = true;
		红底色=true;
		tier=5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null){
			damage+=attacker.生命(0.06f);
			attacker.damage(attacker.生命(0.02f));
		}
		return super.attackProc( attacker, defender, damage );
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{狼筅.class,
					Katana.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 虚哭神去.class;
			outQuantity = 1;
		}

	}
}
