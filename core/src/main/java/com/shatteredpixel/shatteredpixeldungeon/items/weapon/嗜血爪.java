

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 嗜血爪 extends 手套{
	
	{
		image = ItemSpriteSheet.嗜血爪;
		技能=new 连击();
		tier = 1;
		延迟= 0.5f;

		Bleeding= 0.15f;
		专属=true;


		血光 = true;
		红底色= true;

	}
	
}
