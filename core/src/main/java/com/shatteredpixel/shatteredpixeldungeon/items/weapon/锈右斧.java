

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.无情铁手;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 锈右斧 extends Weapon{

	{
		image = ItemSpriteSheet.锈右斧;
		hitSound = Assets.Sounds.Greatsword;
		延迟= 1.5f;

		
		橙底色=true;
		技能=new 无情铁手();

		tier = 5;
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null&&defender.nobuff(Poison.class))
			Buff.affect(defender,Poison.class).set(Math.round(damage*0.2f));
		return super.attackProc( attacker, defender, damage );
	}
	
}
