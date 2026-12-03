

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 臭虎爪 extends 手套{

	{
		image = ItemSpriteSheet.臭虎爪;
		hitSound = Assets.Sounds.爪;

		技能=new 连击();
		伤害= 0.5f;
		延迟=0.35f;
		
		红底色=true;
		tier = 5;
	}


}
