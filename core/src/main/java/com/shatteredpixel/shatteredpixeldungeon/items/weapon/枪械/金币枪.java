

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 金币枪 extends 枪械{
	
	{
		maximage = ItemSpriteSheet.maxitem.金币枪;
		tier = 5;
		横条右上角=true;
		三连发切换=true;

		枪伤=1.5f;
		射速=6.5f;
		精度=0.75f;
		穿甲=0.8f;
		子弹=new Gold();
		image2 = ItemSpriteSheet.GOLD;
		hitSound2 = Assets.Sounds.GOLD;
	}

	@Override
	public float 最小枪械攻击(int lvl) {
		float dmg =super.最小枪械攻击(lvl);

		if(Dungeon.hero())dmg+=Dungeon.gold*0.015f;
		return Math.max(0, dmg);
	}

	@Override
	public float 最大枪械攻击(int lvl) {
		float dmg =super.最大枪械攻击(lvl);

		if(Dungeon.hero())dmg+=Dungeon.gold*0.07f;
		return Math.max(0, dmg);
	}

	@Override
	public float 伤害(){
		return super.伤害()*阶5伤害;
	}
	@Override
	public int initialCharges() {
		return 30;
	}
}
