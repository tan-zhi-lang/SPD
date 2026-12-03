

package com.shatteredpixel.shatteredpixeldungeon.items.artifacts;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Regeneration;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Rotberry;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;

import java.util.ArrayList;

public class 干涸绝露 extends Artifact {


	{
		image = ItemSpriteSheet.干涸绝露;

		levelCap = 10;

		charge =5+level()/2;
		partialCharge = 0;
		chargeCap =5+level()/2;
	}
	@Override
	public String defaultAction(){
		if (charge==0) {
			return AC_STORE;
		}
		return AC_SNACK;
	}

	private int 种子能量= 0;

	public static final String AC_SNACK = "SNACK";
	public static final String AC_EAT = "EAT";
	public static final String AC_STORE = "STORE";

	@Override
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = super.actions( hero );
		if (hero.buff(MagicImmune.class) != null) return actions;
		if(!(hero.heroClass(HeroClass.机器)||hero.heroClass(HeroClass.凌云)))
		if ((isEquipped( hero ) || hero.hasTalent(Talent.轻便斗篷) )&& charge > 0) {
			actions.add(AC_SNACK);
			actions.add(AC_EAT);
		}
		if ((isEquipped( hero ) )&&level()<levelCap ) {
			actions.add(AC_STORE);
		}
		return actions;
	}

	@Override
	public void execute( Hero hero, String action ) {

		super.execute(hero, action);

		if (hero.buff(MagicImmune.class) != null) return;

		if (action.equals(AC_EAT) || action.equals(AC_SNACK)){

			if (!isEquipped(hero) && !hero.hasTalent(Talent.狼怒之气)) GLog.i(Messages.get(Artifact.class,"need_to_equip"));
			else if (charge == 0)  GLog.i(Messages.get(this,"no_food"));
			else {
				//consume as much food as it takes to be full, to a minimum of 1
				float chargesToUse = 2;

				if (chargesToUse > charge) chargesToUse = charge;

				//always use 1 charge if snacking
				if (action.equals(AC_SNACK)){
					chargesToUse = 1;
				}

				doEatEffect(hero, chargesToUse);
			}

		} else if (action.equals(AC_STORE)){

			GameScene.selectItem(itemSelector);

		}
	}

	public void doEatEffect(Hero hero, float chargesToUse){

		charge -= chargesToUse;
		Talent.onArtifactUsed(hero);

		hero.sprite.operate();
		hero.busy();

		hero.回百分比血(chargesToUse*0.035f);
		for(Mob m:hero.getVisibleEnemies()){
			if(m instanceof Mob&&m.alignment==Char.Alignment.ENEMY){
				m.damage(hero.魔力(this,0.45f)*chargesToUse,this);
			}
		}

		Sample.INSTANCE.play(Assets.Sounds.CURSED);
		GLog.i(Messages.get(this,"eat"));


		hero.spend(1);


		if (charge >= 6)   image = ItemSpriteSheet.干涸绝露3;
		else if (charge >= 3)   image = ItemSpriteSheet.干涸绝露2;
		else                    image = ItemSpriteSheet.干涸绝露;

		updateQuickslot();
	}

	@Override
	protected ArtifactBuff passiveBuff() {
		return new hornRecharge();
	}

	@Override
	public boolean doUnequip(Hero hero, boolean collect, boolean single) {
		if (super.doUnequip(hero, collect, single)){
			if (!collect || !hero.hasTalent(Talent.狼怒之气)){
				if (activeBuff != null){
					activeBuff.detach();
					activeBuff = null;
				}
			} else {
				activate(hero);
			}

			return true;
		} else
			return false;
	}
	@Override
	public boolean collect(Bag container ) {
		if (super.collect(container)){
			if (container.owner instanceof Hero
				&& passiveBuff == null
				&& ((Hero) container.owner).hasTalent(Talent.狼怒之气)){
				activate((Hero) container.owner);
			}
			return true;
		} else{
			return false;
		}
	}
	@Override
	public void charge(Hero target, float amount) {
		if (charge < chargeCap &&  target.buff(MagicImmune.class) == null){
			if (!isEquipped(target)) amount *= target.pointsInTalent(Talent.狼怒之气,0.25f);
			partialCharge += 0.25f*amount;
			while (partialCharge >= 1){
				partialCharge--;
				charge++;
				
				if (charge == chargeCap){
					GLog.绿(Messages.get(干涸绝露.class,"full"));
					partialCharge = 0;
				}

				if (charge >= 6)   image = ItemSpriteSheet.干涸绝露3;
				else if (charge >= 3)   image = ItemSpriteSheet.干涸绝露2;
				else                    image = ItemSpriteSheet.干涸绝露;

				updateQuickslot();
			}
		}
	}
	
	@Override
	public String desc() {
		String desc = super.desc();

		return desc;
	}

	@Override
	public Item level(int value) {
		super.level(value);
		chargeCap =5+level()/2;
		return this;
	}

	@Override
	public Item 升级() {
		super.升级();
		chargeCap =5+level()/2;
		return this;
	}
	
	public void gainValue(Plant.Seed seed){
		if (level()>=10) return;

		种子能量+= 1;
		//Pasties and phantom meat are worth two upgrades instead of 1.5, meat pies are worth 4 instead of 3!
		if (seed instanceof Rotberry.Seed){
			种子能量+=1;
		}
		if (种子能量>=3){
			int upgrades =种子能量/3;
			upgrades = Math.min(upgrades,10-level());
			升级(upgrades);
			Catalog.countUse(干涸绝露.class);
			种子能量-=upgrades;
			if (level()==10){
				种子能量= 0;
				GLog.绿(Messages.get(this,"maxlevel"));
			} else {
				GLog.绿(Messages.get(this,"levelup"));
			}
		} else {
			GLog.i(Messages.get(this,"feed"));
		}
	}
	
	private static final String STORED = "stored";
	
	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(STORED,种子能量);
	}
	
	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);

		种子能量= bundle.getInt(STORED);

		if (charge >= 6)  image = ItemSpriteSheet.干涸绝露3;
		else if (charge >= 3)   image = ItemSpriteSheet.干涸绝露2;
	}

	public class hornRecharge extends ArtifactBuff{

		@Override
		public boolean act() {
			if (charge < chargeCap &&  target.buff(MagicImmune.class) == null) {
				if (activeBuff == null&&Regeneration.regenOn()) {
					float missing = (chargeCap - charge);

					float turnsToCharge = (45 - missing);
					turnsToCharge /= RingOfEnergy.artifactChargeMultiplier(target);
					float chargeToGain = (1f / turnsToCharge);
					if (!isEquipped(Dungeon.hero)){
						chargeToGain *= Dungeon.hero.pointsInTalent(Talent.狼怒之气,0.25f);
					}

					partialCharge += chargeToGain;
				}

				while (partialCharge >= 1) {
					charge++;
					partialCharge -= 1;
					if (charge == chargeCap){
						partialCharge = 0;
					}

				}
			} else {
				partialCharge = 0;
			}


			updateQuickslot();

			spend( TICK );

			return true;
		}

	}

	protected static WndBag.ItemSelector itemSelector = new WndBag.ItemSelector() {

		@Override
		public String textPrompt() {
			return Messages.get(干涸绝露.class,"prompt");
		}

		@Override
		public Class<?extends Bag> preferredBag(){
			return Belongings.Backpack.class;
		}

		@Override
		public boolean itemSelectable(Item item) {
			return item instanceof Plant.Seed;
		}

		@Override
		public void onSelect( Item item ) {
			if (item != null && item instanceof Plant.Seed) {
					Hero hero = Dungeon.hero;
					hero.sprite.operate( hero.pos );
					hero.busy();
					hero.spend( 1 );

					((干涸绝露)curItem).gainValue(((Plant.Seed)item));
					item.detach(hero.belongings.backpack);

			}
		}
	};
}
