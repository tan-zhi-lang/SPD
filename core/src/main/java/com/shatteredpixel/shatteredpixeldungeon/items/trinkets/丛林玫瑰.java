

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 丛林玫瑰 extends Trinket {

	{
		image = ItemSpriteSheet.丛林玫瑰;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",kw2(100*概率()),
								kw2(100*减少())
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(100*概率(0)),
								kw2(100*减少(0))
							   );
		}
	}

	public static float 减少(){
		return 减少(trinketLevel(丛林玫瑰.class));
	}

	public static float 减少(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.03f-0.03f*level;
		}
	}

	public static float 概率(){
		return 概率(trinketLevel(丛林玫瑰.class));
	}

	public static float 概率(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.1f+0.05f*level;
		}
	}

}
