package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 大炮阵法 extends 塔防阵法{

	
	{
		spriteClass = 阵法动画.大炮阵法.class;

		路线回收 = new int[][] {
				{0,0,0},

				{500,600,3000,19000,115000},//[PLACEHOLDER] 4/5级费用待调
				{300,800,3650,7200,100000},
				{250,400,2700,15000,70000},
		};

		伤害=2;
		弹射=1;
		attackdelay=2;

		energy= 600;
		viewDistance = 64;

		优先级=3;
	}

	@Override
	public boolean canAttack(Char enemy){
		return super.canAttack(enemy)&&enemy.distance(this)>1;
	}

	public int totalZaps = 0;


	@Override
	public int 视野范围(){
		int x=viewDistance;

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
	public float attackDelay() {
		float x=super.attackDelay();

		return x;
	}

	private void zap() {
		spend(this.attackDelay());
		Char enemy = this.enemy;
		弹射攻击(enemy, c -> c.damage( 伤害(enemy), this ));

		int 爆炸次数=1;
		for (int n : 范围内(视野范围())){
			Char c= Actor.findChar(enemy.pos+n);
			//溅射只伤敌人，不波及英雄与友方结晶
			if(c!=null&&c.alignment==Char.Alignment.ENEMY){

				for(int x=1;x<=爆炸次数;x++)
					弹射攻击(c, c2 -> {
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
		阵法动画.大炮阵法 sprite = (阵法动画.大炮阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.大炮阵法)sprite).updateTier(tier());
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