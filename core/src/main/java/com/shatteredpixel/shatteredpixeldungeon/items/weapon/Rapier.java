

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.突刺;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Rapier extends Weapon{

	{
		image = ItemSpriteSheet.RAPIER;
		hitSound = Assets.Sounds.刺剑;
		tier = 1;
		延迟=0.8f;
		
		技能=new 突刺();
		专属=true;
		
		具备防御=true;

	}


}
