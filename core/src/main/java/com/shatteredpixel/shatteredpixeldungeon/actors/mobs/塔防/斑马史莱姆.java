package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 斑马史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.深灰.class;
		speed=1.8f;
		RED=23;
		死亡分裂表=new 塔防史莱姆[]{
				new 黑史莱姆(),
				new 白史莱姆(),
		};
	}


	public 斑马史莱姆(int 数量){
		super(数量);
	}
	public 斑马史莱姆(){
		super(1);
	}

}
