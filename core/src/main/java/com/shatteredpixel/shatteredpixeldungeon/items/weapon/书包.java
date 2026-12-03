

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 书包 extends Weapon{

	{
		image = ItemSpriteSheet.书包;
		

		tier = 1;
		专属=true;
		
		伤害=0.6f;
		

	}
	
	@Override
	public String desc(){
		int d=0;
		if(curUser!=null){
			for(Item i:curUser.belongings){
				if(i instanceof Scroll s)d+=s.quantity()/2;
			}
		}
		return Messages.get(this,"desc",d);
	}
	@Override
	public int max(int lvl) {
		int d=0;
		if(curUser!=null){
			for(Item i:curUser.belongings){
				if(i instanceof Scroll s)d+=s.quantity()/2;
			}
		}
		return  super.max(lvl)+d;
	}
}
