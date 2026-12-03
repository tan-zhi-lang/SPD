

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.潜行;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 真铜短剑 extends Weapon{

	{
		image = ItemSpriteSheet.真铜短剑;
		hitSound = Assets.Sounds.攻击砍;


		
		橙底色=true;

		延迟=0.8f;
		
		技能=new 潜行();

		tier = 5;

	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null&&defender.nobuff(Poison.class))
			Buff.affect(defender,Poison.class).set(Math.round(damage*0.3f));
		return super.attackProc( attacker, defender, damage );
	}

}
