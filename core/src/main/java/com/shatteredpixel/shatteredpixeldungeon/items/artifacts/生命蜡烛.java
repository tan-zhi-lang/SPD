

package com.shatteredpixel.shatteredpixeldungeon.items.artifacts;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invulnerability;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Regeneration;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.圣盾;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.watabou.noosa.audio.Sample;

import java.util.ArrayList;

public class 生命蜡烛 extends Artifact {

	{
		image = ItemSpriteSheet.生命蜡烛;
		defaultAction=AC_PRICK;
		levelCap = 6;
		charge = Math.min(1+level(),6);
		partialCharge = 0;
		chargeCap = Math.min(1+level(),6);
	}

	public static final String AC_PRICK = "PRICK";

	@Override
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = super.actions( hero );
		if (isEquipped( hero )
				&& charge>0

				&& !hero.isInvulnerable(getClass())
				&& hero.buff(MagicImmune.class) == null)
			actions.add(AC_PRICK);
		return actions;
	}
	
	@Override
	public void execute(Hero hero, String action ) {
		super.execute(hero, action);
		
		if (action.equals(AC_PRICK)
			&& charge>0
			&&isEquipped(hero)){

			//实际伤害=PrickDmg-防御随机减免(Random.NormalFloat(最小防御,最大防御))，区间据此得出
			float minDmg=Math.max(0,PrickDmg()-hero.drRoll());
			float maxDmg=Math.max(0,PrickDmg()-hero.最小防御());

			float totalHeroHP=hero.HP+hero.shielding()+hero.drRoll()+hero.护甲;
			
			if(hero.hasbuff(圣盾.class)){
				minDmg=0;
				maxDmg=0;
			}
			float deathChance=0;

			if(totalHeroHP<maxDmg){
				if(maxDmg>minDmg){
					//initial death chance is the number of results that will kill you divided by total possible results
					//subtract 1 from hero HP as we want to include dmg == hp as a kill
					deathChance = (maxDmg - (totalHeroHP-1)) / (float) ((maxDmg - minDmg)+1);
					if(deathChance<0.5f){
						deathChance=(float)Math.pow(2*deathChance,2)/2f;
					}else if(deathChance<1f){
						deathChance=1f-deathChance;
						deathChance=(float)Math.pow(2*deathChance,2)/2f;
						deathChance=1f-deathChance;
					}else{
						deathChance=1;
					}
				}else{
					//防御无波动时伤害固定，超出生命池即必死（原代码此处除0得NaN/Inf）
					deathChance=1;
				}
			}

				GameScene.show(new WndOptions(new ItemSprite(this),
											  Messages.titleCase(name()),
											  Messages.get(this,"prick_warn",kw2(minDmg),kw2(maxDmg),Math.round(100*deathChance)),Messages.get(this,"yes"),Messages.get(this,"no")){
					@Override
					protected void onSelect(int index){
						if(index==0)
							prick(Dungeon.hero);
					}

				});
	}
	}

	private float PrickDmg(){
		return (level()+1)*2.5f*(Dungeon.符文("升级生命蜡烛")?0.5f:1);
	}

	private void prick(Hero hero){
		float damage = PrickDmg();

		charge--;
		hero.sprite.operate( hero.pos );
		hero.busy();
		hero.spend(Actor.TICK);
		GLog.w(Messages.get(this,"onprick"));
		if (damage <= 0){
			damage = 1;
		} else {
			Sample.INSTANCE.play(Assets.Sounds.CURSED);
			hero.sprite.emitter().burst( ShadowParticle.CURSE);
		}

		Catalog.countUse(getClass());
//		hero.受伤时(damage, this);
		Buff.prolong(hero,Invulnerability.class,(4+level()*2.5f)*(
				hero.符文("升级生命蜡烛")?2:1
				));

		if (!hero.isAlive()) {
			Badges.validateDeathFromFriendlyMagic();
			Dungeon.fail( this );
			GLog.n(Messages.get(this,"ondeath"));
		} else {
			if(level()<levelCap)
			升级();
		}
	}

	@Override
	public Item 升级() {
		chargeCap = Math.min(1+level(),6);

		return super.升级();
	}

	@Override
	protected ArtifactBuff passiveBuff() {
		return new Burning();
	}
	
	@Override
	public void charge(Hero target, float amount) {
		if (charge < chargeCap &&  target.buff(MagicImmune.class) == null){
			partialCharge += 0.0067f*amount;
			while (partialCharge >= 1){
				partialCharge--;
				charge++;
			}
			if (charge >= chargeCap){
				partialCharge = 0;
			}
			updateQuickslot();
		}
	}
	
	@Override
	public String desc() {
		return Messages.get(this, "desc",(level()+1)*2.5f
						,4+level()*2.5f)+stas();
	}

	public class Burning extends ArtifactBuff {
		@Override
		public boolean act() {
			if (charge < chargeCap

				&& target.buff(MagicImmune.class) == null
				&&Regeneration.regenOn()) {
				//120 turns to charge at full, 60 turns to charge at 0/8
				float chargeGain = 1 / (165 - (chargeCap - charge)*15);
				chargeGain *= RingOfEnergy.artifactChargeMultiplier(target);
				partialCharge += chargeGain;

				while (partialCharge >= 1) {
					partialCharge --;
					charge ++;

					if (charge == chargeCap){
						partialCharge = 0;
					}
				}
			}

			updateQuickslot();

			spend( TICK );

			return true;
		}
	}

}
