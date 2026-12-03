

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 蝙蝠棒 extends Weapon{
	{
		image = ItemSpriteSheet.蝙蝠棒;
		hitSound = Assets.Sounds.BAT;
		tier=5;
		伤害=0.6f;
		
		靛底色=true;
		吸血=0.15f;
	}
}
