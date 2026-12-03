package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 粉史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.粉.class;
		speed=3.5f;
		RED=5;
		死亡分裂表=new 塔防史莱姆[]{new 黄史莱姆()};
	}


	public 粉史莱姆(int 数量){
		super(数量);
	}
	public 粉史莱姆(){
		super(1);
	}


}
