package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 黑史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.黑.class;

		speed=1.8f;
		RED=11;
		死亡分裂表=new 塔防史莱姆[]{new 粉史莱姆(2)};
	}

	public 黑史莱姆(int 数量){
		super(数量);
	}
	public 黑史莱姆(){
		super(1);
	}


}
