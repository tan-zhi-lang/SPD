

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 小刀 extends Weapon{
	
	{
		image = ItemSpriteSheet.小刀;
		hitSound = Assets.Sounds.攻击刺;

		延迟=0.8f;
		tier = 1;
	}

}
