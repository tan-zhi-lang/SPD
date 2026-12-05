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
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.watabou.noosa.Image;
import com.watabou.utils.RectF;

public enum Icons {

	//slightly larger title screen icons, spacing for 17x16
	ENTER,
	GOLD,
	RANKINGS,
	BADGES,
	NEWS,
	CHANGES,
	PREFS,
	SHPX,
	JOURNAL,

	//grey icons, mainly used for buttons, spacing for 16x16
	EXIT,
	DISPLAY, //2 separate images, changes based on orientation
	DISPLAY_LAND,
	DISPLAY_PORT,
	DATA,
	AUDIO,
	LANGS,
	CONTROLLER,
	KEYBOARD,
	STATS,
	CHALLENGE_GREY,
	SCROLL_GREY,
	SEED,
	LEFTARROW,
	RIGHTARROW,
	CALENDAR,
	CHEVRON,
	SHUFFLE,

	//misc larger icons, mainly used for buttons, tabs, and journal, spacing for 16x16
	TARGET,
	INFO,
	WARNING,
	UNCHECKED,
	CHECKED,
	CLOSE,
	PLUS,
	REPEAT,
	ARROW,
	CHALLENGE_COLOR,
	SCROLL_COLOR,
	COPY,
	PASTE,

	BACKPACK_LRG,
	TALENT,
	MAGNIFY,
	SNAKE,
	BUFFS,
	CATALOG,
	ALCHEMY,
	GRASS,

	STAIRS,
	STAIRS_CHASM,
	STAIRS_WATER,
	STAIRS_GRASS,
	STAIRS_DARK,
	STAIRS_LARGE,
	STAIRS_TRAPS,
	STAIRS_SECRETS,
	WELL_HEALTH,
	WELL_AWARENESS,
	SACRIFICE_ALTAR,
	DISTANT_WELL,

	//smaller icons, variable spacing
	SKULL,
	BUSY,
	COMPASS,
	SLEEP,
	ALERT,
	LOST,
	INVESTIGATE,
	DEPTH,      //depth icons have three variants, for regular, seeded, daily, and daily replay runs
	DEPTH_CHASM,
	DEPTH_WATER,
	DEPTH_GRASS,
	DEPTH_DARK,
	DEPTH_LARGE,
	DEPTH_TRAPS,
	DEPTH_SECRETS,
	CHAL_COUNT,
	COIN_SML,
	ENERGY_SML,
	BACKPACK,
	SEED_POUCH,
	SCROLL_HOLDER,
	WAND_HOLSTER,
	POTION_BANDOLIER,

	//icons that appear in the about screen, variable spacing
	LIBGDX,
	ALEKS,
	WATA,
	PUMPKINVOLT,
	CELESTI,
	LUMINE,
	CUBE_CODE,
	PURIGRO,
	ARCNOR,
	ALASTAIR,

	//mod icons appended at the end, so vanilla indexes stay untouched
	上楼,
	下楼;

	public Image get() {
		return get( this );
	}
	
	public static Image get( Icons type ) {
		Image icon = new 描边图标( Assets.Interfaces.ICONS );
		switch (type) {

			case ENTER:
				icon.frame( icon.texture.uvRectBySize( 1, 1, 14, 14 ) );
				break;
			case GOLD:
				icon.frame( icon.texture.uvRectBySize( 18, 1, 15, 14 ) );
				break;
			case RANKINGS:
				icon.frame( icon.texture.uvRectBySize( 35, 1, 15, 14 ) );
				break;
			case BADGES:
				icon.frame( icon.texture.uvRectBySize( 52, 1, 14, 14 ) );
				break;
			case NEWS:
				icon.frame( icon.texture.uvRectBySize( 69, 1, 14, 13 ) );
				break;
			case CHANGES:
				icon.frame( icon.texture.uvRectBySize( 86, 1, 13, 13 ) );
				break;
			case PREFS:
				icon.frame( icon.texture.uvRectBySize( 103, 1, 12, 12 ) );
				break;
			case SHPX:
				icon.frame( icon.texture.uvRectBySize( 120, 1, 14, 14 ) );
				break;
			case JOURNAL:
				icon.frame( icon.texture.uvRectBySize( 137, 1, 15, 13 ) );
				break;

			case EXIT:
				icon.frame( icon.texture.uvRectBySize( 1, 17, 13, 9 ) );
				break;
			case DISPLAY:
				if (!PixelScene.landscape()){
					return get(DISPLAY_PORT);
				} else {
					return get(DISPLAY_LAND);
				}
			case DISPLAY_PORT:
				icon.frame( icon.texture.uvRectBySize( 17, 17, 10, 14 ) );
				break;
			case DISPLAY_LAND:
				icon.frame( icon.texture.uvRectBySize( 33, 17, 14, 10 ) );
				break;
			case DATA:
				icon.frame( icon.texture.uvRectBySize( 49, 17, 12, 13 ) );
				break;
			case AUDIO:
				icon.frame( icon.texture.uvRectBySize( 65, 17, 12, 12 ) );
				break;
			case LANGS:
				icon.frame( icon.texture.uvRectBySize( 81, 17, 12, 9 ) );
				break;
			case CONTROLLER:
				icon.frame( icon.texture.uvRectBySize( 97, 17, 14, 10 ) );
				break;
			case KEYBOARD:
				icon.frame( icon.texture.uvRectBySize( 113, 17, 13, 10 ) );
				break;
			case STATS:
				icon.frame( icon.texture.uvRectBySize( 129, 17, 14, 11 ) );
				break;
			case CHALLENGE_GREY:
				icon.frame( icon.texture.uvRectBySize( 145, 17, 14, 10 ) );
				break;
			case SCROLL_GREY:
				icon.frame( icon.texture.uvRectBySize( 161, 17, 13, 12 ) );
				break;
			case SEED:
				icon.frame( icon.texture.uvRectBySize( 177, 16, 13, 8 ) );
				break;
			case LEFTARROW:
				icon.frame( icon.texture.uvRectBySize( 193, 17, 12, 7 ) );
				break;
			case RIGHTARROW:
				icon.frame( icon.texture.uvRectBySize( 209, 17, 12, 7 ) );
				break;
			case CALENDAR:
				icon.frame( icon.texture.uvRectBySize( 225, 17, 13, 10 ) );
				break;
			case CHEVRON:
				icon.frame( icon.texture.uvRectBySize( 241, 17, 11, 8 ) );
				break;
			case SHUFFLE:
				icon.frame(icon.texture.uvRectBySize( 241, 33, 13, 10 ) );
				break;

			case TARGET:
				icon.frame( icon.texture.uvRectBySize( 1, 33, 14, 14 ) );
				break;
			case INFO:
				icon.frame( icon.texture.uvRectBySize( 17, 33, 12, 12 ) );
				break;
			case WARNING:
				icon.frame( icon.texture.uvRectBySize( 33, 33, 12, 12 ) );
				break;
			case UNCHECKED:
				icon.frame( icon.texture.uvRectBySize( 48, 32, 12, 12 ) );
				break;
			case CHECKED:
				icon.frame( icon.texture.uvRectBySize( 64, 32, 12, 12 ) );
				break;
			case CLOSE:
				icon.frame( icon.texture.uvRectBySize( 80, 32, 11, 11 ) );
				break;
			case PLUS:
				icon.frame( icon.texture.uvRectBySize( 96, 32, 11, 11 ) );
				break;
			case REPEAT:
				icon.frame( icon.texture.uvRectBySize( 112, 32, 11, 11 ) );
				break;
			case ARROW:
				icon.frame( icon.texture.uvRectBySize( 128, 32, 11, 11 ) );
				break;
			case CHALLENGE_COLOR:
				icon.frame( icon.texture.uvRectBySize( 145, 33, 13, 10 ) );
				break;
			case SCROLL_COLOR:
				icon.frame( icon.texture.uvRectBySize( 160, 33, 13, 12 ) );
				break;
			case COPY:
				icon.frame( icon.texture.uvRectBySize( 177, 33, 11, 11 ) );
				break;
			case PASTE:
				icon.frame( icon.texture.uvRectBySize( 193, 33, 11, 11 ) );
				break;

			case BACKPACK_LRG:
				icon.frame( icon.texture.uvRectBySize( 1, 49, 14, 14 ) );
				break;
			case TALENT:
				icon.frame( icon.texture.uvRectBySize( 17, 49, 11, 11 ) );
				break;
			case MAGNIFY:
				icon.frame( icon.texture.uvRectBySize( 33, 49, 12, 12 ) );
				break;
			case SNAKE:
				icon.frame( icon.texture.uvRectBySize( 49, 49, 7, 11 ) );
				break;
			case BUFFS:
				icon.frame( icon.texture.uvRectBySize( 65, 49, 14, 13 ) );
				break;
			case CATALOG:
				icon.frame( icon.texture.uvRectBySize( 81, 49, 11, 14 ) );
				break;
			case ALCHEMY:
				icon.frame( icon.texture.uvRectBySize( 97, 49, 14, 14 ) );
				break;
			case GRASS:
				icon.frame( icon.texture.uvRectBySize( 113, 49, 14, 14 ) );
				break;

			case STAIRS:
				icon.frame( icon.texture.uvRectBySize( 1, 65, 13, 14 ) );
				break;
			case STAIRS_CHASM:
				icon.frame( icon.texture.uvRectBySize( 17, 65, 13, 14 ) );
				break;
			case STAIRS_WATER:
				icon.frame( icon.texture.uvRectBySize( 33, 65, 13, 14 ) );
				break;
			case STAIRS_GRASS:
				icon.frame( icon.texture.uvRectBySize( 49, 65, 13, 14 ) );
				break;
			case STAIRS_DARK:
				icon.frame( icon.texture.uvRectBySize( 65, 65, 13, 14 ) );
				break;
			case STAIRS_LARGE:
				icon.frame( icon.texture.uvRectBySize( 81, 65, 13, 14 ) );
				break;
			case STAIRS_TRAPS:
				icon.frame( icon.texture.uvRectBySize( 97, 65, 13, 14 ) );
				break;
			case STAIRS_SECRETS:
				icon.frame( icon.texture.uvRectBySize( 113, 65, 13, 14 ) );
				break;
			case WELL_HEALTH:
				icon.frame( icon.texture.uvRectBySize( 129, 65, 14, 14 ) );
				break;
			case WELL_AWARENESS:
				icon.frame( icon.texture.uvRectBySize( 145, 65, 14, 14 ) );
				break;
			case SACRIFICE_ALTAR:
				icon.frame( icon.texture.uvRectBySize( 161, 65, 14, 14 ) );
				break;
			case DISTANT_WELL:
				icon.frame( icon.texture.uvRectBySize( 177, 65, 14, 14 ) );
				break;

			case SKULL:
				icon.frame( icon.texture.uvRectBySize( 1, 81, 6, 6 ) );
				break;
			case BUSY:
				icon.frame( icon.texture.uvRectBySize( 8, 80, 8, 8 ) );
				break;
			case COMPASS:
				icon.frame( icon.texture.uvRectBySize( 0, 88, 7, 5 ) );
				break;
			case SLEEP:
				icon.frame( icon.texture.uvRectBySize( 7, 88, 9, 8 ) );
				break;
			case ALERT:
				icon.frame( icon.texture.uvRectBySize( 16, 80, 8, 8 ) );
				break;
			case LOST:
				icon.frame( icon.texture.uvRectBySize( 24, 80, 8, 8 ) );
				break;
			case INVESTIGATE:
				icon.frame( icon.texture.uvRectBySize( 16, 88, 8, 8 ) );
				break;
			case DEPTH:
				icon.frame( icon.texture.uvRectBySize( 32 + runTypeOfsX() + 1, 80 + runTypeOfsY() + 1, 4, 5 ) );
				break;
			case DEPTH_CHASM:
				icon.frame( icon.texture.uvRectBySize( 40 + runTypeOfsX() + 1, 80 + runTypeOfsY() + 1, 5, 5 ) );
				break;
			case DEPTH_WATER:
				icon.frame( icon.texture.uvRectBySize( 48 + runTypeOfsX() + 1, 80 + runTypeOfsY() + 1, 5, 5 ) );
				break;
			case DEPTH_GRASS:
				icon.frame( icon.texture.uvRectBySize( 56 + runTypeOfsX() + 1, 80 + runTypeOfsY() + 1, 5, 5 ) );
				break;
			case DEPTH_DARK:
				icon.frame( icon.texture.uvRectBySize( 64 + runTypeOfsX() + 1, 80 + runTypeOfsY() + 1, 5, 5 ) );
				break;
			case DEPTH_LARGE:
				icon.frame( icon.texture.uvRectBySize( 72 + runTypeOfsX() + 1, 80 + runTypeOfsY() + 1, 5, 5 ) );
				break;
			case DEPTH_TRAPS:
				icon.frame( icon.texture.uvRectBySize( 80 + runTypeOfsX() + 1, 80 + runTypeOfsY() + 1, 5, 5 ) );
				break;
			case DEPTH_SECRETS:
				icon.frame( icon.texture.uvRectBySize( 88 + runTypeOfsX() + 1, 80 + runTypeOfsY() + 1, 5, 5 ) );
				break;
			case CHAL_COUNT:
				icon.frame( icon.texture.uvRectBySize( 161, 81, 5, 5 ) );
				break;
			case COIN_SML:
				icon.frame( icon.texture.uvRectBySize( 169, 81, 5, 5 ) );
				break;
			case ENERGY_SML:
				icon.frame( icon.texture.uvRectBySize( 169, 89, 6, 5 ) );
				break;
			case BACKPACK:
				icon.frame( icon.texture.uvRectBySize( 176, 80, 10, 10 ) );
				break;
			case SCROLL_HOLDER:
				icon.frame( icon.texture.uvRectBySize( 186, 80, 10, 10 ) );
				break;
			case SEED_POUCH:
				icon.frame( icon.texture.uvRectBySize( 196, 80, 10, 10 ) );
				break;
			case WAND_HOLSTER:
				icon.frame( icon.texture.uvRectBySize( 206, 80, 10, 10 ) );
				break;
			case POTION_BANDOLIER:
				icon.frame( icon.texture.uvRectBySize( 216, 80, 10, 10 ) );
				break;
		
			case LIBGDX:
				icon.frame( icon.texture.uvRectBySize( 0, 96, 16, 13 ) );
				break;
			case ALEKS:
				icon.frame( icon.texture.uvRectBySize( 17, 97, 14, 11 ) );
				break;
			case WATA:
				icon.frame( icon.texture.uvRectBySize( 1, 113, 15, 10 ) );
				break;
			case PUMPKINVOLT:
				icon.frame( icon.texture.uvRectBySize( 18, 113, 12, 13 ) );
				break;

			//large icons are scaled down to match game's size
			case CELESTI:
				icon.frame( icon.texture.uvRectBySize( 32, 96, 32, 32 ) );
				icon.scale.set(PixelScene.align(0.49f));
				break;
			case LUMINE:
				icon.frame( icon.texture.uvRectBySize( 64, 96, 32, 32 ) );
				icon.scale.set(PixelScene.align(0.49f));
				break;
			case ARCNOR:
				icon.frame( icon.texture.uvRectBySize( 96, 96, 32, 32 ) );
				icon.scale.set(PixelScene.align(0.49f));
				break;
			case PURIGRO:
				icon.frame( icon.texture.uvRectBySize( 128, 96, 32, 32 ) );
				icon.scale.set(PixelScene.align(0.49f));
				break;
			case CUBE_CODE:
				icon.frame( icon.texture.uvRectBySize( 160, 96, 27, 30 ) );
				icon.scale.set(PixelScene.align(0.49f));
				break;
			case ALASTAIR:
				icon.frame( icon.texture.uvRectBySize( 192, 96, 32, 32 ) );
				icon.scale.set(PixelScene.align(0.49f));
				break;

			case 上楼:
				icon.frame( icon.texture.uvRectBySize( 16, 128, 14, 15 ) );
				break;
			case 下楼:
				icon.frame( icon.texture.uvRectBySize( 0, 128, 16, 16 ) );
				break;

		}
		return icon;
	}

	private static int runTypeOfsX(){
		return Dungeon.daily ? 64 : 0;
	}

	private static int runTypeOfsY(){
		if ((Dungeon.daily && Dungeon.dailyReplay)
				|| (!Dungeon.daily && !Dungeon.customSeedText.isEmpty())){
			return 8;
		} else {
			return 0;
		}
	}
	
	public static Image get( HeroClass cl ) {
		switch (cl) {
			case WARRIOR:
				return new ItemSprite(ItemSpriteSheet.SEAL);
			case MAGE:
				//mage's staff normally has 2 pixels extra at the top for particle effects, we chop that off here
				Image result = new ItemSprite(ItemSpriteSheet.MAGES_STAFF);
				RectF frame = result.frame();
				frame.top += frame.height()/8f;
				result.frame(frame);
				return result;
			case ROGUE:
				return new ItemSprite(ItemSpriteSheet.ARTIFACT_CLOAK);
			case HUNTRESS:
				return new ItemSprite(ItemSpriteSheet.SPIRIT_BOW);
			case DUELIST:
				return new ItemSprite(ItemSpriteSheet.RAPIER);
			case CLERIC:
				return new ItemSprite(ItemSpriteSheet.ARTIFACT_TOME);
			default:
				return null;
		}
	}

	public static Image get(Level.Feeling feeling){
		switch (feeling){
			case NONE: default:
				return get(DEPTH);
			case CHASM:
				return get(DEPTH_CHASM);
			case WATER:
				return get(DEPTH_WATER);
			case GRASS:
				return get(DEPTH_GRASS);
			case DARK:
				return get(DEPTH_DARK);
			case LARGE:
				return get(DEPTH_LARGE);
			case TRAPS:
				return get(DEPTH_TRAPS);
			case SECRETS:
				return get(DEPTH_SECRETS);
		}
	}

	public static Image getLarge(Level.Feeling feeling){
		switch (feeling){
			case NONE: default:
				return get(STAIRS);
			case CHASM:
				return get(STAIRS_CHASM);
			case WATER:
				return get(STAIRS_WATER);
			case GRASS:
				return get(STAIRS_GRASS);
			case DARK:
				return get(STAIRS_DARK);
			case LARGE:
				return get(STAIRS_LARGE);
			case TRAPS:
				return get(STAIRS_TRAPS);
			case SECRETS:
				return get(STAIRS_SECRETS);
		}
	}
}
