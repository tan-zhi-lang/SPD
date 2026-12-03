

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 耐力叶子 extends Trinket {

	{
		image = ItemSpriteSheet.耐力叶子;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}
	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(耐力()),
								kw2(暴击())
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(耐力(0)),
								kw2(暴击(0))
							   );
		}
	}


	public static float 耐力(){
		return 耐力(trinketLevel(耐力叶子.class));
	}

	public static float 耐力(int level){

		if (level < 0){
			return 1;
		} else {
			return 1.3f+0.15f*level;
		}
	}

	public static float 暴击(){
		return 暴击(trinketLevel(耐力叶子.class));
	}

	public static float 暴击(int level){
		if (level < 0){
			return 1;
		} else {
			return 1.1f-0.5f*level;
		}
	}
}
