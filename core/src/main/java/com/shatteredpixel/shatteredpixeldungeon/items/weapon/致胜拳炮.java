

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.拳击手套;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 致胜拳炮 extends Weapon{
	{
		image = ItemSpriteSheet.致胜拳炮;
		hitSound = Assets.Sounds.P250;
		伤害= 0.7f;
		范围=3;
		
		绿底色=true;

//		发射器=true;
//		发射物=new 拳击手套();
//		充能=false;
//		无限战技=true;

		tier=5;
	}

//	@Override
//	public float 发射器最小攻击(){
//		return super.最小攻击()*1.5f;
//	}
//	@Override
//	public float 发射器最大攻击(){
//		return super.最大攻击()*1.5f;
//	}
	@Override
	public float attackProc(Char attacker,Char defender,float damage) {
		if(defender!=null){
			attacker.扔出(defender.pos,new 拳击手套(),()->{

			});
			damage*=2;
		}
		return super.attackProc( attacker, defender, damage );
	}

}
