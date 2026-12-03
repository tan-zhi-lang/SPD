package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 绿史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.class;

		speed=1.8f;
		RED=3;
		死亡分裂表=new 塔防史莱姆[]{new 蓝史莱姆()};
	}


	public 绿史莱姆(int 数量){
		super(数量);
	}
	public 绿史莱姆(){
		super(1);
	}



}
