

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 白带 extends 手套{

	{
		image = ItemSpriteSheet.白带;

		tier = 1;
		延迟= 0.5f;
		专属=true;

		技能=new 连击();

	}

}
