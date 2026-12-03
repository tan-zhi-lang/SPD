

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.刺击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 长矛 extends Weapon{

	{
		image = ItemSpriteSheet.SPEAR;
		hitSound = Assets.Sounds.长枪;
		
		技能=new 刺击();
		tier = 1;
		专属=true;
		
		延迟= 1.3f;
//		连招范围=2;
		范围 = 2;
	}

}
