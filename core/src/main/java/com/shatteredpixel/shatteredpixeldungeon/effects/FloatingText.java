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

package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bless;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Daze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hex;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Momentum;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.ArmoredStatue;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Statue;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.MirrorImage;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.PrismaticImage;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.幽灵;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.暗影替身;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.白猫;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.老婆;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.glyphs.磐石;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfAccuracy;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEvasion;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.FerretTuft;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.RenderedText;
import com.watabou.noosa.TextureFilm;
import com.watabou.utils.Callback;
import com.watabou.utils.SparseArray;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class FloatingText extends RenderedTextBlock {

	public static float LIFESPAN(){
		return switch(SPDSettings.文字寿命()){
			default ->1;
			case 0->0.25f;
			case 1->0.5f;
			case 2->0.75f;
			case 3->1;
			case 4->2;
			case 5->3;
			case 6->4;

		};
	}
	private static final float DISTANCE	= DungeonTilemap.SIZE;

	public static int HEALING   = 18;
	public static int SHIELDING = 19;

	public static final int ICON_WIDTH = 7;
	public static final int ICON_HEIGHT = 8;
	public static TextureFilm iconFilm = new TextureFilm( Assets.Effects.TEXT_ICONS, ICON_WIDTH, ICON_HEIGHT );

	public static int NO_ICON   = -1;

	//combat damage icons
	public static int 物理伤害= 0;
	public static int 魔法伤害= 1;
	public static int PHYS_DMG_NO_BLOCK = 2;

	//debuff/dot damage icons
	public static int 饥饿伤害= 3;
	public static int 火焰伤害= 4;
	public static int 灵焰伤害= 5;
	public static int 火毒伤害= 6;
	public static int 电伤害  = 7;
	public static int 冰伤害     = 8;
	public static int 水伤害     = 9;
	public static int 流血伤害  = 10;
	public static int TOXIC     = 11;
	public static int CORROSION = 12;
	public static int POISON    = 13;
	public static int OOZE      = 14;
	public static int DEFERRED  = 15;

	public static int CORRUPTION= 16;
	public static int AMULET    = 17;

	//positive icons
	public static int 回血数值= 18;
	public static int 护盾护甲数值= 19;
	public static int 经验数值= 20;
	public static int 力量数值= 21;

	//currency icons
	public static int GOLD      = 23;
	public static int ENERGY    = 24;
	public static int 跃动泉    = 25;
	public static int 玄武泉    = 26;
	public static int 智慧泉    = 27;

	//hit reason icons
	public static int HIT_WEP   = 36;
	public static int HIT_ARM   = 37;
	public static int HIT_BLS   = 38;
	public static int HIT_HEX   = 39;
	public static int HIT_DAZE  = 40;
	public static int HIT_ACC   = 41;
	public static int HIT_EVA   = 42;
	public static int HIT_LIQ   = 43;
	public static int HIT_DANCE = 44;
	public static int HIT_SUPR  = 45;
	public static int HIT_PRES  = 46;
	public static int HIT_MOMEN = 47;

	//extra row for hit icons that are armor-piercing

	//miss reason icons
	public static int MISS_WEP  = 72;
	public static int MISS_ARM  = 73;
	public static int MISS_BLS  = 74;
	public static int MISS_HEX  = 75;
	public static int MISS_DAZE = 76;
	public static int MISS_ACC  = 77;
	public static int MISS_EVA  = 78;
	public static int MISS_LIQ  = 79;
	public static int MISS_DEF  = 80;
	public static int MISS_TUFT = 81;
	public static int MISS_RUN  = 82;

	private Image icon;
	private boolean iconLeft;

	private float timeLeft;
	
	private int key = -1;

	private static final SparseArray<ArrayList<FloatingText>> stacks = new SparseArray<>();
	
	public FloatingText() {
		super(9*PixelScene.defaultZoom);
		setHightlighting(false);
	}
	
	@Override
	public void update() {
		super.update();
		
		if (timeLeft >= 0) {
			if ((timeLeft -= Game.elapsed) <= 0) {
				kill();
			} else {
				float p = timeLeft / LIFESPAN();
				alpha( p > 0.5f ? 1 : p * 2 );
				
				float yMove = (DISTANCE / LIFESPAN()) * Game.elapsed;
				y -= yMove;
				for (RenderedText t : words){
					t.y -= yMove;
				}

				if (icon != null){
					icon.alpha(p > 0.5f ? 1 : p * 2);
					icon.y -= yMove;
				}
			}
		}
	}

	@Override
	protected synchronized void layout() {
		super.layout();
		if (icon != null){
			if (iconLeft){
				icon.x = left();
			} else {
				icon.x = left() + width() - icon.width();
			}
			icon.x = PixelScene.align(Camera.main, icon.x);
			icon.y = PixelScene.align(Camera.main, top());
		}
	}

	@Override
	public float width() {
		float width = super.width();
		if (icon != null){
			width += icon.width()-0.5f;
		}
		return width;
	}

	@Override
	public void kill() {
		if (key != -1) {
			synchronized (stacks) {
				stacks.get(key).remove(this);
			}
			key = -1;
		}
		super.kill();
	}
	
	@Override
	public void destroy() {
		kill();
		super.destroy();
	}
	
	public void reset( float x, float y, String text, int color, int iconIdx, boolean left ) {
		
		revive();
		
		zoom( 1 / (float)PixelScene.defaultZoom );

		text( text );
		hardlight( color );

		if (iconIdx != NO_ICON){
			icon = new Image( Assets.Effects.TEXT_ICONS);
			icon.frame(iconFilm.get(iconIdx));
			add(icon);
			iconLeft = left;
			if (iconLeft){
				align(RIGHT_ALIGN);
			}
		} else {
			icon = null;
		}

		setPos(
			PixelScene.align( Camera.main, x - width() / 2),
			PixelScene.align( Camera.main, y - height())
		);
		
		timeLeft = LIFESPAN();
	}
	
	/* STATIC METHODS */

	public static void show( float x, float y, String text, int color) {
		show(x, y, -1, text, color, -1, false);
	}
	
	public static void show( float x, float y, int key, String text, int color) {
		show(x, y, key, text, color, -1, false);
	}
	
	public static void show( float x, float y, int key, String text, int color, int iconIdx, boolean left ) {
		Game.runOnRenderThread(new Callback() {
			@Override
			public void call() {
				FloatingText txt = GameScene.status();
				if (txt != null){
					txt.reset(x, y, text, color, iconIdx, left);
					if (key != -1) push(txt, key);
				}
			}
		});
	}
	
	private static void push( FloatingText txt, int key ) {
		
		synchronized (stacks) {
			txt.key = key;
			
			ArrayList<FloatingText> stack = stacks.get(key);
			if (stack == null) {
				stack = new ArrayList<>();
				stacks.put(key, stack);
			}
			
			if (stack.size() > 0) {
				FloatingText below = txt;
				int aboveIndex = stack.size() - 1;
				int numBelow = 0;
				while (aboveIndex >= 0) {
					numBelow++;
					FloatingText above = stack.get(aboveIndex);
					if (above.bottom() + 4 > below.top()) {
						above.setPos(above.left(), below.top() - above.height() - 4);

						//reduce remaining time on texts being nudged up, to prevent spam
						above.timeLeft = Math.min(above.timeLeft, LIFESPAN()-(numBelow/5f));
						above.timeLeft = Math.max(above.timeLeft, 0);
						
						below = above;
						aboveIndex--;
					} else {
						break;
					}
				}
			}
			
			stack.add(txt);
		}
	}

	// *** These are for custom icons that show impact of effects on top of base acc/eve ***
	// This logic is honestly a mess. Rather than tracking these modifiers as we
	// perform acc/eva calculation, we check and 'unwind' the modifiers from the final rolls.
	// This results in a lot of duplicated logic/numbers and awkward workarounds.
	// It does work though... mostly.
	public static int getHitReasonIcon(Char attacker, float accRoll, Char defender, float defRoll) {
		if (accRoll == Char.INFINITE && attacker.invisible > 0) return HIT_SUPR;
		if (defRoll == 0 && defender instanceof Mob && ((Mob) defender).surprisedBy(attacker)) return HIT_SUPR;
		if (accRoll == Char.INFINITE && attacker.buff(Talent.PreciseAssaultTracker.class) != null) return HIT_PRES;
		if (accRoll == Char.INFINITE && attacker.buff(Talent.LiquidAgilACCTracker.class) != null) return HIT_LIQ;

		Weapon wep = getAttackerWeapon(attacker);
		Armor arm = getDefenderArmor(defender);

		if (defRoll == 0 && arm != null && arm.hasGlyph(磐石.class, defender)) return HIT_ARM;

		HashMap<Integer, Float> hitReasons = new HashMap<>();

		if (wep != null) {
			float f = wep.accuracyFactor(attacker, defender);
			if (f > 1) hitReasons.put(HIT_WEP, f);
		}

		float blessBoost = 1;
		ChampionEnemy ce = attacker.buff(ChampionEnemy.class);
		if (ce != null) {
			float f = ce.evasionAndAccuracyFactor();
			if (f > 1) blessBoost *= f;
		}
		if (attacker.buff(Bless.class) != null) blessBoost *= 1.25f;
		if (blessBoost > 1f) hitReasons.put(HIT_BLS, blessBoost);

		float accRing = RingOfAccuracy.getBuffedBonus(attacker, RingOfAccuracy.Accuracy.class) * 2f;
		if (accRing > 0) hitReasons.put(HIT_ACC, accRing);

		if (attacker.buff(Talent.PreciseAssaultTracker.class) != null) {
			hitReasons.put(HIT_PRES, 1f);
		} else if (attacker.buff(Talent.LiquidAgilACCTracker.class) != null) {
			hitReasons.put(HIT_LIQ, 3f);
		}

		if (defender.buff(Hex.class) != null) hitReasons.put(HIT_HEX, 0.8f);
		if (defender.buff(Daze.class) != null) hitReasons.put(HIT_DAZE, 0.5f);

		float evaRing = RingOfEvasion.getBuffedBonus(defender, RingOfEvasion.Evasion.class) * 2f;
		if (evaRing > 0) hitReasons.put(HIT_EVA, evaRing);

		if (arm != null && arm.evasionFactor(defender, 100) < 100) {
			Armor.testingNoArmDefSkill = true;
			int baseDef = defender.defenseSkill(attacker);
			Armor.testingNoArmDefSkill = false;
			hitReasons.put(HIT_ARM, defender.defenseSkill(attacker) / (float) baseDef);
		}

		if (defender.paralysed > 0) {
			if (defender instanceof Hero) hitReasons.put(HIT_SUPR, 0.5f);
			else return HIT_SUPR;
		}

		return applyReasons(hitReasons, accRoll, defRoll, true);
	}

	public static int getMissReasonIcon(Char attacker, float accRoll, Char defender, float defRoll) {
		Weapon wep = getAttackerWeapon(attacker);

		Armor arm = getDefenderArmor(defender);

		HashMap<Integer, Float> missReasons = new HashMap<>();

		float blessBoost = 1;
		ChampionEnemy ce = defender.buff(ChampionEnemy.class);
		if (ce != null) {
			float f = ce.evasionAndAccuracyFactor();
			if (f > 1) blessBoost *= f;
		}
		if (defender.buff(Bless.class) != null) blessBoost *= 1.25f;
		if (blessBoost > 1f) missReasons.put(MISS_BLS, blessBoost);

		float tuft = FerretTuft.evasionMultiplier();
		if (tuft > 1) missReasons.put(MISS_TUFT, tuft);

		float evaRing = RingOfEvasion.getBuffedBonus(defender, RingOfEvasion.Evasion.class) * 2f;
		if (evaRing > 0) missReasons.put(MISS_EVA, evaRing);

		if (arm != null && arm.evasionFactor(defender, 100) > 100) {
			Armor.testingNoArmDefSkill = true;
			int baseDef = defender.defenseSkill(attacker);
			Armor.testingNoArmDefSkill = false;
			float ratio = defender.defenseSkill(attacker) / (float) baseDef;
			missReasons.put(defender.buff(Momentum.class) != null ? MISS_RUN : MISS_ARM, ratio);
		}

		if (wep != null) {
			float f = wep.accuracyFactor(attacker, defender);
			if (f < 1) missReasons.put(MISS_WEP, f);
		}

		if (attacker.buff(Hex.class) != null) missReasons.put(MISS_HEX, 0.8f);
		if (attacker.buff(Daze.class) != null) missReasons.put(MISS_DAZE, 0.5f);

		float accRing = RingOfAccuracy.getBuffedBonus(attacker, RingOfAccuracy.Accuracy.class) * 2f;
		if (accRing > 0) missReasons.put(MISS_ACC, accRing);

		return applyReasons(missReasons, accRoll, defRoll, false);
	}

	private static Weapon getAttackerWeapon(Char attacker) {
		Weapon wep = null;
		if (
				attacker instanceof MirrorImage||
				attacker instanceof PrismaticImage||
				attacker instanceof 白猫||
				attacker instanceof 暗影替身||
				attacker instanceof 幽灵||
				attacker instanceof 老婆) {
			Hero hero = Dungeon.hero;
			if (hero.belongings.投掷物品() instanceof Weapon w) wep = w;
			if (wep == null) {
				if (hero.belongings.weapon1() != null) {
					wep = hero.belongings.weapon1();
					if (hero.belongings.weapon2() != null && hero.belongings.weapon2().DPS() > wep.DPS())
						wep = hero.belongings.weapon2();
				} else if (hero.belongings.weapon2() != null) {
					wep = hero.belongings.weapon2();
				}
			}
		}

		if (attacker instanceof Statue) wep = ((Statue) attacker).weapon();
		if (attacker instanceof DriedRose.GhostHero) wep = ((DriedRose.GhostHero) attacker).weapon();
		return wep;
	}

	private static Armor getDefenderArmor(Char defender) {
		Armor armor = null;
		if (defender instanceof Hero||
			defender instanceof MirrorImage||
			defender instanceof PrismaticImage||
			defender instanceof 白猫||
			defender instanceof 暗影替身||
			defender instanceof 幽灵||
			defender instanceof 老婆
		){
			Hero hero = Dungeon.hero;

			if (armor == null) {
				if (hero.belongings.armor1() != null) {
					armor = hero.belongings.armor1();
					if (hero.belongings.armor2() != null && hero.belongings.armor2().DR() > armor.DR())
						armor = hero.belongings.armor2();
				} else if (hero.belongings.armor2() != null) {
					armor = hero.belongings.armor2();
				}
			}
			return armor;
		}
		if (defender instanceof ArmoredStatue) armor= ((ArmoredStatue) defender).armor();
		if (defender instanceof DriedRose.GhostHero) armor=  ((DriedRose.GhostHero) defender).armor();
		return armor;
	}

	private static ArrayList<Integer> sortReasons(HashMap<Integer, Float> reasons) {
		ArrayList<Integer> sorted = new ArrayList<>(reasons.keySet());
		Collections.sort(sorted, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				float av = reasons.get(a), bv = reasons.get(b);
				float a1 = av >= 1f ? av : 1 / av;
				float b1 = bv >= 1f ? bv : 1 / bv;
				return (int) Math.signum(b1 - a1);
			}
		});
		return sorted;
	}

	private static int applyReasons(HashMap<Integer, Float> reasons, float accRoll, float defRoll, boolean hit) {
		for (Integer reason : sortReasons(reasons)) {
			float v = reasons.get(reason);
			if (hit) {
				if (v >= 1f) accRoll /= v;
				else defRoll /= v;
				if (accRoll < defRoll) return reason;
			} else {
				if (v >= 1f) defRoll /= v;
				else accRoll /= v;
				if (defRoll < accRoll) return reason;
			}
		}
		return -1;
	}
}
