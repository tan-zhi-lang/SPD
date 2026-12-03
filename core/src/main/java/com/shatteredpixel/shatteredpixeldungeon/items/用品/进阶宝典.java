

package com.shatteredpixel.shatteredpixeldungeon.items.用品;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;

public class 进阶宝典 extends 用品{
	
	
	{
		image = ItemSpriteSheet.MASTERY;
	}
	
	@Override
	public void 使用(Hero hero){
		hero.进阶=true;
		
		super.使用(hero);
	}

	@Override
	public String desc(){
		if(Dungeon.更改玩法(更改玩法.简单模式))
			return Messages.get(this,"desc2");

		return super.desc();
	}
}
