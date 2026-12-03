package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.audio.Sample;

public class Evan破碎之刃 extends Weapon{

	{
		image = ItemSpriteSheet.Evan破碎之刃;
		hitSound = Assets.Sounds.攻击砍;
		tier = 5;
		绿底色=true;
		绿光=true;
	}
	@Override
	public float strength(int lvl){
		return 0;
	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null){
			PixelScene.shake(5,2);
			Sample.INSTANCE.play(Assets.Sounds.ROCKS);
			defender.damage(damage);
			damage=0;
		}
		return super.attackProc(attacker,defender,damage);
	}
}