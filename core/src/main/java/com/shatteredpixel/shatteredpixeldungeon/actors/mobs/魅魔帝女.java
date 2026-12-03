

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.魅魔帝女动画;

public class 魅魔帝女 extends Succubus {

	{
		spriteClass = 魅魔帝女动画.class;

		HP=HT= 100;
		defenseSkill = 25;
		viewDistance = 8;

		EXP= 15;
		maxLvl= 27;

		lootChance = 0.5f;
	}

	@Override
	public float min() {
		return 30;
	}
	@Override
	public float max() {
		return 40;
	}

	@Override
	public int attackSkill(Char target) {
		return 44;
	}

	@Override
	public float drRoll() {
		return super.drRoll()+12;
	}
}
