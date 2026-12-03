package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.铅史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.陶瓷史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 飞镖阵法 extends 塔防阵法{
	

	
	public int totalZaps = 0;
	
	{
		spriteClass = 阵法动画.飞镖阵法.class;
		
		viewDistance = 2;

		伤害=1;
		弹射=1;

		路线回收 = new int[][] {
				{0,0,0},

				{140,200,320,1800,15000},//[PLACEHOLDER] 4/5级费用待调
				{100,190,450,1560,25000},
				{90,200,575,2050,21500},
		};
		energy= 200;
		attackdelay=0.95f;

	}



	@Override
	public int 伤害(Char enemy){
		int x= super.伤害(enemy);

		if(enemy instanceof 塔防史莱姆 t){
			if(t.强化&&a>=4) x+=2;
			if(t.强化&&a>=5) x+=3;

			if(a>=4&&t.是史莱姆(陶瓷史莱姆.class)) x+=3;
			if(a>=5&&t.是史莱姆(陶瓷史莱姆.class)) x+=5;

			if(a>=5&&t.是史莱姆(铅史莱姆.class)) x+=20;
		}


		return x;
	}

	@Override
	public int 消除分裂(){
		int x=super.消除分裂();
		if(a>=1)x++;
		if(a>=2)x++;
		if(a>=3)x++;

		if(b>=3)x+=2;
		return x;
	}
	@Override
	public int 伤害(){
		int x=super.伤害();

		if(a>=3) x+=1;
		if(a>=5) x+=3;

		if(b>=4) x+=1;
		if(b>=5) x+=20;

		if(c>=3) x+=2;
		if(c>=4) x+=3;
		if(c>=5) x+=2;
		return x;
	}
	@Override
	public int 弹射(){
		int x=0;

		if(a>=3) x+=1;
		if(a>=4) x++;
		if(a>=5) x+=3;

		if(b>=3) x++;

		if(c>=3) x++;
		if(c>=5) x++;
		return super.弹射()+x;
	}

	@Override
	public int 暴击(){
		int x=0;
		if(c>=4) x=50;
		if(c>=5) x=80;
		return super.暴击()+x;
	}

	@Override
	public int 暴击次数(){
		int x=0;
		if(c>=4) x=10;
		if(c>=5) x=5;
		return super.暴击次数()+x;
	}

	@Override
	public float attackDelay(){
		float x=super.attackDelay();

		if(b>=1) x*=0.85f;
		if(b>=2) x*=0.67f;
		if(b>=3) x*=0.75f;

		if(b>=4) x=0.225f;
		if(b>=5) x=0.15f;

		if(c>=4) x/=2;
		if(c>=5) x/=2;

		return x;
	}

	@Override
	public int 视野范围(){
		int x=viewDistance;
		if(c>=1)x++;
		if(c>=2)x++;
		if(c>=3)x++;

		if(c>=5) x++;

		return x;
	}
	
	@Override
	protected boolean doAttack(Char enemy) {
		boolean visible = fieldOfView[pos] || fieldOfView[enemy.pos];
		if (visible) {
			sprite.zap( enemy.pos );
		} else {
			zap();
		}
		
		return !visible;
	}
	private void zap() {
		spend(this.attackDelay());
		Char enemy = this.enemy;
		if(c>=2)
		弹射攻击(enemy, c -> c.damage( 伤害(enemy), this ));

		弹射攻击(enemy, c -> c.damage( 伤害(enemy), this ));

		totalZaps++;
	}
	
	public void onZapComplete() {
		zap();
		next();
	}
	

	
	@Override
	public CharSprite sprite() {
		阵法动画.飞镖阵法 sprite = (阵法动画.飞镖阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.飞镖阵法)sprite).updateTier(tier());
		sprite.place(pos);
	}


	

	
	
	private static final String TOTAL_ZAPS = "total_zaps";
	
	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		
		bundle.put(TOTAL_ZAPS, totalZaps);
	}
	
	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);

		totalZaps = bundle.getInt(TOTAL_ZAPS);
	}
	
	
}