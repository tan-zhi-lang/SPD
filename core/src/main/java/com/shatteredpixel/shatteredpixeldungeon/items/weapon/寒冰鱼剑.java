

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 寒冰鱼剑 extends Weapon {

	{
		image = ItemSpriteSheet.寒冰鱼剑;
		hitSound = Assets.Sounds.攻击砍;
		
		冻结=0.2f;
		青底色=true;
		tier = 5;
	}
}
