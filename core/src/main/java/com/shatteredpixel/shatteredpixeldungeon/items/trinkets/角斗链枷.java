

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 角斗链枷 extends Trinket {

	{
		image = ItemSpriteSheet.角斗链枷;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(100*暴击率()),
									kw2(100*减少())
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(100*暴击率(0)),
								kw2(100*减少(0))
							   );
		}
	}

	public static float 减少(){
		return 减少(trinketLevel(角斗链枷.class));
	}

	public static float 减少(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.9f-0.05f*level;
		}
	}

	public static float 暴击率(){
		return 暴击率(trinketLevel(角斗链枷.class));
	}

	public static float 暴击率(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.2f+0.1f*level;
		}
	}

}
