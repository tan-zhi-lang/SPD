

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.重击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Mace extends Weapon{

	{
		image = ItemSpriteSheet.MACE;
		hitSound = Assets.Sounds.锤打;
		
		技能=new 重击();

		tier = 1;
		伤害=0.7f;
	}


}
