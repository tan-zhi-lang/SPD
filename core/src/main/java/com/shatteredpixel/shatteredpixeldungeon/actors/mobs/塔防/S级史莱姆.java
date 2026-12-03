package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class S级史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.蓝.class;
		HP=HT= 200;
		RED=616;
		speed=2.2f;
		死亡分裂表=new 塔防史莱姆[]{new 陶瓷史莱姆(4)};
	}

	@Override
	protected boolean act(){
		sprite.aura( 0x3399FF, 5 );
		return super.act();
	}


	public S级史莱姆(int 数量){
		super(数量);
	}
	public S级史莱姆(){
		super(1);
	}



}
