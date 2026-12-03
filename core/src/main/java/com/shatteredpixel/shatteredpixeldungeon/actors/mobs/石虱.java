package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.石虱动画;
import com.watabou.noosa.audio.Sample;

public class 石虱 extends Mob {

		{
			spriteClass = 石虱动画.class;

			HP=HT= 30;
			defenseSkill = 45;
			speed=2;

			EXP= 8;
			maxLvl= 16;
			properties.add(Property.昆虫);
		}

	@Override
	public float attackDelay(){
		return super.attackDelay()*0.75f;
	}

	@Override
	public float attackProc(Char enemy,float damage){
		Sample.INSTANCE.play(Assets.Sounds.蟑螂);
		return super.attackProc(enemy,damage);
	}

	@Override
		public int attackSkill(Char target) {
			return 16;
		}

		@Override
		public float min() {
			return 6;
		}

		@Override
		public float max() {
			return 21;
		}

	@Override
	public float drRoll(){
		return super.drRoll()+6;
	}
}