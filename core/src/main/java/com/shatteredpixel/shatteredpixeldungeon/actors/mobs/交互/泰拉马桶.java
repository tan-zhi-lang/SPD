package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.交互;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.food.大便;
import com.shatteredpixel.shatteredpixeldungeon.sprites.泰拉马桶动画;

public class 泰拉马桶 extends 交互 {

	{
		spriteClass = 泰拉马桶动画.class;
		有动作=true;
	}

	@Override
	public void 真交互(Hero hero) {
		if(hero.hasbuff(Hunger.class)&&hero.buff(Hunger.class).level>Hunger.饱食上限()-50) {
			hero.buff(Hunger.class).吃饭(-50);

			Dungeon.level.dropRandomCell(new 大便(), pos);
		}
		super.真交互(hero);
	}
}
