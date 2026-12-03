

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 无影剑 extends Weapon{
	{
		image = ItemSpriteSheet.无影剑;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.8f;
		
		白底色=true;
		tier=5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage) {

		if(attacker instanceof Hero hero){
			if(hero.符文("升级无影剑"))
				damage*=1.2f;
		}
		damage*=1.3f;
		return super.attackProc( attacker, defender, damage );
	}
}
