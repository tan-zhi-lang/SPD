

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.无头骑士杰克南瓜;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 无头骑士剑 extends Weapon{
	{
		maximage = ItemSpriteSheet.maxitem.无头骑士剑;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.8f;
		橙底色=true;
		tier=5;
	}

	@Override
	public float attackProc(Char attacker, Char defender, float damage) {
		if(defender!=null){
			无头骑士杰克南瓜.配置(attacker, damage, 1);
		}
		return super.attackProc(attacker, defender, damage);
	}
}
