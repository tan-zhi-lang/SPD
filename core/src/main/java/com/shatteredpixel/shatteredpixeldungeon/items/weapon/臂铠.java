

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 臂铠 extends 手套{

	{
		image = ItemSpriteSheet.臂铠;

		延迟= 0.5f;
		tier = 1;

		专属=true;
		
		技能=new 连击();

		具备防御=true;

	}
	

}
