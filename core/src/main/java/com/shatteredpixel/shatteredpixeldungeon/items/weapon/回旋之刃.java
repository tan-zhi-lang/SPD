

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 回旋之刃 extends Weapon{
	{
		image = ItemSpriteSheet.回旋之刃;
		hitSound = Assets.Sounds.攻击砍;

		伤害=0.8f;
		Bleeding=0.15f;
		
		白底色=true;
		tier=5;
	}

}
