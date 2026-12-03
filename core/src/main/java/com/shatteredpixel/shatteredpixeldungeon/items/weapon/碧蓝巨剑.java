

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.斩击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 碧蓝巨剑 extends Weapon{

	{
		image = ItemSpriteSheet.碧蓝巨剑;
		hitSound = Assets.Sounds.Greatsword;
		
		
		技能=new 斩击();
		专属=true;
		tier = 1;
		延迟= 1.3f;

	}

}
