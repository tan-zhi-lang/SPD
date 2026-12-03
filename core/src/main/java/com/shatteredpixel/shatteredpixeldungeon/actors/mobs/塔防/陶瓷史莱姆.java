package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 陶瓷史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.陶瓷.class;
		HP=HT= 10;
		speed=2.5f;
		RED=104;
		死亡分裂表=new 塔防史莱姆[]{new 彩虹史莱姆(2)};
	}


	public 陶瓷史莱姆(int 数量){
		super(数量);
	}
	public 陶瓷史莱姆(){
		super(1);
	}


}
