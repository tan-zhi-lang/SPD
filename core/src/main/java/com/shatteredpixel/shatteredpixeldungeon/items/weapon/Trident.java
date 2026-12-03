

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.刺击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Trident extends Weapon{
	
	{
		image = ItemSpriteSheet.TRIDENT;
		hitSound = Assets.Sounds.长枪;
		
		技能=new 刺击();
		延迟= 1.1f;
//		连招范围=2;
		范围 = 2;
		
		tier = 4;
	}

}
