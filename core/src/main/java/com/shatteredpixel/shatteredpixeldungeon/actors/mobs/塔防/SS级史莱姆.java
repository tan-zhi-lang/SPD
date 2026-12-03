package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class SS级史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.红.class;
		HP=HT= 700;
		RED=3164;
		speed=0.26f;
		死亡分裂表=new 塔防史莱姆[]{new S级史莱姆(4)};
	}

	@Override
	protected boolean act(){
		sprite.aura( 0xFF4444, 5 );
		return super.act();
	}

	public SS级史莱姆(int 数量){
		super(数量);
	}
	public SS级史莱姆(){
		super(1);
	}


}
