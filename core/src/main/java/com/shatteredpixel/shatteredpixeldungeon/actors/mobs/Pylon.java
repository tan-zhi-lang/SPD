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

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Electricity;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LockedFloor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.火毒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Lightning;
import com.shatteredpixel.shatteredpixeldungeon.effects.Pushing;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.SparkParticle;
import com.shatteredpixel.shatteredpixeldungeon.levels.CavesBossLevel;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.PylonSprite;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class Pylon extends Mob {

	{
		spriteClass = PylonSprite.class;

		HP=HT= (Dungeon.isChallenged(Challenges.STRONGER_BOSSES) ? 80 : 50);

		maxLvl = -2;

		properties.add(Property.MINIBOSS);
		properties.add(Property.老鬼傀儡);
		properties.add(Property.INORGANIC);
		properties.add(Property.电);
		properties.add(Property.IMMOVABLE);
		properties.add(Property.STATIC);
		properties.add(Property.机械);

		state = PASSIVE;
		alignment = Alignment.NEUTRAL;
	}

	private static final float SPLIT_DELAY	= 1f;
	@Override
	public float 防御时(Char enemy, float damage ) {

		if (Random.Int(2)==0) {
			ArrayList<Integer> candidates = new ArrayList<>();


			int[] neighbours = {pos + 1,
					pos - 1,
					pos + Dungeon.level.width(),
					pos - Dungeon.level.width(),
					pos + Dungeon.level.width()+1,
					pos + Dungeon.level.width()-1,
					pos - Dungeon.level.width()+1,
					pos - Dungeon.level.width()-1,
			};
			for (int n : neighbours) {
				if (validSplitCell( n )) {
					candidates.add( n );
				}
			}

			if (candidates.size() > 0) {

				分裂DM100 clone = split();
				clone.pos = Random.element( candidates );
				if (!validSplitCell( clone.pos )) {
					int safeCell = findSafeCell();
					if (safeCell == -1) {
						return super.防御时(enemy, damage);
					}
					clone.pos = safeCell;
				}
				GameScene.add( clone, SPLIT_DELAY ); //we add before assigning HP due to ascension
				clone.HP=Math.round(clone.HT*Dungeon.难度生命(this));

				Actor.add( new Pushing(clone,pos,clone.pos ));

				Dungeon.level.occupyCell(clone);
			}
		}

		return super.防御时(enemy, damage);
	}

	private boolean validSplitCell( int cell ){
		return cell >= 0
			   && cell < Dungeon.level.length()
			   && !Dungeon.level.solid[cell]
			   && Actor.findChar( cell ) == null
			   && (Dungeon.level.passable[cell] || Dungeon.level.avoid[cell])
			   && (!properties().contains(Property.LARGE) || Dungeon.level.openSpace[cell]);
	}
	private int findSafeCell(){
		for (int c : PathFinder.NEIGHBOURS4){
			int cell = pos + c;
			if (cell >= 0 && cell < Dungeon.level.length()
				&& !Dungeon.level.solid[cell]
				&& Actor.findChar( cell ) == null){
				return cell;
			}
		}
		return -1;
	}

	private 分裂DM100 split() {
		分裂DM100 clone =new 分裂DM100();
		clone.EXP= 0;
		if (buff( Burning.class)!=null) {
			Buff.affect( clone, Burning.class ).reignite( clone );
		}
		if (buff( 火毒.class)!=null) {
			Buff.affect( clone, 火毒.class ).reignite( clone );
		}
		if (buff( Poison.class)!=null) {
			Buff.affect( clone, Poison.class ).set(2);
		}
		for (Buff b : buffs()){
			if (b.revivePersists) {
				Buff.affect(clone, b.getClass());
			}
		}
		return clone;
	}

	public static class 分裂DM100 extends DM100{
		{
			properties.add(Property.老鬼傀儡);
			state = HUNTING;
			loot=null;
			EXP=0;
		}
	}
	private int targetNeighbor = Random.Int(8);

	@Override
	protected boolean act() {
		//char logic
		if (fieldOfView == null || fieldOfView.length != Dungeon.level.length()){
			fieldOfView = new boolean[Dungeon.level.length()];
		}
		Dungeon.level.updateFieldOfView( this, fieldOfView );

		throwItems();

		//mob logic
		enemy = chooseEnemy();

		enemySeen = enemy != null && enemy.isAlive() && fieldOfView[enemy.pos] && enemy.invisible <= 0;
		//end of char/mob logic

		if (alignment == Alignment.NEUTRAL){
			spend(TICK);
			return true;
		}

		ArrayList<Integer> shockCells = new ArrayList<>();

		shockCells.add(pos + PathFinder.CIRCLE8[targetNeighbor]);

		if (Dungeon.isChallenged(Challenges.STRONGER_BOSSES)){
			shockCells.add(pos + PathFinder.CIRCLE8[(targetNeighbor+3)%8]);
			shockCells.add(pos + PathFinder.CIRCLE8[(targetNeighbor+5)%8]);
		} else {
			shockCells.add(pos + PathFinder.CIRCLE8[(targetNeighbor+4)%8]);
		}

		sprite.flash();

		boolean visible = Dungeon.level.heroFOV[pos];
		for (int cell : shockCells){
			if (Dungeon.level.heroFOV[cell]){
				visible = true;
			}
		}

		if (visible) {
			for (int cell : shockCells){
				sprite.parent.add(new Lightning(sprite.center(),
						DungeonTilemap.raisedTileCenterToWorld(cell), null));
				CellEmitter.get(cell).burst(SparkParticle.FACTORY, 3);
			}
			Sample.INSTANCE.play( Assets.Sounds.LIGHTNING );
		}

		for (int cell : shockCells) {
			GameScene.targetedCell(cell);
			shockChar(Actor.findChar(cell));
		}

		targetNeighbor = (targetNeighbor+1)%8;

		spend(TICK);

		return true;
	}

	private void shockChar( Char ch ){
		if (ch != null && !(ch instanceof DM300)){
			ch.sprite.flash();
			float dmg=Random.NormalIntRange(10, 20);
			dmg=dmg*Dungeon.难度攻击(this)*Dungeon.难度魔法(this);
			ch.damage(dmg, new Electricity());

			if (ch == Dungeon.hero) {
				Statistics.qualifiedForBossChallengeBadge = false;
				Statistics.bossScores[2] -= 100;
				if (!ch.isAlive()) {
					Dungeon.fail(DM300.class);
					GLog.n(Messages.get(Electricity.class, "ondeath"));
				}
			}
		}
	}

	public void activate(){
		alignment = Alignment.ENEMY;
		state = HUNTING; //so allies know to attack it
		((PylonSprite) sprite).activate();
	}

	@Override
	public CharSprite sprite() {
		PylonSprite p = (PylonSprite) super.sprite();
		if (alignment != Alignment.NEUTRAL) p.activate();
		return p;
	}

	@Override
	public void beckon(int cell) {
		//do nothing
	}

	@Override
	public String description() {
		if (alignment == Alignment.NEUTRAL){
			return Messages.get(this, "desc_inactive");
		} else {
			return Messages.get(this, "desc_active");
		}
	}

	@Override
	public boolean interact(Char c) {
		return true;
	}

	@Override
	public boolean add(Buff buff) {
		//immune to all buffs/debuffs when inactive
		if (alignment != Alignment.NEUTRAL) {
			return super.add(buff);
		}
		return false;
	}

	@Override
	public boolean isInvulnerable(Class effect) {
		//immune to damage when inactive
		return alignment == Alignment.NEUTRAL || super.isInvulnerable(effect);
	}

	@Override
	public void damage(float dmg, Object 来源) {
		if (dmg >= 15){
			//takes 15/16/17/18/19/20 dmg at 15/17/20/24/29/36 incoming dmg
			dmg = 14 + (int)(Math.sqrt(8*(dmg - 14) + 1) - 1)/2;
		}

		LockedFloor lock = Dungeon.hero.buff(LockedFloor.class);
		if (lock != null&&!isImmune(来源.getClass())&&!isInvulnerable(来源.getClass())){
			if (Dungeon.isChallenged(Challenges.STRONGER_BOSSES))   lock.addTime(dmg/2f);
			else                                                    lock.addTime(dmg);
		}
		super.damage(dmg,来源);
	}

	@Override
	public void die(Object 来源) {
		super.die(来源);
		((CavesBossLevel)Dungeon.level).eliminatePylon();
	}

	private static final String ALIGNMENT = "alignment";
	private static final String TARGET_NEIGHBOUR = "target_neighbour";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(ALIGNMENT, alignment);
		bundle.put(TARGET_NEIGHBOUR, targetNeighbor);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		alignment = bundle.getEnum(ALIGNMENT, Alignment.class);
		super.restoreFromBundle(bundle);
		targetNeighbor = bundle.getInt(TARGET_NEIGHBOUR);
	}

}
