

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.暴伤;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 无尽之刃 extends Weapon{
	{
		image = ItemSpriteSheet.无尽之刃;
		hitSound = Assets.Sounds.Greatsword;
		tier=5;
		伤害=0.8f;
		
		黄底色=true;
		技能=new 暴伤();
	}
}
