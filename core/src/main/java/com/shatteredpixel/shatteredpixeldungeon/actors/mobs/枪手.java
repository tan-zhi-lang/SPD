

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAggression;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.枪械;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.枪手动画;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

public class 枪手 extends Mob implements Callback {

	
	{
		spriteClass = 枪手动画.class;

		HP=HT=Dungeon.真层数(5)+Dungeon.区域(3);

		EXP= Dungeon.真层数(0.5f);
		maxLvl=Dungeon.区域()*5;
		viewDistance=8;

	}

	@Override
	public float speed() {
		if(enemy!=null&&Dungeon.level.distance(enemy.pos,pos)<=2)
			return super.speed()*5/6f;
		else
			return super.speed()*9/6f;
	}
protected Weapon 匕首;//近战
public 枪械 枪;//远程
protected Armor armor;
protected Item 备弹;//备用弹药，枪内弹药表不动

	@Override
	public int attackSkill(Char target) {
		if (匕首 == null) return Dungeon.区域(8);
		int x=1;
		if (target!=null&&Dungeon.level.distance(pos,target.pos)>1) {
			//抵近射击非近距离
			int 合适距离=Dungeon.level.distance(pos,target.pos)-1;
			if(合适距离>0){
					x-=Math.min(0.6f,(合适距离-1)*0.1f);
			}
		}
		return Math.round(Dungeon.区域(8)*x * 匕首.accuracyFactor( this, target )*0.8f);
	}

	@Override
	public float attackDelay(){
		if (匕首 == null) return 1;
		return super.attackDelay() * 匕首.delayFactor( this )*1.2f;
	}

	@Override
	public int defenseSkill(Char target) {
		if(armor==null)return Dungeon.真层数(0.5f)+Dungeon.区域(0.5f);
		return Math.round(armor.evasionFactor(this, Dungeon.真层数(0.5f)+Dungeon.区域(0.5f)));

	}
	@Override
	public CharSprite sprite() {
		CharSprite sprite = super.sprite();
		if (armor != null) {
			((枪手动画) sprite).setArmor(armor.tier());
		} else {
			((枪手动画) sprite).setArmor(0);
		}
		return sprite;
	}
	@Override
	public float min() {
		return Dungeon.真层数(1);
	}
	@Override
	public float max() {
		return Dungeon.真层数(1.5f)+Dungeon.区域(1.5f);
	}
@Override
protected boolean canAttack( Char enemy ) {
	if (Dungeon.level.adjacent(pos, enemy.pos)) {
		//被近身：flee 真能逃出去就先拉开（返回 false 走 getCloser→getFurther），逃不掉才用匕首
		if (!rooted && Dungeon.flee(this, enemy.pos, Dungeon.level.passable, fieldOfView, true) != -1) {
			return false;
		}
		return true;
	}
	if (!远程有弹()) return false;
	return new Ballistica( pos, enemy.pos, Ballistica.MAGIC_BOLT).collisionPos == enemy.pos;
}

private boolean 远程有弹() {
	if (枪 == null) return false;
	if (枪.无限子弹) return true;
	return !枪.弹药表.isEmpty() || (备弹 != null && 备弹.quantity() > 0);
}

protected boolean doAttack( Char enemy ) {

	//弹夹空且备弹有弹：本回合花费换弹，不打
	if (枪 != null && !枪.无限子弹 && 枪.弹药表.isEmpty() && 备弹 != null && 备弹.quantity() > 0) {
		装填();
		Sample.INSTANCE.play(枪.换弹声音);
		spend( 枪.换弹回合() );
		Invisibility.dispel(this);
		return true;
	}

	if (Dungeon.level.adjacent(pos,enemy.pos)
			|| !远程有弹()
			|| new Ballistica( pos, enemy.pos, Ballistica.MAGIC_BOLT).collisionPos != enemy.pos) {

		return super.doAttack( enemy );

	} else {

		if (sprite != null && (sprite.visible || enemy.sprite.visible)) {
			//Scorpio式：sprite.attack 分流→抬枪动画→子弹弹道→onZapComplete
			sprite.attack( enemy.pos );
			return false;
		} else {
			zap();
			return true;
		}
	}
}

//Scorpio式走位：狩猎状态反向移动，与目标保持距离
@Override
protected boolean getCloser( int target ) {
	if (state == HUNTING) {
		return enemySeen && getFurther( target );
	} else {
		return super.getCloser( target );
	}
}

@Override
public void aggro(Char ch) {
	//cannot be aggroed to something it can't see
	//skip this check if FOV isn't initialized
	if (ch == null || fieldOfView == null
			|| fieldOfView.length != Dungeon.level.length() || fieldOfView[ch.pos]) {
		super.aggro(ch);
	}
}

	//used so resistances can differentiate between melee and magical attacks
	public static class DarkBolt{}

protected void zap() {
	spend( 枪.delayFactor(this)/枪.射速()*1.2f);

	Invisibility.dispel(this);
	装填消耗一发();

	Char enemy = this.enemy;
	if (enemy == null) return;

	枪.Mob命中特效( enemy.pos );

	//Scorpio式物理攻击：伤害用枪械数值，命中/防御减伤走 attack 标准流程
	float dmg = Random.NormalIntRange( Math.round(枪.最小枪械攻击()), Math.round(枪.最大枪械攻击()) );
	dmg = dmg * Dungeon.难度攻击(this);

	//logic for DK taking 1/2 damage from aggression stoned minions
	if ( enemy.buff(StoneOfAggression.Aggression.class) != null
			&& enemy.alignment == alignment
			&& (Char.hasProp(enemy, Property.BOSS) || Char.hasProp(enemy, Property.MINIBOSS))){
		dmg *= 0.5f;
	}
	attack(enemy,0,dmg,枪.accuracyFactor(this,enemy)*枪.精度());
}

private void 装填() {
	if (枪.无限子弹) return;
	int 缺 = 枪.maxCharges - 枪.弹药表.size();
	if (缺 > 0 && 备弹 != null && 备弹.quantity() > 0) {
		int 装 = Math.min(缺, 备弹.quantity());
		Item 拆;
		if (装 >= 备弹.quantity()) {
			拆 = 备弹;//split对全量返回null，直接整堆搬走
			备弹 = null;
		} else {
			拆 = 备弹.split(装);
		}
		while (拆.quantity() > 1) 枪.弹药表.add(拆.split(1));
		枪.弹药表.add(拆);
	}
}

private void 装填消耗一发() {
	装填();
	枪.消耗一发(1);
}

public void onZapComplete() {
	zap();
	next();
}
	
	@Override
	public void call() {
		next();
	}

	@Override
	protected void onAdd(){
		super.onAdd();
		create();
	}
	public int 概率等级(){
		int n=0;
		float 概率=1;
		if(Dungeon.hero()) 概率*=Dungeon.hero.幸运值();
		if (算法.概率学(概率*1/2)){
			n++;
			if (算法.概率学(概率*1/3)){
				n++;
				if (算法.概率学(概率*1/4)){
					n++;
					if (算法.概率学(概率*1/5)){
						n++;
						if (算法.概率学(概率*1/6)){
							n++;
						}
					}
				}
			}
		}
		return n;
	}
	public void create() {

	匕首 = (Weapon) Generator.random匕首();
	匕首.cursed = false;
	匕首.升级(概率等级());

	枪 = (枪械) Generator.random枪械();
	枪.cursed = false;
	枪.升级(概率等级());

	if(Random.Int(5)==0){
		armor=Generator.randomArmor();
		armor.cursed=false;
		armor.升级(概率等级());
	}

	//备弹 = 最大弹夹 x2~4
	if (!枪.无限子弹 && 枪.子弹 != null) {
		int 弹量 = 枪.maxCharges * Random.IntRange(2, 4);
		备弹 = Reflection.newInstance(枪.子弹.getClass());
		备弹.quantity(弹量);

	}
}

private static final String DAGGER	= "dagger";
private static final String GUN		= "gun";
private static final String AMMO	= "ammo";
private static final String ARMOR	= "armor";

@Override
public void storeInBundle( Bundle bundle) {
	super.storeInBundle( bundle );
	bundle.put( DAGGER, 匕首 );
	bundle.put( GUN, 枪 );
	bundle.put( AMMO, 备弹 );
	bundle.put( ARMOR, armor );
}

@Override
public void restoreFromBundle( Bundle bundle ) {
	super.restoreFromBundle( bundle );
	匕首 = (Weapon)bundle.get( DAGGER );
	枪 = (枪械)bundle.get( GUN );
	备弹 = (Item)bundle.get( AMMO );
	armor = (Armor)bundle.get( ARMOR );
}

	@Override
	public float 最小防御() {
		return super.最小防御()+(armor!=null?armor.最小防御():0)+(匕首!=null?匕首.最小防御():0);
	}
	@Override
	public float drRoll() {
		return super.drRoll()+Dungeon.真层数(0.5f)+(armor!=null?armor.最大防御():0)+(匕首!=null?匕首.最大防御():0);
	}

	//used in some glyph calculations
	public Armor armor(){
		return armor;
	}

	@Override
	public float 防御时(Char enemy, float damage) {
		if(enemy!=null&&armor!=null)
		damage = armor.防御时(enemy, this, damage);
		return super.防御时(enemy, damage);
	}


@Override
public void die(Object 来源) {
	if (匕首 != null) {
		匕首.identify(false);
		Dungeon.level.drop(匕首,pos).sprite().drop();
	}
	if (枪 != null) {
		//枪内弹药表原样随枪掉落
		枪.identify(false);
		Dungeon.level.drop(枪,pos).sprite().drop();
	}
	//掉落备用剩余子弹
	if (备弹 != null && 备弹.quantity() > 0) {
		Dungeon.level.drop(备弹,pos).sprite().drop();
	}
	//防具20%概率掉落
	if (armor != null && Random.Int(5) == 0) {
		armor.identify(false);
		Dungeon.level.drop(armor,pos).sprite().drop();
	}
	super.die(来源);
}

@Override
public String description() {
	String desc = Messages.get(this, "desc",枪.最小枪械攻击(),枪.最大枪械攻击());
	if (匕首 != null &&枪 != null){
		desc += "\n\n" + Messages.get(this, "desc_arm_wep",
									  (匕首.name()
									  +(匕首.level()>0?"+"+匕首.level():"")),

									  (枪.name()
									  +(枪.level()>0?"+"+枪.level():"")),

									  (armor != null?
									  ("，以及穿着"+armor.name()
									  +(armor.level()>0?"+"+armor.level():""))
											  :"")
									 );
	}
	return desc;
}
}
