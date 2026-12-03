

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRetribution;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.横扫;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 死神镰刀 extends Weapon{

	{
		image = ItemSpriteSheet.死神镰刀;
		hitSound = Assets.Sounds.死神镰刀;
		
		技能=new 横扫();
		
		
		tier = 5;
		延迟= 1.5f;
		
		靛光=true;
		靛底色=true;
	}
	
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(attacker instanceof Hero hero&&hero.符文("升级死神镰刀"))damage*=attacker.暴击伤害();
		if(defender!=null&&defender.残血()){
			damage*=attacker.暴击伤害();
		}
		return super.attackProc( attacker, defender, damage );
	}

	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{WarScythe.class,
					ScrollOfRetribution.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 死神镰刀.class;
			outQuantity = 1;
		}

	}


}
