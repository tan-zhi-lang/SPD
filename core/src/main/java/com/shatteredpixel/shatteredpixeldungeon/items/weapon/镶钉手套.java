

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 镶钉手套 extends 手套{

	{
		image = ItemSpriteSheet.镶钉手套;

		延迟= 0.5f;
		技能=new 连击();
		tier = 1;
	}
}
