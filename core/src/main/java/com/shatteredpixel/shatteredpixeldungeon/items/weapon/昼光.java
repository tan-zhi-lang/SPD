

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 昼光 extends Weapon{
	{
		image = ItemSpriteSheet.昼光;
		hitSound = Assets.Sounds.CURSED;
		延迟自动转=false;
		白底色=true;
		白光=true;
		tier=5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(Dungeon.hero()&&Dungeon.白天())damage*=2;
		else damage/=2;
		return super.attackProc(attacker,defender,damage);
	}
}
