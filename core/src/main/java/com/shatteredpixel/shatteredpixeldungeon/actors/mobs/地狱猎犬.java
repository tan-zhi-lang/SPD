

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.灵焰;
import com.shatteredpixel.shatteredpixeldungeon.sprites.地狱猎犬动画;
import com.watabou.utils.Random;

public class 地狱猎犬 extends Mob {
	
	{
		spriteClass = 地狱猎犬动画.class;

		HP=HT= 100;
		defenseSkill = 20;
		speed=2f;
		EXP= 12;
		maxLvl= 25;

		properties.add(Property.动物);
	}

	@Override
	public float attackDelay(){
		return super.attackDelay()/2f;
	}

	@Override
	public float min() {
		return 17;
	}

	@Override
	public float max() {
		return 27;
	}

	@Override
	protected boolean act(){
		Buff.affect(this,灵焰.class).extend(2);
		return super.act();
	}

	@Override
	public void damage(float dmg,Object 来源){
		if(来源 instanceof 灵焰)dmg=0;
		super.damage(dmg,来源);
	}

	@Override
	public float attackProc(Char enemy,float damage){
		if (damage > 0&&Random.Int(2)==0) {
			Buff.affect(this,灵焰.class).reignite(this);
		}

		return super.attackProc(enemy,damage);
	}
	
	@Override
	public int attackSkill(Char target) {
		return 34;
	}
	
	@Override
	public float drRoll() {
		return super.drRoll()+10;
	}
}
