

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 绿箭口香糖 extends Trinket {

	{
		image = ItemSpriteSheet.绿箭口香糖;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}
	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(不饿()),
								kw2(移速()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(不饿(0)),
								kw2(移速(0)*100)
							   );
		}
	}


	public static float 不饿(){
		return 不饿(trinketLevel(绿箭口香糖.class));
	}

	public static float 不饿(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.45f+0.2f*level;
		}
	}

	public static float 移速(){
		return 移速(trinketLevel(绿箭口香糖.class));
	}

	public static float 移速(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.96f-0.02f*level;
		}
	}
}
