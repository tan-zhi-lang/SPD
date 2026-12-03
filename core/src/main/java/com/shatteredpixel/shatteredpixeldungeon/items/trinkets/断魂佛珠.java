

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 断魂佛珠 extends Trinket {

	{
		image = ItemSpriteSheet.断魂佛珠;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(回血()),
									kw2(敏捷()));
		} else {
			return Messages.get(this,"stats_desc",
								kw2(回血(0)),
									kw2(敏捷(0)));
		}
	}

	public static float 回血(){
		return 回血(trinketLevel(断魂佛珠.class));
	}

	public static float 回血(int level){
		if (level < 0){
			return 0;
		} else {
			return 5+5*level;
		}
	}
	public static float 敏捷(){
		return 敏捷(trinketLevel(断魂佛珠.class));
	}

	public static float 敏捷(int level){
		if (level < 0){
			return 0;
		} else {
			return -0.5f-0.5f*level;
		}
	}

}
