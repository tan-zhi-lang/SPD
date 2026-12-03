

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 圣金之沙 extends Trinket {

	{
		image = ItemSpriteSheet.圣金之沙;
		金光=true;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								
								100*获得(),
								
								100*减少()
							   );
		} else {
			return Messages.get(this,"stats_desc",
								
								100*获得(0),
								
								100*减少(0)
							   );
		}
	}

	public static float 获得(){
		return 获得(trinketLevel(圣金之沙.class));
	}

	public static float 获得(int level){
		if (level < 0){
			return 0;
		} else {
			return 1+level;
		}
	}

	public static float 减少(){
		return 减少(trinketLevel(圣金之沙.class));
	}

	public static float 减少(int level){
		if (level < 0){
			return 0;
		} else {
			return -0.25f-0.25f*level;
		}
	}

}
