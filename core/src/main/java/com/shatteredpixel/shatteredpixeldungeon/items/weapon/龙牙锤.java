

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.重击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 龙牙锤 extends Weapon{

	{
		image = ItemSpriteSheet.龙牙锤;
		hitSound = Assets.Sounds.锤打;
		伤害=0.7f;
		技能=new 重击();

		紫光=true;
		紫底色=true;
		tier = 5;
	}

}
