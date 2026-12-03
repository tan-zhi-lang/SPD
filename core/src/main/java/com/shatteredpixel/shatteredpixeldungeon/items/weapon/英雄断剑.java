

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 英雄断剑 extends Weapon{
	{
		image = ItemSpriteSheet.英雄断剑;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.8f;

		棕底色=true;
		tier=5;
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null)
			if(defender.老鬼()||defender.小老鬼()){
			}else
				damage*=1+Dungeon.区域()/2f;
		return super.attackProc( attacker, defender, damage );
	}
}
