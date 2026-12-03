

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Kunai extends Weapon{
	
	{
		image = ItemSpriteSheet.KUNAI;
		hitSound = Assets.Sounds.攻击刺;

		延迟=0.8f;
		tier = 3;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		Badges.解锁女忍();
		return super.attackProc(attacker,defender,damage);
	}
}
