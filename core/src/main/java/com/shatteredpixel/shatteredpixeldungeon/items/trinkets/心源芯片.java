

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 心源芯片 extends Trinket {

	{
		image = ItemSpriteSheet.心源芯片;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(主要()),
								kw2(其他()));
		} else {
			return Messages.get(this,"stats_desc",
								kw2(主要(0)),
									kw2(其他(0)));
		}
	}

	public static float 主要(){
		return 主要(trinketLevel(心源芯片.class));
	}

	public static float 主要(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.02f + 0.01f*level;
		}
	}
	public static float 其他(){
		return 其他(trinketLevel(心源芯片.class));
	}

	public static float 其他(int level){
		if (level < 0){
			return 0;
		} else {
			return -0.5f-0.5f*level;
		}
	}

}
