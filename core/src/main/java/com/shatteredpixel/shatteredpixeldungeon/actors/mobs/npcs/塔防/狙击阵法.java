package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.SSS级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.SS级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.S级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.超级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.陶瓷史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 狙击阵法 extends 塔防阵法{
	

	
	public int totalZaps = 0;
	
	{
		spriteClass = 阵法动画.狙击阵法.class;
		
		viewDistance = 64;

		路线回收 = new int[][] {
				{0,0,0},

				{350,1300,2200,6300,32000},//[PLACEHOLDER] 4/5级费用待调
				{450,450,2700,7600,12000},
				{200,450,2100,4100,14900},
		};
		energy=350;
		attackdelay=1.59f;
		伤害=2;
		消除分裂=1;
		弹射=1;

	}

	@Override
	public boolean canAttack(Char enemy){
		return super.canAttack(enemy)&&enemy.distance(this)>1;
	}

	@Override
	public int 伤害(Char enemy){
		int x=super.伤害(enemy);
		if(enemy instanceof 塔防史莱姆 t){
			if(a>=3&&t.是史莱姆(陶瓷史莱姆.class))x+=50;
			if(c>=1&&t.Camouflage)x+=2;
			if(c>=2&&t.Camouflage)x+=2;
			if(b>=4&&t.大于层级(S级史莱姆.class)) x+=2;
			if(b>=5&&t.大于层级(S级史莱姆.class))x+=2;
		}
		return x;
	}
	@Override
	public int 伤害(){
		int x=super.伤害();

		if(a>=3) x+=20;
		if(a>=4) x+=10;
		if(a>=5) x+=110;


		return x;
	}
	@Override
	public int 弹射范围(){
		int x=super.弹射范围();

		if(a>=3) x+=1;


		return x;
	}

	@Override
	public int 消除分裂(Char enemy){
		int x=super.消除分裂(enemy);

		return x;
	}


	@Override
	public int 弹射(){
		int x=0;
		if(c>=3)x+=1;
		if(c>=4)x+=1;
		if(c>=5)x+=1;
		return super.弹射()+x;
	}

	@Override
	public float attackDelay(){
		float x=super.attackDelay();
		if(b>=1) x*=0.7f;
		if(b>=2) x*=0.7f;

		if(b>=3) x=0.3f;
		if(b>=4) x/=2f;
		if(b>=5) x/=3.5f;

		if(c>=5) x*=0.2f;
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
		if(c>=5)
			Dungeon.energy(32);
		else if(c>=4)
			Dungeon.energy(12);

		if(a>=4){
			float x=0;
			if(enemy instanceof 塔防史莱姆 t){
				if(t.是史莱姆(S级史莱姆.class))x=3;
				if(a>=5&&t.是史莱姆(S级史莱姆.class))x=7;

				if(t.是史莱姆(SS级史莱姆.class)) x=1.5f;
				if(a>=5&&t.是史莱姆(SS级史莱姆.class))x=6;

				if(t.是史莱姆(SSS级史莱姆.class)) x=0.75f;
				if(a>=5&&t.是史莱姆(SSS级史莱姆.class))x=3;

				if(t.是史莱姆(超级史莱姆.class)) x=0.75f;
				if(a>=5&&t.是史莱姆(超级史莱姆.class))x=4;
			}

			if(x>0)
					Buff.prolong(enemy,Paralysis.class,x);
		}
		if(c>=1&&enemy instanceof 塔防史莱姆 t&&t.Camouflage)
		弹射攻击(enemy, c -> {

			c.damage( 伤害(c), this );
		});
		弹射攻击(enemy, c -> {

			c.damage( 伤害(c), this );
		});

		if(c>=2)
		for (int n : 范围内(c>=4?1:0)){
			Char c= Actor.findChar(enemy.pos+n);
			//溅射只伤敌人，不波及英雄与友方结晶
			if(c!=null&&c.alignment==Char.Alignment.ENEMY){

				弹射攻击(enemy, c2 -> {
					c.damage( 1, this );
				});
			}
		}
		totalZaps++;
	}
	
	public void onZapComplete() {
		zap();
		next();
	}
	

	
	@Override
	public CharSprite sprite() {
		阵法动画.狙击阵法 sprite = (阵法动画.狙击阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.狙击阵法)sprite).updateTier(tier());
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