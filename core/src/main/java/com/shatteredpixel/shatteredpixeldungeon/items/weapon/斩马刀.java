

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.劈斩;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 斩马刀 extends Weapon {

	{
		image = ItemSpriteSheet.斩马刀;
		hitSound = Assets.Sounds.Greatsword;
		延迟=1.5f;
		tier = 4;
		技能=new 劈斩();
	}

}
