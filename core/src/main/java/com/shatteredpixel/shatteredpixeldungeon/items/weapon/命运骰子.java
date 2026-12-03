

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.utils.Random;

public class 命运骰子 extends Weapon{

	{
		image = ItemSpriteSheet.命运骰子1;
		
		tier = 5;
		伤害= 0.6f;
		专属=true;
		白底色=true;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		int x=Random.Int(1,6);

		if(x==1)
			image = ItemSpriteSheet.命运骰子1;
		if(x==2)
			image = ItemSpriteSheet.命运骰子2;
		if(x==3)
			image = ItemSpriteSheet.命运骰子3;
		if(x==4)
			image = ItemSpriteSheet.命运骰子4;
		if(x==5)
			image = ItemSpriteSheet.命运骰子5;
		if(x==6)
			image = ItemSpriteSheet.命运骰子6;

		damage*=x;
		return super.attackProc(attacker,defender,damage);
	}
}
