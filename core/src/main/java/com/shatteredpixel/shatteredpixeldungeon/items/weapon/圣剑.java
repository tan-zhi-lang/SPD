

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 圣剑 extends Weapon{
	{
		image = ItemSpriteSheet.圣剑;
		hitSound = Assets.Sounds.攻击砍;
		
		黄底色=true;
		黄光=true;
		伤害=0.8f;
		魔法=0.3f;
		tier=5;
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage){

		if(defender!=null&&defender.恶魔亡灵()){
			damage*=1.75f;
		}
		return super.attackProc(attacker,defender,damage);
	}
}
