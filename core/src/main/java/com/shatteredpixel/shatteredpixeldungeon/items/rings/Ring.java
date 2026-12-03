/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.items.rings;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicImmune;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.ItemStatusHandler;
import com.shatteredpixel.shatteredpixeldungeon.items.KindofMisc;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.ShardOfOblivion;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.utils.Bundle;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;

public class Ring extends KindofMisc {
	
	protected Buff buff;
	protected Class<? extends RingBuff> buffClass;

	private static final LinkedHashMap<String, Integer> gems = new LinkedHashMap<String, Integer>() {
		{
			put("garnet", ItemSpriteSheet.RING_GARNET);
			put("ruby", ItemSpriteSheet.RING_RUBY);
			put("topaz", ItemSpriteSheet.RING_TOPAZ);
			put("emerald", ItemSpriteSheet.RING_EMERALD);
			put("onyx", ItemSpriteSheet.RING_ONYX);
			put("opal", ItemSpriteSheet.RING_OPAL);
			put("tourmaline", ItemSpriteSheet.RING_TOURMALINE);
			put("sapphire", ItemSpriteSheet.RING_SAPPHIRE);
			put("amethyst", ItemSpriteSheet.RING_AMETHYST);
			put("quartz", ItemSpriteSheet.RING_QUARTZ);
			put("agate", ItemSpriteSheet.RING_AGATE);
			put("diamond", ItemSpriteSheet.RING_DIAMOND);
			put("黑曜石", ItemSpriteSheet.黑曜石);
			put("月亮石", ItemSpriteSheet.月亮石);
			put("黄金", ItemSpriteSheet.黄金);
			put("暗淡", ItemSpriteSheet.暗淡);


			put("garnet2", ItemSpriteSheet.RING_GARNET2);
			put("ruby2", ItemSpriteSheet.RING_RUBY2);
			put("topaz2", ItemSpriteSheet.RING_TOPAZ2);
			put("emerald2", ItemSpriteSheet.RING_EMERALD2);
			put("onyx2", ItemSpriteSheet.RING_ONYX2);
			put("opal2", ItemSpriteSheet.RING_OPAL2);
			put("tourmaline2", ItemSpriteSheet.RING_TOURMALINE2);
			put("sapphire2", ItemSpriteSheet.RING_SAPPHIRE2);
			put("amethyst2", ItemSpriteSheet.RING_AMETHYST2);
			put("quartz2", ItemSpriteSheet.RING_QUARTZ2);
			put("agate2", ItemSpriteSheet.RING_AGATE2);
			put("diamond2", ItemSpriteSheet.RING_DIAMOND2);
			put("黑曜石2", ItemSpriteSheet.黑曜石2);
			put("月亮石2", ItemSpriteSheet.月亮石2);
			put("黄金2", ItemSpriteSheet.黄金2);
			put("暗淡2", ItemSpriteSheet.暗淡2);
		}
	};
	
	private static ItemStatusHandler<Ring> handler;
	
	private String gem;
	
	//rings cannot be 'used' like other equipment, so they ID purely based on exp
	private float levelsToID = 10;

	@SuppressWarnings("unchecked")
	public static void initGems() {
		handler = new ItemStatusHandler<>( (Class<? extends Ring>[])Generator.Category.RING.classes, gems );
	}

	public static void clearGems(){
		handler = null;
	}
	
	public static void save( Bundle bundle ) {
		handler.save( bundle );
	}

	public static void saveSelectively( Bundle bundle, ArrayList<Item> items ) {
		handler.saveSelectively( bundle, items );
	}
	
	@SuppressWarnings("unchecked")
	public static void restore( Bundle bundle ) {
		handler = new ItemStatusHandler<>( (Class<? extends Ring>[])Generator.Category.RING.classes, gems, bundle );
	}
	
	public Ring() {
		super();
		reset();
	}

	//anonymous rings are always IDed, do not affect ID status,
	//and their sprite is replaced by a placeholder if they are not known,
	//useful for items that appear in UIs, or which are only spawned for their effects
	protected boolean anonymous = false;
	public void anonymize(){
		if (!isKnown()) image = ItemSpriteSheet.RING_HOLDER;
		anonymous = true;
	}
	
	public void reset() {
		super.reset();
		levelsToID = 10;
		if (handler != null && handler.contains(this)){
			image = handler.image(this);
			gem = handler.label(this);
		} else {
			image = ItemSpriteSheet.RING_GARNET;
			gem = "garnet";
		}
	}
	
	@Override
	public boolean collect(Bag container){
		if(super.collect(container)){
			if(首次拾取){
				levelsToID -= Talent.鉴定速度(Dungeon.hero,this)/45f;
			}

			return true;
		} else {
			return false;
		}
	}
	
	public void activate(Char ch) {
		if (buff != null){
			buff.detach();
			buff = null;
		}

		buff=buff();
		buff.attachTo(ch);
	}

	@Override
	public boolean doUnequip( Hero hero, boolean collect, boolean single ) {
		if (super.doUnequip( hero, collect, single )) {
			
			if(首次装备){
				levelsToID -= Talent.鉴定速度(hero,this)/45f;
			}
			if (buff != null) {
				buff.detach();
				buff = null;
			}

			return true;

		} else {

			return false;

		}
	}
	
	public boolean isKnown() {
		return anonymous || (handler != null && handler.isKnown( this ));
	}
	
	public void setKnown() {
		if (!anonymous) {
			if (Dungeon.hero()&&!isKnown()) {
				handler.know(this);
			}

			if (Dungeon.hero()&&Dungeon.hero.isAlive()) {
				Catalog.setSeen(getClass());
				Statistics.itemTypesDiscovered.add(getClass());
			}
		}
	}
	
	@Override
	public String name() {
		return isKnown() ? super.name() : Messages.get(Ring.class, gem);
	}

	@Override
	public String desc() {
		return isKnown() ? super.desc() : Messages.get(this, "unknown_desc");
	}
	
	@Override
	public String info(){

		//skip custom notes if anonymized and un-Ided
		String desc;
		if (anonymous && (handler == null || !handler.isKnown( this ))){
			desc = desc();

		} else {
			desc = super.info();
		}

		if (cursed && isEquipped( Dungeon.hero )) {
			desc += "\n\n" + Messages.get(Ring.class, "cursed_worn");
			
		} else if (cursed && cursedKnown) {
			desc += "\n\n" + Messages.get(Ring.class, "curse_known");
			
		} else if (!isIdentified() && cursedKnown){
			desc += "\n\n" + Messages.get(Ring.class, "not_cursed");
			
		}
		
		if (isKnown()) {
			desc += "\n\n" + statsInfo();
		}
		
		return desc;
	}
	
	public String statsInfo(){
		return "";
	}

	public String upgradeStat1(int level){
		return null;
	}

	public String upgradeStat2(int level){
		return null;
	}

	public String upgradeStat3(int level){
		return null;
	}
	
	@Override
	public Item 升级() {
		super.升级();

		
		return this;
	}
	
	@Override
	public boolean isIdentified() {
		return super.isIdentified() && isKnown();
	}
	
	@Override
	public Item identify( boolean byHero ) {
		setKnown();
		levelsToID = 0;
		return super.identify(byHero);
	}

	public void setIDReady(){
		levelsToID = -1;
	}

	public boolean readyToIdentify(){
		return !isIdentified() && levelsToID <= 0;
	}
	
	@Override
	public Item random() {
		//+0: 66.67% (2/3)
		//+1: 26.67% (4/15)
		//+2: 6.67%  (1/15)
		int n = 0;
		float 概率=1;
		if(Dungeon.hero()) 概率*=Dungeon.hero.幸运值();
		if(Dungeon.更改玩法(更改玩法.鬼怨地牢)){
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

		}else {
			if (算法.概率学(概率*1/4)){
				n++;
				if (算法.概率学(概率*1/6)){
					n++;
				}
			}
		}
		level(n);

		float 概率2=1;
		if(Dungeon.hero()) 概率2/=Dungeon.hero.幸运值();
		//30% chance to be cursed
		if (算法.概率学(概率2*3/10f)) {
			cursed = true;
		}
		
		return this;
	}
	
	public static HashSet<Class<? extends Ring>> getKnown() {
		return handler.known();
	}
	
	public static HashSet<Class<? extends Ring>> getUnknown() {
		return handler.unknown();
	}
	
	public static boolean allKnown() {
		return handler != null && handler.known().size() == Generator.Category.RING.classes.length;
	}
	
	@Override
	public int value() {
		int price = 75;
		if (cursed && cursedKnown) {
			price /= 2;
		}
		if (levelKnown) {
			if (level() > 0) {
				price *= (level() + 1);
			} else if (level() < 0) {
				price /= (1 - level());
			}
		}
		if (price < 1) {
			price = 1;
		}
		return price;
	}


	@Override
	public int energyVal() {
		return Math.round(金币提升()*装备能量);
	}
	protected RingBuff buff() {
		return null;
	}

	private static final String LEVELS_TO_ID    = "levels_to_ID";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( LEVELS_TO_ID, levelsToID );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		levelsToID = bundle.getFloat( LEVELS_TO_ID );
	}
	
	public void onHeroGainExp( float levelPercent, Hero hero ){
	
	}
	public void 鉴定戒指(Hero hero ){
		if (!isIdentified()&&isEquipped(hero)){
		levelsToID -= Talent.鉴定速度(hero,this)/45f;
			if (levelsToID <= 0){
				if (ShardOfOblivion.passiveIDDisabled()){
					if (levelsToID > -1){
						GLog.绿(Messages.get(ShardOfOblivion.class,"identify_ready"),name());
					}
					setIDReady();
				} else {
					identify();
					GLog.绿(Messages.get(Ring.class,"identify"));
					Badges.validateItemLevelAquired(this);
				}
			}
		}
	}

	@Override
	public int 强化等级() {
		int lvl = super.强化等级();
		if(Dungeon.hero()&&Dungeon.hero.heroClass(HeroClass.戒老)){
			lvl++;
		}
		if(Dungeon.hero()&&Dungeon.hero.subClass(HeroSubClass.指环王)){
			lvl+=3;
		}
		if(Dungeon.符文("十字连心")&&(
				Dungeon.hero.belongings.misc instanceof Ring&&
						Dungeon.hero.belongings.misc2 instanceof Ring&&
						Dungeon.hero.belongings.misc3 instanceof Ring&&
						Dungeon.hero.belongings.misc4 instanceof Ring&&
						Dungeon.hero.belongings.misc5 instanceof Ring&&
						Dungeon.hero.belongings.misc6 instanceof Ring&&
						Dungeon.hero.belongings.misc7 instanceof Ring&&
						Dungeon.hero.belongings.misc8 instanceof Ring&&
						Dungeon.hero.belongings.misc9 instanceof Ring&&
						Dungeon.hero.belongings.misc10 instanceof Ring
		))
			lvl+=10;
		if(Dungeon.hero()){
			lvl+=Dungeon.hero.pointsInTalent(Talent.戒之九型);
			lvl*=1+Dungeon.hero.pointsInTalent(Talent.以戒之名,0.25f);
		}
		return lvl;
	}

	@Override
	public int level(){
		if(Dungeon.hero())
		if (Dungeon.hero.buff(MagicImmune.class)==null&&cursed) return 0;

		return super.level();
	}

	public static int getBonus(Char target,Class<?extends RingBuff> type){
		int bonus = 0;
		for (RingBuff buff : target.buffs(type)) {
			bonus += buff.level();
		}
		return bonus;
	}

	public static int getBuffedBonus(Char target, Class<?extends RingBuff> type){
		int bonus = 0;
		for (RingBuff buff : target.buffs(type)) {
			bonus += buff.buffedLvl();
		}
		return bonus;
	}

	//just used for ring descriptions
	public int soloBonus(){
		return 新等级(Ring.this.level()+1);
	}

	//just used for ring descriptions
	public int soloBuffedBonus(){
			return 新等级(Ring.this.强化等级()+1);
	}
	public static int 新等级(int x){
		return x;
//		return (int)Math.round(x*
//			   Math.sqrt(
//				Math.sqrt(
//				Math.sqrt(x))));
	}

	//just used for ring descriptions
	public int combinedBonus(){
		return combinedBonus(Dungeon.hero);
	}
	public int combinedBonus(Hero hero){
		int bonus = 0;
		if (hero.belongings.misc() != null && hero.belongings.misc().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc()).soloBonus();
		}
		if (hero.belongings.misc2() != null && hero.belongings.misc2().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc2()).soloBonus();
		}
		if (hero.belongings.misc3() != null && hero.belongings.misc3().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc3()).soloBonus();
		}
		if (hero.belongings.Lucky() != null && hero.belongings.Lucky().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.Lucky()).soloBonus();
		}

		if(hero.subClass(HeroSubClass.指环王)&&hero.职业精通())bonus*=1.2;
		if(hero.符文("戒指的宠爱"))bonus*=1.5;
		return bonus;
	}

	public int combinedBuffedBonus(){
		return combinedBuffedBonus(Dungeon.hero);
	}
	//just used for ring descriptions
	public int combinedBuffedBonus(Hero hero){
		int bonus = 0;
		if (hero.belongings.Lucky() != null && hero.belongings.Lucky().getClass() == getClass()){
			bonus+=((Ring)hero.belongings.Lucky()).soloBuffedBonus();
		}
		if (hero.belongings.misc() != null && hero.belongings.misc().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc()).soloBuffedBonus();
		}
		if (hero.belongings.misc2() != null && hero.belongings.misc2().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc2()).soloBuffedBonus();
		}
		if (hero.belongings.misc3() != null && hero.belongings.misc3().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc3()).soloBuffedBonus();
		}
		if (hero.belongings.misc4() != null && hero.belongings.misc4().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc4()).soloBuffedBonus();
		}
		if (hero.belongings.misc5() != null && hero.belongings.misc5().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc5()).soloBuffedBonus();
		}

		if (hero.belongings.misc6() != null && hero.belongings.misc6().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc6()).soloBuffedBonus();
		}
		if (hero.belongings.misc7() != null && hero.belongings.misc7().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc7()).soloBuffedBonus();
		}
		if (hero.belongings.misc8() != null && hero.belongings.misc8().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc8()).soloBuffedBonus();
		}
		if (hero.belongings.misc9() != null && hero.belongings.misc9().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc9()).soloBuffedBonus();
		}
		if (hero.belongings.misc10() != null && hero.belongings.misc10().getClass() == getClass()){
			bonus += ((Ring)hero.belongings.misc10()).soloBuffedBonus();
		}
		if(hero.符文("戒指的宠爱"))bonus*=3;
		return bonus;
	}

	public class RingBuff extends Buff {

		@Override
		public boolean attachTo( Char target ) {
			if (super.attachTo( target )) {
				//if we're loading in and the hero has partially spent a turn, delay for 1 turn
				if (target instanceof Hero && Dungeon.hero == null && cooldown() == 0 && target.cooldown() > 0) {
					spend(TICK);
				}
				return true;
			}
			return false;
		}

		@Override
		public boolean act() {
			if(target instanceof Hero hero){
				鉴定戒指(hero);
			}
			spend( TICK );
			return true;
		}

		public int level(){
			return Ring.this.soloBonus();
		}

		public int buffedLvl(){
			return Ring.this.soloBuffedBonus();
		}

	}
}
