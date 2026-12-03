

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.无头骑士杰克南瓜;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.Random;

public class 腐化灾兵 extends Weapon{

	{
		image = ItemSpriteSheet.腐化灾兵;
		hitSound = Assets.Sounds.长枪;

		tier = 5;
		专属=true;
		
		绿底色=true;
		伤害= 0.8f;
//		连招范围=2;
		范围 = 2;
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null){
			int 数量=1;
			int 随机=Random.Int(1,100);
			if(随机==100){
				数量=15;
			}else if(随机>67){
				数量=4;
			}else if(随机>33){
				数量=3;
			}else{
				数量=2;
			}
			无头骑士杰克南瓜.配置(attacker, damage*0.45f, 数量);
		}
		return super.attackProc( attacker, defender, damage );
	}

}
