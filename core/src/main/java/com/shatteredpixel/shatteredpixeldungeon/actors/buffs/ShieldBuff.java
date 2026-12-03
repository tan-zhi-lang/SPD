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

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.effects.FloatingText;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.watabou.utils.Bundle;
import com.watabou.utils.PathFinder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public abstract class ShieldBuff extends Buff {
	
	public float shielding;
	public float max=-1;
	public float 衰减=-1;
	public float 回合=-1;
	public float 衰减回合=-1;
	public float max(){
		return max;
	}

	@Override
	public boolean act() {
		if(衰减!=-1)
			shielding=Math.max(0,shielding*衰减);
		if(回合!=-1){
			if(衰减回合==-1)衰减回合=shielding*1/回合;
			shielding=Math.max(0,shielding-衰减回合);
		}
		return true;
	}
	//higher priority shielding buffs are consumed first if multiple exist
	//currently we have the following:
	// 2: relatively weak and short term shields like blocking buff
	// 1: larger but still short-term shields from Cleric's ascended form
	// 0: everything else, mostly the various sources of generic barrier
	protected int shieldUsePriority = 0;
	protected boolean detachesAtZero = true;
	
	@Override
	public boolean attachTo(Char target) {
		if (super.attachTo(target)) {
			
			target.needsShieldUpdate = true;
			return true;
		} else {
			return false;
		}
	}
	
	@Override
	public void detach() {
		target.needsShieldUpdate = true;
		super.detach();
	}
	
	public float 护盾量(){
		return shielding;
	}

	//逐姝：敌方护盾损失时，按损失量给勇者附加护盾
	protected void 损失(float amt){
		if (amt <= 0 || target == null) return;
		if (target instanceof Hero) return;
		if (target.alignment != Char.Alignment.ENEMY) return;
		Hero hero = Dungeon.hero;
		if (hero == null || hero == target || !hero.isAlive()) return;
		if (!hero.heroClass(HeroClass.逐姝)) return;
		Buff.affect(hero, Barrier.class).增加(amt);
	}

	//===== 4.0.3 兼容别名 =====
	public int shielding(){
		return (int)护盾量();
	}

	public void setShield(int shield){
		设置(shield);
	}

	public void incShield(int amt){
		增加(amt);
	}

	public void incShield(){
		增加();
	}

	public void decShield(int amt){
		减少(amt);
	}

	public void decShield(){
		减少();
	}
	
	public void 设置(float shield ) {
		if(target instanceof Hero hero)shield*=hero.治疗护盾();
		if(max()!=-1){
			if(target!=null&&target.sprite!=null)
				target.sprite.showStatusWithIcon(CharSprite.增强绿,shield,FloatingText.护盾护甲数值);

			this.shielding=Math.min(max(),shielding+shield);

			if(target!=null)
				target.needsShieldUpdate=true;
		}else{
			if(target!=null&&target.sprite!=null)
				target.sprite.showStatusWithIcon(CharSprite.增强绿,shield,FloatingText.护盾护甲数值);

			if(this.shielding<=shield)
				this.shielding=shield;

			if(target!=null)
				target.needsShieldUpdate=true;
		}
	}
	
	public void 增加(){
		增加(1);
	}

	public void 增加(float amt ){
		if(target!=null){
			if(target instanceof Hero hero)
				amt*=hero.治疗护盾();
			if(max()!=-1){
				if(amt>2&&target.sprite!=null)
					target.sprite.showStatusWithIcon(CharSprite.增强绿,amt,FloatingText.护盾护甲数值);

				shielding=Math.min(max(),shielding+amt);
				if(target!=null)
					target.needsShieldUpdate=true;
			}else{
				if(amt>2&&target.sprite!=null)
					target.sprite.showStatusWithIcon(CharSprite.增强绿,amt,FloatingText.护盾护甲数值);

				shielding+=amt;
				if(target!=null)
					target.needsShieldUpdate=true;
			}
		}
	}

	//doesn't add shield, but postpones it deteriorating
	public void delay( float value ){
		spend(value);
	}
	
	public void 减少(){
		减少(1);
	}

	public void 减少(float amt ){
		float 前 = shielding;
		shielding -= amt;
		if (target != null) target.needsShieldUpdate = true;
		损失(Math.min(前, amt));
	}
	
	//returns the amount of damage leftover
	public float absorbDamage( float dmg ){
		float 前 = shielding;
		if(target instanceof Hero hero){
			if(hero.符文("砸开那颗蛋"))
				for (int i : PathFinder.NEIGHBOURS8) {
					Char mob = Actor.findChar(hero.pos+i);
					if (mob != null &&mob.isAlive() && mob.alignment != Char.Alignment.ALLY)
						mob.damage(dmg*2);

				}
		}
		if (shielding >= dmg){
			shielding -= dmg;
			dmg = 0;
		} else {
			dmg -= shielding;
			shielding = 0;
		}
		if (shielding <= 0 && detachesAtZero){
			detach();
		}
		if (target != null) target.needsShieldUpdate = true;
		损失(Math.max(0, 前 - Math.max(0, shielding)));
		return dmg;
	}

	public static float processDamage( Char target, float damage, Object src ){
		//hunger damage is not affected by shielding
		if (src instanceof Hunger){
			return damage;
		}

		ArrayList<ShieldBuff> buffs = new ArrayList<>(target.buffs(ShieldBuff.class));
		if (!buffs.isEmpty()){
			//sort in descending order based on shield use priority
			Collections.sort(buffs, new Comparator<ShieldBuff>() {
				@Override
				public int compare(ShieldBuff a, ShieldBuff b) {
					return b.shieldUsePriority - a.shieldUsePriority;
				}
			});
			for (ShieldBuff buff : buffs){
				if (buff.护盾量() <= 0) continue;
				damage = buff.absorbDamage(damage);
				if (damage == 0) break;
			}
		}

		return damage;
	}
	
	private static final String SHIELDING = "shielding";
	private static final String MAX = "max";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( SHIELDING, shielding);
		bundle.put( MAX, max);
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		shielding = bundle.getFloat( SHIELDING );
		max = bundle.getFloat( MAX );
	}
	
}
