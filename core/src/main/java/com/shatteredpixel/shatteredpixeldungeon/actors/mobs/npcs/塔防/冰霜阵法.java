package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;


import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.额外受到2伤害;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.额外受到4伤害;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.S级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.白史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.陶瓷史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.阵法动画;
import com.watabou.utils.Bundle;

public class 冰霜阵法 extends 塔防阵法{

	
	{
		spriteClass = 阵法动画.冰霜阵法.class;

		路线回收 = new int[][] {
				{0,0,0},

				{150,350,1500,2300,28000},//[PLACEHOLDER] 4/5级费用待调
				{200,300,2750,4750,21000},
				{150,200,1950,2750,30000},
		};
		attackdelay=2.4f;
		伤害=1;
		弹射=3;

		energy= 400;
		viewDistance = 1;

	}
	public int totalZaps = 0;




	@Override
	public int 视野范围(){
		int x=viewDistance;
		if(a>=3)x++;

		if(b>=4)x++;
		if(b>=5)x++;

		if(c>=1) x++;
		if(c>=3) x+=2;

		return x;
	}
	//光环攻击蓄力：每回合+1，攒满一次 attackDelay 才扫一圈，攻速升级才真正生效
	public float 蓄力 = 0;

	@Override
	protected boolean act(){
		蓄力 += 1f;
		while(蓄力 >= attackDelay()){
			蓄力 -= attackDelay();
			if(c<3)
			光环攻击();
		}
		return super.act();
	}

	private void 光环攻击(){
		boolean 一次=true;
		for (Mob m : Dungeon.level.mobs.toArray(new Mob[0])){
			if(一次&&m.alignment==Alignment.ENEMY){
				if(m instanceof 塔防史莱姆 t){
					int dmg=1;
					if(t.是史莱姆(陶瓷史莱姆.class))dmg+=3;
					int finalDmg=dmg;
					弹射攻击(t,c2 -> c2.damage(finalDmg,this));
					Buff.affect(t,Frost.class,0.6f);
					一次=false;
				}
			}
		}
		for(int n: 攻击范围内()){
			Char en=Actor.findChar(pos+n);
			if(en!=null&&en.alignment==Char.Alignment.ENEMY){
				boolean 冻结=false;
				if(en.speed()>1) 冻结=true;
				if(en.hasbuff(Frost.class)) 冻结=false;
				if(c>=2&&en.hasbuff(Frost.class)) 冻结=true;
				if(a>=4&&en.speed()<1) 冻结=true;
				if(b>=5&&en.speed()<1) 冻结=true;

				if(冻结){

					if(a>=4&&en instanceof 塔防史莱姆 t){
						t.Camouflage=false;
						t.重生=false;
					}
					if(a>=5)
						Buff.affect(en,额外受到4伤害.class,3);
					else if(a>=4)
						Buff.affect(en,额外受到2伤害.class,2);

					if(a>=2&&en instanceof 塔防史莱姆 t&&t.Camouflage)
						弹射攻击(en,c2 -> c2.damage(伤害(en),this));

					弹射攻击(en,c2 -> c2.damage(伤害(en),this));

					if(a>=3)
					for (int n2 : 范围内(a>=5?1:0)){
						Char c2= Actor.findChar(en.pos+n2);
						//溅射只伤敌人，不波及英雄与友方结晶
						if(c2!=null&&en.alignment==Char.Alignment.ENEMY){

							弹射攻击(enemy, cc -> {
								c2.damage( a>=5?4:1, this );
							});
						}
					}


						if(en.speed()>1)Buff.affect(en,Frost.class,冻结回合(en));

					if(en.speed()>1&&a>=1)
						Buff.affect(en,Chill.class,Chill.DURATION+冻结回合(en));
				}

			}
		}
	}

	@Override
	public int 弹射(){
		int x=0;
		if(b>=5)x+=12;
		return super.弹射()+x;
	}

	@Override
	public int 伤害(Char enemy){
		int x=0;
		if(enemy instanceof 塔防史莱姆 t){
			if(a>=5&&t.是史莱姆(陶瓷史莱姆.class))
				x+=5;
			if(c>=4&&t.大于层级(S级史莱姆.class))x+=8;
			if(c>=5&&t.大于层级(S级史莱姆.class))x+=42;
		}
		return super.伤害(enemy)+x;
	}

	@Override
	public int 伤害(){
		int x=0;
		if(a>=2)x++;
		if(a>=5)x+=4;

		if(c>=4)x+=1;
		return super.伤害()+x;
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
		if(a>=5) x*=0.65f;
		if(b>=1) x*=0.75f;
		if(b>=5)x/=-1.5;
		if(c>=3)x=1.2f;
		if(c>=4)x=0.75f;
		return x;
	}

	@Override
	public void 暴击时(Char enemy){

		for (Mob m : Dungeon.level.mobs.toArray(new Mob[0])){
			if(m.alignment==Alignment.ENEMY){
				if(m instanceof 塔防史莱姆 t){
					if(b>=5)
						Buff.affect(m,Frost.class,10);
					else{
						if(t.是史莱姆(白史莱姆.class)||t.Camouflage||t.大于层级(S级史莱姆.class))
							Buff.affect(m,Frost.class,3);
						else
							Buff.affect(m,Frost.class,6);
					}
				}
			}
		}
		super.暴击时(enemy);
	}

	@Override
	public int 暴击次数(){
		int x= super.暴击次数();
		if(b>=4)x=10;
		if(b>=5)x=9;
		return x;
	}

	public float 冻结回合(Char e){
		float x=1.5f;
		if(b>=1) x+=0.25f;
		if(b>=2) x+=0.5f;
		if(b>=4) x+=3;
		if(e instanceof 塔防史莱姆 陶&&陶.是史莱姆(陶瓷史莱姆.class)&&b<3&&c<3) x/=2f;
		return x;
	}

	private void zap() {
		spend(this.attackDelay());
		Char enemy = this.enemy;
		if(c>=3)
		弹射攻击(enemy, c -> c.damage( 伤害(enemy), this ));

		boolean 冻结=false;
		if(enemy.speed()>1) 冻结=true;
		if(enemy.hasbuff(Frost.class)) 冻结=false;
		if(c>=2&&enemy.hasbuff(Frost.class)) 冻结=true;
		if(c>=4&&speed()<1) 冻结=true;

		if(c>=5)
			Buff.affect(enemy,Chill.class,Chill.DURATION);

		if(冻结){
			if(enemy.speed()>1&&c>=3)
			Buff.affect(enemy,Frost.class,冻结回合(enemy));

			if(enemy.speed()>1&&a>=1)
				Buff.affect(enemy,Chill.class,Chill.DURATION+冻结回合(enemy));

			if(c>=3){

				for(int n: 范围内(0)){
					Char en=Actor.findChar(enemy.pos+n);
					//溅射只伤敌人，不波及英雄与友方结晶
					if(en!=null&&en.alignment==Char.Alignment.ENEMY)
						if(c>=5)Buff.affect(enemy,Chill.class,Chill.DURATION);
					}

				for(int n: 范围内(0)){
					Char en=Actor.findChar(enemy.pos+n);
					//溅射只伤敌人，不波及英雄与友方结晶
					if(en!=null&&en.alignment==Char.Alignment.ENEMY){

						if(enemy.speed()>1&&c>=3)
							Buff.affect(en,Frost.class,1.5f);
						if(enemy.speed()>1&&a>=1)
							Buff.affect(en,Chill.class,Chill.DURATION+1.5f);


						弹射攻击(en,c2->{
							en.damage(c>=4?
											  2:
											  1,this);
						});
					}
				}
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
		阵法动画.冰霜阵法 sprite = (阵法动画.冰霜阵法) super.sprite();
		sprite.linkVisuals(this);
		return sprite;
	}
	
	@Override
	public void updateSpriteState() {
		super.updateSpriteState();
		((阵法动画.冰霜阵法)sprite).updateTier(tier());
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