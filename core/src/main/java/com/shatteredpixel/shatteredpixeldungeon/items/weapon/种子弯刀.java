

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 种子弯刀 extends Weapon{
	{
		maximage = ItemSpriteSheet.maxitem.种子弯刀;
		hitSound = Assets.Sounds.攻击砍;
		伤害= 0.8f;
		Bleeding=0.15f;
		绿底色=true;
		tier=5;
	}

}
