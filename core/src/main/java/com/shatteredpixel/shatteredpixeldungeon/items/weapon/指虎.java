

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 指虎 extends 手套{
	
	{
		image = ItemSpriteSheet.指虎;
		hitSound = Assets.Sounds.攻击刺;

		延迟= 0.5f;
		Bleeding=0.15f;
		
		技能=new 连击();

		tier = 1;
	}
	
}
