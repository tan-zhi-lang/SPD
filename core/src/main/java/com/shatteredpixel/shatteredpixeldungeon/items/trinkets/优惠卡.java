

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 优惠卡 extends Trinket {

	{
		image = ItemSpriteSheet.优惠卡;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this, "stats_desc",
								kw2(100 *打折()),
									kw2(100 *获取())
							   );
		} else {
			return Messages.get(this, "stats_desc",
								kw2(100 *打折(0)),
									kw2(100 *获取(0))
							   );
		}
	}

	public static float 打折(){
		return 打折(trinketLevel(优惠卡.class));
	}

	public static float 打折(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.9f-0.1f*level;
		}
	}
	public static float 获取(){
		return 获取(trinketLevel(优惠卡.class));
	}

	public static float 获取(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.95f-0.05f*level;
		}
	}

}
