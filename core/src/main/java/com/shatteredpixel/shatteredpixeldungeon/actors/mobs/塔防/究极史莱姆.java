package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.sprites.SlimeSprite;

public class 究极史莱姆 extends 塔防史莱姆{

	{
		spriteClass = SlimeSprite.紫.class;
		HP=HT= 20000;
		RED=55760;
		speed=0.18f;
		死亡分裂表=new 塔防史莱姆[]{
				new 超级史莱姆(3),
				new SSS级史莱姆(2),
		};
	}

	@Override
	protected boolean act(){
		sprite.aura( 0x8800FF, 5 );
		return super.act();
	}

	public 究极史莱姆(int 数量){
		super(数量);
	}
	public 究极史莱姆(){
		super(1);
	}


}
