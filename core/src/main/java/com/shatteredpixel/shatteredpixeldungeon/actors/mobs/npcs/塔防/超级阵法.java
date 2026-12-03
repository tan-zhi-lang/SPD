package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.S级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.标准.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 超级阵法 extends 塔防阵法{
	

	
	public int totalZaps = 0;
	
	{
		spriteClass = 阵法动画.魔法阵法.class;
		
		viewDistance = 3;

		伤害=5;
		弹射=1;
		路线回收 = new int[][] {
				{0,0,0},

				{2000,2500,20000,100000,500000},//[PLACEHOLDER] 4/5级费用待调
				{1500,1900,7500,25000,70000},
				{3000,1200,5600,55555,165650},
		};
		energy= 2500;
		attackdelay=0.225f;

	}

	@Override
	public int 伤害(Char enemy){
		int x=super.伤害(enemy);
		if(enemy instanceof 塔防史莱姆 t){
			if(b>=4&&t.大于层级(S级史莱姆.class))x+=2;
		}
		return x;
	}

	@Override
	public int 消除分裂(){
		int x=super.消除分裂();
		if(c>=3) x++;
		if(c>=4) x++;
		return x;
	}

	@Override
	public int 伤害(){
		int x=0;
		if(a>=4)x+=5;
		if(a>=5)x+=10;

		if(c>=4)x+=130;
		if(c>=5)x+=300;


		return super.伤害()+x;
	}
	@Override
	public int 弹射(){
		int x=0;

		if(a>=1) x+=1;
		if(a>=3) x+=1;

		if(c>=1) x+=1;
		if(c>=2) x+=1;
		if(c>=3) x+=1;
		if(c>=4) x+=1;
		if(c>=5) x+=1;
		return super.弹射()+x;
	}
	@Override
	public float attackDelay(){
		float x=super.attackDelay();

		if(a>=2) x/=1.5f;
		return x;
	}

	@Override
	public int 视野范围(){
		int x=viewDistance;
		if(b>=2)x+=2;

		if(c>=1)x++;
		if(c>=2)x++;
		if(c>=4)x+=5;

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
		弹射攻击(enemy, c -> c.damage( 伤害(enemy), this ));

		totalZaps++;
	}
	
	public void onZapComplete() {
		zap();
		next();
	}
	

	
	@Override
	public CharSprite sprite() {
		阵法动画.魔法阵法 sprite = (阵法动画.魔法阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.魔法阵法)sprite).updateTier(tier());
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