

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 魔法飞刀 extends Trinket {

	{
		image = ItemSpriteSheet.魔法飞刀;
		金光=true;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this, "stats_desc",
								kw2(投掷()),
									kw2(魔力()));
		} else {
			return Messages.get(this, "stats_desc",
								kw2(投掷(0)),
									kw2(魔力(0)));
		}
	}

	public static float 投掷(){
		return 投掷(trinketLevel(魔法飞刀.class));
	}

	public static float 投掷(int level){
		if (level < 0){
			return 1;
		} else {
			return 1.5f + 0.335f*level;
		}
	}
	public static float 魔力(){
		return 魔力(trinketLevel(魔法飞刀.class));
	}

	public static float 魔力(int level){
		if (level < 0){
			return 0;
		} else {
			return -0.03f-0.04f*level;
		}
	}

}
