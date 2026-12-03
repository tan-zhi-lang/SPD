

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;

public class 闪亮石 extends Trinket {

	{
		image = ItemSpriteSheet.闪亮石;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}
	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(Regeneration()),
								kw2(移速()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(Regeneration(0)),
								kw2(移速(0)*100)
							   );
		}
	}


	public static float Regeneration(){
		return Regeneration(trinketLevel(闪亮石.class));
	}

	public static float Regeneration(int level){
		if (level < 0){
			return 0;
		} else {
			return 1+0.5f*level;
		}
	}

	public static float 移速(){
		return 移速(trinketLevel(闪亮石.class));
	}

	public static float 移速(int level){
		if (level < 0){
			return 1;
		} else {
			return 0.85f-0.05f*level;
		}
	}
}
