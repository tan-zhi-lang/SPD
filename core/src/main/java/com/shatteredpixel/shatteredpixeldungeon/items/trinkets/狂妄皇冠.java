

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 狂妄皇冠 extends Trinket {

	{
		image = ItemSpriteSheet.CROWN;
		金光=true;
		黄底色=true;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public int value(){
		return 160;
	}
	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(增加()),
									kw2(攻击()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",

								kw2(增加(0)),
									kw2(攻击(0)*100)
							   );
		}
	}

	public static int 增加(){
		return 增加(trinketLevel(狂妄皇冠.class));
	}

	public static int 增加(int level){
		if (level < 0){
			return 0;
		} else {
			return 1+level;
		}
	}

	public static float 攻击(){
		return 攻击(trinketLevel(狂妄皇冠.class));
	}

	public static float 攻击(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.1f+0.03f*level;
//			return (0.05f+0.05f*level)*(1+(Dungeon.hero()&&Dungeon.hero.hasbuff(击杀累计.class)?
//												  Dungeon.hero.buff(击杀累计.class).count/100f:0));
		}
	}

}
