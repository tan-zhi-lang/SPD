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

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.watabou.noosa.TextureFilm;

public class ItemSpriteSheet {

    public static final int SIZE = 16;
    private static final int TX_WIDTH = 512;
    private static final int TX_HEIGHT = 512;

    private static final int WIDTH = TX_WIDTH / SIZE;

    public static TextureFilm film = new TextureFilm( TX_WIDTH, TX_HEIGHT, SIZE, SIZE );

    private static int xy(int x, int y) {
        return x + WIDTH * y;
    }

    private static void assignItemRect(int item) {
        assignItemRect(item,16,16);
    }

    private static void assignItemRect(int item, int wh) {
        assignItemRect(item,wh,wh);
    }

    private static void assignItemRect(int item, int width, int height) {
        int x = (item % WIDTH) * SIZE;
        int y = (item / WIDTH) * SIZE;
        film.add(item, x, y, x + width, y + height);
    }

    //region 预备和物品堆
    private static final int PLACEHOLDERS = xy(0, 0);   //18 slots
    //SOMETHING is the default item sprite at position 0. May show up ingame if there are bugs.
    public static final int ITEM=PLACEHOLDERS+0;
    public static final int WEAPON_HOLDER = PLACEHOLDERS + 1;
    public static final int ARMOR_HOLDER = PLACEHOLDERS + 2;
    public static final int MISSILE_HOLDER = PLACEHOLDERS + 3;
    public static final int WAND_HOLDER = PLACEHOLDERS + 4;
    public static final int RING_HOLDER = PLACEHOLDERS + 5;
    public static final int ARTIFACT_HOLDER = PLACEHOLDERS + 6;
    public static final int TRINKET_HOLDER = PLACEHOLDERS + 7;
    public static final int FOOD_HOLDER = PLACEHOLDERS + 8;
    public static final int BOMB_HOLDER = PLACEHOLDERS + 9;
    public static final int POTION_HOLDER = PLACEHOLDERS + 10;
    public static final int SEED_HOLDER = PLACEHOLDERS + 11;
    public static final int SCROLL_HOLDER = PLACEHOLDERS + 12;
    public static final int STONE_HOLDER = PLACEHOLDERS + 13;
    public static final int ELIXIR_HOLDER = PLACEHOLDERS + 14;
    public static final int SPELL_HOLDER = PLACEHOLDERS + 15;
    public static final int MOB_HOLDER = PLACEHOLDERS + 16;
    public static final int DOCUMENT_HOLDER = PLACEHOLDERS + 17;
    public static final int 感叹 = PLACEHOLDERS + 18;
    public static final int 手套 = PLACEHOLDERS + 19;
    public static final int 手套2 = PLACEHOLDERS + 20;
    public static final int WEAPON_HOLDER2 = PLACEHOLDERS + 21;
    public static final int NULL = PLACEHOLDERS + 22;

    static {
        assignItemRect(ITEM, 8, 13);
        assignItemRect(WEAPON_HOLDER, 14);
        assignItemRect(ARMOR_HOLDER, 14, 12);
        assignItemRect(MISSILE_HOLDER, 15, 15);
        assignItemRect(WAND_HOLDER, 14);
        assignItemRect(RING_HOLDER, 8, 9);
        assignItemRect(ARTIFACT_HOLDER, 15, 15);
        assignItemRect(TRINKET_HOLDER, 11);
        assignItemRect(FOOD_HOLDER, 15, 11);
        assignItemRect(BOMB_HOLDER, 10, 13);
        assignItemRect(POTION_HOLDER, 12, 14);
        assignItemRect(SEED_HOLDER, 10);
        assignItemRect(SCROLL_HOLDER, 15, 14);
        assignItemRect(STONE_HOLDER, 12, 10);
        assignItemRect(ELIXIR_HOLDER, 12, 14);
        assignItemRect(SPELL_HOLDER, 8,16);
        assignItemRect(MOB_HOLDER, 15, 14);
        assignItemRect(DOCUMENT_HOLDER, 10, 11);
        assignItemRect(感叹, 6, 13);
        assignItemRect(手套, 12, 16);
        assignItemRect(手套2, 12, 16);
        assignItemRect(WEAPON_HOLDER2, 14);
        assignItemRect(NULL, 16);
    }

    //===== 4.0.3 图标常量 =====
    private static final int MISSILE_WEP = xy(1, 10);
    private static final int SPELLS = xy(1, 27);
    public static final int SPIRIT_BOW = MISSILE_WEP+0;
    public static final int SUMMON_ELE_FIRE = SPELLS+11;
    public static final int SUMMON_ELE_FROST = SPELLS+12;
    public static final int SUMMON_ELE_SHOCK = SPELLS+13;
    public static final int SUMMON_ELE_CHAOS = SPELLS+14;

    private static final int UNCOLLECTIBLE = xy(0, 1);   //14 slots
    public static final int GOLD = UNCOLLECTIBLE + 0;
    public static final int ENERGY = UNCOLLECTIBLE + 1;

    public static final int DEWDROP = UNCOLLECTIBLE + 2;
    public static final int SANDBAG = UNCOLLECTIBLE + 3;
    public static final int TENGU_BOMB = UNCOLLECTIBLE + 4;
    public static final int TENGU_SHOCKER = UNCOLLECTIBLE + 5;
    public static final int GEO_BOULDER = UNCOLLECTIBLE + 6;
    public static final int SPIRIT_ARROW = UNCOLLECTIBLE+6;

    public static final int 箭矢 = UNCOLLECTIBLE + 7;
    public static final int 绿色箭矢=UNCOLLECTIBLE+8;
    public static final int 蓝色箭矢=UNCOLLECTIBLE+9;
    public static final int 橙色箭矢=UNCOLLECTIBLE+10;

    public static final int 紫色箭矢=UNCOLLECTIBLE+11;
    public static final int 白色箭矢=UNCOLLECTIBLE+12;

    public static final int 符箓 = UNCOLLECTIBLE + 13;

    public static final int 口径2子弹=UNCOLLECTIBLE+14;
    public static final int 口径9子弹=UNCOLLECTIBLE+15;
    public static final int 口径45子弹=UNCOLLECTIBLE+16;

    public static final int 炮弹=UNCOLLECTIBLE+19;

    public static final int 魄罗 = UNCOLLECTIBLE + 20;
    public static final int 拳击手套 = UNCOLLECTIBLE + 21;
    public static final int 真吸血刀 = UNCOLLECTIBLE + 22;
    public static final int 彩虹猫 = UNCOLLECTIBLE + 23;
    public static final int 小吞噬怪 = UNCOLLECTIBLE + 24;
    public static final int 岩祖拳头 = UNCOLLECTIBLE + 25;
    public static final int 杰克南瓜 = UNCOLLECTIBLE + 26;
    public static final int 石子 = UNCOLLECTIBLE + 27;
    public static final int 秘银弹 = UNCOLLECTIBLE + 28;
    public static final int 暗金弹 = UNCOLLECTIBLE + 29;

    static {
        assignItemRect(GOLD, 13, 11);
        assignItemRect(ENERGY, 14);

        assignItemRect(DEWDROP, 8, 7);
        assignItemRect(SANDBAG, 8, 8);

        assignItemRect(TENGU_BOMB, 8, 8);
        assignItemRect(TENGU_SHOCKER, 8, 8);
        assignItemRect(GEO_BOULDER, 16,14);

        assignItemRect(箭矢, 13);
        assignItemRect(绿色箭矢,13);
        assignItemRect(蓝色箭矢,13);
        assignItemRect(橙色箭矢,13);
        assignItemRect(紫色箭矢,13);
        assignItemRect(白色箭矢,13);

        assignItemRect(符箓, 9, 14);

        assignItemRect(口径2子弹,14,3);
        assignItemRect(口径9子弹,14,6);
        assignItemRect(口径45子弹,15,6);

        assignItemRect(炮弹,10,6);

        assignItemRect(魄罗, 7, 7);
        assignItemRect(拳击手套, 10, 8);
        assignItemRect(真吸血刀, 5, 13);
        assignItemRect(彩虹猫, 10);
        assignItemRect(小吞噬怪, 6, 5);
        assignItemRect(岩祖拳头, 5, 14);
        assignItemRect(杰克南瓜, 11);

        assignItemRect(石子, 6, 6);
        assignItemRect(秘银弹, 6, 6);
        assignItemRect(暗金弹, 6, 6);
    }
    //endregion

    //region 物品
    private static final int CONTAINERS = xy(0, 2);   //16 slots
    public static final int BONES = CONTAINERS + 0;
    public static final int REMAINS = CONTAINERS + 1;
    public static final int TOMB = CONTAINERS + 2;
    public static final int GRAVE = CONTAINERS + 3;
    public static final int CHEST = CONTAINERS + 4;
    public static final int LOCKED_CHEST = CONTAINERS + 5;
    public static final int CRYSTAL_CHEST = CONTAINERS + 6;
    public static final int EBONY_CHEST = CONTAINERS + 7;

    static {
        assignItemRect(BONES, 12, 9);
        assignItemRect(REMAINS, 12, 9);
        assignItemRect(TOMB, 14);
        assignItemRect(GRAVE, 14);
        assignItemRect(CHEST, 14, 12);
        assignItemRect(LOCKED_CHEST, 14, 12);
        assignItemRect(CRYSTAL_CHEST, 14, 12);
        assignItemRect(EBONY_CHEST, 14, 12);
    }

    private static final int MISC_CONSUMABLE = xy(0, 3);   //32 slots
    public static final int ANKH = MISC_CONSUMABLE + 0;
    public static final int STYLUS = MISC_CONSUMABLE + 1;
    public static final int BrokenSeal=MISC_CONSUMABLE+2;
    public static final int TORCH = MISC_CONSUMABLE + 3;
    public static final int BEACON = MISC_CONSUMABLE + 4;
    public static final int HONEYPOT = MISC_CONSUMABLE + 5;
    public static final int SHATTPOT = MISC_CONSUMABLE + 6;
    public static final int IRON_KEY = MISC_CONSUMABLE + 7;
    public static final int GOLDEN_KEY = MISC_CONSUMABLE + 8;
    public static final int CRYSTAL_KEY = MISC_CONSUMABLE + 9;
    public static final int SkeletonKey=MISC_CONSUMABLE+10;
    public static final int MASK = MISC_CONSUMABLE + 11;
    public static final int CROWN = MISC_CONSUMABLE + 12;
    public static final int AMULET = MISC_CONSUMABLE + 13;
    public static final int MASTERY = MISC_CONSUMABLE + 14;
    public static final int 护甲修理工具包=MISC_CONSUMABLE+15;
    public static final int 生命水晶 = MISC_CONSUMABLE + 16;
    public static final int 生命果 = MISC_CONSUMABLE + 17;
    public static final int 坠牢之星 = MISC_CONSUMABLE + 18;
    public static final int 魔力水晶 = MISC_CONSUMABLE + 19;
    public static final int 活力水晶 = MISC_CONSUMABLE + 20;
    public static final int 神盾果 = MISC_CONSUMABLE + 21;
    public static final int 奥术水晶 = MISC_CONSUMABLE + 22;
    public static final int 圣诞礼物 = MISC_CONSUMABLE + 23;
    public static final int 海克斯宝典 = MISC_CONSUMABLE + 24;
    public static final int 自残绳 = MISC_CONSUMABLE + 25;
    public static final int 技能书 = MISC_CONSUMABLE + 26;
    public static final int 星之果实 = MISC_CONSUMABLE + 27;


    static {
        assignItemRect(ANKH, 8, 14);
        assignItemRect(STYLUS, 10, 11);

        assignItemRect(BrokenSeal, 11);
        assignItemRect(TORCH, 10, 13);
        assignItemRect(BEACON, 14, 13);

        assignItemRect(HONEYPOT, 12, 10);
        assignItemRect(SHATTPOT, 12, 10);
        assignItemRect(IRON_KEY, 6, 12);
        assignItemRect(GOLDEN_KEY, 6, 12);
        assignItemRect(CRYSTAL_KEY, 6, 12);
        assignItemRect(SkeletonKey, 6, 12);
        assignItemRect(MASK, 9, 7);
        assignItemRect(CROWN, 11, 5);
        assignItemRect(AMULET, 14);
        assignItemRect(MASTERY, 11, 14);
        assignItemRect(护甲修理工具包, 14, 13);
        assignItemRect(生命水晶, 14);
        assignItemRect(生命果, 12, 11);
        assignItemRect(坠牢之星, 9, 10);
        assignItemRect(魔力水晶, 9, 10);

        assignItemRect(活力水晶, 13, 11);
        assignItemRect(奥术水晶, 11, 14);
        assignItemRect(神盾果, 11, 13);

        assignItemRect(圣诞礼物, 7, 9);
        assignItemRect(海克斯宝典, 11, 14);
        assignItemRect(自残绳, 12, 14);
        assignItemRect(技能书, 11, 14);
        assignItemRect(星之果实, 12, 14);
    }
    //endregion

    //region 炸弹遗物
    public static final int TRINKET_CATA = xy(0, 4);
    public static final int GUIDE_PAGE = TRINKET_CATA + 1;
    public static final int ALCH_PAGE = TRINKET_CATA + 2;
    public static final int SEWER_PAGE = TRINKET_CATA + 3;
    public static final int PRISON_PAGE = TRINKET_CATA + 4;
    public static final int CAVES_PAGE = TRINKET_CATA + 5;
    public static final int CITY_PAGE = TRINKET_CATA + 6;
    public static final int HALLS_PAGE = TRINKET_CATA + 7;
    public static final int JANE_PAGE = TRINKET_CATA + 8;

    static {
        assignItemRect(TRINKET_CATA, 10, 9);

        assignItemRect(GUIDE_PAGE, 8, 9);
        assignItemRect(ALCH_PAGE, 8, 9);
        assignItemRect(SEWER_PAGE, 8, 9);
        assignItemRect(PRISON_PAGE, 8, 9);
        assignItemRect(CAVES_PAGE, 8, 9);
        assignItemRect(CITY_PAGE, 8, 9);
        assignItemRect(HALLS_PAGE, 8, 9);
        assignItemRect(JANE_PAGE, 8, 9);
    }

    private static final int BOMBS = xy(9, 4);   //16 slots
    public static final int BOMB = BOMBS + 0;
    public static final int DBL_BOMB = BOMBS + 1;
    public static final int FIRE_BOMB = BOMBS + 2;
    public static final int FROST_BOMB = BOMBS + 3;
    public static final int REGROWTH_BOMB = BOMBS + 4;
    public static final int SMOKE_BOMB = BOMBS + 5;
    public static final int FLASHBANG = BOMBS + 6;
    public static final int 财富炸弹=BOMBS+7;
    public static final int WOOLY_BOMB = BOMBS + 8;
    public static final int NOISEMAKER = BOMBS + 9;
    public static final int ARCANE_BOMB = BOMBS + 10;
    public static final int SHRAPNEL_BOMB = BOMBS + 11;
    public static final int HolyBomb=BOMBS+12;

    static {
        assignItemRect(BOMB, 8, 11);
        assignItemRect(DBL_BOMB, 12, 11);
        assignItemRect(FIRE_BOMB, 11, 10);
        assignItemRect(FROST_BOMB, 11, 10);
        assignItemRect(REGROWTH_BOMB, 11, 10);
        assignItemRect(SMOKE_BOMB, 11, 10);
        assignItemRect(FLASHBANG, 8, 11);
        assignItemRect(财富炸弹, 8, 11);
        assignItemRect(WOOLY_BOMB, 8, 11);
        assignItemRect(NOISEMAKER, 8, 11);
        assignItemRect(ARCANE_BOMB, 8, 11);
        assignItemRect(SHRAPNEL_BOMB, 8, 11);
        assignItemRect(HolyBomb, 11, 13);
    }
    //endregion


    public static final int 英雄初始 = xy(0, 5);
    public static final int WORN_SHORTSWORD = 英雄初始 ;
    public static final int 弹弓       = 英雄初始 + 1;
    public static final int MagesStaff   = 英雄初始 + 2;
    public static final int 匕首       = 英雄初始 + 3;
    public static final int 镶钉手套   = 英雄初始 + 4;
    public static final int 短弓       = 英雄初始 + 5;
    public static final int RAPIER     = 英雄初始 + 6;
    public static final int CUDGEL     = 英雄初始 + 7;
    public static final int 血砍刀     = 英雄初始 + 8;
    public static final int 灵月法杖   = 英雄初始 + 9;
    public static final int 冰门重盾   = 英雄初始 + 10;
    public static final int 镜刃       = 英雄初始 + 11;
    public static final int 铜钱剑     = 英雄初始 + 12;
    public static final int 白带       = 英雄初始 + 13;
    public static final int SPEAR      = 英雄初始 + 14;
    public static final int 臂铠       = 英雄初始 + 15;
    public static final int 修理扳手   = 英雄初始 + 16;
    public static final int 金玫苦无   = 英雄初始 + 17;
    public static final int 碧蓝巨剑   = 英雄初始 + 18;
    public static final int 灵鞭       = 英雄初始 + 19;
    public static final int 嗜血爪=英雄初始+20;
    public static final int 书包       = 英雄初始 + 21;
    public static final int 十字弩     = 英雄初始 + 22;
    public static final int 吸血刀     = 英雄初始 + 23;
    static {


        assignItemRect(WORN_SHORTSWORD, 11);
        assignItemRect(弹弓, 12, 10);
        assignItemRect(MagesStaff, 14);
        assignItemRect(匕首, 10, 11);
        assignItemRect(镶钉手套, 10, 14);
        assignItemRect(短弓, 14);
        assignItemRect(RAPIER, 13, 14);
        assignItemRect(CUDGEL, 13);
        assignItemRect(血砍刀, 14);
        assignItemRect(灵月法杖, 14);
        assignItemRect(冰门重盾, 13, 14);
        assignItemRect(镜刃, 13, 14);
        assignItemRect(铜钱剑, 14);
        assignItemRect(白带, 13, 14);
        assignItemRect(SPEAR, 16);
        assignItemRect(臂铠, 7, 14);
        assignItemRect(修理扳手, 14);
        assignItemRect(金玫苦无, 13, 13);
        assignItemRect(碧蓝巨剑, 14);
        assignItemRect(灵鞭, 12);
        assignItemRect(嗜血爪,12);
        assignItemRect(书包, 12, 14);
        assignItemRect(十字弩, 13);
        assignItemRect(吸血刀, 9);
    }
    //region 近战武器
    public static final int WEP_TIER1 = xy(0, 6);   //8 slots
    public static final int 短剑 = WEP_TIER1;
    public static final int BOOMERANG = WEP_TIER1 + 1;
    public static final int HAND_AXE = WEP_TIER1 + 2;
    public static final int SHURIKEN = WEP_TIER1 + 3;
    public static final int 木棍 = WEP_TIER1 + 4;
    public static final int SICKLE = WEP_TIER1 + 5;
    public static final int ROUND_SHIELD = WEP_TIER1 + 6;
    public static final int 小刀 = WEP_TIER1 + 7;
    public static final int 尼泊尔弯刀 = WEP_TIER1 + 8;
    public static final int 指虎 = WEP_TIER1 + 9;
    public static final int MACE = WEP_TIER1 + 10;

    public static final int DART = WEP_TIER1 + 11;
    public static final int THROWING_STONE = WEP_TIER1 + 12;
    public static final int THROWING_SPIKE = WEP_TIER1 + 13;
    public static final int 雪球 = WEP_TIER1 + 14;

    public static final int P250=WEP_TIER1+16;
    public static final int 左轮=WEP_TIER1+17;
    public static final int UZI=WEP_TIER1+18;
    static {

        assignItemRect(短剑, 11);
        assignItemRect(BOOMERANG, 12);
        assignItemRect(HAND_AXE, 10, 12);
        assignItemRect(SHURIKEN, 10);
        assignItemRect(木棍, 16);
        assignItemRect(SICKLE, 13);
        assignItemRect(ROUND_SHIELD, 14);

        assignItemRect(小刀, 10, 11);
        assignItemRect(尼泊尔弯刀, 14);
        assignItemRect(指虎, 13, 12);
        assignItemRect(MACE, 14);

        assignItemRect(DART, 13);
        assignItemRect(THROWING_STONE, 10, 8);
        assignItemRect(THROWING_SPIKE, 9, 8);
        assignItemRect(雪球, 5, 5);

        assignItemRect(P250,11,5);
        assignItemRect(左轮,14,7);
        assignItemRect(UZI,13,10);
    }


    private static final int WEP_TIER2 = xy(0, 7);   //8 slots
    public static final int SWORD = WEP_TIER2 ;
    public static final int FLAIL = WEP_TIER2 + 1;
    public static final int 锏 = WEP_TIER2 +2;
    public static final int SCIMITAR = WEP_TIER2 +3;
    public static final int WHIP = WEP_TIER2 +4;
    public static final int 爪 = WEP_TIER2 + 5;
    public static final int 细剑 = WEP_TIER2 + 6;

    public static final int DAGGER = WEP_TIER2 + 7;
    public static final int 狼筅 = WEP_TIER2 + 8;
    public static final int QUARTERSTAFF = WEP_TIER2 + 9;
    public static final int 小锥 = WEP_TIER2 + 10;

    static {
        assignItemRect(SWORD, 13);
        assignItemRect(FLAIL, 12);
        assignItemRect(锏, 14);
        assignItemRect(SCIMITAR, 11, 14);
        assignItemRect(WHIP, 12);
        assignItemRect(爪, 8, 8);
        assignItemRect(细剑, 13, 14);
        assignItemRect(DAGGER, 14);
        assignItemRect(狼筅, 14);

        assignItemRect(QUARTERSTAFF, 14);
        assignItemRect(小锥, 10);
    }

    private static final int WEP_TIER3 = xy(0, 8);   //8 slots
    public static final int LONGSWORD = WEP_TIER3 ;
    public static final int BATTLE_AXE = WEP_TIER3 +1;
    public static final int 鹿角刀 =WEP_TIER3+2;
    public static final int GREATSHIELD = WEP_TIER3 + 3;
    public static final int KATANA = WEP_TIER3 + 4;
    public static final int 半月刃 = WEP_TIER3 + 5;
    public static final int 破甲锥=WEP_TIER3+6;

    public static final int BOLAS = WEP_TIER3 + 7;
    public static final int KUNAI = WEP_TIER3 + 8;
    public static final int 链刃 = WEP_TIER3 + 9;
    public static final int 三节棍 = WEP_TIER3 + 10;

    public static final int 灵能短弓 = WEP_TIER3 + 16;
    public static final int 炼金动力十字弩 = WEP_TIER3 + 17;
    public static final int 高级弹弓 = WEP_TIER3 + 18;

    static {
        assignItemRect(LONGSWORD, 14);
        assignItemRect(BATTLE_AXE, 14);
        assignItemRect(鹿角刀, 6,14);
        assignItemRect(GREATSHIELD, 10, 14);
        assignItemRect(KATANA, 13, 14);
        assignItemRect(半月刃, 13);
        assignItemRect(破甲锥, 14);

        assignItemRect(BOLAS, 13, 12);
        assignItemRect(KUNAI, 13);
        assignItemRect(链刃, 13, 14);
        assignItemRect(三节棍, 13, 14);

        assignItemRect(灵能短弓, 14);
        assignItemRect(炼金动力十字弩, 14);
        assignItemRect(高级弹弓, 12,12);
    }

    private static final int WEP_TIER4 = xy(0, 9);   //8 slots
    public static final int GREATSWORD = WEP_TIER4 ;
    public static final int WAR_HAMMER = WEP_TIER4+1;
    public static final int TRIDENT = WEP_TIER4+2;
    public static final int 巨斧 = WEP_TIER4+3;
    public static final int GAUNTLETS = WEP_TIER4 + 4;
    public static final int 轮刃=WEP_TIER4+5;
    public static final int WAR_SCYTHE = WEP_TIER4 + 6;
    public static final int FORCE_CUBE = WEP_TIER4 + 7;
    public static final int GLAIVE = WEP_TIER4 + 8;
    public static final int 锯齿匕首 = WEP_TIER4 + 9;
    public static final int 斩马刀 = WEP_TIER4 + 10;

    static {
        assignItemRect(GREATSWORD, 16);

        assignItemRect(WAR_HAMMER, 14);
        assignItemRect(TRIDENT, 14);
        assignItemRect(巨斧, 10, 14);
        assignItemRect(GAUNTLETS, 11, 13);

        assignItemRect(轮刃, 14);
        assignItemRect(WAR_SCYTHE, 12, 14);

        assignItemRect(FORCE_CUBE, 9, 10);
        assignItemRect(GLAIVE);
        assignItemRect(锯齿匕首,11,12);
        assignItemRect(斩马刀);
    }

    private static final int WEP_TIER5 = xy(0, 10);   //8 slots
    public static final int 英雄断剑 = WEP_TIER5 ;
    public static final int RUNIC_BLADE = WEP_TIER5 + 1;
    public static final int ASSASSINS_BLADE = WEP_TIER5 + 2;
    public static final int 寒冰鱼剑 = WEP_TIER5 + 3;
    public static final int 金纹拐 = WEP_TIER5 + 4;
    public static final int 草剃 = WEP_TIER5 + 5;
    public static final int 碎缘剑 = WEP_TIER5 + 6;
    public static final int 臻冰刃 = WEP_TIER5 + 7;
    public static final int 锈右斧 = WEP_TIER5 + 8;
    public static final int 无尽之刃 = WEP_TIER5 + 9;
    public static final int 饮血之剑 = WEP_TIER5 + 10;
    public static final int 死神镰刀 = WEP_TIER5 + 11;
    public static final int 神农锄 = WEP_TIER5 + 12;
    public static final int 日炎链刃 = WEP_TIER5 + 13;
    public static final int 流火 = WEP_TIER5 + 14;
    public static final int 蜜剑 = WEP_TIER5 + 15;
    public static final int 闪电双截棍 = WEP_TIER5 + 16;
    public static final int 寒冰镖 = WEP_TIER5 + 17;
    public static final int 地裂镰 = WEP_TIER5 + 18;
    public static final int 火焰剑 = WEP_TIER5 + 19;
    public static final int 真铜短剑 = WEP_TIER5 + 20;
    public static final int 猩红散华=WEP_TIER5+21;
    public static final int 重锤=WEP_TIER5+22;
    public static final int 无影剑=WEP_TIER5+23;
    public static final int 变态刀=WEP_TIER5+24;
    public static final int 蝙蝠棒=WEP_TIER5+25;
    public static final int 破败王剑=WEP_TIER5+26;
    public static final int 妖刀村正=WEP_TIER5+27;
    public static final int 无限之剑=WEP_TIER5+28;
    public static final int 封印之杖=WEP_TIER5+29;
    public static final int 锯齿剑=WEP_TIER5+30;
    public static final int 炼狱铲=WEP_TIER5+31;

    static {
        assignItemRect(英雄断剑, 10, 11);
        assignItemRect(RUNIC_BLADE, 12);
        assignItemRect(ASSASSINS_BLADE, 12, 13);

        assignItemRect(寒冰鱼剑, 14);
        assignItemRect(金纹拐, 14);
        assignItemRect(草剃, 13, 14);
        assignItemRect(碎缘剑, 13, 14);
        assignItemRect(臻冰刃, 13, 14);
        assignItemRect(锈右斧, 14, 12);
        assignItemRect(无尽之刃, 14);
        assignItemRect(饮血之剑, 14);
        assignItemRect(死神镰刀, 14);
        assignItemRect(神农锄, 12, 14);
        assignItemRect(日炎链刃, 14);
        assignItemRect(流火, 14);
        assignItemRect(蜜剑, 14);

        assignItemRect(闪电双截棍, 13, 14);
        assignItemRect(寒冰镖, 10);
        assignItemRect(地裂镰, 13, 14);
        assignItemRect(火焰剑, 13, 14);

        assignItemRect(真铜短剑, 10);
        assignItemRect(猩红散华, 14);
        assignItemRect(重锤, 14);
        assignItemRect(无影剑, 14);
        assignItemRect(变态刀, 13, 14);
        assignItemRect(蝙蝠棒, 13, 11);
        assignItemRect(破败王剑, 14);
        assignItemRect(妖刀村正, 13, 14);
        assignItemRect(无限之剑, 14);
        assignItemRect(封印之杖, 14, 12);
        assignItemRect(锯齿剑, 14);
        assignItemRect(炼狱铲, 14);
    }
    private static final int WEP_TIER52 = xy(0, 11);   //8 slots
    public static final int 联合盾=WEP_TIER52;
    public static final int 雷神锤=WEP_TIER52+1;
    public static final int 骨刀=WEP_TIER52+2;
    public static final int 星云拳套=WEP_TIER52+3;
    public static final int 疯狂斧=WEP_TIER52+4;
    public static final int 血荆棘=WEP_TIER52+5;
    public static final int 裂天剑=WEP_TIER52+6;
    public static final int 虚哭神去=WEP_TIER52+7;
    public static final int 回旋之刃=WEP_TIER52+8;
    public static final int 魔刀千刃=WEP_TIER52+9;
    public static final int 钻石镐=WEP_TIER52+10;
    public static final int 海神三叉戟=WEP_TIER52+11;
    public static final int 下界合金剑=WEP_TIER52+12;
    public static final int 致胜拳炮=WEP_TIER52+13;
    public static final int 猪鲨链球=WEP_TIER52+14;
    public static final int 腐化灾兵=WEP_TIER52+15;
    public static final int 菱形刀=WEP_TIER52+16;
    public static final int 玉龙=WEP_TIER52+17;
    public static final int 金铲铲=WEP_TIER52+18;
    public static final int 彩虹猫之刃=WEP_TIER52+19;
    public static final int 投掷手套=WEP_TIER52+20;
    public static final int 龙牙锤=WEP_TIER52+21;
    public static final int 圣剑=WEP_TIER52+22;
    public static final int 黑暗剑=WEP_TIER52+23;

    public static final int 大王=WEP_TIER52+24;
    public static final int 燧石=WEP_TIER52+25;
    public static final int 蘑菇长矛=WEP_TIER52+26;
    public static final int 臭虎爪=WEP_TIER52+27;
    public static final int 奇袭终刃=WEP_TIER52+28;
    public static final int 无限宝石拳套=WEP_TIER52+29;
    public static final int 岩祖大哥大=WEP_TIER52+30;
    public static final int 阴阳棋子=WEP_TIER52+31;

    static{
        assignItemRect(联合盾, 13);
        assignItemRect(雷神锤, 13, 14);
        assignItemRect(骨刀, 5, 11);
        assignItemRect(星云拳套, 11);
        assignItemRect(疯狂斧, 14, 12);
        assignItemRect(血荆棘, 11, 14);
        assignItemRect(裂天剑, 14);
        assignItemRect(虚哭神去, 14);
        assignItemRect(回旋之刃, 13, 14);

        assignItemRect(魔刀千刃, 15);
        assignItemRect(钻石镐, 12);
        assignItemRect(海神三叉戟, 14);
        assignItemRect(下界合金剑, 14);
        assignItemRect(致胜拳炮, 14, 10);
        assignItemRect(猪鲨链球, 13, 14);
        assignItemRect(腐化灾兵, 14);
        assignItemRect(菱形刀, 13, 14);
        assignItemRect(玉龙, 14);
        assignItemRect(金铲铲, 14, 13);
        assignItemRect(彩虹猫之刃, 14);
        assignItemRect(投掷手套, 12, 13);
        assignItemRect(龙牙锤, 14);
        assignItemRect(圣剑, 14);
        assignItemRect(黑暗剑, 14);
        assignItemRect(大王, 7, 10);
        assignItemRect(燧石, 14);
        assignItemRect(蘑菇长矛, 13);
        assignItemRect(臭虎爪, 14, 13);
        assignItemRect(奇袭终刃, 14);
        assignItemRect(无限宝石拳套, 11, 13);
        assignItemRect(岩祖大哥大, 12, 13);
        assignItemRect(阴阳棋子,15);


    }
    //endregion

    //region 特殊武器
    public static final int 特殊武器 = xy(0, 12);  //16 slots
    public static final int 明星篮球 = 特殊武器+0;
    public static final int 命运骰子1 = 特殊武器+1;
    public static final int 命运骰子2 = 特殊武器+2;
    public static final int 命运骰子3 = 特殊武器+3;
    public static final int 命运骰子4 = 特殊武器+4;
    public static final int 命运骰子5 = 特殊武器+5;
    public static final int 命运骰子6 = 特殊武器+6;
    public static final int 诅咒之刃 = 特殊武器+7;
    public static final int 言刃 = 特殊武器+8;
    public static final int 覀虎 = 特殊武器+9;
    public static final int 早锥 = 特殊武器+10;
    public static final int Evan破碎之刃 = 特殊武器+11;
    public static final int 雷霆大戟把 = 特殊武器+12;
    public static final int 隐名刀 = 特殊武器+13;
    public static final int 暗夜之剑 = 特殊武器+14;
    public static final int 神之放大镜 = 特殊武器+15;
    public static final int 挑战奖杯 = 特殊武器+16;
    public static final int 昼光 = 特殊武器+17;
    public static final int 附魔之剑 = 特殊武器+18;
    public static final int 钻石剑 = 特殊武器+19;
    public static final int 晶裂 = 特殊武器+20;
    public static final int 黑8球 = 特殊武器+21;

    public static final int 魔法弹弓 = 特殊武器+25;

    public static final int 种子吹管=特殊武器+27;
    public static final int 自然之力=特殊武器+28;
    public static final int 冰结短弓=特殊武器+29;
    public static final int 暗裔短弓=特殊武器+30;
    public static final int 圣银十字弩=特殊武器+31;

    static {
        assignItemRect(明星篮球, 12);

        assignItemRect(命运骰子1, 8, 8);
        assignItemRect(命运骰子2, 8, 8);
        assignItemRect(命运骰子3, 8, 8);
        assignItemRect(命运骰子4, 8, 8);
        assignItemRect(命运骰子5, 8, 8);
        assignItemRect(命运骰子6, 8, 8);
        assignItemRect(诅咒之刃);

        assignItemRect(言刃, 6, 11);
        assignItemRect(覀虎, 10, 7);
        assignItemRect(早锥, 7, 8);

        assignItemRect(Evan破碎之刃, 14);
        assignItemRect(雷霆大戟把, 16,15);
        assignItemRect(隐名刀, 14,15);

        assignItemRect(暗夜之剑,14);
        assignItemRect(神之放大镜,14);
        assignItemRect(挑战奖杯,12,10);
        assignItemRect(昼光,14);
        assignItemRect(附魔之剑,15);
        assignItemRect(钻石剑,14);
        assignItemRect(晶裂,14);
        assignItemRect(黑8球,15);





        assignItemRect(魔法弹弓, 12,13);
        assignItemRect(种子吹管, 14, 2);
        assignItemRect(自然之力, 14);
        assignItemRect(冰结短弓, 14);
        assignItemRect(暗裔短弓, 14);
        assignItemRect(圣银十字弩, 14);
    }
    //endregion

    //region 护甲
    private static final int ARMOR = xy(0, 13);  //16 slots
    public static final int ARMOR_CLOTH = ARMOR + 0;
    public static final int ARMOR_LEATHER = ARMOR + 1;
    public static final int ARMOR_MAIL = ARMOR + 2;
    public static final int ARMOR_SCALE = ARMOR + 3;
    public static final int ARMOR_PLATE = ARMOR + 4;
    public static final int ARMOR_WARRIOR = ARMOR + 5;
    public static final int ARMOR_MAGE = ARMOR + 6;
    public static final int ARMOR_ROGUE = ARMOR + 7;
    public static final int ARMOR_HUNTRESS = ARMOR + 8;
    public static final int ARMOR_DUELIST = ARMOR + 9;
    public static final int ARMOR_CLERIC = ARMOR + 10;
    public static final int 巫服 = ARMOR + 11;
    public static final int 武服 = ARMOR + 12;
    public static final int 道袍 = ARMOR+13;
    public static final int 战甲 = ARMOR + 14;

    public static final int 忍服 = ARMOR + 15;
    public static final int 能袍 = ARMOR + 16;
    public static final int 勇装 = ARMOR + 17;
    public static final int 连裙 = ARMOR + 18;

    public static final int 训服 = ARMOR + 19;
    public static final int 背心 = ARMOR + 20;
    public static final int 魔披 = ARMOR + 21;
    public static final int 黑神 = ARMOR + 22;

    static {
        assignItemRect(ARMOR_CLOTH, 13, 10);
        assignItemRect(ARMOR_LEATHER, 12, 11);
        assignItemRect(ARMOR_MAIL, 12, 10);
        assignItemRect(ARMOR_SCALE, 12, 9);
        assignItemRect(ARMOR_PLATE, 10);
        assignItemRect(ARMOR_WARRIOR, 10);
        assignItemRect(ARMOR_MAGE, 13);
        assignItemRect(ARMOR_ROGUE, 12, 11);
        assignItemRect(ARMOR_HUNTRESS, 11, 13);
        assignItemRect(ARMOR_DUELIST, 10, 11);
        assignItemRect(ARMOR_CLERIC, 11, 12);
        assignItemRect(巫服, 13, 12);
        assignItemRect(武服, 11, 14);
        assignItemRect(道袍, 13);
        assignItemRect(战甲, 10);
        assignItemRect(忍服, 12, 11);
        assignItemRect(能袍, 13);
        assignItemRect(勇装, 12, 10);
        assignItemRect(连裙, 14);
        assignItemRect(训服, 12, 10);
        assignItemRect(背心, 14, 12);
        assignItemRect(魔披, 11, 10);
        assignItemRect(黑神, 13, 12);
    }
    //endregion

    //region 法杖戒指
    private static final int WANDS = xy(0, 14);  //16 slots
    public static final int WAND_MAGIC_MISSILE = WANDS + 0;
    public static final int WandOfFireblast = WANDS + 1;
    public static final int WAND_FROST = WANDS + 2;
    public static final int WAND_LIGHTNING = WANDS + 3;
    public static final int WAND_DISINTEGRATION = WANDS + 4;
    public static final int WAND_PRISMATIC_LIGHT = WANDS + 5;
    public static final int WAND_CORROSION = WANDS + 6;
    public static final int WAND_LIVING_EARTH = WANDS + 7;
    public static final int WAND_BLAST_WAVE = WANDS + 8;
    public static final int WAND_CORRUPTION = WANDS + 9;
    public static final int WAND_WARDING = WANDS + 10;
    public static final int WAND_REGROWTH = WANDS + 11;
    public static final int WAND_TRANSFUSION = WANDS + 12;
    public static final int 冰海法杖 = WANDS + 13;
    public static final int 烈焰法杖 = WANDS + 14;
    public static final int 影织法杖 = WANDS + 15;
    public static final int 棱镜法杖 = WANDS + 16;
    public static final int 落石法杖 = WANDS + 17;
    public static final int 潮霆法杖 = WANDS + 18;
    public static final int 浓毒法杖 = WANDS + 19;

    static {
        assignItemRect(WAND_MAGIC_MISSILE, 12);
        assignItemRect(WandOfFireblast, 12);
        assignItemRect(WAND_FROST, 12);
        assignItemRect(WAND_LIGHTNING, 12);
        assignItemRect(WAND_DISINTEGRATION, 12);
        assignItemRect(WAND_PRISMATIC_LIGHT, 12);
        assignItemRect(WAND_CORROSION, 12);
        assignItemRect(WAND_LIVING_EARTH, 12);
        assignItemRect(WAND_BLAST_WAVE, 12);
        assignItemRect(WAND_CORRUPTION, 12);
        assignItemRect(WAND_WARDING, 12);
        assignItemRect(WAND_REGROWTH, 12);
        assignItemRect(WAND_TRANSFUSION, 12);
        assignItemRect(冰海法杖, 12);
        assignItemRect(烈焰法杖, 12);
        assignItemRect(影织法杖, 12);
        assignItemRect(棱镜法杖, 12);
        assignItemRect(落石法杖, 12);
        assignItemRect(潮霆法杖, 12);
        assignItemRect(浓毒法杖, 12);
    }

    private static final int RINGS = xy(0, 15);  //16 slots
    public static final int RING_GARNET = RINGS + 0;
    public static final int RING_RUBY = RINGS + 1;
    public static final int RING_TOPAZ = RINGS + 2;
    public static final int RING_EMERALD = RINGS + 3;
    public static final int RING_ONYX = RINGS + 4;
    public static final int RING_OPAL = RINGS + 5;
    public static final int RING_TOURMALINE = RINGS + 6;
    public static final int RING_SAPPHIRE = RINGS + 7;
    public static final int RING_AMETHYST = RINGS + 8;
    public static final int RING_QUARTZ = RINGS + 9;
    public static final int RING_AGATE = RINGS + 10;
    public static final int RING_DIAMOND = RINGS + 11;
    public static final int 黑曜石=RINGS+12;
    public static final int 月亮石=RINGS+13;
    public static final int 黄金=RINGS+14;
    public static final int 暗淡=RINGS+15;

    static {
        for (int i = RINGS; i < RINGS + 16; i++){
            assignItemRect(i, 6, 8);
        }
    }
    private static final int RINGS2 = xy(16, 15);  //16 slots
    public static final int RING_GARNET2 = RINGS2 + 0;
    public static final int RING_RUBY2 = RINGS2 + 1;
    public static final int RING_TOPAZ2 = RINGS2 + 2;
    public static final int RING_EMERALD2 = RINGS2 + 3;
    public static final int RING_ONYX2 = RINGS2 + 4;
    public static final int RING_OPAL2 = RINGS2 + 5;
    public static final int RING_TOURMALINE2 = RINGS2 + 6;
    public static final int RING_SAPPHIRE2 = RINGS2 + 7;
    public static final int RING_AMETHYST2 = RINGS2 + 8;
    public static final int RING_QUARTZ2 = RINGS2 + 9;
    public static final int RING_AGATE2 = RINGS2 + 10;
    public static final int RING_DIAMOND2 = RINGS2 + 11;
    public static final int 黑曜石2=RINGS2+12;
    public static final int 月亮石2=RINGS2+13;
    public static final int 黄金2=RINGS2+14;
    public static final int 暗淡2=RINGS2+15;

    static {
        for (int i = RINGS2; i < RINGS2 + 16; i++){
            assignItemRect(i, 6, 8);
        }
    }
    //endregion

    //region 神器禁忌物
    private static final int ARTIFACTS = xy(0, 16);  //24 slots
    public static final int ARTIFACT_CLOAK = ARTIFACTS + 0;
    public static final int ARTIFACT_ARMBAND = ARTIFACTS + 1;
    public static final int ARTIFACT_CAPE = ARTIFACTS + 2;
    public static final int ARTIFACT_TALISMAN = ARTIFACTS + 3;
    public static final int TimekeepersHourglass = ARTIFACTS + 4;
    public static final int ARTIFACT_TOOLKIT = ARTIFACTS + 5;
    public static final int ARTIFACT_SPELLBOOK = ARTIFACTS + 6;
    public static final int ARTIFACT_BEACON = ARTIFACTS + 7;
    public static final int ARTIFACT_CHAINS = ARTIFACTS + 8;
    public static final int ARTIFACT_HORN1 = ARTIFACTS + 9;
    public static final int ARTIFACT_HORN2 = ARTIFACTS + 10;
    public static final int ARTIFACT_HORN3 = ARTIFACTS + 11;
    public static final int ARTIFACT_HORN4 = ARTIFACTS + 12;
    public static final int ARTIFACT_CHALICE1 = ARTIFACTS + 13;
    public static final int ARTIFACT_CHALICE2 = ARTIFACTS + 14;
    public static final int ARTIFACT_CHALICE3 = ARTIFACTS + 15;
    public static final int ARTIFACT_SANDALS = ARTIFACTS + 16;
    public static final int ARTIFACT_SHOES = ARTIFACTS + 17;
    public static final int ARTIFACT_BOOTS = ARTIFACTS + 18;
    public static final int ARTIFACT_GREAVES = ARTIFACTS + 19;
    public static final int ARTIFACT_ROSE1 = ARTIFACTS + 20;
    public static final int ARTIFACT_ROSE2 = ARTIFACTS + 21;
    public static final int ARTIFACT_ROSE3 = ARTIFACTS + 22;
    public static final int 骷髅钥匙 = ARTIFACTS + 23;
    public static final int 四叶草法典=ARTIFACTS+24;
    public static final int HolyTome = ARTIFACTS + 25;
    public static final int 鬼帝钟=ARTIFACTS+26;
    public static final int 叛忍护额=ARTIFACTS+27;
    public static final int 干涸绝露=ARTIFACTS+28;
    public static final int 干涸绝露2=ARTIFACTS+29;
    public static final int 干涸绝露3=ARTIFACTS+30;

    static {
        assignItemRect(ARTIFACT_CLOAK, 7, 13);
        assignItemRect(ARTIFACT_ARMBAND, 14, 11);
        assignItemRect(ARTIFACT_CAPE, 14, 12);
        assignItemRect(ARTIFACT_TALISMAN, 13, 11);
        assignItemRect(TimekeepersHourglass, 11, 14);
        assignItemRect(ARTIFACT_TOOLKIT, 13, 11);
        assignItemRect(ARTIFACT_SPELLBOOK, 11, 14);
        assignItemRect(ARTIFACT_BEACON, 14);
        assignItemRect(ARTIFACT_CHAINS, 13,14);
        assignItemRect(ARTIFACT_HORN1, 13);
        assignItemRect(ARTIFACT_HORN2, 13);
        assignItemRect(ARTIFACT_HORN3, 13);
        assignItemRect(ARTIFACT_HORN4, 13);
        assignItemRect(ARTIFACT_CHALICE1, 10, 13);
        assignItemRect(ARTIFACT_CHALICE2, 10, 13);
        assignItemRect(ARTIFACT_CHALICE3, 10, 13);
        assignItemRect(ARTIFACT_SANDALS, 14, 4);
        assignItemRect(ARTIFACT_SHOES, 14, 4);
        assignItemRect(ARTIFACT_BOOTS, 14, 7);
        assignItemRect(ARTIFACT_GREAVES, 14, 12);
        assignItemRect(ARTIFACT_ROSE1, 12);
        assignItemRect(ARTIFACT_ROSE2, 12);
        assignItemRect(ARTIFACT_ROSE3, 12);
        assignItemRect(骷髅钥匙, 6, 14);

        assignItemRect(四叶草法典, 11, 14);
        assignItemRect(HolyTome, 12, 14);
        assignItemRect(鬼帝钟, 11, 14);
        assignItemRect(叛忍护额, 14, 11);
        assignItemRect(干涸绝露, 14);
        assignItemRect(干涸绝露2, 14);
        assignItemRect(干涸绝露3, 14);
    }

    private static final int 神器2 = xy(0, 17);
    public static final int 虫箭 = 神器2;
    public static final int 虫箭2 = 神器2+1;
    public static final int 虫箭3 = 神器2+2;
    public static final int 心之钢 = 神器2+3;
    public static final int 九龙拉管 = 神器2+4;
    public static final int 生命蜡烛 = 神器2+5;
    public static final int 灵魂焰灯 = 神器2+6;
    public static final int 灵魂焰灯2 = 神器2+7;
    public static final int 灵魂焰灯3 = 神器2+8;
    public static final int 灵魂焰灯4 = 神器2+9;
    static {
        assignItemRect(虫箭, 14);
        assignItemRect(虫箭2, 14);
        assignItemRect(虫箭3, 14);
        assignItemRect(心之钢, 14, 13);
        assignItemRect(九龙拉管, 14);
        assignItemRect(生命蜡烛, 10, 14);
        assignItemRect(灵魂焰灯, 8, 12);
        assignItemRect(灵魂焰灯2, 8, 12);
        assignItemRect(灵魂焰灯3, 8, 12);
        assignItemRect(灵魂焰灯4, 8, 12);
    }
    private static final int TRINKETS = xy(0, 18);  //24 slots
    public static final int RAT_SKULL = TRINKETS + 0;
    public static final int PARCHMENT_SCRAP = TRINKETS + 1;
    public static final int PETRIFIED_SEED = TRINKETS + 2;
    public static final int EXOTIC_CRYSTALS = TRINKETS + 3;
    public static final int MOSSY_CLUMP = TRINKETS + 4;
    public static final int SUNDIAL = TRINKETS + 5;
    public static final int CLOVER = TRINKETS + 6;
    public static final int TRAP_MECHANISM = TRINKETS + 7;
    public static final int MIMIC_TOOTH = TRINKETS + 8;
    public static final int WONDROUS_RESIN = TRINKETS + 9;
    public static final int EYE_OF_NEWT = TRINKETS + 10;
    public static final int SALT_CUBE = TRINKETS + 11;
    public static final int BLOOD_VIAL = TRINKETS + 12;
    public static final int OBLIVION_SHARD = TRINKETS + 13;
    public static final int CHAOTIC_CENSER = TRINKETS + 14;
    public static final int FERRET_TUFT = TRINKETS + 15;
    public static final int SPYGLASS = TRINKETS + 16;
    public static final int 中国国旗 = TRINKETS + 17;
    public static final int 宝石肛塞=TRINKETS+18;
    public static final int 优惠卡=TRINKETS+19;
    public static final int 圣金之沙=TRINKETS+20;
    public static final int 精神支柱=TRINKETS+21;
    public static final int 虚无透纱=TRINKETS+22;
    public static final int 幸运硬币=TRINKETS+23;
    public static final int 磨刀石=TRINKETS+24;
    public static final int 角斗链枷=TRINKETS+25;
    public static final int 破损短剑=TRINKETS+26;
    public static final int 遗失符石=TRINKETS+27;
    public static final int 断骨法杖=TRINKETS+28;
    public static final int 骸骨左轮=TRINKETS+29;
    public static final int 巨大蟹钳=TRINKETS+30;
    public static final int 火毒箭矢=TRINKETS+31;

    static {
        assignItemRect(RAT_SKULL, 14, 9);
        assignItemRect(PARCHMENT_SCRAP, 8, 12);
        assignItemRect(PETRIFIED_SEED, 8, 8);
        assignItemRect(EXOTIC_CRYSTALS, 12, 11);
        assignItemRect(MOSSY_CLUMP, 10, 9);
        assignItemRect(SUNDIAL, 14, 10);
        assignItemRect(CLOVER, 9, 13);
        assignItemRect(TRAP_MECHANISM, 11, 13);
        assignItemRect(MIMIC_TOOTH, 6, 13);
        assignItemRect(WONDROUS_RESIN, 10, 9);
        assignItemRect(EYE_OF_NEWT, 10);
        assignItemRect(SALT_CUBE, 10, 11);
        assignItemRect(BLOOD_VIAL, 4, 13);
        assignItemRect(OBLIVION_SHARD, 5, 12);
        assignItemRect(CHAOTIC_CENSER, 11, 13);
        assignItemRect(FERRET_TUFT, 14, 13);
        assignItemRect(SPYGLASS, 13);
        assignItemRect(中国国旗, 14);
        assignItemRect(宝石肛塞, 7, 12);
        assignItemRect(优惠卡, 14, 12);
        assignItemRect(圣金之沙, 12, 9);
        assignItemRect(精神支柱, 6, 14);
        assignItemRect(虚无透纱, 10);
        assignItemRect(幸运硬币, 9, 11);
        assignItemRect(磨刀石, 13, 10);
        assignItemRect(角斗链枷, 13, 14);

        assignItemRect(破损短剑, 11);
        assignItemRect(遗失符石, 12, 10);
        assignItemRect(断骨法杖, 12, 8);
        assignItemRect(骸骨左轮, 13, 8);
        assignItemRect(巨大蟹钳, 13, 11);
        assignItemRect(火毒箭矢, 13);

    }

    private static final int 禁忌物 = xy(0, 19);  //24 slots
    public static final int 血腥生肉 = 禁忌物;
    public static final int 投机之剑 = 禁忌物+1;
    public static final int 神圣之剑 = 禁忌物+2;
    public static final int 男人国徽章=禁忌物+3;
    public static final int 桃木剑=禁忌物+4;
    public static final int 世界标尺=禁忌物+5;
    public static final int 水晶碎块=禁忌物+6;
    public static final int 丛林玫瑰=禁忌物+7;
    public static final int 妖精粉尘=禁忌物+8;
    public static final int 重力场球=禁忌物+9;
    public static final int 紫色心情=禁忌物+10;
    public static final int 动力之靴=禁忌物+11;
    public static final int 魔法飞刀=禁忌物+12;
    public static final int 暗影飞刀=禁忌物+13;
    public static final int 心源芯片=禁忌物+14;
    public static final int 本命玉佩=禁忌物+15;
    public static final int 世界时表=禁忌物+16;
    public static final int 断魂佛珠=禁忌物+17;
    public static final int 皇室佩剑=禁忌物+18;
    public static final int 黑桃印记=禁忌物+19;
    public static final int 红色高跟=禁忌物+20;
    public static final int 丢失纹理=禁忌物+21;
    public static final int 世界光源=禁忌物+22;
    public static final int 绿箭口香糖=禁忌物+23;
    public static final int Tmod=禁忌物+24;
    public static final int 锁精环=禁忌物+25;
    public static final int 耐力叶子=禁忌物+26;
    public static final int 闪亮石=禁忌物+27;
    static {

        assignItemRect(血腥生肉, 13, 9);
        assignItemRect(投机之剑, 14);
        assignItemRect(神圣之剑, 11, 14);
        assignItemRect(男人国徽章, 11);
        assignItemRect(桃木剑, 14);
        assignItemRect(世界标尺, 4, 12);
        assignItemRect(水晶碎块, 9, 10);
        assignItemRect(丛林玫瑰, 10);
        assignItemRect(妖精粉尘, 11, 5);
        assignItemRect(重力场球, 9, 10);
        assignItemRect(紫色心情, 9);
        assignItemRect(动力之靴, 14, 7);
        assignItemRect(魔法飞刀, 3, 10);
        assignItemRect(暗影飞刀, 5, 13);
        assignItemRect(心源芯片, 13, 10);
        assignItemRect(本命玉佩, 8, 14);
        assignItemRect(世界时表, 7, 14);
        assignItemRect(断魂佛珠, 14, 13);
        assignItemRect(皇室佩剑, 13);
        assignItemRect(黑桃印记, 11, 13);
        assignItemRect(红色高跟, 10, 8);
        assignItemRect(丢失纹理, 10);
        assignItemRect(世界光源, 9, 14);
        assignItemRect(绿箭口香糖, 5, 14);
        assignItemRect(Tmod, 13);
        assignItemRect(锁精环, 6);
        assignItemRect(耐力叶子, 13,15);
        assignItemRect(闪亮石, 11,11);
    }

    //endregion

    //region 卷轴符石
    private static final int SCROLLS = xy(0, 20);  //16 slots
    public static final int SCROLL_KAUNAN = SCROLLS + 0;
    public static final int SCROLL_SOWILO = SCROLLS + 1;
    public static final int SCROLL_LAGUZ = SCROLLS + 2;
    public static final int SCROLL_YNGVI = SCROLLS + 3;
    public static final int SCROLL_GYFU = SCROLLS + 4;
    public static final int SCROLL_RAIDO = SCROLLS + 5;
    public static final int SCROLL_ISAZ = SCROLLS + 6;
    public static final int SCROLL_MANNAZ = SCROLLS + 7;
    public static final int SCROLL_NAUDIZ = SCROLLS + 8;
    public static final int SCROLL_BERKANAN = SCROLLS + 9;
    public static final int SCROLL_ODAL = SCROLLS + 10;
    public static final int SCROLL_TIWAZ = SCROLLS + 11;
    static {
        for (int i = SCROLLS; i < SCROLLS + 12; i++)
            assignItemRect(i, 13, 12);
    }

    public static final int ARCANE_RESIN = xy(13, 20);
    public static final int 激泥酞酶 = ARCANE_RESIN + 1;
    public static final int WILD_ENERGY = ARCANE_RESIN + 2;
    public static final int PHASE_SHIFT = ARCANE_RESIN + 3;
    public static final int TELE_GRAB = ARCANE_RESIN + 4;

    public static final int UNSTABLE_SPELL = xy(13, 21);
    public static final int RECLAIM_TRAP = UNSTABLE_SPELL + 1;
    public static final int RETURN_BEACON = UNSTABLE_SPELL + 2;
    public static final int SUMMON_ELE = UNSTABLE_SPELL + 3;

    public static final int CURSE_INFUSE = xy(13, 22);
    public static final int MAGIC_INFUSE = CURSE_INFUSE + 1;
    public static final int ALCHEMIZE = CURSE_INFUSE + 2;
    public static final int RECYCLE = CURSE_INFUSE + 3;
    public static final int 结金菱晶 = CURSE_INFUSE + 4;
    public static final int 结能菱晶 = CURSE_INFUSE + 5;
    public static final int 清洁菱晶 = CURSE_INFUSE + 6;
    public static final int 箱引菱晶 = CURSE_INFUSE + 7;
    public static final int 分解菱晶 = CURSE_INFUSE + 8;

    static {

        assignItemRect(ARCANE_RESIN, 10, 9);
        assignItemRect(激泥酞酶, 10, 9);

        assignItemRect(WILD_ENERGY, 10, 9);
        assignItemRect(PHASE_SHIFT, 10, 9);
        assignItemRect(TELE_GRAB, 10, 9);

        assignItemRect(UNSTABLE_SPELL, 10, 11);

        assignItemRect(RECLAIM_TRAP, 6, 14);
        assignItemRect(RETURN_BEACON, 6, 14);
        assignItemRect(SUMMON_ELE, 6, 14);

        assignItemRect(CURSE_INFUSE, 8, 13);
        assignItemRect(MAGIC_INFUSE, 8, 13);
        assignItemRect(ALCHEMIZE, 8, 13);
        assignItemRect(RECYCLE, 8, 13);
        assignItemRect(结金菱晶, 8, 13);
        assignItemRect(结能菱晶, 8, 13);
        assignItemRect(清洁菱晶, 8, 13);
        assignItemRect(箱引菱晶, 8, 13);
        assignItemRect(分解菱晶, 8, 13);
    }

    private static final int EXOTIC_SCROLLS = xy(0, 21);  //16 slots
    public static final int EXOTIC_KAUNAN = EXOTIC_SCROLLS + 0;
    public static final int EXOTIC_SOWILO = EXOTIC_SCROLLS + 1;
    public static final int EXOTIC_LAGUZ = EXOTIC_SCROLLS + 2;
    public static final int EXOTIC_YNGVI = EXOTIC_SCROLLS + 3;
    public static final int EXOTIC_GYFU = EXOTIC_SCROLLS + 4;
    public static final int EXOTIC_RAIDO = EXOTIC_SCROLLS + 5;
    public static final int EXOTIC_ISAZ = EXOTIC_SCROLLS + 6;
    public static final int EXOTIC_MANNAZ = EXOTIC_SCROLLS + 7;
    public static final int EXOTIC_NAUDIZ = EXOTIC_SCROLLS + 8;
    public static final int EXOTIC_BERKANAN = EXOTIC_SCROLLS + 9;
    public static final int EXOTIC_ODAL = EXOTIC_SCROLLS + 10;
    public static final int EXOTIC_TIWAZ = EXOTIC_SCROLLS + 11;

    static {
        for (int i = EXOTIC_SCROLLS; i < EXOTIC_SCROLLS + 12; i++)
            assignItemRect(i, 13, 12);
    }

    private static final int STONES = xy(0, 22);  //16 slots
    public static final int STONE_AGGRESSION = STONES + 0;
    public static final int STONE_AUGMENTATION = STONES + 1;
    public static final int STONE_FEAR = STONES + 2;
    public static final int STONE_BLAST = STONES + 3;
    public static final int STONE_BLINK = STONES + 4;
    public static final int STONE_CLAIRVOYANCE = STONES + 5;
    public static final int STONE_SLEEP = STONES + 6;
    public static final int STONE_DETECT = STONES + 7;
    public static final int STONE_ENCHANT = STONES + 8;
    public static final int STONE_FLOCK = STONES + 9;
    public static final int STONE_INTUITION = STONES + 10;
    public static final int STONE_SHOCK = STONES + 11;

    static {
        for (int i = STONES; i < STONES + 12; i++)
            assignItemRect(i, 12, 10);
    }
    //endregion

    //region 药剂种子
    private static final int POTIONS = xy(0, 23);  //16 slots
    public static final int POTION_CRIMSON = POTIONS + 0;
    public static final int POTION_AMBER = POTIONS + 1;
    public static final int POTION_GOLDEN = POTIONS + 2;
    public static final int POTION_JADE = POTIONS + 3;
    public static final int POTION_TURQUOISE = POTIONS + 4;
    public static final int POTION_AZURE = POTIONS + 5;
    public static final int POTION_INDIGO = POTIONS + 6;
    public static final int POTION_MAGENTA = POTIONS + 7;
    public static final int POTION_BISTRE = POTIONS + 8;
    public static final int POTION_CHARCOAL = POTIONS + 9;
    public static final int POTION_SILVER = POTIONS + 10;
    public static final int POTION_IVORY = POTIONS + 11;

    static {
        for (int i = POTIONS; i < POTIONS + 12; i++)
            assignItemRect(i, 10, 12);
    }
    public static final int LIQUID_METAL = xy(13, 23);
    public static final int 精纯药液 = POTIONS + 14;
    public static final int BREW_AQUA = POTIONS + 15;
    public static final int 血药 = POTIONS + 16;

    public static final int BREW_UNSTABLE = xy(13, 24);
    public static final int BREW_INFERNAL = BREW_UNSTABLE + 1;
    public static final int BREW_BLIZZARD = BREW_UNSTABLE + 2;
    public static final int BREW_SHOCKING = BREW_UNSTABLE + 3;
    public static final int BREW_CAUSTIC = BREW_UNSTABLE + 4;

    public static final int 永生秘药 = xy(13,25);  //8 slots
    public static final int ELIXIR_HONEY = 永生秘药 + 1;
    public static final int ELIXIR_AQUA = 永生秘药 + 2;

    public static final int ELIXIR_MIGHT = xy(17,25);  //8 slots
    public static final int ELIXIR_DRAGON = ELIXIR_MIGHT + 1;
    public static final int ELIXIR_TOXIC = ELIXIR_MIGHT + 2;

    public static final int ELIXIR_ICY = ELIXIR_MIGHT + 3;
    public static final int ELIXIR_ARCANE = ELIXIR_MIGHT + 4;
    public static final int ELIXIR_FEATHER = ELIXIR_MIGHT + 5;

    public static final int 玄武秘药 = ELIXIR_MIGHT + 6;
    public static final int 血怒秘药 = ELIXIR_MIGHT + 7;
    public static final int 圣魄秘药 = ELIXIR_MIGHT + 8;
    public static final int 暴刹秘药 = ELIXIR_MIGHT + 9;
    public static final int 巨物秘药 = ELIXIR_MIGHT + 10;

    static {
        assignItemRect(LIQUID_METAL, 6, 13);
        assignItemRect(精纯药液, 4, 13);
        assignItemRect(BREW_AQUA, 7, 9);
        assignItemRect(血药, 7, 9);

        assignItemRect(BREW_UNSTABLE, 10, 12);
        assignItemRect(BREW_INFERNAL, 10, 12);
        assignItemRect(BREW_BLIZZARD, 10, 12);
        assignItemRect(BREW_SHOCKING, 10, 12);
        assignItemRect(BREW_CAUSTIC, 10, 12);

        assignItemRect(永生秘药, 10, 12);
        assignItemRect(ELIXIR_HONEY, 10, 12);
        assignItemRect(ELIXIR_AQUA, 10, 12);

        assignItemRect(ELIXIR_MIGHT, 10, 12);
        assignItemRect(ELIXIR_DRAGON, 10, 12);
        assignItemRect(ELIXIR_TOXIC, 10, 12);

        assignItemRect(ELIXIR_ICY, 10, 12);
        assignItemRect(ELIXIR_ARCANE, 10, 12);
        assignItemRect(ELIXIR_FEATHER, 10, 12);

        assignItemRect(玄武秘药, 10, 12);
        assignItemRect(血怒秘药, 10, 12);
        assignItemRect(圣魄秘药, 10, 12);
        assignItemRect(暴刹秘药, 10, 12);
        assignItemRect(巨物秘药, 10, 12);

    }

    private static final int EXOTIC_POTIONS = xy(0, 24);  //16 slots
    public static final int EXOTIC_CRIMSON = EXOTIC_POTIONS + 0;
    public static final int EXOTIC_AMBER = EXOTIC_POTIONS + 1;
    public static final int EXOTIC_GOLDEN = EXOTIC_POTIONS + 2;
    public static final int EXOTIC_JADE = EXOTIC_POTIONS + 3;
    public static final int EXOTIC_TURQUOISE = EXOTIC_POTIONS + 4;
    public static final int EXOTIC_AZURE = EXOTIC_POTIONS + 5;
    public static final int EXOTIC_INDIGO = EXOTIC_POTIONS + 6;
    public static final int EXOTIC_MAGENTA = EXOTIC_POTIONS + 7;
    public static final int EXOTIC_BISTRE = EXOTIC_POTIONS + 8;
    public static final int EXOTIC_CHARCOAL = EXOTIC_POTIONS + 9;
    public static final int EXOTIC_SILVER = EXOTIC_POTIONS + 10;
    public static final int EXOTIC_IVORY = EXOTIC_POTIONS + 11;

    static {
        for (int i = EXOTIC_POTIONS; i < EXOTIC_POTIONS + 12; i++)
            assignItemRect(i, 10, 11);
    }

    private static final int SEEDS = xy(0, 25);  //16 slots
    public static final int SEED_ROTBERRY = SEEDS + 0;
    public static final int SEED_FIREBLOOM = SEEDS + 1;
    public static final int SEED_SWIFTTHISTLE = SEEDS + 2;
    public static final int SEED_SUNGRASS = SEEDS + 3;
    public static final int SEED_ICECAP = SEEDS + 4;
    public static final int SEED_STORMVINE = SEEDS + 5;
    public static final int SEED_SORROWMOSS = SEEDS + 6;
    public static final int SEED_MAGEROYAL = SEEDS + 7;
    public static final int SEED_EARTHROOT = SEEDS + 8;
    public static final int SEED_STARFLOWER = SEEDS + 9;
    public static final int SEED_FADELEAF = SEEDS + 10;
    public static final int SEED_BLINDWEED = SEEDS + 11;

    static {
        for (int i = SEEDS; i < SEEDS + 12; i++)
            assignItemRect(i, 8, 8);
    }
    //endregion

    public static final int 锻造锤 = xy(0, 26);  //16 slots
    public static final int 属性锻造器 = 锻造锤 + 1;
    public static final int 红包 = 锻造锤 + 2;
    public static final int 火把神的恩宠 = 锻造锤 + 3;
    public static final int 贤者之石 = 锻造锤 + 4;
    public static final int 海克斯秘卷=锻造锤+5;
    public static final int 海克斯移除器 = 锻造锤 + 6;
    public static final int 海克斯卷轴 = 锻造锤 + 7;
    public static final int 传说之戒=锻造锤+8;
    public static final int 未来空间器 = 锻造锤 + 9;
    public static final int 进级卷轴 = 锻造锤 + 10;
    public static final int 进力药剂 = 锻造锤 + 11;
    public static final int 封禁卷轴 = 锻造锤 + 12;
    public static final int 封禁秘卷 = 锻造锤 + 13;
    public static final int PETAL = 锻造锤 + 14;

    static {
        assignItemRect(锻造锤, 11, 10);
        assignItemRect(属性锻造器, 11, 10);

        assignItemRect(红包, 9, 13);
        assignItemRect(火把神的恩宠, 11, 14);
        assignItemRect(贤者之石, 14);

        assignItemRect(海克斯秘卷, 14, 12);
        assignItemRect(海克斯移除器, 14, 12);
        assignItemRect(海克斯卷轴, 14, 12);

        assignItemRect(传说之戒, 6, 6);
        assignItemRect(未来空间器, 14);

        assignItemRect(进级卷轴, 14);
        assignItemRect(进力药剂, 10, 14);
        assignItemRect(封禁卷轴, 13, 12);
        assignItemRect(封禁秘卷, 13, 12);
        assignItemRect(PETAL, 6, 6);
    }
    public static final int 秘银 = xy(0, 27);
    public static final int 属性碎片 = 秘银 + 1;
    public static final int 器灵 = 秘银 + 2;
    public static final int 传送水晶 = 秘银 + 3;
    public static final int 灵气 = 秘银 + 4;
    static {
        assignItemRect(秘银, 13);
        assignItemRect(属性碎片, 5, 9);
        assignItemRect(器灵, 9);
        assignItemRect(传送水晶, 6, 9);
        assignItemRect(灵气, 10, 14);
    }

    //region 食物节日
    private static final int FOOD = xy(0, 28);  //16 slots
    public static final int MEAT = FOOD + 0;
    public static final int STEAK = FOOD + 1;
    public static final int STEWED = FOOD + 2;
    public static final int OVERPRICED = FOOD + 3;
    public static final int CARPACCIO = FOOD + 4;
    public static final int RATION = FOOD + 5;
    public static final int PASTY = FOOD + 6;
    public static final int MEAT_PIE = FOOD + 7;
    public static final int BLANDFRUIT = FOOD + 8;
    public static final int BLAND_CHUNKS = FOOD + 9;
    public static final int Berry = FOOD + 10;
    public static final int PHANTOM_MEAT = FOOD + 11;
    public static final int SUPPLY_RATION = FOOD + 12;
    public static final int 蜂蜜 = FOOD + 13;
    public static final int 噩梦粮食 = FOOD + 14;
    public static final int 纯净粮食 = FOOD + 15;
    public static final int 红蘑菇 = FOOD + 16;
    public static final int 蓝蘑菇 = FOOD + 17;
    public static final int 绿蘑菇 = FOOD + 18;
    public static final int 面包 = FOOD + 19;
    public static final int 苹果 = FOOD + 20;
    public static final int 金苹果 = FOOD + 21;
    public static final int 萝卜 = FOOD + 22;
    public static final int 金萝卜 = FOOD + 23;
    public static final int 黑苹 = FOOD + 24;
    public static final int 大便 = FOOD + 26;

    static {
        assignItemRect(MEAT, 13, 9);
        assignItemRect(STEAK, 13, 9);
        assignItemRect(STEWED, 13, 9);
        assignItemRect(OVERPRICED, 12, 9);
        assignItemRect(CARPACCIO, 13, 9);
        assignItemRect(RATION, 14, 10);
        assignItemRect(PASTY, 14, 9);
        assignItemRect(MEAT_PIE, 14, 10);
        assignItemRect(BLANDFRUIT, 7, 10);
        assignItemRect(BLAND_CHUNKS, 12, 4);
        assignItemRect(Berry, 7, 9);
        assignItemRect(PHANTOM_MEAT, 13, 9);
        assignItemRect(SUPPLY_RATION, 14, 10);
        assignItemRect(蜂蜜, 14, 8);
        assignItemRect(噩梦粮食, 5, 7);
        assignItemRect(纯净粮食, 5, 7);
        assignItemRect(红蘑菇, 14, 12);
        assignItemRect(蓝蘑菇, 14, 11);
        assignItemRect(绿蘑菇, 14, 13);
        assignItemRect(面包, 12);
        assignItemRect(金苹果, 10, 13);
        assignItemRect(金萝卜, 13, 13);
        assignItemRect(黑苹, 10, 13);
        assignItemRect(大便, 12);
    }

    private static final int HOLIDAY_FOOD = xy(0, 29);  //16 slots
    public static final int STEAMED_FISH = HOLIDAY_FOOD + 0;
    public static final int FISH_LEFTOVER = HOLIDAY_FOOD + 1;
    public static final int CHOC_AMULET = HOLIDAY_FOOD + 2;
    public static final int EASTER_EGG = HOLIDAY_FOOD + 3;
    public static final int RAINBOW_POTION = HOLIDAY_FOOD + 4;
    public static final int SHATTERED_CAKE = HOLIDAY_FOOD + 5;
    public static final int PUMPKIN_PIE = HOLIDAY_FOOD + 6;
    public static final int VANILLA_CAKE = HOLIDAY_FOOD + 7;
    public static final int CANDY_CANE = HOLIDAY_FOOD + 8;
    public static final int SPARKLING_POTION = HOLIDAY_FOOD + 9;
    public static final int 粽子 = HOLIDAY_FOOD + 10;
    public static final int 单身狗粮 = HOLIDAY_FOOD + 11;
    public static final int 月饼 = HOLIDAY_FOOD + 12;
    public static final int 蛋糕 = HOLIDAY_FOOD + 13;

    static {
        assignItemRect(STEAMED_FISH, 14, 10);
        assignItemRect(FISH_LEFTOVER, 14, 10);
        assignItemRect(CHOC_AMULET, 14);
        assignItemRect(EASTER_EGG, 10, 12);
        assignItemRect(RAINBOW_POTION, 10, 12);
        assignItemRect(SHATTERED_CAKE, 12, 11);
        assignItemRect(PUMPKIN_PIE, 14, 10);
        assignItemRect(VANILLA_CAKE, 12, 11);
        assignItemRect(CANDY_CANE, 11, 14);
        assignItemRect(SPARKLING_POTION, 5, 14);
        assignItemRect(粽子, 14, 13);
        assignItemRect(单身狗粮, 10, 12);
        assignItemRect(月饼, 10);
        assignItemRect(蛋糕, 12, 11);
    }
    //endregion

    //region 任务背包日志
    private static final int QUEST = xy(0, 30);  //16 slots
    public static final int 尸尘 = QUEST;
    public static final int CANDLE = QUEST + 1;
    public static final int EMBER = QUEST + 2;
    public static final int PICKAXE = QUEST + 3;
    public static final int ORE = QUEST + 4;
    public static final int TOKEN = QUEST + 5;
    public static final int BLOB = QUEST + 6;
    public static final int SHARD = QUEST + 7;
    public static final int ESCAPE = QUEST + 8;
    public static final int STATUE = QUEST + 9;

    static {
        assignItemRect(尸尘, 10, 9);
        assignItemRect(CANDLE, 10);
        assignItemRect(EMBER, 10, 9);
        assignItemRect(PICKAXE, 12);
        assignItemRect(ORE, 13);
        assignItemRect(TOKEN, 10);
        assignItemRect(BLOB, 8, 7);
        assignItemRect(SHARD, 6, 8);
        assignItemRect(ESCAPE, 6, 14);
        assignItemRect(STATUE, 8, 13);
    }
    private static final int BAGS = xy(0, 31);  //16 slots
    public static final int BACKPACK = BAGS;
    public static final int 绒布袋 = BAGS + 1;
    public static final int HOLDER = BAGS + 2;
    public static final int BANDOLIER = BAGS + 3;
    public static final int HOLSTER = BAGS + 4;
    public static final int 宝物袋=BAGS+5;

    public static final int Waterskin = BAGS + 6;
    public static final int VIAL = BAGS + 7;

    static {
        assignItemRect(BACKPACK, 14);
        assignItemRect(绒布袋, 12, 13);
        assignItemRect(HOLDER, 14);
        assignItemRect(BANDOLIER, 13, 14);
        assignItemRect(HOLSTER, 13, 14);
        assignItemRect(宝物袋, 11, 12);

        assignItemRect(Waterskin, 14, 12);
        assignItemRect(VIAL, 10);
    }
    //endregion

    //===== 4.0.3 缺失图标别名（魔改版无对应美术，映射到最接近的现有图标）=====
    public static final int CROSSBOW = 十字弩;
    public static final int DIRK = 匕首;
    public static final int GLOVES = 拳击手套;
    public static final int GREATAXE = 巨斧;
    public static final int SAI = 细剑;
    public static final int SHORTSWORD = 短剑;
    public static final int WORN_KEY = 骷髅钥匙;
    public static final int ARTIFACT_KEY = 骷髅钥匙;
    public static final int POUCH = 绒布袋;
    public static final int FISHING_SPEAR = NULL;
    public static final int JAVELIN = NULL;
    public static final int THROWING_CLUB = NULL;
    public static final int THROWING_HAMMER = NULL;
    public static final int THROWING_KNIFE = NULL;
    public static final int THROWING_SPEAR = NULL;
    public static final int TOMAHAWK = NULL;
    public static final int ADRENALINE_DART = NULL;
    public static final int CHILLING_DART = NULL;
    public static final int CLEANSING_DART = NULL;
    public static final int DISPLACING_DART = NULL;
    public static final int HEALING_DART = NULL;
    public static final int HOLY_DART = NULL;
    public static final int INCENDIARY_DART = NULL;
    public static final int PARALYTIC_DART = NULL;
    public static final int POISON_DART = NULL;
    public static final int ROT_DART = NULL;
    public static final int SHOCKING_DART = NULL;
    public static final int BOW_FRAGMENT = NULL;
    public static final int BROKEN_HILT = NULL;
    public static final int SEAL_SHARD = NULL;
    public static final int TORN_PAGE = NULL;
    public static final int BROKEN_STAFF = NULL;
    public static final int CLOAK_SCRAP = NULL;
    public static final int BLINDING_DART = NULL;


    //region 8x8 Icon
    public static class Icons {

        private static final int WIDTH = 16;
        public static final int SIZE = 8;

        public static TextureFilm film = new TextureFilm(Assets.Sprites.ITEM_ICONS, SIZE, SIZE);

        private static int xy(int x, int y) {
            return x + WIDTH * y;
        }

        private static void assignIconRect(int item, int wh) {
            int x = (item % WIDTH) * SIZE;
            int y = (item / WIDTH) * SIZE;
            film.add(item, x, y, x + wh, y + wh);
        }

        private static void assignIconRect(int item, int width, int height) {
            int x = (item % WIDTH) * SIZE;
            int y = (item / WIDTH) * SIZE;
            film.add(item, x, y, x + width, y + height);
        }

        private static final int RINGS = xy(0, 0);  //16 slots
        public static final int RING_ACCURACY = RINGS + 0;
        public static final int RING_ARCANA = RINGS + 1;
        public static final int RING_ELEMENTS = RINGS + 2;
        public static final int RING_ENERGY = RINGS + 3;
        public static final int RING_EVASION = RINGS + 4;
        public static final int RING_FORCE = RINGS + 5;
        public static final int RING_FUROR = RINGS + 6;
        public static final int RING_HASTE = RINGS + 7;
        public static final int RING_MIGHT = RINGS + 8;
        public static final int RING_SHARPSHOOT = RINGS + 9;
        public static final int RING_TENACITY = RINGS + 10;
        public static final int RING_WEALTH = RINGS + 11;
        public static final int 魔攻之戒 = RINGS + 12;
        public static final int 装甲之戒 = RINGS + 13;
        public static final int 恢复之戒 = RINGS + 14;
        public static final int 极肚之戒 = RINGS + 15;

        static {
            assignIconRect(RING_ACCURACY, 7);
            assignIconRect(RING_ARCANA, 7);
            assignIconRect(RING_ELEMENTS, 7);
            assignIconRect(RING_ENERGY, 7, 5);
            assignIconRect(RING_EVASION, 7);
            assignIconRect(RING_FORCE, 5, 6);
            assignIconRect(RING_FUROR, 7, 6);
            assignIconRect(RING_HASTE, 6);
            assignIconRect(RING_MIGHT, 7);
            assignIconRect(RING_SHARPSHOOT, 7);
            assignIconRect(RING_TENACITY, 6);
            assignIconRect(RING_WEALTH, 7, 6);
            assignIconRect(魔攻之戒,6);
            assignIconRect(装甲之戒,6);
            assignIconRect(恢复之戒,6,7);
            assignIconRect(极肚之戒,6,7);
        }

        //16 free slots

        private static final int SCROLLS = xy(0, 2);  //16 slots
        public static final int SCROLL_UPGRADE = SCROLLS + 0;
        public static final int SCROLL_IDENTIFY = SCROLLS + 1;
        public static final int SCROLL_REMCURSE = SCROLLS + 2;
        public static final int SCROLL_MIRRORIMG = SCROLLS + 3;
        public static final int SCROLL_RECHARGE = SCROLLS + 4;
        public static final int SCROLL_TELEPORT = SCROLLS + 5;
        public static final int SCROLL_LULLABY = SCROLLS + 6;
        public static final int SCROLL_MAGICMAP = SCROLLS + 7;
        public static final int SCROLL_RAGE = SCROLLS + 8;
        public static final int SCROLL_RETRIB = SCROLLS + 9;
        public static final int SCROLL_TERROR = SCROLLS + 10;
        public static final int SCROLL_TRANSMUTE = SCROLLS + 11;

        static {
            assignIconRect(SCROLL_UPGRADE, 7);
            assignIconRect(SCROLL_IDENTIFY, 4, 7);
            assignIconRect(SCROLL_REMCURSE, 7);
            assignIconRect(SCROLL_MIRRORIMG, 7, 5);
            assignIconRect(SCROLL_RECHARGE, 7, 5);
            assignIconRect(SCROLL_TELEPORT, 7);
            assignIconRect(SCROLL_LULLABY, 7, 6);
            assignIconRect(SCROLL_MAGICMAP, 7);
            assignIconRect(SCROLL_RAGE, 6);
            assignIconRect(SCROLL_RETRIB, 5, 6);
            assignIconRect(SCROLL_TERROR, 5, 7);
            assignIconRect(SCROLL_TRANSMUTE, 7);
        }

        private static final int EXOTIC_SCROLLS = xy(0, 3);  //16 slots
        public static final int SCROLL_ENCHANT = EXOTIC_SCROLLS + 0;
        public static final int SCROLL_DIVINATE = EXOTIC_SCROLLS + 1;
        public static final int SCROLL_ANTIMAGIC = EXOTIC_SCROLLS + 2;
        public static final int SCROLL_PRISIMG = EXOTIC_SCROLLS + 3;
        public static final int SCROLL_MYSTENRG = EXOTIC_SCROLLS + 4;
        public static final int SCROLL_PASSAGE = EXOTIC_SCROLLS + 5;
        public static final int SCROLL_SIREN = EXOTIC_SCROLLS + 6;
        public static final int SCROLL_FORESIGHT = EXOTIC_SCROLLS + 7;
        public static final int SCROLL_CHALLENGE = EXOTIC_SCROLLS + 8;
        public static final int SCROLL_PSIBLAST = EXOTIC_SCROLLS + 9;
        public static final int SCROLL_DREAD = EXOTIC_SCROLLS + 10;
        public static final int SCROLL_METAMORPH = EXOTIC_SCROLLS + 11;

        static {
            assignIconRect(SCROLL_ENCHANT, 7);
            assignIconRect(SCROLL_DIVINATE, 7, 6);
            assignIconRect(SCROLL_ANTIMAGIC, 7);
            assignIconRect(SCROLL_PRISIMG, 5, 7);
            assignIconRect(SCROLL_MYSTENRG, 7, 5);
            assignIconRect(SCROLL_PASSAGE, 5);
            assignIconRect(SCROLL_SIREN, 7, 6);
            assignIconRect(SCROLL_FORESIGHT, 7, 5);
            assignIconRect(SCROLL_CHALLENGE, 7);
            assignIconRect(SCROLL_PSIBLAST, 5, 6);
            assignIconRect(SCROLL_DREAD, 5, 7);
            assignIconRect(SCROLL_METAMORPH, 7);
        }

        //16 free slots

        private static final int POTIONS = xy(0, 5);  //16 slots
        public static final int POTION_STRENGTH = POTIONS + 0;
        public static final int POTION_HEALING = POTIONS + 1;
        public static final int POTION_MINDVIS = POTIONS + 2;
        public static final int POTION_FROST = POTIONS + 3;
        public static final int POTION_LIQFLAME = POTIONS + 4;
        public static final int POTION_TOXICGAS = POTIONS + 5;
        public static final int POTION_HASTE = POTIONS + 6;
        public static final int POTION_INVIS = POTIONS + 7;
        public static final int POTION_LEVITATE = POTIONS + 8;
        public static final int POTION_PARAGAS = POTIONS + 9;
        public static final int POTION_PURITY = POTIONS + 10;
        public static final int POTION_EXP = POTIONS + 11;

        static {
            assignIconRect(POTION_STRENGTH, 7);
            assignIconRect(POTION_HEALING, 6, 7);
            assignIconRect(POTION_MINDVIS, 7, 5);
            assignIconRect(POTION_FROST, 7);
            assignIconRect(POTION_LIQFLAME, 5, 7);
            assignIconRect(POTION_TOXICGAS, 7);
            assignIconRect(POTION_HASTE, 6);
            assignIconRect(POTION_INVIS, 5, 7);
            assignIconRect(POTION_LEVITATE, 6, 7);
            assignIconRect(POTION_PARAGAS, 7);
            assignIconRect(POTION_PURITY, 5, 7);
            assignIconRect(POTION_EXP, 7);
        }

        private static final int EXOTIC_POTIONS = xy(0, 6);  //16 slots
        public static final int POTION_MASTERY = EXOTIC_POTIONS + 0;
        public static final int POTION_SHIELDING = EXOTIC_POTIONS + 1;
        public static final int POTION_MAGISIGHT = EXOTIC_POTIONS + 2;
        public static final int POTION_SNAPFREEZ = EXOTIC_POTIONS + 3;
        public static final int POTION_DRGBREATH = EXOTIC_POTIONS + 4;
        public static final int POTION_CORROGAS = EXOTIC_POTIONS + 5;
        public static final int POTION_STAMINA = EXOTIC_POTIONS + 6;
        public static final int POTION_SHROUDFOG = EXOTIC_POTIONS + 7;
        public static final int POTION_STRMCLOUD = EXOTIC_POTIONS + 8;
        public static final int POTION_EARTHARMR = EXOTIC_POTIONS + 9;
        public static final int POTION_CLEANSE = EXOTIC_POTIONS + 10;
        public static final int POTION_DIVINE = EXOTIC_POTIONS + 11;

        static {
            assignIconRect(POTION_MASTERY, 7);
            assignIconRect(POTION_SHIELDING, 6);
            assignIconRect(POTION_MAGISIGHT, 7, 5);
            assignIconRect(POTION_SNAPFREEZ, 7);
            assignIconRect(POTION_DRGBREATH, 7);
            assignIconRect(POTION_CORROGAS, 7);
            assignIconRect(POTION_STAMINA, 6);
            assignIconRect(POTION_SHROUDFOG, 7);
            assignIconRect(POTION_STRMCLOUD, 7);
            assignIconRect(POTION_EARTHARMR, 6);
            assignIconRect(POTION_CLEANSE, 7);
            assignIconRect(POTION_DIVINE, 7);
        }
        public static final int 水爆 = xy(0, 8);
        public static final int 冰暴=水爆+1;
        public static final int 淤泥=水爆+2;
        public static final int 炼狱=水爆+3;
        public static final int 雷鸣=水爆+4;
        public static final int 紊乱=水爆+5;
        static {
            assignIconRect(水爆, 7);
            assignIconRect(冰暴,7);
            assignIconRect(淤泥,5,4);

            assignIconRect(炼狱,7);
            assignIconRect(雷鸣,4,7);
            assignIconRect(紊乱,4,7);
        }
        public static final int 羽落 = xy(0, 9);
        public static final int 根骨 = 羽落+1;
        public static final int 永生 = 羽落+2;
        public static final int 毒粹 = 羽落+3;
        public static final int 晶触 = 羽落+4;
        public static final int 圣愈 = 羽落+5;
        public static final int 龙血 = 羽落+6;
        public static final int 抗魔 = 羽落+7;
        public static final int 水灵 = 羽落+8;
        public static final int 玄武 = 羽落+9;
        public static final int 血怒 = 羽落+10;
        public static final int 圣魄 = 羽落+11;
        public static final int 暴刹 = 羽落+12;
        public static final int 巨物 = 羽落+13;

        static {
            assignIconRect(羽落, 6,7);
            assignIconRect(根骨, 7);
            assignIconRect(永生, 7,6);
            assignIconRect(毒粹, 5,6);
            assignIconRect(晶触, 7);
            assignIconRect(圣愈, 6,7);
            assignIconRect(抗魔, 7);
            assignIconRect(水灵, 6,7);
            assignIconRect(玄武, 6);
            assignIconRect(血怒, 5);
            assignIconRect(圣魄, 5,7);
            assignIconRect(暴刹, 5,7);
            assignIconRect(巨物, 5,7);
        }
        public static final int 炼金 = xy(0, 11);  //16 slots
        public static final int 强能 = 炼金+1;
        public static final int 无序 = 炼金+2;
        public static final int 念力 = 炼金+3;
        public static final int 唤魔 = 炼金+4;
        public static final int 转换 = 炼金+5;
        public static final int 陷阱 = 炼金+6;
        public static final int 转移 = 炼金+7;
        public static final int 注魔 = 炼金+8;
        public static final int 诅咒 = 炼金+9;
        public static final int 返回 = 炼金+10;
        public static final int 结金 = 炼金+11;
        public static final int 结能 = 炼金+12;
        public static final int 清洁 = 炼金+13;
        public static final int 箱引 = 炼金+14;
        public static final int 分解 = 炼金+15;
        static {
            assignIconRect(炼金, 5);
            assignIconRect(强能, 7);
            assignIconRect(无序, 4,7);
            assignIconRect(念力, 5,6);
            assignIconRect(唤魔, 5,7);

            assignIconRect(转换, 5);
            assignIconRect(陷阱, 5);
            assignIconRect(转移, 7);
            assignIconRect(注魔, 7);
            assignIconRect(诅咒, 7);
            assignIconRect(返回, 7,6);
            assignIconRect(结金, 5);
            assignIconRect(结能, 5);
            assignIconRect(清洁, 4,7);
            assignIconRect(箱引, 7,6);
            assignIconRect(分解, 5,8);
        }
        public static final int 六神之戒 = xy(0, 13);  //16 slots
        public static final int 强健之戒=六神之戒+1;
        public static final int 钢壁之戒=六神之戒+2;
        public static final int 身法之戒=六神之戒+3;
        public static final int 府备之戒=六神之戒+4;
        public static final int 汲取之戒=六神之戒+5;
        public static final int 神知之戒=六神之戒+6;
        public static final int 镜钓之戒=六神之戒+7;
        public static final int 利害之戒=六神之戒+8;
        public static final int 破防之戒=六神之戒+9;
        public static final int 杀戮之戒=六神之戒+10;
        public static final int 丛林之戒=六神之戒+11;
        public static final int 法爆之戒=六神之戒+12;
        public static final int 仓鼠之戒=六神之戒+13;
        public static final int 果刚之戒=六神之戒+14;
        public static final int 门神之戒=六神之戒+15;

        static {
            assignIconRect(六神之戒, 6,7);
            assignIconRect(强健之戒, 7,6);
            assignIconRect(钢壁之戒,6);
            assignIconRect(身法之戒,6);
            assignIconRect(府备之戒,5,6);
            assignIconRect(汲取之戒,6,7);
            assignIconRect(神知之戒,7,5);
            assignIconRect(镜钓之戒,8,6);
            assignIconRect(利害之戒,7,6);
            assignIconRect(破防之戒,6);
            assignIconRect(杀戮之戒,6);
            assignIconRect(丛林之戒,7,6);
            assignIconRect(法爆之戒,6);
            assignIconRect(仓鼠之戒,8,5);
            assignIconRect(果刚之戒,5,6);
            assignIconRect(门神之戒,6,8);
        }

        public static final int 银星 = xy(0, 14);  //16 slots
        public static final int 金星=银星+1;
        public static final int 铱星=银星+2;

        static {
            assignIconRect(银星, 8);
            assignIconRect(金星, 8);
            assignIconRect(铱星, 8);
        }

        //16 free slots

    }
    //endregion

    //region 32x32 MaxItem
    public static class maxitem {

        private static final int WIDTH = 32;
        public static final int SIZE = 32;

        public static TextureFilm film = new TextureFilm(Assets.Sprites.MAXITEMS, SIZE, SIZE);

        private static int xy(int x, int y) {
            return x + WIDTH * y;
        }

        private static void assignItemRect(int item, int wh) {
            int x = (item % WIDTH) * SIZE;
            int y = (item / WIDTH) * SIZE;
            film.add(item, x, y, x + wh, y + wh);
        }

        private static void assignItemRect(int item, int width, int height) {
            int x = (item % WIDTH) * SIZE;
            int y = (item / WIDTH) * SIZE;
            film.add(item, x, y, x + width, y + height);
        }

        private static final int 子弹 = xy(0, 0);  //16 slots
        public static final int 口径50子弹=子弹+0;
        public static final int 口径545子弹=子弹+1;
        public static final int 口径58子弹=子弹+2;
        public static final int 口径762子弹=子弹+3;
        public static final int 口径300子弹=子弹+4;
        public static final int 口径12号子弹=子弹+5;
        static {
            assignItemRect(口径50子弹,18,6);
            assignItemRect(口径545子弹,25,6);
            assignItemRect(口径58子弹,26,6);
            assignItemRect(口径762子弹,24,5);
            assignItemRect(口径300子弹,31,6);
            assignItemRect(口径12号子弹,29,10);
        }

        private static final int MAXITEM1 = xy(0, 1);  //16 slots
        public static final int 毛瑟=MAXITEM1+0;
        static {

            assignItemRect(毛瑟,21,14);
        }
        private static final int MAXITEM2 = xy(0, 2);  //16 slots
        public static final int 沙鹰=MAXITEM2+0;
        public static final int MP5=MAXITEM2+1;
        public static final int 双管猎枪=MAXITEM2+2;
        public static final int 汤姆逊=MAXITEM2+3;
        static {
            assignItemRect(沙鹰,19,13);
            assignItemRect(MP5,19,9);
            assignItemRect(双管猎枪,31,9);
            assignItemRect(汤姆逊,21,8);
        }
        private static final int MAXITEM3 = xy(0, 3);  //16 slots
        public static final int M4A1=MAXITEM3+0;
        public static final int AK47=MAXITEM3+1;
        public static final int QBZ95=MAXITEM3+2;
        public static final int M16=MAXITEM3+3;
        static {
            assignItemRect(M4A1, 26,11);
            assignItemRect(AK47, 23,7);
            assignItemRect(QBZ95, 27,11);
            assignItemRect(M16, 32,11);
        }
        private static final int MAXITEM4 = xy(0, 4);  //16 slots
        public static final int 霰弹枪=MAXITEM4+0;
        public static final int 枪98K=MAXITEM4+1;
        public static final int AWM=MAXITEM4+2;
        static {
            assignItemRect(霰弹枪, 24,8);
            assignItemRect(枪98K,32,6);
            assignItemRect(AWM,28,10);
        }
        private static final int MAXITEM5 = xy(0, 5);  //16 slots
        public static final int 火炮=MAXITEM5+0;
        public static final int 四管火箭炮=MAXITEM5+1;
        public static final int 金币枪=MAXITEM5+2;
        static {
            assignItemRect(火炮, 23,8);
            assignItemRect(四管火箭炮, 27,14);
            assignItemRect(金币枪,24,7);
        }

        private static final int MJ = xy(0, 6);  //16 slots
        public static final int 糖棒剑=MJ+0;
        public static final int 种子弯刀=MJ+1;
        public static final int 无头骑士剑=MJ+2;
        public static final int 末地烛剑=MJ+3;
        public static final int 星怒 =MJ+4;
        static {
            assignItemRect(糖棒剑, 21,32);
            assignItemRect(种子弯刀, 20,32);
            assignItemRect(无头骑士剑, 25);
            assignItemRect(末地烛剑, 6,22);
            assignItemRect(星怒, 19);
        }
        private static final int ITEM = xy(0, 7);  //16 slots
        public static final int 阴阳丝袜=ITEM+1;
        public static final int 阴阳猫袜=ITEM+3;


        static {//18/22
            assignItemRect(阴阳丝袜, 22,32);
            assignItemRect(阴阳猫袜, 22,32);
        }

    }
    //endregion
}
