

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 血腥生肉 extends Trinket {

	{
		image = ItemSpriteSheet.血腥生肉;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(概率()),
									kw2(饥饿()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",

								kw2(概率(0)),
								kw2(饥饿(0)*100)
							   );
		}
	}

	public static int 概率(){
		return 概率(trinketLevel(血腥生肉.class));
	}

	public static int 概率(int level){
		if (level < 0){
			return 0;
		} else {
			return 12-2*level;
		}
	}

	public static float 饥饿(){
		return 饥饿(trinketLevel(血腥生肉.class));
	}

	public static float 饥饿(int level){
		if (level < 0){
			return 1;
		} else {
			return 1.15f+0.15f*level;
		}
	}

}
