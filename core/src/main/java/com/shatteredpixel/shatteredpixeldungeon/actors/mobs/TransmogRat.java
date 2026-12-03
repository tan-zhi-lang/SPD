package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfSirensSong;
import com.shatteredpixel.shatteredpixeldungeon.journal.Bestiary;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.RatSprite;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;

public class TransmogRat extends Mob {

		{
			spriteClass = RatSprite.class;

			//always false, as we derive stats from what we are transmogging from (which was already added)
			firstAdded = false;
		}

		private Mob original;
		public boolean allied;

		public void setup(Mob original) {
			this.original = original;
			original.clearTime();

			HP= original.HP;
			HT= original.HT;

			defenseSkill = original.defenseSkill;

			EXP= original.EXP;
			maxLvl= original.maxLvl;

			if(original.state==original.SLEEPING){
				state=
						SLEEPING;
			}else{
				if(original.state==original.HUNTING){
					state=
							HUNTING;
				}else{
					state=
							WANDERING;
				}
			}

		}

		public Mob getOriginal(){
			if (original != null) {
				original.HP=HP;
				original.pos = pos;
			}
			return original;
		}

		private float timeLeft = 6f;

		@Override
		protected boolean act() {
			if (timeLeft <= 0){
				Mob original = getOriginal();
				this.original = null;
				GameScene.add(original);

				EXP= 0;
				destroy();
				sprite.killAndErase();
				CellEmitter.get(original.pos).burst(Speck.factory(Speck.WOOL),4);
				Sample.INSTANCE.play(Assets.Sounds.PUFF);
				return true;
			} else {
				return super.act();
			}
		}

		@Override
		protected void spend(float time) {
			if (!allied) timeLeft -= time;
			super.spend(time);
		}

		public void makeAlly() {
			allied = true;
			alignment = Alignment.ALLY;
			timeLeft = Float.POSITIVE_INFINITY;
			if (original != null){
				original.pos = pos;
				//the specific ally buff doesn't matter here, we just want to process ally effects
				AllyBuff.affectAndLoot(original, Dungeon.hero, ScrollOfSirensSong.Enthralled.class);
			}
		}

		public int attackSkill(Char target) {
			return original.attackSkill(target);
		}

		public float drRoll() {
			return original.drRoll();
		}

		@Override
		public float max() {
			float damage = original.max();
			return damage;
		}

	@Override
	public float attackProc(Char enemy,float damage){
		if (enemy instanceof Hero hero&&hero.hasTalent(Talent.鼠手鼠脚)){
			damage *= 1-hero.pointsInTalent(Talent.鼠手鼠脚,0.15f);
		}
		return super.attackProc(enemy,damage);
	}

	@Override
	public void die(Object 来源){
		if(算法.概率学(Dungeon.hero.pointsInTalent(Talent.吱援部队,10))){
			回满血();
			makeAlly();
		}else {
			super.die(来源);
		}
	}

	@Override
		public float attackDelay() {
			return original.attackDelay();
		}

		@Override
		public void rollToDropLoot() {
			original.pos = pos;
			original.rollToDropLoot();
		}

		@Override
		public void destroy() {
			super.destroy();
			if (alignment == Alignment.ENEMY && original != null) {
				Bestiary.setSeen(original.getClass());
				Bestiary.countEncounter(original.getClass());
			}
			if (original instanceof Statue){
				Notes.remove(original.landmark());
			}
		}

		@Override
		public String name() {
			return Messages.get(this,"name",original.name());
		}

		{
			immunities.add(AllyBuff.class);
		}

		private static final String ORIGINAL = "original";
		private static final String ALLIED = "allied";

		@Override
		public void storeInBundle(Bundle bundle) {
			super.storeInBundle(bundle);
			bundle.put(ORIGINAL, original);
			bundle.put(ALLIED, allied);
		}

		@Override
		public void restoreFromBundle(Bundle bundle) {
			super.restoreFromBundle(bundle);

			original = (Mob) bundle.get(ORIGINAL);
			defenseSkill = original.defenseSkill;
			EXP= original.EXP;

			allied = bundle.getBoolean(ALLIED);
			if (allied) alignment = Alignment.ALLY;
		}
	}