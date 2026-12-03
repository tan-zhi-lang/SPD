

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;

public class 锁精环 extends Trinket {

	{
		image = ItemSpriteSheet.锁精环;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}
	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(strength()),
								kw2(生命())
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(strength(0)),
								kw2(生命(0))
							   );
		}
	}


	public static float strength(){
		return strength(trinketLevel(锁精环.class));
	}

	public static float strength(int level){
		if (level < 0){
			return 0;
		} else {
			return 1+level;
		}
	}

	public static float 生命(){
		return 生命(trinketLevel(锁精环.class));
	}

	public static float 生命(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.8f-0.4f*level;
		}
	}
}
