

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.effects.Pushing;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.钻石镐;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Pickaxe;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.刷怪笼动画;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public class 刷怪笼 extends Mob {

	{
		spriteClass = 刷怪笼动画.class;

		properties.add(Property.穴居);
		properties.add(Property.IMMOVABLE);
		properties.add(Property.STATIC);
	}

	@Override
	public void beckon(int cell) {
		//do nothing
	}

	@Override
	public boolean reset() {
		return true;
	}

	private float spawnCooldown = 0;


	@Override
	protected boolean act() {

		spawnCooldown--;
		if (spawnCooldown <= 0){

			//we don't want spawners to store multiple ripper demons
			if (spawnCooldown < -40){
				spawnCooldown = -40;
			}

			ArrayList<Integer> candidates = new ArrayList<>();
			for (int n : PathFinder.NEIGHBOURS8) {
				if (Dungeon.level.passable[pos+n] && Actor.findChar( pos+n ) == null) {
					candidates.add( pos+n );
				}
			}

			if (!candidates.isEmpty()&&Dungeon.hero()&&distance(Dungeon.hero)<=4) {
				Mob mob = Reflection.newInstance(MobSpawner.getMobRotation(Dungeon.相对层数()).get(0));
				mob.pos = Random.element( candidates );
				mob.state = mob.HUNTING;

				GameScene.add( mob, 1 );
				Dungeon.level.occupyCell(mob);

				if (sprite.visible) {
					Actor.add(new Pushing(mob, pos, mob.pos));
				}

				spawnCooldown += 40;
			}
		}
		alerted = false;
		return super.act();
	}

//	@Override
//	public int defenseSkill(Char enemy) {
//		return Char.INFINITE;
//	}
	@Override
	public void damage(float dmg, Object 来源) {

		if(来源 instanceof Pickaxe||来源 instanceof 钻石镐)
		super.damage(dmg,来源);

	}

	@Override
	public boolean add( Buff buff) {

		return false;
	}


	public static final String SPAWN_COOLDOWN = "spawn_cooldown";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(SPAWN_COOLDOWN, spawnCooldown);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		spawnCooldown = bundle.getFloat(SPAWN_COOLDOWN);
	}

}
