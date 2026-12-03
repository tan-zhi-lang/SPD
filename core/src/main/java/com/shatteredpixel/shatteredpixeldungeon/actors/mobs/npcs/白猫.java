

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.白猫保护;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.白猫动画;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.utils.Bundle;

public class 白猫 extends NPC {
	
	{
		spriteClass = 白猫动画.class;
		
		alignment = Alignment.ALLY;
		intelligentAlly = true;
		state = HUNTING;
		
		WANDERING = new Wandering();
		
		//before other mobs
		actPriority = MOB_PRIO + 1;
		properties.add(Property.动物);
	}
	
	private Hero hero;
	private int heroID;
	
	@Override
	protected boolean act() {
		
		if (!isAlive()){
			spend(TICK);
			return true;
		}
		
		if(!Dungeon.level.heroFOV[pos]){
			if ( hero==null)
				hero = (Hero) Actor.findById(heroID);

			Buff.affect(hero, 白猫保护.class);
			算法.调试("buff猫");
			destroy();

			sprite.die();
			return true;
		}
		
		if ( hero==null){
			hero = (Hero) Actor.findById(heroID);
			if ( hero == null||(hero!=null&&!hero.isAlive()) ){
				destroy();
				sprite.die();
				return true;
			}
		}
		
		
		return super.act();
	}
	
	@Override
	public boolean isActive() {
		return isAlive();
	}

	private static final String HEROID	= "hero_id";
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( HEROID, heroID );
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		heroID = bundle.getInt( HEROID );
	}
	
	public void duplicate( Hero hero) {
		this.hero = hero;
		heroID = this.hero.id();
	}
	
	@Override
	public float speed(){
		if (hero != null) {
			return hero.speed();
		} else {
			return super.speed();
		}
	}
	
	@Override
	public float attackDelay(){
		if (hero != null) {
			return hero.attackDelay();
		} else {
			return super.attackDelay();
		}
	}
	
	@Override
	public float min() {
		if (hero != null) {
			return hero.min();
		} else {
			return 0;
		}
	}
	@Override
	public float max() {
		if (hero != null) {
			return hero.max();
		} else {
			return 0;
		}
	}
	
	@Override
	public int 最小命中(Char target ) {
		if (hero != null) {
			return hero.最小命中(target);
		}else{
			return 0;
		}
	}
	@Override
	public int attackSkill(Char target) {
		if (hero != null) {
			return hero.attackSkill(target);
		} else {
			return 0;
		}
	}
	@Override
	public int 最小闪避(Char target ) {
		if (hero != null) {
			return hero.最小闪避(target);
		} else {
			return 0;
		}
	}
	@Override
	public int defenseSkill(Char enemy) {
		if (hero != null) {
			return hero.defenseSkill(enemy);
		} else {
			return 0;
		}
	}
	
	@Override
	public float 最小防御() {
		if (hero != null){
			return hero.最小防御();
		}else{
			return 0;
		}
	}
	@Override
	public float drRoll() {
		if (hero != null){
			return hero.drRoll();
		}else{
			return 0;
		}
	}
	
	@Override
	public float attackProc(final Char enemy, float damage) {
		if (enemy instanceof Mob) {
			((Mob)enemy).aggro( this );
		}
		if (hero != null){
			return hero.attackProc(enemy, damage);
		}else{
			return super.防御时(enemy, damage);
		}
	}
	@Override
	public float 防御时(Char enemy, float damage) {
		if (hero != null){
			return hero.防御时(enemy, damage);
		}else{
			return super.防御时(enemy, damage);
		}
	}
	
	@Override
	public void damage(float dmg,Object 来源){
		if (hero != null){
			hero.damage(dmg*(1-
										(hero.subClass(HeroSubClass.黑白双子)?0.075f:0)
										-hero.pointsInTalent(Talent.白猫主导,0.15f)
										),来源);
		}
	}
	
	@Override
	public float glyphLevel(Class<? extends Armor.Glyph> cls) {
		if (hero != null){
			return hero.glyphLevel(cls);
		} else {
			return super.glyphLevel(cls);
		}
	}

	@Override
	public float enchantmentlevel(Class<? extends Weapon.Enchantment> cls) {
		if (hero != null){
			return hero.enchantmentlevel(cls);
		} else {
			return super.enchantmentlevel(cls);
		}
	}

	@Override
	public CharSprite sprite() {
		CharSprite s = super.sprite();
		hero = (Hero)Actor.findById(heroID);
		return s;
	}
	
	{
		immunities.add(AllyBuff.class);
	}
	
	private class Wandering extends Mob.Wandering{
		
		@Override
		public boolean act(boolean enemyInFOV, boolean justAlerted) {
			
			if (!enemyInFOV){
				if ( hero==null)
					hero = (Hero) Actor.findById(heroID);

				Buff.affect(hero, 白猫保护.class);
				destroy();
				sprite.die();

				return true;
			} else {
				return super.act(enemyInFOV, justAlerted);
			}
		}
		
	}
	
}
