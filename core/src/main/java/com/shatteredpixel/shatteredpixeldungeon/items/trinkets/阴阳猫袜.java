

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 阴阳猫袜 extends Trinket {

	{
		maximage = ItemSpriteSheet.maxitem.阴阳猫袜;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}

	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",

								惊醒(),
					kw2(移速()*100),
					kw2(饥饿()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",

								惊醒(0),
					kw2(移速(0)*100),
								kw2(饥饿(0)*100)
							   );
		}
	}

	public static int 惊醒(){
		return 惊醒(trinketLevel(阴阳猫袜.class));
	}

	public static int 惊醒(int level){
		if (level < 0){
			return 0;
		} else {
			return 0-1*level;
		}
	}


	public static float 移速(){
		return 惊醒(trinketLevel(阴阳猫袜.class));
	}

	public static float 移速(int level){
		if (level < 0){
			return 0;
		} else {
			return -0.08f-0.04f*level;
		}
	}
	public static float 饥饿(){
		return 惊醒(trinketLevel(阴阳猫袜.class));
	}

	public static float 饥饿(int level){
		if (level < 0){
			return 0;
		} else {
			return 0.12f-0.06f*level;
		}
	}


}
