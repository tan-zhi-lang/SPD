

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.刺击;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 裂天剑 extends Weapon{
	{
		image = ItemSpriteSheet.裂天剑;
		hitSound = Assets.Sounds.攻击砍;
		
		青光=true;
		青底色=true;
		伤害=0.8f;
		范围=3;
		技能=new 刺击();
		tier=5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage) {

		if(defender!=null){
			Ballistica b=new Ballistica(attacker.pos,defender.pos,Ballistica.IGNORE_SOFT_SOLID);

			for (int i : b.subPath(2, b.dist)){
				Char ch = Actor.findChar(i);
				if (ch != null&&ch.isAlive())
					ch.damage(damage*0.4f);
			}
		}
		return super.attackProc( attacker, defender, damage );
	}
}
