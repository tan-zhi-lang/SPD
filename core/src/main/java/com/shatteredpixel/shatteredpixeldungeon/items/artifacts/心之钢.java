

package com.shatteredpixel.shatteredpixeldungeon.items.artifacts;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.watabou.noosa.audio.Sample;

public class 心之钢 extends Artifact {

	{
		image = ItemSpriteSheet.心之钢;
		橙底色=true;
		橙光=true;
		levelCap = 3;

		增强方式="首次攻击";
		charge = 0;
		chargeCap = 100;
	}
	
	@Override
	public void charge(Hero target, float amount) {
		if(Dungeon.系统挂来(系统挂来.钢门联盟)){
			charge = Math.min(charge+100*amount,chargeCap);
		}else{
			charge = Math.min(charge+34*amount,chargeCap);
		}
			updateQuickslot();
	}
	
	@Override
	public String desc() {
		float 伤害=20*(0.12f+0.04f*level());
		if(Dungeon.hero())伤害=Dungeon.hero.HT(0.12f+0.04f*level());
		float 生命=伤害*(0.06f+level()*0.02f)/8f;

		if(Dungeon.符文("钢化你心"))生命*=2;
		return Messages.get(this, "desc",kw2(伤害),kw2(生命))+stas();
	}

	@Override
	public boolean doUnequip(Hero hero, boolean collect, boolean single) {
		if (super.doUnequip(hero, collect, single)){
			if (!collect || !Dungeon.系统挂来(系统挂来.钢门联盟)){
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
	public boolean collect(Bag container) {
		if (super.collect(container)){
			if (container.owner instanceof Hero
				&& passiveBuff == null
				&& Dungeon.系统挂来(系统挂来.钢门联盟)){
				activate(container.owner);
			}
			return true;
		} else{
			return false;
		}
	}
	public class 心 extends ArtifactBuff{

		@Override
		public boolean act(){
			if(Dungeon.系统挂来(系统挂来.钢门联盟)){
				charge=Math.min(charge+100*RingOfEnergy.artifactChargeMultiplier(target),chargeCap);
			}else{
				charge=Math.min(charge+34*RingOfEnergy.artifactChargeMultiplier(target),chargeCap);
			}
			updateQuickslot();
			spend(TICK);
			return true;
		}

		public float proc(float damage, Char attacker, Char defender){
			if(charge>=chargeCap){
				if(attacker instanceof Hero hero){
					float 伤害=attacker.HT(0.12f+0.04f*level());
					damage+=伤害;

					float 生命=伤害*(0.06f+level()*0.02f)/8f;
					if(Dungeon.符文("钢化你心"))生命*=2;

					hero.生命成长+=生命;
					hero.更新生命();
					

					GLog.w("心之钢为这次攻击+"+kw2(伤害)+"伤害，并+"+kw2(生命)+"最大生命。");

					exp+=Math.round(伤害+生命);
					charge=0;
					Sample.INSTANCE.play(Assets.Sounds.心之钢);
				}
			}
			
			if (exp >=(level()+1)*100&&level()<levelCap){
				exp -=(level()+1)*100;
				升级();
				Catalog.countUse(心之钢.class);
				GLog.绿(Messages.get(this,"levelup"));
			}
			updateQuickslot();
			return damage;
		}
	}
	
	@Override
	protected ArtifactBuff passiveBuff() {
		return new 心();
	}
	

}
