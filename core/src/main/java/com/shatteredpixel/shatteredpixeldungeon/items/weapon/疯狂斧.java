

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.武技.劈斩;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 疯狂斧 extends Weapon{
	{
		image = ItemSpriteSheet.疯狂斧;
		hitSound = Assets.Sounds.攻击砍;
		延迟=1.3f;
		技能=new 劈斩();
		
		橙底色=true;
		tier=5;
	}

}
