

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 世界光源 extends Trinket {

	{
		image = ItemSpriteSheet.世界光源;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}
	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(光照()),
								kw2(刷怪()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(光照(0)),
								kw2(刷怪(0)*100)
							   );
		}
	}


	public static int 光照(){
		return 光照(trinketLevel(世界光源.class));
	}

	public static int 光照(int level){
		if (level < 0){
			return 0;
		} else {
			return 1+level;
		}
	}

	public static float 刷怪(){
		return 刷怪(trinketLevel(世界光源.class));
	}

	public static float 刷怪(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.9f-0.05f*level;
		}
	}
}
