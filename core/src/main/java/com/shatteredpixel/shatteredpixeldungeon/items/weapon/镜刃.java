

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 镜刃 extends Weapon{

	{
		image = ItemSpriteSheet.镜刃;
		hitSound = Assets.Sounds.镜刃;

		专属=true;
		伤害=0.8f;
		魔法=0.15f;
		tier = 1;
		
		能量价值=2;

	}

}
