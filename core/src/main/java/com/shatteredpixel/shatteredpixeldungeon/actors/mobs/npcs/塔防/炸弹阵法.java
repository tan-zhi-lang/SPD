package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.S级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.SmokeParticle;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 炸弹阵法 extends 塔防阵法{
	

	
	public int totalZaps = 0;
	
	{
		spriteClass = 阵法动画.炸弹阵法.class;
		
		viewDistance = 3;

		路线回收 = new int[][] {
				{0,0,0},

				{250,650,1100,28000,55000},//[PLACEHOLDER] 4/5级费用待调
				{250,400,1000,3450,26000},
				{200,300,700,2500,30000},
		};
		energy=375;
		attackdelay=1.5f;
		伤害=2;
		弹射=1;

	}


	@Override
	public int 伤害(){
		int x=0;
		if(a>=1) x+=1;
		if(a>=3) x+=2;
		if(a>=5)x+=20;

		if(c>=4)x+=1;
		if(c>=4)x+=3;
		if(c>=5)x+=330;
		return super.伤害()+x;
	}
	@Override
	public int 消除分裂(){
		int x=0;
		if(a>=2) x+=1;
		if(a>=3) x+=1;

		return super.消除分裂()+x;
	}


	@Override
	public int 弹射范围(){
		int x=0;
		if(a>=1)x++;
		return super.弹射范围()+x;
	}
	@Override
	public int 弹射(){
		int x=0;
		if(a>=2)x++;
		if(a>=3)x++;
		return super.弹射()+x;
	}

	@Override
	public float attackDelay(){
		float x=super.attackDelay();
		if(b>=1) x*=0.85f;
		if(b>=2) x*=0.55f;

		if(c>=5)x*=0.6f;
		return x;
	}

	@Override
	public int 视野范围(){
		int x=viewDistance;
		if(b>=3)x++;
		if(c>=1)x++;
		if(c>=2)x++;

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


	@Override
	public int 伤害(Char enemy){
		int x=super.伤害(enemy);
		if(b>=3&&enemy instanceof 塔防史莱姆 t&&t.大于层级(S级史莱姆.class)) x+=15;
		if(b>=4&&enemy instanceof 塔防史莱姆 t&&t.大于层级(S级史莱姆.class)) x+=25;
		if(b>=5&&enemy instanceof 塔防史莱姆 t&&t.大于层级(S级史莱姆.class)) x+=510;
		return x;
	}

	private void zap() {
		spend(this.attackDelay());
		Char enemy = this.enemy;
		弹射攻击(enemy, c -> {
			if(a>=4)
				Buff.prolong(enemy,Paralysis.class,(a>=5?2:1.5f));

				c.damage( 伤害(c), this );
		});


		CellEmitter.get(enemy.pos).burst(SmokeParticle.FACTORY,4);

		int range=0;
		if(a>=1)range+=1;
		if(a>=3)range+=1;
		if(c>=2)range+=1;
		if(c>=3)range+=1;

		int 爆炸次数=1;
		if(c>=2)爆炸次数+=1;
		if(c>=3)爆炸次数+=6;
		if(c>=4)爆炸次数+=4;
		if(c>=5)爆炸次数+=4;

		for (int n : 范围内(range)){
			Char c= Actor.findChar(enemy.pos+n);
			//溅射只伤敌人，不波及英雄与友方结晶
			if(c!=null&&c.alignment==Char.Alignment.ENEMY){

				for(int x=1;x<=爆炸次数;x++)
				弹射攻击(c, c2 -> {
					if(a>=4)
						Buff.prolong(c,Paralysis.class,(a>=5?2:1.5f));

					c.damage( 伤害(c), this );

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
		阵法动画.炸弹阵法 sprite = (阵法动画.炸弹阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.炸弹阵法)sprite).updateTier(tier());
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