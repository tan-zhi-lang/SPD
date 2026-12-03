

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.SheepSprite;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Random;

public class 超级魔法绵羊 extends Mob {

	{
		spriteClass = SheepSprite.class;

		HP=HT= Dungeon.真层数(1);
		state = WANDERING;
		loot = Random.oneOf(Generator.randomArtifact(),
							Generator.randomWand(),Generator.randomRing());
	}
	private static final String[] LINE_KEYS = {"Baa!", "Baa?", "Baa.", "Baa...", "Baba"};

	@Override
	public Char chooseEnemy() {
		return null;
	}

	@Override
	public float speed() {
		if(enemy!=null&&Dungeon.level.distance(enemy.pos,pos)<=2)
			return super.speed()*5/6f;
		else
			return super.speed()*9/6f;
	}

	@Override
	public void damage(float dmg, Object 来源){
		
		String s=Random.element(LINE_KEYS);
		sprite.showStatus(CharSprite.中性黄,Messages.get(this,s));
		
		Badges.解锁兽灵();
		if(s.equals("Baba")){
			Dungeon.hero.earnExp(Dungeon.真层数(0.5f),getClass());
		}
		Sample.INSTANCE.play(Assets.Sounds.SHEEP,1,Random.Float(0.91f,1.1f));

		super.damage(dmg,来源);

		if(isAlive()){
			ScrollOfTeleportation.teleportChar(this);
		}
	}
}
