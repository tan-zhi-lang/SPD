

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 爪 extends 手套{

	{
		image = ItemSpriteSheet.爪;
		hitSound = Assets.Sounds.爪;

		延迟= 0.5f;
		技能=new 连击();
		Bleeding=0.15f;

		tier = 2;
	}


}
