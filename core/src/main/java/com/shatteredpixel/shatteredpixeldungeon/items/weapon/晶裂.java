

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.PathFinder;

public class 晶裂 extends Weapon{
	{
		image = ItemSpriteSheet.晶裂;
		hitSound = Assets.Sounds.晶裂;
		伤害=0.8f;

		靛底色=true;
		粉光=true;
		tier=5;
	}

	@Override
	public float attackProc(Char attacker, Char defender, float damage) {
		if(defender!=null)
			for (int n : PathFinder.范围4){
				Char c= Actor.findChar(attacker.pos+n);
				if(c!=null){
					c.damage(damage*1.45f);
				}
			}
		return super.attackProc( attacker, defender, damage );
	}
}
