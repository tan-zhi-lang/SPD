

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 中国国旗 extends Trinket {

	{
		image = ItemSpriteSheet.中国国旗;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this, "stats_desc",
								kw2(100*(1-受伤())),
								kw2(100*移速()));
		} else {
			return Messages.get(this, "stats_desc",
								kw2(100*(1-受伤(0))),
								kw2(100*移速(0)));
		}
	}

	public static float 移速(){
		return 移速(trinketLevel(中国国旗.class));
	}

	public static float 移速(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.92f - 0.04f*level;
		}
	}
	public static float 受伤(){
		return 受伤(trinketLevel(中国国旗.class));
	}

	public static float 受伤(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.85f - 0.05f*level;
		}
	}

}
