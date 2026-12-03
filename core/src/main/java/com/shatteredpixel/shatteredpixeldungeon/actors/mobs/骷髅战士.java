

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Sword;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Greatsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Longsword;
import com.shatteredpixel.shatteredpixeldungeon.sprites.骷髅战士动画;
import com.watabou.utils.Random;

public class 骷髅战士 extends Skeleton {
	
	{
		spriteClass = 骷髅战士动画.class;

		HP=HT= 40;
		EXP= 10;

		loot=Random.oneOf(Sword.class,Longsword.class,Greatsword.class);

		properties.add(Property.UNDEAD);
		properties.add(Property.INORGANIC);
	}

	@Override
	public float 暴击率(){
		return super.暴击率()+0.1f;
	}
	@Override
	public float min() {
		return 5;
	}
	@Override
	public float max() {
		return 20;
	}
}
