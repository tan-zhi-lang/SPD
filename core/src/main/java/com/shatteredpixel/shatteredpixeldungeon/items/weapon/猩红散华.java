

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.effects.Beam;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.真ConeAOE;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.算法;

public class 猩红散华 extends Weapon{

	{
		image = ItemSpriteSheet.猩红散华;
		hitSound = Assets.Sounds.攻击箭;
		范围=5;
		血光 = true;
		红底色 = true;


		命中=0.6f;
		伤害=0.8f;
		吸血=0.07f;
		tier = 5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null){
			//
			//霰弹式散射:稳定发数,基础4发,1/2概率+1发,真ConeAOE均匀散布135°,落点允许重复
			int x=4;
			if(算法.概率学(1/2f))
				x++;
			if(算法.概率学(1/4f))
				x++;
			if(算法.概率学(1/8f))
				x++;
			if(算法.概率学(1/16f))
				x++;

			Ballistica b=new Ballistica(attacker.pos,defender.pos,Ballistica.STOP_TARGET);
			真ConeAOE cone=new 真ConeAOE(b,45,x);

			for(Ballistica ray: cone.outerRays){

				int cell=ray.collisionPos;
				Char ch=Actor.findChar(cell);

				if(cell!=-1){
					float finalDamage=damage;
					attacker.扔出(cell,new 吸血刀(),()->{
						if(ch!=null){
							if(attacker.sprite!=null&&ch.isAlive()){
								attacker.sprite.parent.add(new Beam.DeathRay(attacker,ch));
							}
							ch.damage(finalDamage);

							attacker.回血(0.05f*finalDamage);

						}
					});
				}
			}

		}
		return super.attackProc( attacker, defender, damage );
	}

}
