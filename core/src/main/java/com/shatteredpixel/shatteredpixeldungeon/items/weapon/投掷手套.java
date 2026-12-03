

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.连击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 投掷手套 extends 手套{
	{
		image = ItemSpriteSheet.投掷手套;
		hitSound = Assets.Sounds.攻击棍;
		技能=new 连击();
		延迟= 0.5f;
		
		白底色=true;
		tier=5;
	}

}
