package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 蓝史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.蓝.class;

		speed=1.4f;
		RED=2;
		死亡分裂表=new 塔防史莱姆[]{new 红史莱姆()};
	}


	public 蓝史莱姆(int 数量){
		super(数量);
	}
	public 蓝史莱姆(){
		super(1);
	}

}
