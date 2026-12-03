

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.防御姿态;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Quarterstaff extends Weapon {

	{
		image = ItemSpriteSheet.QUARTERSTAFF;
		hitSound = Assets.Sounds.棍棒;
		
		
		技能=new 防御姿态();
		伤害= 0.7f;
		tier = 2;
		具备防御=true;
	}

}
