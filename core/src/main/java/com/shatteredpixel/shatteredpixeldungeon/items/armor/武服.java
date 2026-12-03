

package com.shatteredpixel.shatteredpixeldungeon.items.armor;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 武服 extends Armor {

	{
		image = ItemSpriteSheet.武服;
		换甲=Assets.Sounds.皮甲;
		嬗变= false;
		专属=true;
	}

	public 武服(){
		super(1);
	}

	
}