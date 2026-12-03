

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 丢失纹理 extends Trinket {

	{
		image = ItemSpriteSheet.丢失纹理;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}
	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(概率()*100),
								kw2(移速())
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(概率(0)*100),
								kw2(移速(0))
							   );
		}
	}


	public static float 概率(){
		return 概率(trinketLevel(丢失纹理.class));
	}

	public static float 概率(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.1f+0.05f*level;
		}
	}

	public static float 移速(){
		return 移速(trinketLevel(丢失纹理.class));
	}

	public static float 移速(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.98f-0.02f*level;
		}
	}
}
