

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.割草;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Sickle extends Weapon {

	{
		image = ItemSpriteSheet.SICKLE;
		hitSound = Assets.Sounds.攻击砍;
		
		技能=new 割草();
		tier = 1;
		延迟= 1.3f;
	}
}
