package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.交互;


import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.watabou.utils.Bundle;

public class 交互 extends Mob{
	{


		HP=HT= 1;


		state = PASSIVE;

		alignment = Alignment.NEUTRAL;

		properties.add(Property.IMMOVABLE);
		properties.add(Property.STATIC);
	}

	//0 是否有冷却：true=交互后需等 N 回合才能再交互，false=单纯交互
	public boolean 有动作 = false;

	private int 冷却回合 = 0; //1 剩余冷却回合，<=0 可交互

	//2 有冷却时的等待回合数，子类覆写
	public int 等待回合() {
		return 0;
	}

	@Override
	protected boolean act() {
		if (等待回合()>0 && 冷却回合 > 0) {
			if(冷却回合>=-等待回合())
			冷却回合--;
		}
		return super.act();
	}

	@Override
	public int defenseSkill(Char enemy) {
		return Char.INFINITE;
	}
	@Override
	public void damage(float dmg, Object 来源) {
	}

	@Override
	public boolean add( Buff buff) {
		return false;
	}
	@Override
	protected boolean getCloser(int target) {
		return false;
	}

	@Override
	protected boolean getFurther(int target) {
		return false;
	}
	@Override
	public boolean interact(Char c) {

		sprite.turnTo(pos,Dungeon.hero.pos);

		if (c != Dungeon.hero){
			return true;
		}
		if (等待回合()>0 && 冷却回合 > 0){
			return false; //3 冷却中，不可执行功能
		}
		if(c instanceof Hero hero) {
			if(有动作) {
				hero.sprite.operate(pos);

				hero.spendAndNext(attackDelay());
			}
			真交互(hero);
		}

		return true; //4 可执行功能
	}

	public void 真交互(Hero hero) {

		if (等待回合()>0){
			冷却回合 = 等待回合();
		}
	}

	private static final String COOLDOWN = "cooldown";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(COOLDOWN, 冷却回合);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		冷却回合 = bundle.getInt(COOLDOWN);
	}
}
