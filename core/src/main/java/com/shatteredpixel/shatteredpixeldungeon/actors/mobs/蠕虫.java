package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.sprites.蠕虫动画;
import com.watabou.noosa.audio.Sample;

public class 蠕虫 extends Mob {

		{
			spriteClass = 蠕虫动画.class;

			HP=HT= 45;
			defenseSkill = 13;
			viewDistance = 6;


			EXP= 7;
			maxLvl= 15;
			properties.add(Property.动物);
		}

		@Override
		public int attackSkill(Char target) {
			return 22;
		}

		@Override
		public float min() {
			return 7;
		}

		@Override
		public float max() {
			return 23;
		}

	@Override
	public void damage(float dmg,Object 来源){
		super.damage(dmg,来源);
		if(isAlive()&&来源 instanceof Char c){
			Sample.INSTANCE.play(Assets.Sounds.蠕虫);
			ScrollOfTeleportation.范围瞬移(this,c.pos,6);
			Dungeon.level.occupyCell(this);
		}
	}
	@Override
	public String description() {
		return Messages.get(this, "desc", 6);
	}

	@Override
	public float 最小防御(){
		return super.最小防御()+2;
	}
	@Override
	public float drRoll(){
		return super.drRoll()+6;
	}
}