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

package com.shatteredpixel.shatteredpixeldungeon.items.rings;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.法袍;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.能袍;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.断骨法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.精神支柱;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;

public class RingOfEnergy extends Ring {

	{
		icon = ItemSpriteSheet.Icons.RING_ENERGY;
		buffClass = Energy.class;
	}

	public String statsInfo() {
		if (isIdentified()){
			String info = Messages.get(this, "stats",
									   0.1845f*soloBuffedBonus());
			if (isEquipped(Dungeon.hero) && soloBuffedBonus() != combinedBuffedBonus(Dungeon.hero)){
				info += "\n\n" + Messages.get(this, "combined_stats",
											  0.1845f*combinedBuffedBonus(Dungeon.hero));
			}
			return info;
		} else {
			return Messages.get(this, "stats",
								0.1845f);
		}
	}

	public String upgradeStat1(int level){
		if (cursed && cursedKnown) level = Math.min(-1, level-6);
		return 0.1845f*(level) + "倍";
	}

	@Override
	protected RingBuff buff( ) {
		return new Energy();
	}
	
	public static float wandChargeMultiplier( Char target ){
		float bonus =1+ 0.1845f*getBuffedBonus(target, Energy.class);
		if(Dungeon.符文("法杖工具人")){
			bonus+=weaponChargeMultiplier(target);
			bonus+=artifactChargeMultiplier(target);
		}
		if (target instanceof Hero hero){
			bonus--;
			bonus+=hero.魔力(0.075f);

			bonus +=hero.pointsInTalent(Talent.魔能充沛,0.2f);
			bonus +=hero.pointsInTalent(Talent.强能处消,0.35f);
			int 法杖数量=0;
			for(Item i:hero.belongings.backpack){
				if(i instanceof Wand a)
					法杖数量+=1+a.强化等级();
			}
			if(hero.符文("纯粹主义术师"))
				bonus+=1/hero.attackDelay();
			if(hero.符文("法杖收集家"))
				bonus+=法杖数量*0.1f;
			if(算法.isDebug())bonus+=10;
			if(Dungeon.更改玩法(更改玩法.鬼怨地牢)) bonus+=0.25f;
			if (hero.heroClass != HeroClass.CLERIC && hero.hasTalent(Talent.轻量阅读)){
				bonus += hero.pointsInTalent(Talent.轻量阅读,0.07f);
			}
			if(hero.符文("回归基本功"))bonus+=1.65f;
			if(hero.符文("无限火力"))bonus+=3.5f;
			if(hero.符文("缩小引擎"))bonus+=0.04f*hero.缩小引擎;
			if(hero.符文("面包和黄油"))bonus+=0.5f;
			if(hero.符文("尖端发明家"))bonus+=0.35f;
			if(hero.符文("由暴生急"))bonus+=0.5*hero.暴击率();
			if (hero.belongings.armorDR(法袍.class)){
				bonus += 0.1f;
			}
			if(hero.visibleEnemies()>0){
				bonus *=精神支柱.增加();
			}else {
				bonus *=精神支柱.减少();
			}
			bonus *=断骨法杖.减少();
		}
		return bonus;
	}

	//4.0.3 兼容别名：神器充能速度倍率
	public static float rechargeSpeedMultiplier( Char target ){
		return artifactChargeMultiplier(target);
	}

	public static float artifactChargeMultiplier( Char target ){		float bonus = 1+ 0.1845f*getBuffedBonus(target, Energy.class);

		if (target instanceof Hero hero){

			bonus--;
			bonus+=hero.魔力(0.075f);

			int 神器数量=0;
			for(Item i:hero.belongings.backpack){
				if(i instanceof Artifact a)
					神器数量+=1+a.level();
			}
			if(算法.isDebug())bonus+=10;
			if(hero.符文("纯粹主义术师"))
				bonus+=1/hero.attackDelay();
			if(hero.符文("神器收集家"))
				bonus+=神器数量*0.2f;

			if (hero.belongings.armor instanceof 能袍){
				bonus += 0.1f;
			}
			if(hero.符文("回归基本功"))bonus+=1.65f;
			if(hero.符文("无限火力"))bonus+=3.5f;
			if(hero.符文("缩小引擎"))bonus+=0.04f*hero.缩小引擎;
			if(hero.符文("面包和奶酪"))bonus+=0.5f;
			if(hero.符文("尖端发明家"))bonus+=.35f;
			if(hero.符文("由暴生急"))bonus+=0.5*hero.暴击率();
			if(hero.visibleEnemies()>0){
				bonus *=精神支柱.增加();
			}else {
				bonus *=精神支柱.减少();
			}
		}
		return bonus;
	}
	public static float weaponChargeMultiplier( Char target ){
		float bonus = 1+ 0.1845f*getBuffedBonus(target, Energy.class);

		if (target instanceof Hero hero){

			bonus--;
			bonus+=hero.魔力(0.075f);


			if(hero.符文("纯粹主义术师"))
				bonus+=1/hero.attackDelay();
			if(算法.isDebug())bonus+=10;
			if(hero.符文("回归基本功"))bonus+=1.65f;
			if(hero.符文("无限火力"))bonus+=3.5f;
			if(hero.符文("缩小引擎"))bonus+=0.04f*hero.缩小引擎;
			if(hero.符文("面包和果酱"))bonus+=0.5f;
			if(hero.符文("尖端发明家"))bonus+=0.35f;
			if(hero.符文("由暴生急"))bonus+=0.5*hero.暴击率();
		}

		return bonus;
	}
	
	public class Energy extends RingBuff {
	}
}
