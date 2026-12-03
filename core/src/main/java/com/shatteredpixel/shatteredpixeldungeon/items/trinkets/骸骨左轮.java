

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 骸骨左轮 extends Trinket {

	{
		image = ItemSpriteSheet.骸骨左轮;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(伤害()*100),
									kw2(减少()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",

								kw2(伤害(0)*100),
									kw2(减少(0)*100)
							   );
		}
	}

	public static float 伤害(){
		return 伤害(trinketLevel(骸骨左轮.class));
	}

	public static float 伤害(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.06f+0.03f*level;
		}
	}

	public static float 减少(){
		return 减少(trinketLevel(骸骨左轮.class));
	}

	public static float 减少(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.03f-0.01f*level;
		}
	}

}
