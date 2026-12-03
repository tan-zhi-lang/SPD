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

import static com.shatteredpixel.shatteredpixeldungeon.Dungeon.hero;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MonkEnergy;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;


public class RingOfForce extends Ring{
	
	{
		icon = ItemSpriteSheet.Icons.RING_FORCE;
		buffClass = Force.class;
	}

	@Override
	protected RingBuff buff( ) {
		return new Force();
	}

	public class Force extends RingBuff {}
	
	public static int armedDamageBonus(Char ch){
		return getBuffedBonus(ch,Force.class);
	}

	public static int tier(){
		float str=Dungeon.hero!=null?
				Dungeon.hero.strength():
				10;
		int tier=Math.round(Math.max(1,(str-8)/2f));
		//each str point after 18 is half as effective
		if(tier>5){
			tier=5+Math.round((tier-5)/2f);
		}
		return tier;
	}
	
	public static float 额外(){
		Hero hero=Dungeon.hero;
		float dmg=0;
		if(Dungeon.hero()&&hero.strength()-10+2*tier()>0)dmg+=hero.strength()-10+2*tier();

		int level=getBuffedBonus(hero,Force.class);
		int tier=tier();
		if(Dungeon.hero()&&hero.buff(MonkEnergy.MonkAbility.UnarmedAbilityTracker.class)!=null){
			dmg+=Hero.英雄伤害(2,Math.round(1.5f*(Dungeon.hero.strength()-8)));
		}
		return dmg;
	}
	public static float 空手伤害倍(){
		float x=1;
		if(Dungeon.符文("一拳超人"))x*=100;
		return x;
	}
	
	public static float heromin(){
		if(Dungeon.hero()){
			float x= 0.1f*Dungeon.hero.strength()*空手伤害倍();

			if(Dungeon.hero.heroClass(HeroClass.机器))x*=3f;

			return x;
		}
		return 1;
	}
	
	public static float heromax(){
		if(Dungeon.hero()){
			float x= (Dungeon.hero.strength()-8)*空手伤害倍();
			if(Dungeon.hero.heroClass(HeroClass.机器))x*=3f;
			if(Dungeon.hero.belongings!=null)
				for(Item i: Dungeon.hero.belongings.backpack){
					if(i instanceof Ring r &&r.isEquipped(hero))
						x++;
				}
			return x;
		}
		return 2;
	}
	public static float max(){
		int x=0;
		if(Dungeon.hero()){
			if(Dungeon.hero.hasbuff(Force.class)){
				x=Dungeon.hero.buff(Force.class).buffedLvl();
			}
		}
		return max(x,tier());
	}
	
	//same as equivalent tier weapon
	public static float max(int lvl,float tier){
		if(lvl<=0){
			lvl=0;
		}
		
		return Math.max(0,tier*(lvl+1)
									 )*5/2f;
	}

	@Override
	public String statsInfo(){
		float tier=tier();
		if(isIdentified()){
			int level=soloBuffedBonus();
			String info=Messages.get(this,"stats",
									 max(level,tier));
			if(isEquipped(Dungeon.hero)&&soloBuffedBonus()!=combinedBuffedBonus(Dungeon.hero)){
				level=combinedBuffedBonus(Dungeon.hero);
				info+="\n\n"+Messages.get(this,"combined_stats",
										  max(level,tier));
			}
			return info;
		}else{
			return Messages.get(this,"stats",max(0,tier));
		}
	}

	@Override
	public String upgradeStat1(int level){
		if(cursed&&cursedKnown){
			level=Math.min(-1,level-6);
		}
		int tier=tier();
		return ""+max(level,tier);
	}

	
	public static boolean 空手(Hero hero){

		if(hero.belongings!=null){
			if(hero.buff(MonkEnergy.MonkAbility.UnarmedAbilityTracker.class)!=null){
				return true;
			}
			if(hero.belongings.weapon==null
			   &&hero.belongings.secondWep==null
			&&hero.belongings.thrown==null
			)
				return true;
		}
		return false;
	}

}

