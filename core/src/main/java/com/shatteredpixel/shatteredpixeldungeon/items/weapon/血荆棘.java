

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 血荆棘 extends Weapon{
	{
		image = ItemSpriteSheet.血荆棘;
		hitSound = Assets.Sounds.攻击刺;
		吸血=0.12f;
		伤害=0.7f;

		血光=true;
		红底色=true;
		tier=5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null)attacker.damage(attacker.生命(0.05f));
		return super.attackProc( attacker, defender, damage );
	}
}
