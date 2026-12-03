

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 巨大蟹钳 extends Trinket {

	{
		image = ItemSpriteSheet.巨大蟹钳;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2((1-受到())*100),
								kw2(减少()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",

								kw2((1-受到(0))*100),
									kw2(减少(0)*100)
							   );
		}
	}

	public static float 受到(){
		return 受到(trinketLevel(巨大蟹钳.class));
	}

	public static float 受到(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.95f-0.05f*level;
		}
	}

	public static float 减少(){
		return 减少(trinketLevel(巨大蟹钳.class));
	}

	public static float 减少(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.94f-0.03f*level;
		}
	}

}
