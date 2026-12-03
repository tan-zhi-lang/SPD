package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.S级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.标准.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.陶瓷史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 利刃阵法 extends 塔防阵法{

	
	{
		spriteClass = 阵法动画.利刃阵法.class;

		路线回收 = new int[][] {
				{0,0,0},

				{150,220,550,3200,20500},//[PLACEHOLDER] 4/5级费用待调
				{150,150,450,2700,15000},
				{100,225,600,3500,45000},
		};

		伤害=1;
		弹射=1;
		消除分裂=1;
		attackdelay=1.12f;

		energy= 250;
		viewDistance = 1;
	}

	@Override
	public int 暴击(){
		int x=0;
		if(c>=4) x=44;
		if(c>=5) x=100;
		return super.暴击()+x;
	}

	@Override
	public int 暴击次数(){
		int x=0;
		if(c>=4) x=7;
		return super.暴击次数()+x;
	}


	public int totalZaps = 0;

	@Override
	public int 视野范围(){
		int x=viewDistance;
		if(a>=5)x++;
		if(b>=5)x++;

		if(c>=1)x++;
		if(c>=3) x++;

		return x;
	}
	//光环攻击蓄力：每回合+1，攒满一次 attackDelay 就扫一圈，攻速升级才真正生效
	public float 蓄力 = 0;

	@Override
	protected boolean act(){
		蓄力 += 1f;
		while(蓄力 >= attackDelay()){
			蓄力 -= attackDelay();
			光环攻击();
		}
		return super.act();
	}

	private void 光环攻击(){
		for(int n: 攻击范围内()){
			Char c=Actor.findChar(pos+n);
			if(c!=null&&c.alignment==Alignment.ENEMY){
				if(canAttack(c))
					//走弹射攻击：弹射与暴击计数才会生效
					弹射攻击(c, c2 -> c2.damage(伤害(c2), this));
			}
		}
	}

	@Override
	public int 消除分裂(){
		int x= super.消除分裂();
		if(a>=1) x+=1;
		if(a>=2) x+=1;
		if(a>=3) x+=1;
		if(a>=5) x+=3;
	return x;
	}

	@Override
	public int 伤害(Char enemy){
		int x= super.伤害(enemy);
		if(enemy instanceof 塔防史莱姆 t){
			if(a>=5&&t.大于层级(S级史莱姆.class))x+=1;
			if(b>=5&&t.大于层级(S级史莱姆.class))x+=4;
			if(c>=5&&t.大于层级(陶瓷史莱姆.class)) x+=13;
		}
		return x;
	}

	@Override
	public int 伤害(){
		int x=0;
		if(b>=3) x+=3;
		if(b>=4) x+=5;
		if(b>=5) x+=3;

		if(c>=4) x+=1;
		if(c>=5) x+=3;
		return super.伤害()+x;
	}

	@Override
	public int 弹射(){
		int x=0;
		if(a>=3) x++;

		if(b>=4) x++;
		if(b>=5) x++;

		if(c>=2) x++;
		if(c>=3) x++;
		return super.弹射()+x;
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
	@Override
	public float attackDelay() {
		float x=super.attackDelay();
		if(b>=1) x*=0.75f;
		if(b>=2) x*=0.75f;
		if(b>=4) x/=2f;
		if(b>=5) x=0.1f;

		if(a>=4) x/=3f;
		if(a>=5) x*=0.6f;
		return x;
	}

	private void zap() {
		spend(this.attackDelay());
		Char enemy = this.enemy;
		
		totalZaps++;
	}

	public void onZapComplete() {
		zap();
		next();
	}
	

	
	@Override
	public CharSprite sprite() {
		阵法动画.利刃阵法 sprite = (阵法动画.利刃阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.利刃阵法)sprite).updateTier(tier());
		sprite.place(pos);
	}





	private static final String TOTAL_ZAPS = "total_zaps";
	private static final String CHARGE = "charge";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);

		bundle.put(TOTAL_ZAPS, totalZaps);
		bundle.put(CHARGE, 蓄力);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);

		totalZaps = bundle.getInt(TOTAL_ZAPS);
		蓄力 = bundle.getFloat(CHARGE);
	}

	
}