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
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.火毒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.effects.Pushing;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.SwarmSprite;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class Swarm extends Mob {

	{
		spriteClass = SwarmSprite.class;
		
		HP = HT = 50;
		defenseSkill = 5;

		EXP = 3;
		maxLvl = 9;
		
		flying = true;

		loot = PotionOfHealing.class;
		lootChance = 0.1667f; //by default, see lootChance()
		properties.add(Property.昆虫);
	}
	
	private static final float SPLIT_DELAY	= 1f;
	
	int generation	= 0;
	
	private static final String GENERATION	= "generation";
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( GENERATION, generation );
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		generation = bundle.getInt( GENERATION );
		if (generation > 0) EXP = 0;
	}

	@Override
	public void die(Object 来源) {
		flying = false;
		super.die(来源);
	}
	
	@Override
	public float max() {
		return 4;
	}
	
	@Override
	public float 防御时(Char enemy, float damage ) {

		if (HP>=damage+2) {

			Sample.INSTANCE.play(Assets.Sounds.苍蝇);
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
				
				Swarm clone = split();
				clone.pos = Random.element( candidates );
				if (!validSplitCell( clone.pos )) {
					int safeCell = findSafeCell();
					if (safeCell == -1) {
						return super.防御时(enemy, damage);
					}
					clone.pos = safeCell;
				}
				clone.state = clone.HUNTING;
				GameScene.add( clone, SPLIT_DELAY ); //we add before assigning HP due to ascension
				clone.HT=Math.round(clone.HT*Dungeon.难度生命(this));
				clone.HP=(HP-damage)/2;
				Actor.add( new Pushing( clone, pos, clone.pos ) );

				Dungeon.level.occupyCell(clone);

				damage(clone.HP);
//				HP-= clone.HP;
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
	
	@Override
	public int attackSkill( Char target ) {
		return 10;
	}
	
	private Swarm split() {
		Swarm clone = new Swarm();
		clone.generation = generation + 1;
		clone.EXP = 0;
		if (buff( Burning.class ) != null) {
			Buff.affect( clone, Burning.class ).reignite( clone );
		}
		if (buff( 火毒.class)!=null) {
			Buff.affect( clone, 火毒.class ).reignite( clone );
		}
		if (buff( Poison.class ) != null) {
			Buff.affect( clone, Poison.class ).set(3);
		}
		for (Buff b : buffs()){
			if (b.revivePersists) {
				Buff.affect(clone, b.getClass());
			}
		}
		return clone;
	}

	@Override
	public float lootChance() {
		lootChance = 1f/(6 * (generation+1) );
		return super.lootChance() * (5f - Dungeon.LimitedDrops.SWARM_HP.count) / 5f;
	}
	
	@Override
	public Item createLoot(){
		if(!Dungeon.更改玩法(更改玩法.循环周目))
		Dungeon.LimitedDrops.SWARM_HP.count++;
		return super.createLoot();
	}
}
