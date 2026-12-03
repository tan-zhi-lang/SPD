package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 紫史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.紫.class;
		speed=3;
		RED=11;
		死亡分裂表=new 塔防史莱姆[]{new 粉史莱姆(2)};
	}
	static {
		层级表=new 塔防史莱姆[]{new 红史莱姆(),
				new 蓝史莱姆(),
				new 绿史莱姆(),
				new 黄史莱姆(),
				new 粉史莱姆(),
							new 紫史莱姆(),
							};
	}
	public 紫史莱姆(int 数量){
		super(数量);
	}
	public 紫史莱姆(){
		super(1);
	}


}
