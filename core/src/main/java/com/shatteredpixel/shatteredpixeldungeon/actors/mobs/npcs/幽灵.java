

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.幽灵保护;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.干枯玫瑰;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.GhostSprite;
import com.watabou.utils.Bundle;

public class 幽灵 extends NPC {
	
	{
		spriteClass = GhostSprite.class;
		
		alignment = Alignment.ALLY;
		intelligentAlly = true;
		state = HUNTING;
		
		WANDERING = new Wandering();
		
		//before other mobs
		actPriority = MOB_PRIO + 1;
		properties.add(Property.INORGANIC);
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

			Buff.affect(hero, 幽灵保护.class);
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
	public float 等级(){
		if(hero!=null&&hero.belongings.hasItem(干枯玫瑰.class)){
			return hero.belongings.getItem(干枯玫瑰.class).level()*0.02f;
		}else return 0;
	}
	@Override
	public float speed(){
		if (hero != null) {
			return hero.speed()*(1+等级());
		} else {
			return super.speed();
		}
	}
	
	@Override
	public float attackDelay(){
		if (hero != null) {
			return hero.attackDelay()/(1+(hero.符文("力速双A替身")?0.45f:0)+等级());
		} else {
			return super.attackDelay();
		}
	}
	
	@Override
	public float min() {
		if (hero != null) {
			return hero.min()*(1+(hero.符文("力速双A替身")?0.45f:0)+等级());
		} else {
			return 0;
		}
	}
	@Override
	public float max() {
		if (hero != null) {
			return hero.max()*(1+(hero.符文("力速双A替身")?0.45f:0)+等级());
		} else {
			return 0;
		}
	}
	
	@Override
	public int 最小命中(Char target ) {
		if (hero != null) {
			return Math.round(hero.最小命中(target)*(1+等级()));
		}else{
			return 0;
		}
	}
	@Override
	public int attackSkill(Char target) {
		if (hero != null) {
			return Math.round(hero.attackSkill(target)*(1+等级()));
		} else {
			return 0;
		}
	}
	@Override
	public int 最小闪避(Char target ) {
		if (hero != null) {
			return Math.round(hero.最小闪避(target)*(1+等级()));
		} else {
			return 0;
		}
	}
	@Override
	public int defenseSkill(Char enemy) {
		if (hero != null) {
			return Math.round(hero.defenseSkill(enemy)*(1+等级()));
		} else {
			return 0;
		}
	}
	
	@Override
	public float 最小防御() {
		if (hero != null){
			return hero.最小防御()*(1+等级());
		}else{
			return 0;
		}
	}
	@Override
	public float drRoll() {
		if (hero != null){
			return hero.drRoll()*(1+等级());
		}else{
			return 0;
		}
	}

	@Override
	public float 最小魔抗() {
		if (hero != null){
			return hero.最大魔抗()*(1+等级());
		}else{
			return 0;
		}
	}
	@Override
	public float 最大魔抗() {
		if (hero != null){
			return hero.最大魔抗()*(1+等级());
		}else{
			return 0;
		}
	}

	@Override
	public float 暴击率() {
		if (hero != null){
			return hero.暴击率()*(1+等级());
		}else{
			return 0;
		}
	}

	@Override
	public float 暴击伤害() {
		if (hero != null){
			return hero.暴击伤害()*(1+等级());
		}else{
			return 0;
		}
	}

	@Override
	public float attackProc(final Char enemy, float damage) {
		if (enemy instanceof Mob) {
			((Mob)enemy).aggro( this );
			if(hero!=null&&hero.belongings.hasItem(干枯玫瑰.class)){
				hero.belongings.getItem(干枯玫瑰.class).经验升级();
			}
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
	public String description(){
		return Messages.get(this,"desc",90-等级()*4);
	}

	@Override
	public void damage(float dmg,Object 来源){
		if (hero != null){
			hero.damage(dmg*(0.9f-等级()*0.04f),来源);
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

				Buff.affect(hero,幽灵保护.class);
				destroy();

				sprite.die();

				return true;
			} else {
				return super.act(enemyInFOV, justAlerted);
			}
		}
		
	}
	
}
