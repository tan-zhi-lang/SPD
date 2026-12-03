

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.天降;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.岩祖拳头;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.PathFinder;

public class 岩祖大哥大 extends Weapon{

	{
		image = ItemSpriteSheet.岩祖大哥大;
		hitSound = Assets.Sounds.ROCKS;
		
		紫光=true;
		紫底色=true;
		延迟自动转=false;
		延迟=2;
		tier = 5;
	}

	@Override
	public float 伤害(){
		return super.伤害()*阶5伤害;
	}


	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null)
		天降.落(defender.pos,new 岩祖拳头(),()->{
			for(int n: PathFinder.范围5){
				Char c=Actor.findChar(defender.pos+n);
				if(c!=null&&c.alignment==Char.Alignment.ENEMY)
					c.damage(damage*3);

				defender.damage(damage*3);
			}
			Sample.INSTANCE.play(Assets.Sounds.ROCKS);
			PixelScene.shake(5,2);
		}).缩放(22);

		return super.attackProc( attacker, defender, damage );
	}
}
