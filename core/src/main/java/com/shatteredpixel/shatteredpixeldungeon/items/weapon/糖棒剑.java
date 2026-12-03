

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRecharging;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 糖棒剑 extends Weapon{
	{
		maximage = ItemSpriteSheet.maxitem.糖棒剑;
		hitSound = Assets.Sounds.攻击砍;

		tier=5;
	}

	@Override
	public float attackProc(Char attacker, Char defender, float damage) {
		if(defender!=null&&attacker instanceof Hero hero){

			hero.belongings.charge(0.5f); //2 turns worth
			ScrollOfRecharging.charge(hero);
		}
		return super.attackProc(attacker, defender, damage);
	}
}
