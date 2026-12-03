

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 封印之杖 extends Weapon{
	
	{
		image = ItemSpriteSheet.封印之杖;
		hitSound = Assets.Sounds.攻击锤;
		tier = 5;
		魔法=0.3f;
		伤害= 0.7f;
		
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null)
			damage+=(defender.最小防御()+defender.drRoll());
		return super.attackProc( attacker, defender, damage );
	}


}
