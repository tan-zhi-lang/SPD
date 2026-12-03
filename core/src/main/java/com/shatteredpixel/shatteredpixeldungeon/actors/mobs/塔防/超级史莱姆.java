package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 超级史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.深灰.class;
		HP=HT= 818;
		speed=2.64f;
		死亡分裂表=new 塔防史莱姆[]{new 陶瓷史莱姆(6).重生()};
	}

	@Override
	protected boolean act(){
		sprite.aura( 0x999999, 5 );
		return super.act();
	}

	public 超级史莱姆(int 数量){
		super(数量);
	}
	public 超级史莱姆(){
		super(1);
	}


}
