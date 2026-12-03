

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.大杀四方;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.PathFinder;

public class 半月刃 extends Weapon{

	{
		image = ItemSpriteSheet.半月刃;
		hitSound = Assets.Sounds.Greatsword;
		技能=new 大杀四方();

		延迟= 1.3f;
		tier = 3;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null)
		for (int n : PathFinder.NEIGHBOURS8){
			Char c= Actor.findChar(attacker.pos+n);
			if(c!=null){
				c.damage(damage,this);
			}
		}
		return super.attackProc( attacker, defender, damage );
	}
}
