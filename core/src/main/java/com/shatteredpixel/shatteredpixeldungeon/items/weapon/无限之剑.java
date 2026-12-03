

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.斩击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 无限之剑 extends Weapon{

	{
		image = ItemSpriteSheet.无限之剑;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.5f;
		技能=new 斩击();

		紫光=true;
		紫底色=true;
		tier = 5;
	}

	@Override
	public int level(){
		return super.level()+3;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage) {

		damage*=(float)(Math.pow(1.05f, 1+强化等级()));
		return super.attackProc( attacker, defender, damage );
	}
}
