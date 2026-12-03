

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.弹射物;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.audio.Sample;

public class 明星篮球 extends Weapon{
	
	{
		image = ItemSpriteSheet.明星篮球;
		hitSound = Assets.Sounds.篮球;
		tier = 5;
		伤害=0.6f;
		橙底色=true;
		
	}
	@Override
	public float pickupDelay() {
		return 0;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){

		if(defender!=null)
			弹射物.弹(attacker.pos,defender.pos,new 明星篮球(),3,damage*2.5f,()->{
				Sample.INSTANCE.play(Assets.Sounds.篮球);
		});
		return super.attackProc(attacker,defender,damage);
	}
}
