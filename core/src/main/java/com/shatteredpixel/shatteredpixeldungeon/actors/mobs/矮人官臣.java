package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.UndeadSprite;

public class 矮人官臣 extends Skeleton {
		{
			spriteClass = UndeadSprite.class;
			HP=HT= 100;
			defenseSkill = 25;
			EXP= 11;
			maxLvl= 21;
			爆炸min=10;
			爆炸max=20;
		}
	@Override
	public float min() {
		return 22;
	}
	@Override
	public float max() {
		return 28;
	}

	@Override
	public int attackSkill(Char target) {
		return 28;
	}

	@Override
	public float drRoll() {
		return super.drRoll()+10;
	}

}