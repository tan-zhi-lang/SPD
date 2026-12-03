package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.标准;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;
import com.watabou.noosa.audio.Sample;

public class 塔防史莱姆 extends com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆{

	{
		spriteClass = SlimeSprite.class;
		HP=HT= 45;
		speed=0.75f;
		energy=5;
		properties.add(Property.MINIBOSS);
	}
	@Override
	public int attackSkill(Char target) {
		return 12;
	}


	public 塔防史莱姆(int 数量){
		super(数量);
	}
	public 塔防史莱姆(){
		super(1);
	}

	@Override
	public float min() {
		return 2;
	}
	@Override
	public float max() {
		return 5;
	}

	@Override
	public void damage(float dmg){
		Sample.INSTANCE.play(Assets.Sounds.史莱姆);
		super.damage(dmg);
	}


}
