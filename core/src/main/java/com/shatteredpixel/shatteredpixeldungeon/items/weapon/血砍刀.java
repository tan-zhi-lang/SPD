

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.劈斩;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 血砍刀 extends Weapon{
	
	{
		image = ItemSpriteSheet.血砍刀;
		hitSound = Assets.Sounds.攻击砍;
		tier = 1;
		延迟=0.8f;
		Bleeding=0.15f;
		专属=true;
		技能=new 劈斩();
		
		

		红底色 = true;
	}
	
}
