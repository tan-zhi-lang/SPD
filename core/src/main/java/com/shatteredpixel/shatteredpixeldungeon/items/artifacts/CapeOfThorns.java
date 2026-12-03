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

package com.shatteredpixel.shatteredpixeldungeon.items.artifacts;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

public class CapeOfThorns extends Artifact {

	{
		image = ItemSpriteSheet.ARTIFACT_CAPE;

		levelCap = 10;

		增强方式="物理防御";
		charge = 0;
		chargeCap = 100;

	}
	
	@Override
	public void charge(Hero target, float amount) {
		if (target.buff(MagicImmune.class)!=null) return;
		charge = Math.min(charge+amount*10,chargeCap);
		updateQuickslot();
	}
	
	@Override
	public String desc() {
		return Messages.get(this, "desc",Math.round((0.5f+level()*0.05f)*100)
				,kw2(Dungeon.hero.最大护甲((1+level())/3f)))+stas();
	}
	
	
	@Override
	protected ArtifactBuff passiveBuff() {
		return new Thorns();
	}
	
	public class Thorns extends ArtifactBuff{

		@Override
		public boolean act(){
			charge = Math.min(charge+10*RingOfEnergy.artifactChargeMultiplier(target)*(1+(Dungeon.符文("升级荆棘斗篷")?0.45f:0)),chargeCap);
			updateQuickslot();
			spend(TICK);
			return true;
		}

		public float proc(float damage, Char defender){
				if(charge>=chargeCap){
					if(defender!=null)
					GLog.绿(Messages.get(this,"radiating",0,(1+level())/3f*Dungeon.hero.最大护甲));

					float deflected=damage*(1-0.5f+level()*0.05f);

					if(defender!=null){
						Talent.onArtifactUsed(Dungeon.hero);
					}
					damage+=deflected;

					if(defender!=null){
						charge=0;
						exp+=deflected;
					}
				}

				if(defender!=null&&exp>=(level()+1)*20&&level()<levelCap){
					exp-=(level()+1)*20;
					升级();
					Catalog.countUse(CapeOfThorns.class);
					GLog.绿(Messages.get(this,"levelup"));
				}
				if(defender!=null)
				updateQuickslot();

			return damage;
		}

		public float proc(float damage, Char attacker, Char defender){
				if (charge >= chargeCap){
					GLog.绿(Messages.get(this,"radiating",Math.round((0.5f+level()*0.05f)*100)
							,(1+level())/3f*Dungeon.hero.最大护甲));
					float deflected = damage*(0.5f+level()*0.05f);
					damage=0.5f-0.05f*level();
					if (attacker != null) {
						Talent.onArtifactUsed(Dungeon.hero);
						attacker.damage(deflected, this);
					}
					charge = 0;
					exp+= deflected;
				}

				if (exp >=(level()+1)*20&&level()<levelCap){
					exp -=(level()+1)*20;
					升级();
					Catalog.countUse(CapeOfThorns.class);
					GLog.绿(Messages.get(this,"levelup"));
				}
			updateQuickslot();
			return damage;
		}

		@Override
		public int icon() {
				return BuffIndicator.THORNS;
		}

	}


}
