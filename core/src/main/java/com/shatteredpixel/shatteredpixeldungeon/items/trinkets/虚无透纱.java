

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 虚无透纱 extends Trinket {

	{
		image = ItemSpriteSheet.虚无透纱;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",

								kw2(100*增加()),
								kw2(100*减少())
							   );
		} else {
			return Messages.get(this,"stats_desc",

								kw2(100*增加(0)),
								kw2(100*减少(0))
							   );
		}
	}

	public static float 增加(){
		return 增加(trinketLevel(虚无透纱.class));
	}

	public static float 增加(int level){
		if (level < 0){
			return 0;
		} else {
			return 6+6*level;
		}
	}

	public static float 减少(){
		return 减少(trinketLevel(虚无透纱.class));
	}

	public static float 减少(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.1f-0.05f*level;
		}
	}

}
