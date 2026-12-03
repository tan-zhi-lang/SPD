

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;


import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.群魔乱舞;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Whip extends Weapon {

	{
		image = ItemSpriteSheet.WHIP;
		hitSound = Assets.Sounds.鞭子;
		技能=new 群魔乱舞();
		

		tier = 3;
		伤害= 0.7f;
//		连招范围=3;
		范围 = 3;
	}

}
