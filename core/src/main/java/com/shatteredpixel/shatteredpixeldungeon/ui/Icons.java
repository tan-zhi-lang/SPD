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
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.watabou.noosa.Image;

public enum Icons {

    //slightly larger title screen icons, spacing for 17x16
    下楼,
    书架,
    木墙,
    GOLD,
    RANKINGS,
    BADGES,
    NEWS,
    CHANGES,
    PREFS,
    EVAN图标,
    JOURNAL,
    海克斯,
    下载,
    QQ,
    邮件,
    存档,

    //grey icons, mainly used for buttons, spacing for 16x16
    退出,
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
    好的,
    坏的,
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
    命中,
    BUFFS,
    真好的,
    真坏的,
    勋章,
    CATALOG,
    ALCHEMY,
    GRASS,
    锁门,
    深渊,
    泉,
    SACRIFICE_ALTAR,
    DISTANT_WELL,

    上楼,
    STAIRS_CHASM,
    STAIRS_WATER,
    STAIRS_GRASS,
    STAIRS_DARK,
    STAIRS_LARGE,
    STAIRS_TRAPS,
    STAIRS_SECRETS,
    WELL_HEALTH,
    玄武之泉,
    WELL_AWARENESS,
    大力之泉,
    跃动之泉,
    智慧之泉,
    天赋之泉,
    幸运之泉,

    //smaller icons, variable spacing
    SKULL,
    BUSY,
    COMPASS,
    SLEEP,
    ALERT,
    LOST,
    INVESTIGATE,
    睡眠,
    感叹,
    问号,
    调查,
    无语,
    扣6,
    微笑,
    愤怒,
    爱心,
    礼物,
    滑稽,
    歪嘴,
    吃瓜,
    哭泣,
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
    POTION_BANDOLIER,宝物袋,

    //icons that appear in the about screen, variable spacing
    LIBGDX,
    ALEKS,
    WATA,
    PUMPKINVOLT,
    CELESTI,
    KRISTJAN,
    LUMINE,
    CUBE_CODE,
    PURIGRO,
    ARCNOR,
    ALASTAIR,

    高玩禁止关,
    高玩禁止开,
    简易轻松关,
    简易轻松开,
    系统挂来关,
    系统挂来开,
    更改玩法关,
    更改玩法开,
    ;

    public Image get() {
        return get(this);
    }

    public static Image get(Icons type) {
        Image icon = new 描边图标(Assets.Interfaces.ICONS);
        switch (type) {

            case 下楼:
                icon.frame(icon.texture.uvRectBySize(0, 0, 16, 16));
                break;
            case 书架:
                icon.frame(icon.texture.uvRectBySize(16, 0, 16, 16));
                break;
            case 木墙:
                icon.frame(icon.texture.uvRectBySize(32, 0, 16, 16));
                break;
            case GOLD:
                icon.frame(icon.texture.uvRectBySize(48, 0, 14, 12));
                break;
            case RANKINGS:
                icon.frame(icon.texture.uvRectBySize(64, 0, 15, 15));
                break;
            case BADGES:
                icon.frame(icon.texture.uvRectBySize(80, 0, 15, 15));
                break;
            case NEWS:
                icon.frame(icon.texture.uvRectBySize(96, 0, 15, 15));
                break;
            case CHANGES:
                icon.frame(icon.texture.uvRectBySize(112, 0, 14, 14));
                break;
            case PREFS:
                icon.frame(icon.texture.uvRectBySize(128, 0, 13, 13));
                break;
            case EVAN图标:
                icon.frame(icon.texture.uvRectBySize(144, 0, 15, 15));
                break;
            case JOURNAL:
                icon.frame(icon.texture.uvRectBySize(160, 0, 15, 14));
                break;
            case 海克斯:
                icon.frame(icon.texture.uvRectBySize(176, 0, 13, 13));
                break;
            case 下载:
                icon.frame(icon.texture.uvRectBySize(192, 0, 8, 10));
                break;
            case QQ:
                icon.frame(icon.texture.uvRectBySize(208, 0, 16, 16));
                break;
            case 邮件:
                icon.frame(icon.texture.uvRectBySize(224, 0, 14, 11));
                break;
            case 存档:
                icon.frame(icon.texture.uvRectBySize(240, 0, 15, 15));
                break;

            case 退出:
                icon.frame(icon.texture.uvRectBySize(0, 16, 15, 15));
                break;
            case DISPLAY:
                if (!PixelScene.横屏()) {
                    return get(DISPLAY_PORT);
                } else {
                    return get(DISPLAY_LAND);
                }
            case DISPLAY_PORT:
                icon.frame(icon.texture.uvRectBySize(16, 16, 11, 15));
                break;
            case DISPLAY_LAND:
                icon.frame(icon.texture.uvRectBySize(32, 16, 15, 11));
                break;
            case DATA:
                icon.frame(icon.texture.uvRectBySize(48, 16, 13, 14));
                break;
            case AUDIO:
                icon.frame(icon.texture.uvRectBySize(64, 16, 13, 13));
                break;
            case LANGS:
                icon.frame(icon.texture.uvRectBySize(80, 16, 13, 10));
                break;
            case CONTROLLER:
                icon.frame(icon.texture.uvRectBySize(96, 16, 15, 11));
                break;
            case KEYBOARD:
                icon.frame(icon.texture.uvRectBySize(112, 16, 14, 11));
                break;
            case STATS:
                icon.frame(icon.texture.uvRectBySize(128, 16, 15, 12));
                break;
            case CHALLENGE_GREY:
                icon.frame(icon.texture.uvRectBySize(144, 16, 16, 16));
                break;
            case SCROLL_GREY:
                icon.frame(icon.texture.uvRectBySize(160, 16, 14, 13));
                break;
            case SEED:
                icon.frame(icon.texture.uvRectBySize(176, 16, 14, 9));
                break;
            case LEFTARROW:
                icon.frame(icon.texture.uvRectBySize(192, 16, 13, 8));
                break;
            case RIGHTARROW:
                icon.frame(icon.texture.uvRectBySize(208, 16, 13, 8));
                break;


            case CALENDAR:
                icon.frame(icon.texture.uvRectBySize(224, 16, 12, 12));
                break;
            case CHEVRON:
                icon.frame(icon.texture.uvRectBySize(240, 16, 13, 10));
                break;


            case TARGET:
                icon.frame(icon.texture.uvRectBySize(0, 32, 13, 13));
                break;
            case INFO:
                icon.frame(icon.texture.uvRectBySize(16, 32, 12, 12));
                break;
            case WARNING:
                icon.frame(icon.texture.uvRectBySize(32, 32, 10, 10));
                break;
            case UNCHECKED:
                icon.frame(icon.texture.uvRectBySize(48, 32, 12, 12));
                break;
            case CHECKED:
                icon.frame(icon.texture.uvRectBySize(64, 32, 12, 12));
                break;
            case CLOSE:
                icon.frame(icon.texture.uvRectBySize(80, 32, 11, 11));
                break;
            case PLUS:
                icon.frame(icon.texture.uvRectBySize(96, 32, 11, 11));
                break;
            case REPEAT:
                icon.frame(icon.texture.uvRectBySize(112, 32, 11, 11));
                break;
            case ARROW:
                icon.frame(icon.texture.uvRectBySize(128, 32, 10, 10));
                break;
            case CHALLENGE_COLOR:
                icon.frame(icon.texture.uvRectBySize(144, 32, 16, 16));
                break;
            case SCROLL_COLOR:
                icon.frame(icon.texture.uvRectBySize(160, 32, 14, 13));
                break;
            case COPY:
                icon.frame(icon.texture.uvRectBySize(176, 32, 12, 12));
                break;
            case PASTE:
                icon.frame(icon.texture.uvRectBySize(192, 32, 12, 12));
                break;
            case 好的:
                icon.frame(icon.texture.uvRectBySize( 208, 32, 8, 10 ) );
                break;
            case 坏的:
                icon.frame(icon.texture.uvRectBySize( 224, 32, 8, 10 ) );
                break;
            case SHUFFLE:
                icon.frame(icon.texture.uvRectBySize( 240, 32, 14, 11 ) );
                break;


            case BACKPACK_LRG:
                icon.frame(icon.texture.uvRectBySize(0, 48, 15, 15));
                break;
            case TALENT:
                icon.frame(icon.texture.uvRectBySize(16, 48, 12, 12));
                break;
            case MAGNIFY:
                icon.frame(icon.texture.uvRectBySize(32, 48, 13, 13));
                break;
            case 命中:
                icon.frame(icon.texture.uvRectBySize(48, 48, 16, 16));
                break;
            case BUFFS:
                icon.frame(icon.texture.uvRectBySize(64, 48, 15, 14));
                break;
            case 真好的:
                icon.frame(icon.texture.uvRectBySize(80, 48, 15, 14));
                break;
            case 真坏的:
                icon.frame(icon.texture.uvRectBySize(96, 48, 15, 14));
                break;
            case 勋章:
                icon.frame(icon.texture.uvRectBySize(112, 48, 16, 15));
                break;
            case CATALOG:
                icon.frame(icon.texture.uvRectBySize(128, 48, 12, 15));
                break;
            case ALCHEMY:
                icon.frame(icon.texture.uvRectBySize(144, 48, 15, 15));
                break;
            case GRASS:
                icon.frame(icon.texture.uvRectBySize(160, 48, 15, 15));
                break;
            case 锁门:
                icon.frame(icon.texture.uvRectBySize(176, 48, 16, 16));
                break;
            case 深渊:
                icon.frame(icon.texture.uvRectBySize(192, 48, 16, 16));
                break;
            case 泉:
                icon.frame(icon.texture.uvRectBySize(208, 48, 15, 15));
                break;
            case SACRIFICE_ALTAR:
                icon.frame(icon.texture.uvRectBySize(224, 48, 15, 15));
                break;
            case DISTANT_WELL:
                icon.frame(icon.texture.uvRectBySize(240, 48, 15, 15));
                break;

            case 上楼:
                icon.frame(icon.texture.uvRectBySize(0, 64, 14, 15));
                break;
            case STAIRS_CHASM:
                icon.frame(icon.texture.uvRectBySize(16, 64, 14, 15));
                break;
            case STAIRS_WATER:
                icon.frame(icon.texture.uvRectBySize(32, 64, 14, 15));
                break;
            case STAIRS_GRASS:
                icon.frame(icon.texture.uvRectBySize(48, 64, 14, 15));
                break;
            case STAIRS_DARK:
                icon.frame(icon.texture.uvRectBySize(64, 64, 14, 15));
                break;
            case STAIRS_LARGE:
                icon.frame(icon.texture.uvRectBySize(80, 64, 14, 15));
                break;
            case STAIRS_TRAPS:
                icon.frame(icon.texture.uvRectBySize(96, 64, 14, 15));
                break;
            case STAIRS_SECRETS:
                icon.frame(icon.texture.uvRectBySize(112, 64, 14, 15));
                break;
            case WELL_HEALTH:
                icon.frame(icon.texture.uvRectBySize(128, 64, 15, 15));
                break;
            case 玄武之泉:
                icon.frame(icon.texture.uvRectBySize(144, 64, 15, 15));
                break;
            case WELL_AWARENESS:
                icon.frame(icon.texture.uvRectBySize(160, 64, 15, 15));
                break;
            case 大力之泉:
                icon.frame(icon.texture.uvRectBySize(176, 64, 15, 15));
                break;
            case 跃动之泉:
                icon.frame(icon.texture.uvRectBySize(192, 64, 15, 15));
                break;
            case 智慧之泉:
                icon.frame(icon.texture.uvRectBySize(208, 64, 15, 15));
                break;
            case 天赋之泉:
                icon.frame(icon.texture.uvRectBySize(224, 64, 15, 15));
                break;
            case 幸运之泉:
                icon.frame(icon.texture.uvRectBySize(240, 64, 15, 15));
                break;



            case SKULL:
                icon.frame(icon.texture.uvRectBySize(0, 80, 8, 8));
                break;
            case BUSY:
                icon.frame(icon.texture.uvRectBySize(8, 80, 8, 8));
                break;
            case COMPASS:
                icon.frame(icon.texture.uvRectBySize(0, 88, 7, 5));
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
                icon.frame(icon.texture.uvRectBySize(32 + runTypeOfsX(), 80 + runTypeOfsY(), 6, 7));
                break;
            case DEPTH_CHASM:
                icon.frame(icon.texture.uvRectBySize(40 + runTypeOfsX(), 80 + runTypeOfsY(), 7, 7));
                break;
            case DEPTH_WATER:
                icon.frame(icon.texture.uvRectBySize(48 + runTypeOfsX(), 80 + runTypeOfsY(), 7, 7));
                break;
            case DEPTH_GRASS:
                icon.frame(icon.texture.uvRectBySize(56 + runTypeOfsX(), 80 + runTypeOfsY(), 7, 7));
                break;
            case DEPTH_DARK:
                icon.frame(icon.texture.uvRectBySize(64 + runTypeOfsX(), 80 + runTypeOfsY(), 7, 7));
                break;
            case DEPTH_LARGE:
                icon.frame(icon.texture.uvRectBySize(72 + runTypeOfsX(), 80 + runTypeOfsY(), 7, 7));
                break;
            case DEPTH_TRAPS:
                icon.frame(icon.texture.uvRectBySize(80 + runTypeOfsX(), 80 + runTypeOfsY(), 7, 7));
                break;
            case DEPTH_SECRETS:
                icon.frame(icon.texture.uvRectBySize(88 + runTypeOfsX(), 80 + runTypeOfsY(), 7, 7));
                break;
            case CHAL_COUNT:
                icon.frame(icon.texture.uvRectBySize(160, 80, 7, 7));
                break;
            case COIN_SML:
                icon.frame(icon.texture.uvRectBySize(168, 80, 7, 7));
                break;
            case ENERGY_SML:
                icon.frame(icon.texture.uvRectBySize(168, 88, 8, 7));
                break;
            case BACKPACK:
                icon.frame(icon.texture.uvRectBySize(176, 80, 10, 10));
                break;
            case SCROLL_HOLDER:
                icon.frame(icon.texture.uvRectBySize(186, 80, 10, 10));
                break;
            case SEED_POUCH:
                icon.frame(icon.texture.uvRectBySize(196, 80, 10, 10));
                break;
            case WAND_HOLSTER:
                icon.frame(icon.texture.uvRectBySize(206, 80, 10, 10));
                break;
            case POTION_BANDOLIER:
                icon.frame(icon.texture.uvRectBySize(216, 80, 10, 10));
                break;
            case 宝物袋:
                icon.frame(icon.texture.uvRectBySize(226, 80, 10, 10));
                break;

            case LIBGDX:
                icon.frame(icon.texture.uvRectBySize(0, 96, 16, 13));
                break;
            case ALEKS:
                icon.frame(icon.texture.uvRectBySize(16, 96, 16, 13));
                break;
            case WATA:
                icon.frame(icon.texture.uvRectBySize(0, 112, 17, 12));
                break;
            case PUMPKINVOLT:
                icon.frame(icon.texture.uvRectBySize(17, 112, 14, 15));
                break;

            //large icons are scaled down to match game's size
            case CELESTI:
                icon.frame(icon.texture.uvRectBySize(32, 96, 32, 32));
                icon.scale.set(PixelScene.align(0.49f));
                break;
            case KRISTJAN:
                icon.frame(icon.texture.uvRectBySize(64, 96, 32, 32));
                icon.scale.set(PixelScene.align(0.49f));
                break;
            case LUMINE:
                icon.frame(icon.texture.uvRectBySize(64, 96, 32, 32));
                icon.scale.set(PixelScene.align(0.49f));
                break;
            case ARCNOR:
                icon.frame(icon.texture.uvRectBySize(96, 96, 32, 32));
                icon.scale.set(PixelScene.align(0.49f));
                break;
            case PURIGRO:
                icon.frame(icon.texture.uvRectBySize(128, 96, 32, 32));
                icon.scale.set(PixelScene.align(0.49f));
                break;
            case CUBE_CODE:
                icon.frame(icon.texture.uvRectBySize(160, 96, 27, 30));
                icon.scale.set(PixelScene.align(0.49f));
                break;
            case ALASTAIR:
                icon.frame(icon.texture.uvRectBySize(192, 96, 32, 32));
                icon.scale.set(PixelScene.align(0.49f));
                break;
            case 高玩禁止关:
                icon.frame(icon.texture.uvRectBySizeXY(0, 8));
                break;
            case 高玩禁止开:
                icon.frame(icon.texture.uvRectBySizeXY(1, 8));
                break;
            case 简易轻松关:
                icon.frame(icon.texture.uvRectBySizeXY(2, 8));
                break;
            case 简易轻松开:
                icon.frame(icon.texture.uvRectBySizeXY(3, 8));
                break;
            case 系统挂来关:
                icon.frame(icon.texture.uvRectBySizeXY(4, 8));
                break;
            case 系统挂来开:
                icon.frame(icon.texture.uvRectBySizeXY(5, 8));
                break;

            case 更改玩法关:
                icon.frame(icon.texture.uvRectBySizeXY(6, 8));
                break;
            case 更改玩法开:
                icon.frame(icon.texture.uvRectBySizeXY(7, 8));
                break;

            case 睡眠:
                icon.frame(icon.texture.uvRectBySizeXY(0, 9));
                break;
            case 感叹:
                icon.frame(icon.texture.uvRectBySizeXY(1, 9));
                break;
            case 问号:
                icon.frame(icon.texture.uvRectBySizeXY(2, 9));
                break;
            case 调查:
                icon.frame(icon.texture.uvRectBySizeXY(3, 9));
                break;
            case 无语:
                icon.frame(icon.texture.uvRectBySizeXY(4, 9));
                break;
            case 扣6:
                icon.frame(icon.texture.uvRectBySizeXY(5, 9));
                break;
            case 微笑:
                icon.frame(icon.texture.uvRectBySizeXY(6, 9));
                break;
            case 愤怒:
                icon.frame(icon.texture.uvRectBySizeXY(7, 9));
                break;
            case 爱心:
                icon.frame(icon.texture.uvRectBySizeXY(8, 9));
                break;
            case 礼物:
                icon.frame(icon.texture.uvRectBySizeXY(9, 9));
                break;
            case 滑稽:
                icon.frame(icon.texture.uvRectBySizeXY(10, 9));
                break;
            case 歪嘴:
                icon.frame(icon.texture.uvRectBySizeXY(11, 9));
                break;
            case 吃瓜:
                icon.frame(icon.texture.uvRectBySizeXY(12, 9));
                break;
            case 哭泣:
                icon.frame(icon.texture.uvRectBySizeXY(13, 9));
                break;
        }
        return icon;
    }

    private static int runTypeOfsX() {
        return Dungeon.daily ? 64 : 0;
    }

    private static int runTypeOfsY() {
        if ((Dungeon.daily && Dungeon.dailyReplay)
                || (!Dungeon.daily && !Dungeon.customSeedText.isEmpty())) {
            return 8;
        } else {
            return 0;
        }
    }

    public static Image get(Level.Feeling feeling) {
        switch (feeling) {
            case NONE:
            default:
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

    public static Image getLarge(Level.Feeling feeling) {
        switch (feeling) {
            case NONE:
            default:
                return get(上楼);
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
