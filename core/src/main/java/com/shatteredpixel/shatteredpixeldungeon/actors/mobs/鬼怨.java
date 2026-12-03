

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Imp;
import com.shatteredpixel.shatteredpixeldungeon.items.food.噩梦粮食;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.装甲之戒;
import com.shatteredpixel.shatteredpixeldungeon.sprites.鬼怨动画;
import com.watabou.noosa.audio.Sample;

public class 鬼怨 extends Mob {

	private static final float SPAWN_DELAY	= 2f;
	
	{
		spriteClass = 鬼怨动画.class;

		HP=HT=Dungeon.真层数(5)+Dungeon.区域(3);

		EXP= Dungeon.真层数(0.5f);
		maxLvl=Dungeon.区域()*5;
		
		viewDistance=6;
		loot = 噩梦粮食.class;
		lootChance = 1/8f;
		flying = true;

		properties.add(Property.UNDEAD);
		properties.add(Property.INORGANIC);
	}
	
	
	@Override
	public void die(Object 来源){
		Sample.INSTANCE.play(Assets.Sounds.鬼叫);
		super.die(来源);
	}
	
	@Override
	public float min() {
		return Dungeon.真层数(1);
	}
	@Override
	public float max() {
		return Dungeon.真层数(1.5f)+Dungeon.区域(1.5f);
	}
	
	
	@Override
	public int attackSkill(Char target) {
		if(target instanceof Hero hero){
			if(hero.belongings.armorDR()!=null
			   &&(hero.belongings.armorDR().强化等级()>0||hero.belongings.armorDR().hasGlyph()))
				return Dungeon.区域(8);
			
			if(hero.hasbuff(装甲之戒.装甲.class))
				return Dungeon.区域(8);
		}
		return Char.INFINITE;
	}
	
	@Override
	public int defenseSkill(Char target) {
		if(target instanceof Hero hero){
			
			if(hero.belongings.weapon!=null
			   &&(hero.belongings.weapon.强化等级()>0||hero.belongings.weapon.hasEnchant()))
				return Dungeon.真层数(0.5f)+Dungeon.区域(0.5f);

		}
		return Char.INFINITE;
	}
	@Override
	public float drRoll() {
		return super.drRoll()+Dungeon.真层数(0.5f);
	}
	@Override
	public void rollToDropLoot() {
		Imp.Quest.oldProcess(this);
		super.rollToDropLoot();
	}
}
