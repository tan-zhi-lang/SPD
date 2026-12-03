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

package com.shatteredpixel.shatteredpixeldungeon.items;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.watabou.utils.Random;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Paralysis;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Frost;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.魔法飞刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.*;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.Dart;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.冰结短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.UZI;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.圣银十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.暗裔短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.枪械;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.火炮;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.灵能短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.炼金动力十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.AWM;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.自然之力;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.霰弹枪;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.算法;

abstract public class KindOfWeapon extends EquipableItem {
	public float 伏击=0;
	public float Bleeding =0;
	public float 魔法 =0;
	public float 吸血 =0;
	public float 首攻 =0;
	public float 麻痹 =0;
	public float 破甲 =0;
	public float 冻结 =0;
	public float 中毒=0;
	public int 最小= 0;
	public int 最大= 0;
	public float 伤害= 1f;
	public float 投掷= 1f;
	public float 防御= 1f;
	public boolean 具备防御= false;
	public float 伤害(){
		return 伤害;
	}
	public float 防御(){
		return 防御;
	}

	public float 投掷(){
		float 投掷=this.投掷;

		投掷*=魔法飞刀.投掷();

		if(Dungeon.hero()&&Dungeon.hero.belongings.weapon(投掷手套.class))
			投掷*=1.45f;

		if(Dungeon.hero()&&Dungeon.hero.heroClass(HeroClass.女忍)) 投掷+=.2f;
		return 投掷;
	}

	public float Bleeding(){
		float Bleeding=this.Bleeding;
		return Bleeding;
	}

	public float 首攻(){
		float 首攻=this.首攻;
		return 首攻;
	}

	public boolean 迅速(){
		if(this instanceof Kunai||
		   this instanceof 金玫苦无||
		   this instanceof 小刀||
		   this instanceof Dart||
		   this instanceof 手里剑||
		   this instanceof 寒冰镖
		   )
		return true;

		return false;
	}
	public boolean 穿透(){
		if(this instanceof 链刃||
		   this instanceof 日炎链刃||
		   长矛()
		   )
		return true;

		return false;
	}
	public boolean 穿墙(){
		if(this instanceof 日炎链刃||
		   this instanceof 蘑菇长矛||
		   this instanceof 死神镰刀
		   )
		return true;

		return false;
	}
	public float 破甲(){
		float 破甲=this.破甲;
		if(this instanceof 小刺||
		   this instanceof 破甲锥||
		   this instanceof 小锥||
		   this instanceof 魔刀千刃||
		   this instanceof 晶裂||
		   this instanceof 早锥
		   )破甲+=0.75f;

		return 破甲;
	}

	public float 麻痹(){
		float 麻痹=this.麻痹;
		return 麻痹;
	}

	public float 冻结(){
		float 冻结=this.冻结;
		return 冻结;
	}
	public float 中毒(){
		float 毒素=this.中毒;
		return 毒素;
	}

	public float 吸血(){
		float 吸血=this.吸血;
		return 吸血;
	}
	public float 魔法(){
		float 魔法=this.魔法;
		if(Dungeon.符文("越女剑法"))魔法+=0.25f;
		return 魔法;
	}

	public float 伏击(){
		float 伏击=this.伏击;
		return 伏击;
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
	public boolean 延迟自动转= true;
	public boolean 拳套(){
		return this instanceof 手套;
	}
	public boolean 镖(){
		if(this instanceof Dart)return true;
		if(this instanceof 手里剑)return true;
		if(this instanceof Kunai)return true;
		if(this instanceof 寒冰镖)return true;
		if(this instanceof 金玫苦无)return true;
		return false;
	}
	public boolean 匕首(){
		if(this instanceof 变态刀)return true;
		if(this instanceof 匕首)return true;
		if(this instanceof Dagger)return true;
		if(this instanceof 指虎)return true;
		if(this instanceof 小刺)return true;
		if(this instanceof 骨刀)return true;
		if(this instanceof 小刀)return true;
		if(this instanceof 小锥)return true;
		if(this instanceof 破甲锥)return true;
		if(this instanceof 锯齿匕首)return true;
		if(this instanceof 臻冰刃)return true;
		return false;
	}
	public boolean 短剑(){
		if(this instanceof 短剑)return true;
		if(this instanceof 末地烛剑)return true;
		if(this instanceof 真铜短剑)return true;
		if(this instanceof 英雄断剑)return true;
		if(this instanceof 无影剑)return true;
		if(this instanceof 未知武器)return true;
		return false;
	}
	public boolean 剑(){
		if(Dungeon.hero()&&Dungeon.hero.subClass(HeroSubClass.冰魄剑神))return true;
		if(Dungeon.符文("越女剑法"))return true;
		if(短剑())return true;
		if(Greatsword())return true;
		if(this instanceof 圣剑)return true;
		if(this instanceof 黑暗剑)return true;
		if(this instanceof 锯齿剑)return true;
		if(this instanceof Sword)return true;
		if(this instanceof Longsword)return true;
		if(this instanceof 无限之剑)return true;
		if(this instanceof 诅咒之刃)return true;
		if(this instanceof 火焰剑)return true;
		if(this instanceof 流火)return true;
		if(this instanceof 蜜剑)return true;
		if(this instanceof 碎缘剑)return true;
		if(this instanceof RunicBlade)return true;
		if(this instanceof AssassinsBlade)return true;
		if(this instanceof 寒冰鱼剑)return true;
		if(this instanceof Rapier)return true;
		if(this instanceof 铜钱剑)return true;
		if(this instanceof 无头骑士剑)return true;
		if(this instanceof 糖棒剑)return true;
		if(this instanceof 裂天剑)return true;
		if(this instanceof 玉龙)return true;
		if(this instanceof 昼光)return true;
		if(this instanceof 附魔之剑)return true;
		if(this instanceof 星怒)return true;
		if(this instanceof 钻石剑)return true;
		if(this instanceof 虚哭神去)return true;
		return false;
	}
	public boolean 刀(){
		if(this instanceof 魔刀千刃)return true;
		if(this instanceof 种子弯刀)return true;
		if(this instanceof 隐名刀)return true;
		if(this instanceof 菱形刀)return true;
		if(this instanceof 尼泊尔弯刀)return true;
		if(this instanceof Scimitar)return true;
		if(this instanceof 骨刀)return true;
		if(this instanceof 变态刀)return true;
		if(this instanceof 血砍刀)return true;
		if(this instanceof 镜刃)return true;
		if(this instanceof 吸血刀)return true;
		if(this instanceof 妖刀村正)return true;
		if(this instanceof 奇袭终刃)return true;
		if(长刀())return true;
		return false;
	}
	public boolean 盾(){
		if(this instanceof RoundShield)return true;
		if(this instanceof 联合盾)return true;
		if(this instanceof Greatshield)return true;
		if(this instanceof 冰门重盾)return true;
		return false;
	}

	public boolean 长矛(){
		if(this instanceof 雷霆大戟把)return true;
		if(this instanceof 长矛)return true;
		if(this instanceof Trident)return true;
		if(this instanceof 蘑菇长矛)return true;
		if(this instanceof 海神三叉戟)return true;
		if(this instanceof Glaive)return true;
		return false;
	}
	public boolean 棍(){
		if(this instanceof MagesStaff)return true;
		if(this instanceof Cudgel)return true;
		if(this instanceof 木棍)return true;
		if(this instanceof Quarterstaff)return true;
		if(this instanceof 金纹拐)return true;
		if(this instanceof 封印之杖)return true;
		if(this instanceof 闪电双截棍)return true;
		return false;
	}
	public boolean 钝器(){
		if(盾())return true;
		if(棍())return true;
		if(鞭())return true;
		if(锤())return true;
		if(拳套())return true;
		if(this instanceof ThrowingStone)return true;
		if(this instanceof 岩砾)return true;
		if(this instanceof 雪球)return true;
		if(this instanceof 金铲铲)return true;
		if(this instanceof 修理扳手)return true;
		if(this instanceof HeavyBoomerang)return true;
		if(this instanceof 枪械 x&&x.开火效果)return true;
		return false;
	}
	public boolean 鞭(){
		if(this instanceof 灵鞭)return true;
		if(this instanceof Whip)return true;
		return false;
	}
	public boolean 锤(){
		if(this instanceof 锏)return true;
		if(this instanceof Mace)return true;
		if(this instanceof Flail)return true;
		if(this instanceof 猪鲨链球)return true;
		if(this instanceof 锻造锤)return true;
		if(this instanceof WarHammer)return true;
		if(this instanceof 雷神锤)return true;
		if(this instanceof 龙牙锤)return true;
		if(this instanceof 燧石)return true;
		if(this instanceof 重锤)return true;
		return false;
	}
	public boolean 镰(){
		if(this instanceof Sickle)return true;
		if(this instanceof WarScythe)return true;
		if(this instanceof 死神镰刀)return true;
		if(this instanceof 地裂镰)return true;
		return false;
	}
	public boolean 斧(){
		if(this instanceof HandAxe)return true;
		if(this instanceof 疯狂斧)return true;
		if(this instanceof BattleAxe)return true;
		if(this instanceof 巨斧)return true;
		if(this instanceof 锈右斧)return true;
		return false;
	}
	public boolean Greatsword(){
		if(this instanceof 无尽之刃)return true;
		if(this instanceof 破败王剑)return true;
		if(this instanceof 饮血之剑)return true;
		if(this instanceof 碧蓝巨剑)return true;
		if(this instanceof Greatsword)return true;
		return false;
	}
	public boolean 长刀(){
		if(this instanceof Katana)return true;
		if(this instanceof 斩马刀)return true;
		return false;
	}
	public boolean 复仇者联盟(){
		if(this instanceof 雷神锤)return true;
		if(this instanceof 联合盾)return true;
		return false;
	}

	//手套类武器：可装入主手套/副手套槽位，与主副武器同时存在
	public boolean 是手套(){
		if(this instanceof 手套)return true;
		if(this instanceof 无限宝石拳套)return true;
		if(this instanceof 镶钉手套)return true;
		if(this instanceof 爪)return true;
		if(this instanceof 嗜血爪)return true;
		if(this instanceof 白带)return true;
		if(this instanceof 指虎)return true;
		if(this instanceof 臂铠)return true;
		if(this instanceof 星云拳套)return true;
		if(this instanceof 臭虎爪)return true;
		if(this instanceof 投掷手套)return true;
		if(this instanceof Gauntlet)return true;
		return false;
	}

	public boolean 幻影忍者(){
		if(this instanceof 菱形刀)return true;
		if(this instanceof 寒冰镖)return true;
		if(this instanceof 闪电双截棍)return true;
		if(this instanceof 地裂镰)return true;
		if(this instanceof 火焰剑)return true;
		return false;
	}
	public boolean 投掷粘(){
		//sticky = true;//默认吸在敌人身上
		if(钝器())return false;
		return true;
	}
	public boolean HeavyBoomerang(){
		if(Dungeon.符文("投影魔术"))return true;
		if(this instanceof 修理扳手)return true;
		if(this instanceof 血砍刀)return true;
		if(this instanceof HeavyBoomerang)return true;
		if(this instanceof 海神三叉戟)return true;
		if(this instanceof 联合盾)return true;
		if(穿透回旋镖())return true;
		return false;
	}
	public boolean 穿透回旋镖(){
		if(this instanceof 回旋之刃)return true;
		if(this instanceof 疯狂斧)return true;
		if(this instanceof 轮刃)return true;
		return false;
	}
	public boolean 双手(){

		
		if(this instanceof 臂铠)return true;

		if(this instanceof Dagger)return true;
		if(this instanceof 狼筅)return true;

		if(this instanceof 鹿角刀)return true;
		if(this instanceof 言刃)return true;
		if(this instanceof 木棍)return true;
		if(this instanceof Quarterstaff)return true;
		if(this instanceof 爪)return true;
		if(this instanceof Katana)return true;
		if(this instanceof 斩马刀)return true;
		if(this instanceof Longsword)return true;
		if(this instanceof BattleAxe)return true;
		if(this instanceof Greatshield)return true;
		if(this instanceof 细剑)return true;
		if(this instanceof Greatsword)return true;
		if(this instanceof WarHammer)return true;
		if(this instanceof 巨斧)return true;

		if(this instanceof WarScythe)return true;
		if(this instanceof Glaive)return true;
		if(this instanceof 无尽之刃)return true;
		if(this instanceof 饮血之剑)return true;
		if(this instanceof 下界合金剑)return true;
		if(this instanceof 死神镰刀)return true;
		if(this instanceof 日炎链刃)return true;
		if(this instanceof 地裂镰)return true;
		if(this instanceof 寒冰镖)return true;
		if(this instanceof 闪电双截棍)return true;
		if(this instanceof 猩红散华)return true;
		if(this instanceof 重锤)return true;
		if(this instanceof 长矛)return true;

		if(this instanceof 短弓)return true;
		if(this instanceof 冰结短弓)return true;
		if(this instanceof 暗裔短弓)return true;
		if(this instanceof 灵能短弓)return true;
		if(this instanceof 自然之力)return true;
		if(this instanceof 十字弩)return true;
		if(this instanceof 炼金动力十字弩)return true;
		if(this instanceof 圣银十字弩)return true;

		if(this instanceof AWM)return true;
		if(this instanceof UZI)return true;
		if(this instanceof 霰弹枪)return true;
		if(this instanceof 火炮)return true;
		if(this instanceof 致胜拳炮)return true;
		if(this instanceof 虚哭神去)return true;

		return false;
	}
	@Override
	public void execute(Hero hero, String action) {
		if (action.equals(AC_EQUIP) && 是手套()){

			String primaryName = Messages.titleCase(hero.belongings.主手套 != null ? hero.belongings.主手套.trueName() : Messages.get(KindOfWeapon.class, "empty"));
			String secondaryName = Messages.titleCase(hero.belongings.副手套 != null ? hero.belongings.副手套.trueName() : Messages.get(KindOfWeapon.class, "empty"));
			if (primaryName.length() > 18) primaryName = primaryName.substring(0, 15) + "...";
			if (secondaryName.length() > 18) secondaryName = secondaryName.substring(0, 15) + "...";
			GameScene.show(new WndOptions(
					new ItemSprite(this),
					Messages.titleCase(name()),
					Messages.get(KindOfWeapon.class, "which_equip_glove_msg"),
					Messages.get(KindOfWeapon.class, "which_equip_glove_primary", primaryName),
					Messages.get(KindOfWeapon.class, "which_equip_glove_secondary", secondaryName)
			){
				@Override
				protected void onSelect(int index) {
					super.onSelect(index);
					if (index == 0 || index == 1){
						int slot = Dungeon.quickslot.getSlot( KindOfWeapon.this );
						slotOfUnequipped = -1;
						if (index == 0) {
							doEquip(hero);
						} else {
							装备副手套(hero);
						}
						if (slot != -1) {
							Dungeon.quickslot.setSlot( slot, KindOfWeapon.this );
							updateQuickslot();
						} else if (slotOfUnequipped != -1 && defaultAction() != null) {
							Dungeon.quickslot.setSlot( slotOfUnequipped, KindOfWeapon.this );
							updateQuickslot();
						}
					}
				}

				@Override
				protected boolean enabled(int index) {
					if(index == 0){
						if(hero.belongings.主手套 != null)
							return !hero.belongings.主手套.cursed;
					}
					else
					{
						if(hero.belongings.副手套 != null)
							return !hero.belongings.副手套.cursed;
					}
					return true;
				}
			});
			return;
		}
		if (action.equals(AC_EQUIP)){

			String primaryName = Messages.titleCase(hero.belongings.weapon != null ? hero.belongings.weapon.trueName() : Messages.get(KindOfWeapon.class, "empty"));
			String secondaryName = Messages.titleCase(hero.belongings.secondWep != null ? hero.belongings.secondWep.trueName() : Messages.get(KindOfWeapon.class, "empty"));
			if (primaryName.length() > 18) primaryName = primaryName.substring(0, 15) + "...";
			if (secondaryName.length() > 18) secondaryName = secondaryName.substring(0, 15) + "...";
			GameScene.show(new WndOptions(
					new ItemSprite(this),
					Messages.titleCase(name()),
					Messages.get(KindOfWeapon.class, "which_equip_msg"),
					Messages.get(KindOfWeapon.class, "which_equip_primary", primaryName),
					Messages.get(KindOfWeapon.class, "which_equip_secondary", secondaryName)
			){
				@Override
				protected void onSelect(int index) {
					super.onSelect(index);
					if (index == 0 || index == 1){
						//In addition to equipping itself, item reassigns itself to the quickslot
						//This is a special case as the item is being removed from inventory, but is staying with the hero.
						int slot = Dungeon.quickslot.getSlot( KindOfWeapon.this );
						slotOfUnequipped = -1;
						if (index == 0) {
							doEquip(hero);
						} else {
							equipSecondary(hero);

//							if(双手()){
//								doEquip(hero);
//								GLog.w("你装备了一把双手武器！");
//							}else{
//								if(hero.belongings.weapon1()==null)doEquip(hero);
//								else equipSecondary(hero);
//							}
						}
						if(hero.符文("跟着我左手右手一个慢动作"))hero.回百分比血(0.03f);
						if (slot != -1) {
							Dungeon.quickslot.setSlot( slot, KindOfWeapon.this );
							updateQuickslot();
						//if this item wasn't quickslotted, but the item it is replacing as equipped was
						//then also have the item occupy the unequipped item's quickslot
						} else if (slotOfUnequipped != -1 && defaultAction() != null) {
							Dungeon.quickslot.setSlot( slotOfUnequipped, KindOfWeapon.this );
							updateQuickslot();
						}
					}
				}

				@Override
				protected boolean enabled(int index) {
					if(index ==0){
						if(KindOfWeapon.this instanceof 冰门重盾&&hero.heroClass(HeroClass.重武)&&!hero.subClass(HeroSubClass.盾之勇者)) {
							return false;
						}
						if(hero.belongings.weapon!=null)
							return !hero.belongings.weapon.cursed;
					}
					else
					{
						if(hero.belongings.secondWep!=null)
							return !hero.belongings.secondWep.cursed;
//						if(hero.belongings.weapon!=null&&hero.belongings.weapon.双手())return false;
//						if(hero.belongings.weapon==null)return false;
					}
					return true;
				}
			});
		} else {
			super.execute(hero, action);
		}
	}

	@Override
	public boolean isEquipped( Hero hero ) {
		return hero != null &&
			   (hero.belongings.weapon1() == this ||hero.belongings.weapon2()==this
				||hero.belongings.手套1() == this ||hero.belongings.手套2()==this);
	}

	@Override
	public boolean doEquip( Hero hero ) {

		detachAll( hero.belongings.backpack );

		if (是手套()){
			//主手套槽：仅替换主手套，副手套由弹窗第二项处理
			if (hero.belongings.主手套 == null
				|| hero.belongings.主手套.doUnequip( hero, true )) {

				hero.belongings.主手套 = (Weapon)this;
				activate( hero );
				Talent.装备时(hero, this);
				updateQuickslot();

				cursedKnown = true;
				if (cursed) {
					equipCursed( hero );
					GLog.n(Messages.get(KindOfWeapon.class,"equip_cursed"));
					Dungeon.hero.sprite.哭泣();
				}

				hero.spendAndNext( timeToEquip(hero) );

				return true;
			} else {
				collect( hero.belongings.backpack );
				return false;
			}
		}

		if (hero.belongings.weapon == null
			|| hero.belongings.weapon.doUnequip( hero, true )) {
			
			hero.belongings.weapon = (Weapon)this;
			activate( hero );
			Talent.装备时(hero, this);
			Badges.validateDuelistUnlock();
			updateQuickslot();

			cursedKnown = true;
			if (cursed) {
				equipCursed( hero );
				GLog.n(Messages.get(KindOfWeapon.class,"equip_cursed"));
				Dungeon.hero.sprite.哭泣();
			}
			
			hero.spendAndNext( timeToEquip(hero) );

			return true;
			
		} else {
			collect( hero.belongings.backpack );
			return false;
		}
	}

	//固定装备到副手套槽
	public boolean 装备副手套( Hero hero ){

		detachAll( hero.belongings.backpack );

		if (hero.belongings.副手套 == null
			|| hero.belongings.副手套.doUnequip( hero, true )) {

			hero.belongings.副手套 = (Weapon)this;
			activate( hero );
			Talent.装备时(hero, this);
			updateQuickslot();

			cursedKnown = true;
			if (cursed) {
				equipCursed( hero );
				GLog.n(Messages.get(KindOfWeapon.class,"equip_cursed"));
				Dungeon.hero.sprite.哭泣();
			}

			hero.spendAndNext( timeToEquip(hero) );
			return true;
			
		} else {
			collect( hero.belongings.backpack );
			return false;
		}
	}

	public boolean equipSecondary( Hero hero ){

		boolean wasInInv = hero.belongings.contains(this);
		detachAll( hero.belongings.backpack );

		if (hero.belongings.secondWep == null
			|| hero.belongings.secondWep.doUnequip( hero, true )) {

			hero.belongings.secondWep = (Weapon)this;
			activate( hero );
			Talent.装备时(hero, this);
			Badges.validateDuelistUnlock();
			updateQuickslot();

			cursedKnown = true;
			if (cursed) {
				equipCursed( hero );
				GLog.n(Messages.get(KindOfWeapon.class,"equip_cursed"));
				Dungeon.hero.sprite.哭泣();
			}

			hero.spendAndNext( timeToEquip(hero) );
			return true;

		} else {
			collect( hero.belongings.backpack );
			return false;
		}
	}

	@Override
	public boolean doUnequip( Hero hero, boolean collect, boolean single ) {
		boolean second = hero.belongings.secondWep == this;
		boolean 主 = hero.belongings.主手套 == this;
		boolean 副 = hero.belongings.副手套 == this;

		if (second){
			//do this first so that the item can go to a full inventory
			hero.belongings.secondWep = null;
		}
		if (主){
			hero.belongings.主手套 = null;
		}
		if (副){
			hero.belongings.副手套 = null;
		}

		if (super.doUnequip( hero, collect, single )) {

			if (!second && !主 && !副){
				hero.belongings.weapon = null;
			}
			return true;

		} else {

			if (second){
				hero.belongings.secondWep = (Weapon)this;
			}
			if (主){
				hero.belongings.主手套 = (Weapon)this;
			}
			if (副){
				hero.belongings.副手套 = (Weapon)this;
			}
			return false;

		}
	}



	protected float timeToEquip( Hero hero ) {
		float x=super.timeToEquip(hero);
		if(hero.符文("跟着我左手右手一个慢动作"))
			x*=3;
		if (hero.subClass(HeroSubClass.武器大师)) {
			x=0;
		}
		return x;
	}
	public int min(){
		return min(强化等级());
	}

	public int max(){
		return max(强化等级());
	}
	public float 最小扔出伤害(){
		return 最小扔出伤害(强化等级());
	}

	public float 最大扔出伤害(){
		return 最大扔出伤害(强化等级());
	}

	abstract public int min(int lvl);
	abstract public int max(int lvl);
	protected float speedMultiplier(Char owner){ return 1f; }

	public int damageRoll( Char owner ) {
		if (owner instanceof Hero){
			return Hero.heroDamageIntRange(min(), max());
		} else {
			return Random.NormalIntRange(min(), max());
		}
	}

	public int proc( Char attacker, Char defender, int damage ) {
		return damage;
	}

	abstract public float 最小扔出伤害(int lvl);
	abstract public float 最大扔出伤害(int lvl);
	
	public float accuracyFactor( Char owner, Char target ) {
		return 1f;
	}
	
	public float delayFactor( Char owner ) {
		return 1f;
	}

	public int reachFactor( Char owner ){
		return 1;
	}
	
	public boolean canReach( Char owner, int target){
		//直线距离先筛，再用弹道射线判定（与Hero.canReach一致）
		if (Dungeon.level.distance(owner.pos,target)>owner.攻击范围()) return false;
		if(穿透()&&穿墙())return true;
		int 穿透=Ballistica.MAGIC_BOLT;
		if(穿透())穿透=Ballistica.穿透_BOLT;
		Ballistica route = new Ballistica(owner.pos,target,穿透 );
//		算法.调试(route.collisionPos+"和"+target);
		return route.collisionPos == target;
	}

	public float 最大防御(Char owner) {
		return 0;
	}
	public float 最小防御( Char owner ) {
		return 0;
	}


	public boolean 攻击不消耗回合=false;
	public float attackProc(Char attacker, Char defender, float damage ) {

		if(defender!=null&&defender.第x次防御==1&&首攻()>0){
			damage+=首攻();
		}
		if(defender!=null&&defender.第x次防御==1&&迅速()){
			攻击不消耗回合=true;
		}
		if(defender!=null&&Bleeding()>0)
			Buff.affect( defender, Bleeding.class).set(damage*Bleeding());

		if(defender!=null&&算法.概率学(麻痹())){
				算法.修复效果(()->{
					Buff.affect(defender,Paralysis.class,Paralysis.DURATION*麻痹());
				});
		}
		if(defender!=null&&算法.概率学(冻结())){
				算法.修复效果(()->{
					Buff.affect(defender,Frost.class,Frost.DURATION*冻结());
				});
		}
		if(defender!=null&&中毒()>0){
			float finalDamage=damage;
					Buff.affect(defender,Poison.class).set(finalDamage*中毒());
		}
		if (attacker instanceof Hero hero){
			if(defender!=null&&伏击()>0&&defender instanceof Mob&&((Mob)defender).surprisedBy(hero)){
				damage+=damage*伏击()
						*(hero.符文("升级暗杀之刃")&&this instanceof AssassinsBlade
						  &&hero.暴击判定(defender,1)>1?hero.暴击伤害():1);

			}
		}
		return damage;
	}
	
}
