

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Charm;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Dread;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Terror;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Vertigo;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.sprites.DM0Sprite;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Random;

public class DM0 extends Mob {

	{
		spriteClass = DM0Sprite.class;

		HP=HT= Dungeon.真层数(1);
		
		state = WANDERING;
		flying = true;
		
		properties.add(Property.机械);
		loot = Random.oneOf(Generator.randomUsingDefaults( Generator.Category.POTION ),
							Generator.randomUsingDefaults( Generator.Category.SCROLL ));
	}
	@Override
	public int defenseSkill(Char enemy) {
		return Char.INFINITE;
	}
	@Override
	public float speed() {
		if(hasbuff(Paralysis.class)){
			return 0;
		}
		if(enemy!=null&&Dungeon.level.distance(enemy.pos,pos)<=2)
			return super.speed()*5/6f;
		else
			return super.speed()*9/6f;
	}
	@Override
	public float 防御时(Char enemy,float damage){

		return super.防御时(enemy,damage);
	}
	@Override
	public Char chooseEnemy() {
		return null;
	}
	
	@Override
	public boolean add( Buff buff) {
		if(
				buff instanceof Paralysis||
		   buff instanceof Vertigo||
		   buff instanceof Charm||
		   buff instanceof Dread||
		   buff instanceof Terror||
		   buff instanceof Frost){
			damage(HT,buff);
			return true;
		}
		return false;
	}
	@Override
	public void die(Object 来源) {

		Sample.INSTANCE.play(Assets.Sounds.故障警报);
		flying = false;
		super.die(来源);
	}
	
}
