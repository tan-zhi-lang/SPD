

package com.shatteredpixel.shatteredpixeldungeon.items.用品;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 圣诞礼物 extends 用品{
	
	
	{
		image = ItemSpriteSheet.圣诞礼物;
	}
	
	@Override
	public void 使用(Hero hero){
		Generator.random().collect();
		super.使用(hero);
	}
}
