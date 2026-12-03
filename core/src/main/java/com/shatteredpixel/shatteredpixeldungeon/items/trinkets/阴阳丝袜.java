

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.Random;

public class 阴阳丝袜 extends Trinket {

	{
		maximage = ItemSpriteSheet.maxitem.阴阳丝袜;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",

								概率()
							   );
		} else {
			return Messages.get(this,"stats_desc",

								概率(0)
							   );
		}
	}

	public static int 概率(){
		return 概率(trinketLevel(阴阳丝袜.class));
	}

	public static int 概率(int level){
		if (level < 0){
			return 0;
		} else {
			return 60+5*level;
		}
	}

	public static float 移速(){
		if(Random.Int(1)==0)
			return 2;
		else
			return 0.5f;
	}

}
