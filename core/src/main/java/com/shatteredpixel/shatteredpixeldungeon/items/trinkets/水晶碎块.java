

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 水晶碎块 extends Trinket {

	{
		image = ItemSpriteSheet.水晶碎块;
		紫光=true;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(100*护甲()),
									kw2(100*防御())
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(100*护甲(0)),
									kw2(100*防御(0))
							   );
		}
	}

	public static float 防御(){
		return 防御(trinketLevel(水晶碎块.class));
	}

	public static float 防御(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.95f-0.05f*level;
		}
	}

	public static float 护甲(){
		return 护甲(trinketLevel(水晶碎块.class));
	}

	public static float 护甲(int level){
		if (level < 0){
			return 1;
		} else {
			return 1.5f+0.2f*level;
		}
	}

}
