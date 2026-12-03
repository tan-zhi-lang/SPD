

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 奇袭终刃 extends Weapon{
	{
		image = ItemSpriteSheet.奇袭终刃;
		hitSound = Assets.Sounds.镜刃;

		范围=5;


		彩光=true;
		靛底色=true;
		tier=5;
	}

	@Override
	public float 伤害(){
		return super.伤害()*阶5伤害;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null){
			defender.damage(defender.HT((Badges.isUnlocked(Badges.Badge.VICTORY)?0.2f:0.15f)));
		}
		return super.attackProc(attacker,defender,damage);
	}
}
