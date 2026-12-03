

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Fire;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.火毒元素;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.灵焰元素;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.火毒;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素.灵焰;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.MagicalFireRoom;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 火焰剑 extends Weapon{
	{
		image = ItemSpriteSheet.火焰剑;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.9f;
		tier=5;
		金光=true;
		黄底色=true;
	}
	public static class Recipe extends com.shatteredpixel.shatteredpixeldungeon.items.Recipe.SimpleRecipe {

		{
			inputs =  new Class[]{Scimitar.class,
					PotionOfLiquidFlame.class,
					器灵.class,};
			inQuantity = new int[]{1,1,1,};

			cost = 15;

			output = 火焰剑.class;
			outQuantity = 1;
		}

	}
	float add=0.05f;
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		float x=1;
		if(defender!=null&&defender.hasbuff(火毒.class)){
			x+=add;
		}
		if(defender!=null&&defender.hasbuff(Burning.class)){
			x+=add;
		}
		if(defender!=null&&defender.hasbuff(灵焰.class)){
			x+=add;
		}
		if(Dungeon.level!=null&&Dungeon.level.blobs!=null){
			Fire fire = (Fire) Dungeon.level.blobs.get(Fire.class);
			if (fire != null && fire.volume > 0)
			x+=add*fire.volume/2f;
		}
		if(Dungeon.level!=null&&Dungeon.level.blobs!=null){
			灵焰元素 fire = (灵焰元素) Dungeon.level.blobs.get(灵焰元素.class);
			if (fire != null && fire.volume > 0)
			x+=add*fire.volume/2f;
		}
		if(Dungeon.level!=null&&Dungeon.level.blobs!=null){
			火毒元素 fire = (火毒元素) Dungeon.level.blobs.get(火毒元素.class);
			if (fire != null && fire.volume > 0)
			x+=add*fire.volume/2f;
		}
		if(Dungeon.level!=null&&Dungeon.level.blobs!=null){
			MagicalFireRoom.EternalFire eternalFire = (MagicalFireRoom.EternalFire)Dungeon.level.blobs.get(MagicalFireRoom.EternalFire.class);
			if (eternalFire != null && eternalFire.volume > 0) {
				x+=add*eternalFire.volume/2f;
			}
		}

		
		damage*=x;
		return super.attackProc( attacker, defender, damage );
	}
}
