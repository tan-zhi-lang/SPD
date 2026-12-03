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

package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.ArmorAbility;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.ClericSpell;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.巫术;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.忍术;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.法术;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.spells.道术;
import com.watabou.noosa.Image;
import com.watabou.noosa.TextureFilm;

//icons for hero subclasses and abilities atm, maybe add classes?
public class HeroIcon extends Image {

	private static TextureFilm film;
	private static final int SIZE = 16;

	//transparent icon
	public static final int NONE    = 32*8;

	//subclasses
	public static final int 剑魔     = 0;
	public static final int 先天饭桶   = 1;

	public static final int 冰魄剑神  = 8;
	public static final int 大魔法师=冰魄剑神+1;

	public static final int ASSASSIN    = 2*8;
	public static final int 神偷无影    = ASSASSIN+1;
	
	public static final int SNIPER      = 3*8;
	public static final int WARDEN      = SNIPER+1;
	
	public static final int CHAMPION    = 4*8;
	public static final int GLADIATOR        = CHAMPION+1;
	
	public static final int PALADIN      = 5*8;
	public static final int PRIEST= PALADIN+1;

	public static final int 金刚独狼     = 6*8;
	public static final int 黑魔导师     = 金刚独狼+1;

	public static final int 盾之勇者     = 7*8;
	public static final int 轻装步兵     = 盾之勇者+1;

	public static final int 灵魂武者 = 8*8;
	public static final int MONK     = 灵魂武者+1;

	public static final int WARLOCK     = 9*8;
	public static final int 真人     = WARLOCK+1;

	public static final int FREERUNNER  = 10*8;
	public static final int 符文法师  = FREERUNNER+1;

	public static final int 征服者     = 11*8;
	public static final int 皇室卫兵     = 征服者+1;

	public static final int 神兽之灵     = 12*8;
	public static final int 养殖专家     = 神兽之灵+1;

	public static final int 机械教主     = 13*8;
	public static final int 魔法灵枢     =机械教主+1;

	public static final int 灵月杀手     = 14*8;
	public static final int 土影     = 灵月杀手+1;

	public static final int 阿修罗     = 15*8;
	public static final int 指环王     = 阿修罗+1;

	public static final int 灵剪刺客     = 16*8;
	public static final int 圣女     = 灵剪刺客+1;

	public static final int 刑天化身     = 17*8;
	public static final int 不灭战士     = 刑天化身+1;

	public static final int 幸运之子     = 18*8;
	public static final int 图书管理员     = 幸运之子+1;

	public static final int 黑白双子     = 19*8;
	public static final int 猫头鹰     = 黑白双子+1;

	public static final int 巫咒王鼠     = 20*8;
	public static final int 实验狂鼠     = 巫咒王鼠+1;

	public static final int 解咒真人     = 21*8;
	public static final int 吞噬云烟     = 解咒真人+1;

	public static final int BERSERKER  = 22*8;
	public static final int 血法师     = BERSERKER+1;

	public static final int 时间刺客     = 23*8;
	public static final int 戏命师     = 时间刺客+1;

	public static final int ELEMENTAL_BLAST = 19;
	public static final int WILD_MAGIC      = 20;
	public static final int WARP_BEACON     = 21;
	public static final int SHADOW_CLONE    = 24;
	public static final int SPIRIT_HAWK     = 27;
	public static final int CHALLENGE       = 28;
	public static final int ELEMENTAL_STRIKE= 29;
	public static final int FEINT           = 30;

	//action indicator visuals
	public static final int BERSERK         = 24*8;
	public static final int COMBO           = BERSERK+1;
	public static final int PREPARATION     = BERSERK+2;
	public static final int MOMENTUM        = BERSERK+3;
	public static final int SNIPERS_MARK    = BERSERK+4;
	public static final int WEAPON_SWAP     = BERSERK+5;
	public static final int MONK_ABILITIES  = BERSERK+6;
	public static final int 时间能力  = BERSERK+7;
	public static final int 空间信标  = BERSERK+8;
	public static final int 多面手施法  = BERSERK+9;

	public static final int 火球术=26*8;
	public static final int 火墙术=火球术+2;
	public static final int 破冰飞刃=火球术+4;
	public static final int 冰魄成剑=火球术+6;
	public static final int 圣光   = 27*8;
	public static final int 赐福=圣光+2;

	public static final int 痛命= 28*8;
	public static final int 死血= 痛命+2;

	public static final int 符咒= 29*8;
	public static final int 掌心雷= 符咒+2;

	public static final int 风刃= 30*8;
	public static final int 木遁= 风刃+2;
	public static final int 尘遁= 风刃+4;
	public static final int 土遁= 风刃+6;

	public static final int BATTLEMAGE   = 31*8;

	public static final int 奇经八脉=32*8;
	public static final int 多面手=奇经八脉+1;

	//===== 4.0.3 图标索引（值取自上游，可能与本作编号冲突）=====
	public static final int HEROIC_LEAP     = 16;
	public static final int SHOCKWAVE       = 17;
	public static final int ENDURE          = 18;
	public static final int SMOKE_BOMB      = 22;
	public static final int DEATH_MARK      = 23;
	public static final int SPECTRAL_BLADES = 25;
	public static final int NATURES_POWER   = 26;
	public static final int ASCENDED_FORM   = 31;
	public static final int TRINITY         = 32;
	public static final int POWER_OF_MANY   = 33;
	public static final int RATMOGRIFY      = 34;
	public static final int GUIDING_LIGHT   = 40;
	public static final int HOLY_WEAPON     = 41;
	public static final int HOLY_WARD       = 42;
	public static final int HOLY_INTUITION  = 43;
	public static final int SHIELD_OF_LIGHT = 44;
	public static final int RECALL_GLYPH    = 45;
	public static final int SUNRAY          = 46;
	public static final int DIVINE_SENSE    = 47;
	public static final int BLESS           = 48;
	public static final int CLEANSE         = 49;
	public static final int RADIANCE        = 50;
	public static final int HOLY_LANCE      = 51;
	public static final int HALLOWED_GROUND = 52;
	public static final int MNEMONIC_PRAYER = 53;
	public static final int SMITE           = 54;
	public static final int LAY_ON_HANDS    = 55;
	public static final int AURA_OF_PROTECTION = 56;
	public static final int WALL_OF_LIGHT   = 57;
	public static final int DIVINE_INTERVENTION = 58;
	public static final int JUDGEMENT       = 59;
	public static final int FLASH           = 60;
	public static final int BODY_FORM       = 61;
	public static final int MIND_FORM       = 62;
	public static final int SPIRIT_FORM     = 63;
	public static final int BEAMING_RAY     = 64;
	public static final int LIFE_LINK       = 65;
	public static final int STASIS          = 66;
	public static final int SPELL_ACTION_OFFSET      = 32;


	public HeroIcon(HeroSubClass subCls){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(subCls.icon()));
	}

	public HeroIcon(ArmorAbility abil){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(abil.icon()));
	}

	public HeroIcon(ActionIndicator.Action action){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(action.actionIcon()));
	}
	public HeroIcon(副武器.Action action){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(action.actionIcon()));
	}
	public HeroIcon(ClericSpell spell){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(spell.icon()));
	}

	public HeroIcon(巫术 spell){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(spell.icon()));
	}
	public HeroIcon(道术 spell){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(spell.icon()));
	}
	public HeroIcon(忍术 spell){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(spell.icon()));
	}
	public HeroIcon(法术 spell){
		super( Assets.Interfaces.HERO_ICONS );
		if (film == null){
			film = new TextureFilm(texture, SIZE, SIZE);
		}
		frame(film.get(spell.icon()));
	}

}
