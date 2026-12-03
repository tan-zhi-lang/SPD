

package com.shatteredpixel.shatteredpixeldungeon.items.food;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hex;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Slow;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vulnerable;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Weakness;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 噩梦粮食 extends Food {

	{
		image = ItemSpriteSheet.噩梦粮食;
		energy = Hunger.HUNGRY/3f*2; //100 food value
		黑底色=true;

	}

	@Override
	public float eatingTime(){
		return super.eatingTime()-1;
	}

	@Override
	protected void satisfy(Hero hero) {
		Buff.affect(hero,Weakness.class,5);
		Buff.affect(hero,Vulnerable.class,5);
		Buff.affect(hero,Slow.class,5);
		Buff.affect(hero,Hex.class,5);
		super.satisfy(hero);
	}

	@Override
	public int value() {
		return 0;
	}
}
