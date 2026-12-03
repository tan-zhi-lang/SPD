package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.交互;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.sprites.附魔日晷动画;

public class 附魔日晷 extends 交互 {

	{
		spriteClass = 附魔日晷动画.class;
		有动作=true;
	}

	@Override
	public int 等待回合() {
		return 60*24;
	}

	@Override
	public void 真交互(Hero hero) {
		Dungeon.地牢天数++;
		super.真交互(hero);
	}
}
