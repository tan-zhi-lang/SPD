

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 阴阳棋子 extends Weapon{
	
	{
		image = ItemSpriteSheet.阴阳棋子;
		hitSound = Assets.Sounds.棋子落子;
		tier = 5;
		伤害=0.5f;
		
	}
	@Override
	public float pickupDelay() {
		return 0;
	}
}
