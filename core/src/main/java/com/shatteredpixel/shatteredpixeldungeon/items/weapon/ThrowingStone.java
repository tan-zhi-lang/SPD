

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invulnerability;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.重击;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.算法;

public class ThrowingStone extends Weapon{
	
	{
		image = ItemSpriteSheet.THROWING_STONE;
		tier = 1;
		伤害=0.6f;
		技能=new 重击();
	}
	public int tier(){
		return super.tier()+(Dungeon.符文("升级石头")?4:0);
	}
	@Override
	public float pickupDelay() {
		return 0;
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(attacker instanceof Hero){
			if(defender!=null&&defender.第x次防御==1){
				Buff.prolong(defender,Paralysis.class,1);

				if(Dungeon.符文("冰雹"))
					算法.修复效果(()->{
						Buff.affect(defender,Frost.class,Frost.DURATION);
					});

				if(Dungeon.符文("圣石"))
					Buff.prolong(attacker,Invulnerability.class,2);
			}
			if(Dungeon.符文("碎石")&&defender!=null)
				Buff.affect(defender,Bleeding.class).set(damage);
			if(Dungeon.符文("石头剪刀布")&&算法.概率学(1/3f))
				damage*=9;
			if(Dungeon.符文("巨石强森"))
				damage*=10;
			if(Dungeon.符文("陨石"))
				damage*=20;
		}
		return super.attackProc( attacker, defender, damage );
	}
	@Override
	public int energyVal() {
		return 1;
	}
	@Override
	public int value() {
		return 0;
	}
}
