

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 暗夜之剑 extends Weapon{
	{
		image = ItemSpriteSheet.暗夜之剑;
		hitSound = Assets.Sounds.CURSED;
		伤害=1.68f;
		延迟=1f/1.68f;
		延迟自动转=false;
		黑底色=true;
		tier=5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(Dungeon.hero()&&!Dungeon.白天())damage*=1.45f;
		else damage/=1.45f;
		return super.attackProc(attacker,defender,damage);
	}
}
