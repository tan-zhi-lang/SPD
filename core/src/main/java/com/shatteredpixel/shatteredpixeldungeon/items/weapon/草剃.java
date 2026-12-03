

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.LiquidMetal;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.PathFinder;

public class 草剃 extends Weapon {

	{
		image = ItemSpriteSheet.草剃;
		hitSound = Assets.Sounds.叶子;
		
		伤害= 0.8f;

		
		绿底色=true;
		tier = 5;
	}
	
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null)
		for (int n : PathFinder.NEIGHBOURS8){
			int cell=attacker.pos+n;
			Dungeon.level.pressCellgrass(cell);
		}
		return super.attackProc( attacker, defender, damage );
	}

}