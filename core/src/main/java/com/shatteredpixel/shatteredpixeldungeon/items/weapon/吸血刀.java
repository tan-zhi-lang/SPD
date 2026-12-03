

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.嗜血;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 吸血刀 extends Weapon{
	
	{
		image = ItemSpriteSheet.吸血刀;
		hitSound = Assets.Sounds.攻击刺;

		血光 = true;
		红底色 = true;
		
		专属=true;

		延迟=0.8f;
		吸血=0.03f;
		技能=new 嗜血();
		
		tier = 1;
	}
}
