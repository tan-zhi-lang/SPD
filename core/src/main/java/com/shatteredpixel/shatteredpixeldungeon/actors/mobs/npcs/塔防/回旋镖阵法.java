package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.每回合受伤;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.S级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.标准.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.陶瓷史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 回旋镖阵法 extends 塔防阵法{
	

	
	public int totalZaps = 0;
	
	{
		spriteClass = 阵法动画.回旋镖阵法.class;
		
		viewDistance = 3;

		伤害=1;
		弹射=1;
		路线回收 = new int[][] {
				{0,0,0},

				{200,280,600,2000,32000},//[PLACEHOLDER] 4/5级费用待调
				{175,250,1250,4200,35000},
				{100,300,1300,2700,50000},
		};
		energy= 315;
		attackdelay=1.2f;

	}


	//光环攻击蓄力：每回合+1，攒满一次 attackDelay 就扫一圈，攻速升级才真正生效
	public float 蓄力 = 0;

	@Override
	protected boolean act(){
		蓄力 += 1f;
		while(蓄力 >= attackDelay()){
			蓄力 -= attackDelay();

			if(a>=5)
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
					弹射攻击(c, c2 -> c2.damage(20, this));
			}
		}
	}

	@Override
	public int 伤害(Char enemy){
		int x= super.伤害(enemy);
		if(enemy instanceof 塔防史莱姆 t){

			if(a>=4&&t.是史莱姆(陶瓷史莱姆.class))
				x+=1;

			if(a>=5&&t.是史莱姆(陶瓷史莱姆.class))
				x+=9;

			if(b>=3&&t.大于层级(S级史莱姆.class))
				x+=1;
			if(c>=4&&t.大于层级(S级史莱姆.class))
				x+=16;
			if(c>=5&&t.大于层级(S级史莱姆.class))
				x+=40;
		}
		return x;
	}

	@Override
	public int 消除分裂(){
		int x=0;
		if(c>=2)x++;
		
		return super.消除分裂()+x;
	}
	@Override
	public int 伤害(){
		int x=0;


		if(a>=5)x+=5;

		if(b>=4)x+=1;
		if(b>=5)x+=9;

		if(c>=2)x++;
		if(c>=4)x+=2;
		if(c>=5)x+=20;
		return super.伤害()+x;
	}
	@Override
	public int 弹射范围(){
		int x=0;

		if(a>=2) x++;
		if(a>=3) x++;
		if(a>=4) x++;
		if(a>=5) x+=60;
		return super.弹射范围()+x;
	}

	@Override
	public int 弹射(){
		int x=0;

		if(a>=1) x++;
		if(a>=2) x++;
		if(a>=3) x++;

		if(a>=5)x+=4;

		if(c>=3)x+=1;
		if(c>=4)x+=2;
		if(c>=5)x+=3;
		return super.弹射()+x;
	}

	@Override
	public int 暴击(){
		int x=0;
		
		return super.暴击()+x;
	}

	@Override
	public int 暴击次数(){
		int x=0;
		
		return super.暴击次数()+x;
	}

	@Override
	public float attackDelay(){
		float x=super.attackDelay();
		if(a>=4) x/=3;

		if(b>=1)x*=0.75f;
		if(b>=2)x/=1.5f;
		if(b>=3)x/=4;
		if(b>=4)x/=2.5f;

		if(b>=5)x=0.03f;

		if(c>=5)x/=2f;


		return x;
	}

	@Override
	public int 视野范围(){
		int x=viewDistance;
		if(c>=1)x++;
		if(c>=2)x++;
		if(c>=3)x++;
		if(c>=4)x++;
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
		if(a>=5&&enemy instanceof 塔防史莱姆 t&&t.大于层级(S级史莱姆.class)){
			Buff.affect(enemy,每回合受伤.class).set(100,10,回旋镖阵法.class);
		}

		if(c>5)
			Buff.prolong(enemy,Paralysis.class,0.25f);
		if(c>=4)
		for (int n : 范围内(5)){
			Char c= Actor.findChar(enemy.pos+n);
			//溅射只伤敌人，不波及英雄与友方结晶
			if(c!=null&&c.alignment==Char.Alignment.ENEMY){

				弹射攻击(c, c2 -> {

					c.damage( 100, this );

				});
			}
		}

		if(c>=2&&enemy instanceof com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆 t&&t.Camouflage)
			弹射攻击(enemy, c -> {

				c.damage( 伤害(c), this );
			});
		if(c>=3)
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
		阵法动画.回旋镖阵法 sprite = (阵法动画.回旋镖阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.回旋镖阵法)sprite).updateTier(tier());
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