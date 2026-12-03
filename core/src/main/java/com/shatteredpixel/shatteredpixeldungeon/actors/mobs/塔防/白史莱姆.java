package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 白史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.白.class;
		speed=2;
		RED=11;
		死亡分裂表=new 塔防史莱姆[]{new 粉史莱姆(2)};
	}


	public 白史莱姆(int 数量){
		super(数量);
	}
	public 白史莱姆(){
		super(1);
	}


}
