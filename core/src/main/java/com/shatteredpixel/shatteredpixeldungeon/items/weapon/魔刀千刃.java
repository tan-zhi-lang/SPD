

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.突刺;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 魔刀千刃 extends Weapon {

	{
		image = ItemSpriteSheet.魔刀千刃;
		hitSound = Assets.Sounds.镜刃;

		技能=new 突刺();
		tier = 5;
		靛底色=true;
		靛光=true;
		具备防御=true;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		damage+=attacker.drRoll();
		return super.attackProc(attacker,defender,damage);
	}
}
