package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 彩虹史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.彩虹.class;

		speed=2.2f;
		RED=47;
		死亡分裂表=new 塔防史莱姆[]{new 斑马史莱姆(2)};
	}


	public 彩虹史莱姆(int 数量){
		super(数量);
	}
	public 彩虹史莱姆(){
		super(1);
	}



}
