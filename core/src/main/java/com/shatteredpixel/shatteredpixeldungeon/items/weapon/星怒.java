

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.天降;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.坠牢之星;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 星怒 extends Weapon{
	{
		maximage = ItemSpriteSheet.maxitem.星怒;
		hitSound = Assets.Sounds.坠星;

		粉底色=true;
		tier=5;
	}

	@Override
	public float attackProc(Char attacker, Char defender, float damage) {
		if(defender!=null)
			天降.落(defender.pos,new 坠牢之星(),()->{
					defender.damage(damage*0.45f);
			});
		return super.attackProc(attacker, defender, damage);
	}
}
