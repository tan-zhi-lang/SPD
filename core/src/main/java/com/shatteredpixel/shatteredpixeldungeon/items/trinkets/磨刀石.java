

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 磨刀石 extends Trinket {

	{
		image = ItemSpriteSheet.磨刀石;
		白光=true;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(100*增加()),
									kw2(strength())
							   );
		} else {
			return Messages.get(this,"stats_desc",

								kw2(100*增加(0)),
								kw2(strength(0))
							   );
		}
	}

	public static float 增加(){
		return 增加(trinketLevel(磨刀石.class));
	}

	public static float 增加(int level){
		if (level < 0){
			return 1;
		} else {
			return 1.1f+0.05f*level;
		}
	}

	public static float strength(){
		return strength(trinketLevel(磨刀石.class));
	}

	public static float strength(int level){
		if (level < 0){
			return 0;
		} else {
			return 2+2*level;
		}
	}

}
