

package com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs;

import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Healing;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.血药;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

public class 永生秘药 extends Elixir {

	{
		image = ItemSpriteSheet.永生秘药;
		icon = Dungeon.isChallenged(Challenges.NO_HEALING)?ItemSpriteSheet.Icons.毒粹:ItemSpriteSheet.Icons.永生;
		
		

		talentFactor = 2f;
	}
	@Override
	public int value() {
		return quantity * 120;
	}
	
	@Override
	public void apply( Hero hero ) {
		PotionOfHealing.cure( hero );
		heal( hero );
		hero.belongings.uncurseEquipped();
		if(hero.符文("恢复的宠爱"))hero.治疗成长+=0.25f;
		hero.buff( Hunger.class ).吃饭(Hunger.STARVING);
	}
	
	public static void heal( Char ch){
		if (ch == Dungeon.hero && Dungeon.isChallenged(Challenges.NO_HEALING)){
			pharmacophobiaProc(Dungeon.hero);
		} else {
			//starts out healing 30 hp, equalizes with hero health total at level 11
			Healing healing = Buff.affect(ch,Healing.class);
			healing.setHeal(ch.HT,1,0,true);
			if (ch == Dungeon.hero){
				GLog.绿(Messages.get(PotionOfHealing.class,"heal"));
			}
		}
	}
	
	public static void pharmacophobiaProc( Hero hero ){
		// harms the hero for ~40% of their max HP in poison
		Buff.affect( hero, Poison.class).set(5 + hero.lvl/2f*1.2f);
	}

	@Override
	public String desc(){
		if(Dungeon.isChallenged(Challenges.NO_HEALING)&&isIdentified())return "你对此过敏，会中毒。";
		return super.desc();
	}
	
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {
		
		{
			inputs =  new Class[]{PotionOfHealing.class,
					血药.class,};
			inQuantity = new int[]{1,1,};
			
			cost = 10;
			
			output = 永生秘药.class;
			outQuantity = 1;
		}
		
	}
	
}
