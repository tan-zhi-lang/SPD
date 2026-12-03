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

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.TransmogRat;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.items.Amulet;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.Image;
import com.watabou.utils.Bundle;

public class AscensionChallenge extends Buff {

	public static float statModifier(Char ch){
		if (Dungeon.hero == null || Dungeon.hero.buff(AscensionChallenge.class) == null){
			return 1;
		}

		if (ch instanceof TransmogRat){
			ch = ((TransmogRat) ch).getOriginal();
		}

		if (ch.buff(AscensionBuffBlocker.class) != null){
			return 1f;
		}

		return modifyHeroSpeed(15);
	}

	//distant mobs get constantly beckoned to the hero at 2+ stacks
	public static void beckonEnemies(){
		if (Dungeon.hero.buff(AscensionChallenge.class) != null
				&& Dungeon.hero.buff(AscensionChallenge.class).stacks >= 2f){
			for (Mob m : Dungeon.level.mobs){
				if (m.alignment == Char.Alignment.ENEMY && m.distance(Dungeon.hero) > 8) {
					m.beckon(Dungeon.hero.pos);
				}
			}
		}
	}

	//mobs move at 2x speed when not hunting/fleeing at 4 stacks or higher
	public static float enemySpeedModifier(Mob m){
		if (Dungeon.hero.buff(AscensionChallenge.class) != null
				&& m.alignment == Char.Alignment.ENEMY
				&& Dungeon.hero.buff(AscensionChallenge.class).stacks >= 4f
				&& m.state != m.HUNTING && m.state != m.FLEEING){
			return modifyHeroSpeed(2f);
		}

		return 1;
	}

	//hero speed is halved and capped at 1x at 6+ stacks
	public static float modifyHeroSpeed(Hero hero){
		if (hero.buff(AscensionChallenge.class) != null
				&& hero.buff(AscensionChallenge.class).stacks >= 6f){
			return 1f/modifyHeroSpeed(2f);
		}

		return 1;
	}

	public static boolean qualifiedForPacifist(){
		if (Dungeon.hero.buff(AscensionChallenge.class) != null){
			return !Dungeon.hero.buff(AscensionChallenge.class).stacksLowered;
		}
		return false;
	}

	public static void processEnemyKill(Char enemy){
		AscensionChallenge chal = Dungeon.hero.buff(AscensionChallenge.class);
		if (chal == null) return;

		if (enemy instanceof TransmogRat){
			enemy = ((TransmogRat) enemy).getOriginal();
			if (enemy == null) return;
		}

		//only enemies that are boosted count
		if (enemy.buff(AscensionBuffBlocker.class) != null){
			return;
		}

		float oldStacks = chal.stacks;

		chal.stacks = Math.max(0, --chal.stacks);
		if (!chal.stacksLowered) {
			chal.stacksLowered = true;
			GLog.绿(Messages.get(AscensionChallenge.class,"weaken"));
		} else if (chal.stacks < 8f && (int)(chal.stacks/2) != (int)(oldStacks/2f)){
			GLog.绿(Messages.get(AscensionChallenge.class,"weaken"));
		}

		//if the hero is at the max level, grant them 10 effective xp per stack cleared
		// for the purposes of on-xp gain effects
		if (oldStacks > chal.stacks && Dungeon.hero.lvl == Hero.最大等级){
			if(enemy instanceof Mob mob)
			Dungeon.hero.earnExp(Math.round(
					AscensionCorruptResist(mob)*(oldStacks - chal.stacks)
										), chal.getClass());
		}

		BuffIndicator.refreshHero();
	}

	public static int AscensionCorruptResist(Mob m){
		//default to just using their EXP value if no ascent challenge is happening
		if (Dungeon.hero.buff(AscensionChallenge.class) == null){
			return m.EXP;
		}

		if (m instanceof TransmogRat){
			m = ((TransmogRat) m).getOriginal();
		}

		if (m.buff(AscensionBuffBlocker.class) != null){
			return m.EXP;
		}


		return Math.round(m.EXP*modifyHeroSpeed(13f));
	}
	public static float modifyHeroSpeed(float x){
		if(Dungeon.区域()==5)return 1;
//		if(Dungeon.区域()==4)return x;
//		if(Dungeon.区域()==3)return x;
//		if(Dungeon.区域()==2)return x;
//		if(Dungeon.区域()==1)return x;
		return (1+x/Dungeon.相对层数());
	}
	{
		revivePersists = true;
	}

	private float stacks = 0;
	private float damageInc = 0;

	private boolean stacksLowered = false;

	public void onLevelSwitch(){
		if (Dungeon.depth < Statistics.highestAscent){
			Statistics.highestAscent = Dungeon.depth;
			justAscended = true;
			if (Dungeon.bossLevel()){
				Dungeon.hero.回满血();
				Dungeon.hero.回满护甲();
				Dungeon.hero.buff(Hunger.class).吃饭(Hunger.饱食上限());
			} else {
				stacks += 2f;
				
				
				//doors locked by the hero are reset, to prevent blocking out enemies
				for (int i = 0; i < Dungeon.level.length(); i++){
					if (Dungeon.level.map[i] == Terrain.HERO_LKD_DR){
						Level.set(i, Terrain.DOOR, Dungeon.level);
					}
				}
				
				
				//clears any existing mobs from the level and adds one initial one
				//this helps balance difficulty between levels with lots of mobs left, and ones with few
				for (Mob mob : Dungeon.level.mobs.toArray( new Mob[0] )) {
					if (!mob.reset()) {
						Dungeon.level.mobs.remove( mob );
					}
				}
				Dungeon.level.spawnMob(12);

			}
		}
		if (Statistics.highestAscent < 20){
			for (Mob m : Dungeon.level.mobs.toArray(new Mob[0])){
				if (m instanceof Shopkeeper){
					((Shopkeeper) m).flee();
				}
			}
		}

	}

	//messages at boss levels only trigger on first ascent
	private boolean justAscended = false;

	public void saySwitch(){
		if (Dungeon.bossLevel()){
			if (justAscended) {
				GLog.绿(Messages.get(this,"break"));
				for (Char ch : Actor.chars()){
					if (ch instanceof DriedRose.GhostHero){
						((DriedRose.GhostHero) ch).sayAppeared();
					}
				}
			}
		} else {
			if (Dungeon.相对层数() == 1){
				GLog.n(Messages.get(this,"almost"));
			} else if (stacks >= 8f){
				GLog.n(Messages.get(this, "damage",kw2(stacks/25f)));
			} else if (stacks >= 6f){
				GLog.n(Messages.get(this, "slow"),kw2(1f/modifyHeroSpeed(1)));
			} else if (stacks >= 4f){
				GLog.n(Messages.get(this,"haste",kw2(modifyHeroSpeed(1))));
			} else if (stacks >= 2f){
				GLog.n(Messages.get(this, "beckon"));
			}
			if (stacks > 4 && !stacksLowered){
				GLog.黄(Messages.get(this,"weaken_info_no_kills"));
			} else if (stacks > 8){
				GLog.黄(Messages.get(this,"weaken_info"));
			}
		}
		justAscended = false;
	}

	@Override
	public boolean act() {

		beckonEnemies();

		//hero starts progressively taking damage over time at 8+ stacks
		if (stacks >= 8 && !Dungeon.bossLevel()){
			damageInc += stacks/25f;
			if (damageInc >= 1){
				target.damage(damageInc, this);
				damageInc -= damageInc;

				if (target == Dungeon.hero && !target.isAlive()){
					Badges.validateDeathFromFriendlyMagic();
					GLog.n(Messages.get(this, "on_kill"));
					Dungeon.fail(Amulet.class);
				}
			}
		} else {
			damageInc = 0;
		}

		spend(TICK);
		return true;
	}

	@Override
	public int icon() {
		return BuffIndicator.AMULET;
	}

	@Override
	public void tintIcon(Image icon) {
		if (stacks < 2){
			icon.hardlight(0.5f, 1, 0);
		} else if (stacks < 4) {
			icon.hardlight(1, 1, 0);
		} else if (stacks < 6){
			icon.hardlight(1, 0.67f, 0);
		} else if (stacks < 8){
			icon.hardlight(1, 0.33f, 0);
		} else {
			icon.hardlight(1, 0, 0);
		}
	}

	@Override
	public String desc() {
		String desc = Messages.get(this, "desc");
		desc += "\n";
		if (stacks < 2){

			desc += "\n" + Messages.get(this, "desc_clear");

		} else {

			if (stacks >= 2)    desc += "\n" + Messages.get(this, "beckon");
			if (stacks >= 4)    desc += "\n" + Messages.get(this, "haste",kw2(modifyHeroSpeed(1)));
			if (stacks >= 6)    desc += "\n" + Messages.get(this, "slow",kw2(1f/modifyHeroSpeed(1)));
			if (stacks >= 8)    desc += "\n" + Messages.get(this, "damage",kw2(stacks/25f));

		}

		return desc;
	}

	@Override
	public String iconTextDisplay() {
		return (int)(stacks)+"";
	}
	public static final String STACKS = "enemy_stacks";
	public static final String DAMAGE = "damage_inc";

	public static final String STACKS_LOWERED = "stacks_lowered";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(STACKS, stacks);
		bundle.put(DAMAGE, damageInc);
		bundle.put(STACKS_LOWERED, stacksLowered);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		stacks = bundle.getFloat(STACKS);
		damageInc = bundle.getFloat(DAMAGE);
		stacksLowered = bundle.getBoolean(STACKS_LOWERED);
	}

	//chars with this buff are not boosted by the ascension challenge
	public static class AscensionBuffBlocker extends Buff{};
}
