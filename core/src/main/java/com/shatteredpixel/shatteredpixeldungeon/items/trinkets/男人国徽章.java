

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 男人国徽章 extends Trinket {

	{
		image = ItemSpriteSheet.男人国徽章;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this, "stats_desc",
								kw2(100*strength()),
								kw2(受伤()));
		} else {
			return Messages.get(this, "stats_desc",
								kw2(100*strength(0)),
									kw2(受伤(0)));
		}
	}

	public static float strength(){
		return strength(trinketLevel(男人国徽章.class));
	}

	public static float strength(int level){
		if (level < 0){
			return 1;
		} else {
			return 1.15f+ 0.075f*level;
		}
	}
	public static float 受伤(){
		return 受伤(trinketLevel(男人国徽章.class));
	}

	public static float 受伤(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.5f + 0.5f*level;
		}
	}

}
