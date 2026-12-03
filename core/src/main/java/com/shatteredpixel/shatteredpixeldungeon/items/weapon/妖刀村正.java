

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.剑舞;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 妖刀村正 extends Weapon{

	{
		image = ItemSpriteSheet.妖刀村正;
		hitSound = Assets.Sounds.攻击砍;

		tier = 5;
		技能=new 剑舞();
		
		蓝光=true;
		蓝底色=true;
		延迟自动转=false;
		延迟= 0.5f;
	}

}
