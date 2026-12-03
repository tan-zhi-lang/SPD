package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.水蛭动画;
import com.watabou.noosa.audio.Sample;

public class 水蛭 extends Mob {

		{
			spriteClass = 水蛭动画.class;

			HP=HT= 8;
			defenseSkill = 2;
			viewDistance = 6;

			EXP= 2;
			maxLvl= 7;
			properties.add(Property.动物);
		}

		@Override
		public int attackSkill(Char target) {
			return 10;
		}

		@Override
		public float min() {
			return 1;
		}

		@Override
		public float max() {
			return 5;
		}

	@Override
	public float 吸血(){
		return super.吸血()+0.6f;
	}


	@Override
	public float attackProc(Char enemy,float damage){
		Sample.INSTANCE.play(Assets.Sounds.蠕虫);
		return super.attackProc(enemy,damage);
	}

	@Override
	protected boolean act(){
			if(在水中()){
				回百分比血(0.2f);
			}
		return super.act();
	}
}