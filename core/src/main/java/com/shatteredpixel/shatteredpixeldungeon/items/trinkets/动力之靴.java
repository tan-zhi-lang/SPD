

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 动力之靴 extends Trinket {

	{
		image = ItemSpriteSheet.动力之靴;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(增加()),
									kw2(减少())
							   );
		} else {
			return Messages.get(this,"stats_desc",

								kw2(增加(0)),
									kw2(减少(0))
							   );
		}
	}

	public static float 增加(){
		return 增加(trinketLevel(动力之靴.class));
	}

	public static float 增加(int level){
		if (level < 0){
			return 0;
		} else {
			return 2.5f+2.5f*level;
		}
	}

	public static float 减少(){
		return 减少(trinketLevel(动力之靴.class));
	}

	public static float 减少(int level){
		if (level < 0){
			return 0;
		} else {
			return -0.5f-0.5f*level;
		}
	}

}
