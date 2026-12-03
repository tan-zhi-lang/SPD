

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.火毒;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 流火 extends Weapon{
	{
		image = ItemSpriteSheet.流火;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.8f;
		tier=5;
		橙光=true;
		橙底色=true;
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null&&defender.nobuff(火毒.class))
			Buff.affect(defender,火毒.class).reignite(defender);
		return super.attackProc( attacker, defender, damage );
	}
}
