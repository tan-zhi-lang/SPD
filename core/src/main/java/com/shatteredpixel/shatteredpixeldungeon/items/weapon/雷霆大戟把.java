

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.天雷;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.刺击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.audio.Sample;

public class 雷霆大戟把 extends Weapon{

	{
		image = ItemSpriteSheet.雷霆大戟把;
		hitSound = Assets.Sounds.长枪;
		
		技能=new 刺击();
		tier = 5;
		蓝光=true;
		蓝底色=true;

		延迟= 1.5f;
//		连招范围=2;
		范围 = 2;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null)
			new 天雷(defender.pos,()->{
				Sample.INSTANCE.play(Assets.Sounds.天雷);
				defender.damage(damage);
			});
		return super.attackProc(attacker,defender,damage);
	}
}
