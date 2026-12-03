

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 锯齿剑 extends Weapon{
	{
		image = ItemSpriteSheet.锯齿剑;
		hitSound = Assets.Sounds.Greatsword;
		Bleeding=0.4f;
		伤害=0.8f;
		
		蓝底色=true;
		tier=5;
	}

}
