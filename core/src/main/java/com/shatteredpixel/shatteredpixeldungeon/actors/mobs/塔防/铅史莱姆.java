package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 铅史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.灰色.class;
		speed=1;
		RED=23;
		死亡分裂表=new 塔防史莱姆[]{new 黑史莱姆(2)};
	}
	static {
		层级表=new 塔防史莱姆[]{new 红史莱姆(),
				new 蓝史莱姆(),
				new 绿史莱姆(),
				new 黄史莱姆(),
				new 粉史莱姆(),
				new 黑史莱姆(),
							new 铅史莱姆(),
							};
	}
	public 铅史莱姆(int 数量){
		super(数量);
	}
	public 铅史莱姆(){
		super(1);
	}

}
