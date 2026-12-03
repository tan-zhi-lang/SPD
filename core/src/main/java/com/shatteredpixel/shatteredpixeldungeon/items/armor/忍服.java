

package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 忍服 extends Armor {

	{
		image = ItemSpriteSheet.忍服;
		换甲=Assets.Sounds.皮甲;
		嬗变= false;
		专属=true;
	}

	public 忍服(){
		super(1);
	}
	@Override
	public float strength(int lvl) {
		float req = strength(tier(), lvl)-1;
		if(isEquipped(Dungeon.hero)&&Dungeon.hero()){
            req-=Dungeon.hero.护甲力量;
        }
		if (神力){
			req -= 3;
		}
		
		return req;
	}
}