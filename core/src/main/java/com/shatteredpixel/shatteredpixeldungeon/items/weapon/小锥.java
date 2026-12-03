

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.破击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 小锥 extends Weapon{

	{
		image = ItemSpriteSheet.小锥;
		hitSound = Assets.Sounds.攻击刺;
		技能=new 破击();

		延迟=0.8f;
		
		tier = 2;
	}
}
