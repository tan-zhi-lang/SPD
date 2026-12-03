

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.蟑螂动画;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;

public class 蟑螂 extends Mob {
	
	{
		spriteClass = 蟑螂动画.class;

		HP=HT= 3;
		defenseSkill = 25;
		EXP= 1;
		maxLvl= 5;
		speed=1.5f;

		WANDERING = new 蟑螂.Wandering();
		FLEEING = new 蟑螂.Fleeing();
		properties.add(Property.昆虫);
	}

	@Override
	public float speed(){

		if(!攻击)
			return super.speed()*0.6f;
		return super.speed();
	}

	@Override
	public int defenseSkill(Char enemy){
		if(enemy!=null&&Dungeon.level.distance(enemy.pos,pos)<=2)return 0;

		return super.defenseSkill(enemy);
	}

	@Override
	public float 大小(){
		return super.大小()*0.6f;
	}

	@Override
	public float min() {
		return 1;
	}
	
	@Override
	public float max() {
		return 3;
	}
	
	@Override
	public int attackSkill(Char target) {
		return 10;
	}

	@Override
	public float attackProc(Char enemy,float damage){
		if (alignment == Alignment.ENEMY&&!攻击) {
			state = FLEEING;
			攻击=true;
			Sample.INSTANCE.play(Assets.Sounds.蟑螂);
		}
		return super.attackProc(enemy,damage);
	}

	@Override
	public float 防御时(Char enemy,float damage){
		damage=算法.固衰(damage,1);
		return super.防御时(enemy,damage);
	}
	public boolean 攻击=false;
	private static final String 攻击x = "攻击";

	@Override
	public void storeInBundle( Bundle bundle) {
		super.storeInBundle( bundle );
		bundle.put( 攻击x, 攻击 );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		攻击 = bundle.getBoolean(攻击x);
	}
	private class Wandering extends Mob.Wandering {

		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			super.act(enemyInFOV, justAlerted);

			//if an enemy is just noticed and the thief posses an item, run, don't fight.
			if (state == HUNTING && 攻击){
				state = FLEEING;
			}

			return true;
		}
	}

	private class Fleeing extends Mob.Fleeing {
		@Override
		protected void escaped() {
			if (攻击&& !Dungeon.level.heroFOV[pos]
				&&Dungeon.level.distance(Dungeon.hero.pos,pos)>=6) {

				int count = 32;
				int newPos;
				do {
					newPos = Dungeon.level.randomRespawnCell( 蟑螂.this );
					if (count-- <= 0) {
						break;
					}
				} while (newPos == -1 || Dungeon.level.heroFOV[newPos] ||Dungeon.level.distance(newPos,pos)<(count/3));

				if (newPos != -1) {

					pos = newPos;
					sprite.place( pos );
					sprite.visible = Dungeon.level.heroFOV[pos];
					if (Dungeon.level.heroFOV[pos]) CellEmitter.get(pos).burst(Speck.factory(Speck.WOOL),6);

				}


				if(Dungeon.hero.sprite!=null)Dungeon.hero.sprite.哭泣();

				攻击=false;
				state = WANDERING;
			} else {
				state = WANDERING;
			}
		}
	}
	private static int dodges = 0;

	@Override
	public String defenseVerb() {

		if (Dungeon.level.heroFOV[pos]) {
			dodges++;
		}
		if ((dodges >= 2 && !Document.ADVENTURERS_GUIDE.isPageRead(Document.GUIDE_SURPRISE_ATKS))
				|| (dodges >= 4 && !Badges.isUnlocked(Badges.Badge.BOSS_SLAIN_1))){
			GameScene.flashForDocument(Document.ADVENTURERS_GUIDE, Document.GUIDE_SURPRISE_ATKS);
			dodges = 0;
		}
		return super.defenseVerb();
	}
}
