

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 金铲铲 extends Weapon {

	{
		image = ItemSpriteSheet.金铲铲;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.7f;

		金光=true;
		黄底色=true;
		tier = 5;
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {

		if(defender!=null)
		if(attacker instanceof Hero hero&&hero.hasbuff(Hunger.class))
			hero.buff(Hunger.class).吃饭(damage*0.3f);

		return super.attackProc( attacker, defender, damage );
	}

}
