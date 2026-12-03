

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 玉龙 extends Weapon {

	{
		image = ItemSpriteSheet.玉龙;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.8f;
		
		冻结=0.15f;
		青光=true;
		青底色=true;
		tier = 5;
	}
}
