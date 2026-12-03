

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.突刺;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Katana extends Weapon {

	{
		image = ItemSpriteSheet.KATANA;
		hitSound = Assets.Sounds.攻击砍;
		延迟=1.2f;
		技能=new 突刺();
		tier = 3;
		具备防御=true;
	}
}
