package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class SSS级史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.class;
		HP=HT= 4000;
		RED=16656;
		speed=0.18f;
		死亡分裂表=new 塔防史莱姆[]{new SS级史莱姆(4)};
	}

	@Override
	protected boolean act(){
		sprite.aura( 0x00FF00, 5 );
		return super.act();
	}

	public SSS级史莱姆(int 数量){
		super(数量);
	}
	public SSS级史莱姆(){
		super(1);
	}


}
