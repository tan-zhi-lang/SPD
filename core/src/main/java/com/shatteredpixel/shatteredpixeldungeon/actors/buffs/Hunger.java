/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.仓鼠之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.极肚之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfChallenge;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.SaltCube;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.血腥生肉;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.阴阳猫袜;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.地裂镰;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.寒冰镖;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.火焰剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.闪电双截棍;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.levels.VaultLevel;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.简易轻松;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;

public class Hunger extends Buff implements Hero.Doom {

	public static final float HUNGRY	= 300f;
	public static final float STARVING	= 450f;

	public static final float 饱腹线	= STARVING;
	public static final float 饥饿线	= HUNGRY/2f;

	public float level = 饱食上限();

	private static final String LEVEL			= "level";

	private float healingLeft;

	private float percentHealPerTick;
	private float flatHealPerTick;
	private static final String LEFT = "left";
	private static final String PERCENT = "percent";
	private static final String FLAT = "flat";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle(bundle);
		bundle.put( LEVEL, level );

		bundle.put(LEFT, healingLeft);
		bundle.put(PERCENT, percentHealPerTick);
		bundle.put(FLAT, flatHealPerTick);
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		level = bundle.getFloat( LEVEL );

		healingLeft = bundle.getFloat(LEFT);
		percentHealPerTick = bundle.getFloat(PERCENT);
		flatHealPerTick = bundle.getFloat(FLAT);
	}
	protected int color;
	protected int rays;
	@Override
	public void fx(boolean on) {
		if(target instanceof Hero hero){
			if(hero.符文("黄金忍者")&&(
					hero.belongings.hasItem(火焰剑.class)&&
					hero.belongings.hasItem(地裂镰.class)&&
					hero.belongings.hasItem(寒冰镖.class)&&
					hero.belongings.hasItem(闪电双截棍.class)
			)){
				rays=5;
				color=0xFFFF00;
			}
			if(hero.英精英雄!=-1){
				rays=5;
				switch(hero.英精英雄){
					case 0:
						color=0xFF8800;
						break;
					case 1:
						color=0x8800FF;
						break;
					case 2:
						color=0x00FF00;
						break;
					case 3:
						color=0x0088FF;
						break;
					case 4:
						color=0xFFFF00;
						break;
					case 5:
						color=0x111111;
						break;
					case 6:
						color=0xb2f2ff;
						break;
					case 7:
						color=0xFFFFFF;
						break;
					case 8:
						color=0xFF2222; //a little white helps it stick out from background
						break;
				}
			}
		}

		if (on) target.sprite.aura( color, rays );
		else target.sprite.clearAura();
	}
	public float 饥饿伤害(){
		if(Dungeon.hero.种族天赋.equals("不死族"))return 0;
		if(Dungeon.简易轻松(简易轻松.健康饥饿))return 0;
		float x=0.5f*
				((float)Math.sqrt(target.HT(0.0005f))+
				 (float)Math.sqrt(target.已损失生命(0.0005f)));
		return x;
	}
	public static float 饥饿速度(){
		if(Dungeon.更改玩法(更改玩法.简单模式))return 0;
		float x=1;

		x+=阴阳猫袜.饥饿();
		if(Dungeon.hero.subClass(HeroSubClass.先天饭桶)) x*=2f;
		if (Dungeon.hero.buff(Shadows.class) != null){
			x /= 2;
		}
		if(Dungeon.符文("短跑壮如牛长跑瘦如猴"))
			x *= Dungeon.hero.speed();
		if(Dungeon.符文("大胃王"))
			x /= 3;
		if(Dungeon.符文("树懒转世"))
			x /= 2;
		if(Dungeon.符文("我是瘦子"))x/=4f;
		x*=SaltCube.hungerGainMultiplier();
		x*=血腥生肉.饥饿();
		x*=极肚之戒.饥饿速度(Dungeon.hero);
		return x;
	}
	@Override
	public boolean act() {

		if (target.isAlive() && target instanceof Hero hero) {
			if(healingLeft>0){
				真吃饭(healingThisTick());
				healingLeft-=healingThisTick();
			}

			boolean 不饥饿=false;
			if (Dungeon.level.locked
				||SPDSettings.intro()
				||target.buff(ScrollOfChallenge.ChallengeArena.class)!=null){
				不饥饿=true;
			}
			if(Dungeon.更改玩法(更改玩法.塔防地牢)){
				不饥饿=true;
			}
			if(不饥饿){
				spend(TICK);
				return true;
			}

			if (isStarving()) {//level<=0时

				if (饥饿伤害() > 0){
					hero.damage(饥饿伤害(), this);
				}

			} else {

				if (饱腹()){
					if(Dungeon.更改玩法(更改玩法.规则怪谈))target.damage(target.HT(0.15f));
				}

				float hungerDelay = 饥饿速度();
				float newLevel = level - hungerDelay;

				if (newLevel <= 0) {

					hero.interrupt();
					GLog.红(Messages.get(this,"onstarving"));
					newLevel = 0;

				} else if (newLevel <= 饥饿线 && level > 饥饿线) {

					hero.interrupt();
					GLog.橙(Messages.get(this,"onhungry"));

					if (!Document.ADVENTURERS_GUIDE.isPageRead(Document.GUIDE_FOOD)){
						GameScene.flashForDocument(Document.ADVENTURERS_GUIDE, Document.GUIDE_FOOD);
					}

				}
				level = newLevel;

			}
			spend( TICK );

		} else {

			diactivate();

		}

		return true;
	}

	public static float 吃饭效果() {
		float energy=1;

		if(Dungeon.hero.subClass(HeroSubClass.先天饭桶)) energy/=2f;

		if(Dungeon.hero.heroClass(HeroClass.狼卜))energy/=2f;
		if (Dungeon.isChallenged(Challenges.NO_FOOD)){
			energy /= 2f;
		}
		if(Dungeon.符文("细嚼慢咽"))energy*=2;
		if(Dungeon.hero.天赋(Talent.暴饮暴食))
		energy +=Dungeon.hero.pointsInTalent(Talent.暴饮暴食,0.5f);
		if(Dungeon.hero.天赋(Talent.大饱口福))
		energy +=Dungeon.hero.pointsInTalent(Talent.大饱口福,0.25f);

		return energy;
	}
	public void 吃饭(float energy ) {
		setHeal(energy, 0.5f, 0);
	}
	public void 真吃饭(float energy) {
		if(Dungeon.hero()){
			energy*=吃饭效果();
		}
		affectHunger( energy, false );
	}
	public void affectHunger(float energy, boolean overrideLimits ) {
		if(target instanceof Hero hero){
			float oldLevel = level;
			float newLevel = level + energy;

			if (energy > 0 && newLevel > 饱食上限()){
				float 溢出 = newLevel - 饱食上限();
				if(hero.符文("吃胀到了")){
					hero.回血(溢出);
				}
				newLevel = 饱食上限();
			}
			if (newLevel < 0 && !overrideLimits) {
				newLevel = 0;
			}

			level = newLevel;

			if (energy < 0 && oldLevel > 饥饿线 && level <= 饥饿线){
				GLog.橙(Messages.get(this,"onhungry"));
			} else if (energy < 0 && oldLevel > 0 && level <= 0){
				GLog.红(Messages.get(this,"onstarving"));
				target.damage( 饥饿伤害(), this );
			}

			Talent.吃饭时(hero,energy/300f);

		BuffIndicator.refreshHero();
		}
	}
	private float healingThisTick(){
		float heal = GameMath.gate(1,
								   Math.round(healingLeft * percentHealPerTick) + flatHealPerTick,
								   healingLeft);

		return heal;
	}

	public void setHeal(float amount, float percentPerTick, float flatPerTick){
		//multiple sources of healing do not overlap, but do combine the best of their properties
		healingLeft = Math.max(healingLeft, amount);
		percentHealPerTick = Math.max(percentHealPerTick, percentPerTick);
		flatHealPerTick = Math.max(flatHealPerTick, flatPerTick);
	}


	public void increaseHeal( int amount ){
		healingLeft += amount;
	}


	@Override
	public int icon() {
		if (isStarving()) {
			return BuffIndicator.STARVATION;
		} else if (饥饿()) {
			return BuffIndicator.HUNGER;
		} else if (饱腹()) {
			return BuffIndicator.WELL_FED;
		} else {
			return BuffIndicator.NONE;
		}
	}

	@Override
	public String name() {
		if (isStarving()) {
			return Messages.get(this, "starving");
		} else if (饥饿()) {
			return Messages.get(this, "hungry");
		} else {
			return Messages.get(this, "wellfed");
		}
	}

	@Override
	public String desc() {
		String result;
		if (isStarving()) {
			result = Messages.get(this, "desc_intro_starving");
		} else if (饥饿()) {
			result = Messages.get(this, "desc_intro_hungry");
		} else {
			result = Messages.get(this, "desc_intro_wellfed");
		}

		result += Messages.get(this, "desc");

		return result;
	}

	@Override
	public void onDeath() {

		Badges.validateDeathFromHunger();

		Dungeon.fail( this );
		GLog.红(Messages.get(this,"ondeath"));
	}
	public boolean 饥饿(){
		return level < 饥饿线;
	}
	public boolean isStarving() {
		return level <= 0;
	}

	public boolean 饱腹() {
		return level > 饱腹线;
	}

	public float hunger() {
		return level;
	}

	public float 饥饿状态() {
		return level/Hunger.饱食上限();
	}

	public static float 饱食上限() {
		float x=HUNGRY*2;

		if(Dungeon.符文("大胃王"))x+=600;

		if(Dungeon.hero())
			x+=仓鼠之戒.饱腹(Dungeon.hero);

		if(Dungeon.hero())
		if(Dungeon.hero.天赋(Talent.大饱口福))
			x +=Dungeon.hero.pointsInTalent(Talent.大饱口福,150);
		return x;
	}

}
