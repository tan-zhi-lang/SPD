

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.BlobImmunity;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 隐名刀 extends Weapon{
	{
		image = ItemSpriteSheet.隐名刀;
		hitSound = Assets.Sounds.攻击砍;

		tier=5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null)
			Buff.刷新(attacker,BlobImmunity.class,5);
		return super.attackProc(attacker,defender,damage);
	}
}
