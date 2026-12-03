

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Cripple;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class Bolas extends Weapon{
	
	{
		image = ItemSpriteSheet.BOLAS;
		
		伤害=0.7f;
		Bleeding=0.15f;
		范围=3;
		tier = 3;
	}
	
	
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null&&defender.第x次防御==1){
			Buff.prolong( defender, Cripple.class, Cripple.DURATION/2 );
		}
		return super.attackProc( attacker, defender, damage );
	}
}
