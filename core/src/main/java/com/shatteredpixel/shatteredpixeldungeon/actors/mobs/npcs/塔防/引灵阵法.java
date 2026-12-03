package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.EnergyCrystal;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 引灵阵法 extends 塔防阵法{

	
	{
		spriteClass = 阵法动画.引灵阵法.class;

		路线回收 = new int[][] {
				{0,0,0},

				{500,600,3000,19000,115000},//[PLACEHOLDER] 4/5级费用待调
				{300,800,3650,7200,100000},
				{250,400,2700,15000,70000},
		};
		attackdelay=8;

		energy= 1250;
		viewDistance = 3;
	}


	public int totalZaps = 0;

	@Override
	public int 视野范围(){
		int x=viewDistance;

		return x;
	}
	//光环攻击蓄力：每回合+1，攒满一次 attackDelay 就扫一圈，攻速升级才真正生效
	public float 蓄力 = 0;

	@Override
	protected boolean act(){
		蓄力 += 1f;
		while(蓄力 >= attackDelay()){
			蓄力 -= attackDelay();
			int x=10;
			if(a>=1)x+=5;
			if(a>=2)x+=5;
			if(a>=3)x+=40;
			if(a>=4)x+=188;
			if(a>=5)x+=750;
			if(c>=1)Dungeon.energy(x);
			else Dungeon.level.dropRandomCell(new EnergyCrystal(x),视野范围(),pos);
//			光环攻击();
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
		
		totalZaps++;
	}

	public void onZapComplete() {
		zap();
		next();
	}
	

	
	@Override
	public CharSprite sprite() {
		阵法动画.引灵阵法 sprite = (阵法动画.引灵阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}

	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.引灵阵法)sprite).updateTier(tier());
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