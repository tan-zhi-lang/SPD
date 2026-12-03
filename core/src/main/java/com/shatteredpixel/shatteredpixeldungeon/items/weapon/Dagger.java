

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.背刺;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Dagger extends Weapon{
	
	{
		image = ItemSpriteSheet.DAGGER;

		hitSound = Assets.Sounds.攻击刺;

		延迟=0.8f;

		技能=new 背刺();
		tier = 2;
		

	}
}
