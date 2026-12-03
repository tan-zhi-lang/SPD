

package com.shatteredpixel.shatteredpixeldungeon.items.trinkets;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;

public class Tmod extends Trinket {

	{
		image = ItemSpriteSheet.Tmod;
	}

	@Override
	protected int upgradeEnergyCost() {
		
		return 6+2*level();
	}
	@Override
	public String statsDesc() {
		if (isIdentified()){
			return Messages.get(this,"stats_desc",
								kw2(综合属性()),
								kw2(Regeneration()*100)
							   );
		} else {
			return Messages.get(this,"stats_desc",
								kw2(综合属性(0)),
								kw2(Regeneration(0)*100)
							   );
		}
	}


	public static float 综合属性(){
		return 综合属性(trinketLevel(Tmod.class));
	}

	public static float 综合属性(int level){

		if(更改玩法.使用()<=0)return 0;
		if (level < 0){
			return 0;
		} else {
			return 0.04f+0.2f*level;
		}
	}

	public static float Regeneration(){
		return Regeneration(trinketLevel(Tmod.class));
	}

	public static float Regeneration(int level){
		if(更改玩法.使用()<=0)return 1;
		if (level < 0){
			return 1;
		} else {
			return 0.85f-0.05f*level;
		}
	}
}
