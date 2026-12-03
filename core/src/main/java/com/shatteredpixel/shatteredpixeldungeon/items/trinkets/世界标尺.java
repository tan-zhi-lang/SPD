

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 世界标尺 extends Trinket {

	{
		image = ItemSpriteSheet.世界标尺;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(范围()),
									kw2(100*减少())
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(范围(0)),
									kw2(100*减少(0))
							   );
		}
	}

	public static float 减少(){
		return 减少(trinketLevel(世界标尺.class));
	}

	public static float 减少(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.9f-0.05f*level;
		}
	}

	public static float 范围(){
		return 范围(trinketLevel(世界标尺.class));
	}

	public static float 范围(int level){
		if (level < 0){
			return 0;
		} else {
			return 1+level;
		}
	}

}
