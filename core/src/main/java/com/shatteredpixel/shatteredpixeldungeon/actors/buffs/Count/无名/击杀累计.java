package com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Count.无名;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.CountBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.属性锻造器;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯秘卷;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.watabou.utils.Bundle;

public class 击杀累计 extends CountBuff{
	public float 屠杀;
	public float 丘比;
	public float 属性;
	private static final String 屠杀x = "屠杀";
	private static final String 丘比x = "丘比";
	private static final String 属性x = "属性";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(屠杀x, 屠杀);
		bundle.put(丘比x, 丘比);
		bundle.put(属性x, 属性);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		屠杀 = bundle.getFloat(屠杀x);
		丘比 = bundle.getFloat(丘比x);
		属性 = bundle.getFloat(属性x);
	}
	@Override
	public float set(float x){
		if(target instanceof Hero hero){

			if(hero.符文("海克斯获取:屠杀")){
				屠杀++;
				if(屠杀>=125){
					屠杀=0;
					new 海克斯秘卷(true).collect();
				}
			}


			if(hero.符文("丘比")){
				if(丘比!=70)
					丘比++;
			}

			if(Dungeon.系统挂来(系统挂来.怪物猎场)){
				属性++;
				if(属性>=25){
					属性=0;
					new 属性锻造器().collect();
				}
			}

		}


		return super.set(x);
	}
}