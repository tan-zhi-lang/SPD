

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.弹射物;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.audio.Sample;

public class 黑8球 extends Weapon{
	
	{
		image = ItemSpriteSheet.黑8球;
		hitSound = Assets.Sounds.攻击棍;
		tier = 5;
		伤害=0.6f;
		
	}
	@Override
	public float pickupDelay() {
		return 0;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){

		if(defender!=null)
			弹射物.弹(attacker.pos,defender.pos,new 黑8球(),8,damage,()->{
				Sample.INSTANCE.play(Assets.Sounds.攻击棍);
		});
		return super.attackProc(attacker,defender,damage);
	}
}
