package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 黄史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.黄.class;
		speed=3.2f;
		RED=4;
		死亡分裂表=new 塔防史莱姆[]{new 绿史莱姆()};
	}


	public 黄史莱姆(int 数量){
		super(数量);
	}
	public 黄史莱姆(){
		super(1);
	}



}
