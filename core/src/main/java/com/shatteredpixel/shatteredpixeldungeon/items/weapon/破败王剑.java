

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.嗜血;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 破败王剑 extends Weapon{
	{
		image = ItemSpriteSheet.破败王剑;
		hitSound = Assets.Sounds.Greatsword;
		tier=5;
		伤害=0.8f;
		吸血=0.08f;
		
		青底色=true;
		技能=new 嗜血();
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null&&attacker instanceof Hero hero&&hero.符文("升级破败王剑"))
			damage+=defender.HT(0.035f);
		if(defender!=null){
			if(defender.第x次防御==1)
			damage+=defender.HT(0.15f);

			damage+=defender.生命(0.08f);
		}
		return super.attackProc( attacker, defender, damage );
	}

}
