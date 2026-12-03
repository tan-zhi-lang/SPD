package com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FlavourBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.SSS级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.SS级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.S级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.塔防史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.彩虹史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.斑马史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.白史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.究极史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.粉史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.紫史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.红史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.绿史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.蓝史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.超级史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.铅史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.陶瓷史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.黄史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.塔防.黑史莱姆;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.windows.Wnd选择阵法;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.noosa.Game;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.Callback;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Reflection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

public class 塔防波次 extends FlavourBuff {


    public boolean 首次开始波次= false;
    public boolean 能切换楼层= false;
    public int 生成速度 = 0;
    public int 波次 = 0;
    public int 组号 = 0;
    public int 组内已生成 = 0;
    //已提示过说明的特殊属性，保证每种属性说明只显示一次
    public HashSet<String> 已显示属性 = new HashSet<>();

    public static void 结晶(int target) {
        Game.runOnRenderThread(new Callback() {
            @Override
            public void call() {
                Char enemy = Actor.findChar(target);
                if (enemy == null) {
                    Game.runOnRenderThread(() -> {
                        GameScene.show(new Wnd选择阵法(target,Dungeon.hero));
                    });
                }
            }
        });
    }

    public static void 开始波次(Hero hero) {
        塔防波次 t = hero.buff(塔防波次.class);
        if (t == null || t.能切换楼层) return;
        if (t.波次 == 0 && !t.首次开始波次) {
            t.波次++;
            GLog.w("第" + t.波次 + "波！" + t.波次怪物名(t.波次));
            t.特殊怪提示(t.波次);
            t.首次开始波次= true;
        }
    }

    //波次开始时提示带强化/迷彩/重生属性的怪，每种属性的说明只提示一次
    private void 特殊怪提示(int 波次号) {
        for (塔防史莱姆 模板 : 本层表()[波次号-1]) {
            if (模板.Camouflage && 已显示属性.add("迷彩")) {
                String 名 = 模板.name();
                String 说明 = 模板.属性描述();
                Game.runOnRenderThread(() -> GameScene.show(new WndOptions(名,说明,"确定")));
            }
            if (模板.强化 && 已显示属性.add("强化")) {
                String 名 = 模板.name();
                String 说明 = 模板.属性描述();
                Game.runOnRenderThread(() -> GameScene.show(new WndOptions(名, 说明, "确定")));
            }
            if (模板.重生 && 已显示属性.add("重生")) {
                String 名 = 模板.name();
                String 说明 = 模板.属性描述();
                Game.runOnRenderThread(() -> GameScene.show(new WndOptions(名, 说明, "确定")));
            }
        }
    }

    //波次开始时汇总该波怪物名字(按种类合并数量)提示给玩家
    private String 波次怪物名(int 波次号) {
        LinkedHashMap<String, Integer> 名单 = new LinkedHashMap<>();
        for (塔防史莱姆 模板 : 本层表()[波次号-1]) {
            String 名 = 模板.name();
            名单.put(名, 名单.getOrDefault(名, 0) + 模板.死亡分裂数量);
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : 名单.entrySet()) {
            if (sb.length() > 0) sb.append("、");
            sb.append(e.getKey()).append("×").append(e.getValue());
        }
        return sb.length() > 0 ? " " + sb : "";
    }

    @Override
    public boolean act() {
        if (target instanceof Hero&&Dungeon.更改玩法(更改玩法.塔防地牢)&&首次开始波次) {
            刷怪();
        }
        spend(1);
        return true;
    }

    private static final 塔防史莱姆[][][] 刷怪表 = {
            {},
            {},
            {},
            {},
			//region 140标准
			{
    // ============================================================
    // 史莱姆塔防 - BTD6 默认回合列表（1-140 波）
    // 属性链式调用：.迷彩() / .重生() / .强化()
    // ============================================================
    // 第 1 回合
    {new 红史莱姆(20),},
    // 第 2 回合
    {new 红史莱姆(35),},
    // 第 3 回合
    {new 红史莱姆(10), new 蓝史莱姆(5), new 红史莱姆(15),},
    // 第 4 回合
    {new 红史莱姆(25), new 蓝史莱姆(18), new 红史莱姆(10),},
    // 第 5 回合
    {new 蓝史莱姆(12), new 红史莱姆(5), new 蓝史莱姆(15),},
    // 第 6 回合
    {new 绿史莱姆(4), new 红史莱姆(15), new 蓝史莱姆(15),},
    // 第 7 回合
    {new 蓝史莱姆(10), new 绿史莱姆(5), new 红史莱姆(20), new 蓝史莱姆(10),},
    // 第 8 回合
    {new 蓝史莱姆(20), new 绿史莱姆(2), new 红史莱姆(10), new 绿史莱姆(12),},
    // 第 9 回合
    {new 绿史莱姆(30),},
    // 第 10 回合
    {new 蓝史莱姆(60), new 蓝史莱姆(20), new 蓝史莱姆(22),},
    // 第 11 回合
    {new 黄史莱姆(3), new 绿史莱姆(12), new 蓝史莱姆(10), new 红史莱姆(10),},
    // 第 12 回合
    {new 绿史莱姆(10), new 蓝史莱姆(15), new 黄史莱姆(5),},
    // 第 13 回合
    {new 蓝史莱姆(50), new 绿史莱姆(23),},
    // 第 14 回合
    {new 红史莱姆(18), new 蓝史莱姆(5), new 绿史莱姆(5), new 黄史莱姆(4),
            new 红史莱姆(31), new 蓝史莱姆(10), new 绿史莱姆(5), new 黄史莱姆(5),},
    // 第 15 回合
    {new 红史莱姆(20), new 蓝史莱姆(15), new 绿史莱姆(12), new 黄史莱姆(10), new 粉史莱姆(5),},
    // 第 16 回合
    {new 绿史莱姆(20), new 绿史莱姆(20), new 黄史莱姆(8),},
    // 第 17 回合
    {new 黄史莱姆(12),},
    // 第 18 回合
    {new 绿史莱姆(60), new 绿史莱姆(20),},
    // 第 19 回合
    {new 绿史莱姆(10), new 黄史莱姆(5), new 粉史莱姆(15), new 黄史莱姆(4),},
    // 第 20 回合
    {new 黑史莱姆(6),},
    // 第 21 回合
    {new 黄史莱姆(40), new 粉史莱姆(10), new 粉史莱姆(4),},
    // 第 22 回合
    {new 白史莱姆(16),},
    // 第 23 回合
    {new 黑史莱姆(7), new 白史莱姆(7),},
    // 第 24 回合（迷彩绿 1 + 蓝 20）
    {new 绿史莱姆(1).Camouflage(), new 蓝史莱姆(20),},
    // 第 25 回合
    {new 黄史莱姆(38), new 紫史莱姆(10),},
    // 第 26 回合
    {new 粉史莱姆(23), new 斑马史莱姆(4),},
    // 第 27 回合
    {new 红史莱姆(100), new 蓝史莱姆(60), new 绿史莱姆(45), new 黄史莱姆(45),},
    // 第 28 回合
    {new 铅史莱姆(6),},
    // 第 29 回合
    {new 黄史莱姆(50), new 黄史莱姆(23),},
    // 第 30 回合
    {new 铅史莱姆(9),},
    // 第 31 回合
    {new 黑史莱姆(8), new 白史莱姆(8), new 斑马史莱姆(8), new 斑马史莱姆(3),},
    // 第 32 回合
    {new 黑史莱姆(15), new 白史莱姆(20), new 紫史莱姆(10),},
    // 第 33 回合（20 迷彩红 + 13 迷彩黄）
    {new 红史莱姆(20).Camouflage(), new 黄史莱姆(13).Camouflage(),},
    // 第 34 回合
    {new 黄史莱姆(160), new 斑马史莱姆(6),},
    // 第 35 回合
    {new 白史莱姆(25), new 彩虹史莱姆(5), new 黑史莱姆(15), new 黑史莱姆(30),},
    // 第 36 回合（30 迷彩再生绿）
    {new 黑史莱姆(18), new 绿史莱姆(30).Camouflage().重生(), new 黑史莱姆(18),
            new 绿史莱姆(30).Camouflage().重生(), new 黑史莱姆(27),},
    // 第 37 回合（14 迷彩白）
    {new 黑史莱姆(25), new 白史莱姆(25), new 铅史莱姆(15), new 斑马史莱姆(10),
            new 白史莱姆(14).Camouflage(),},
    // 第 38 回合
    {new 白史莱姆(17), new 黑史莱姆(19), new 铅史莱姆(14), new 斑马史莱姆(10),
            new 陶瓷史莱姆(2),},
    // 第 39 回合（3 再生彩虹）
    {new 黑史莱姆(10), new 白史莱姆(10), new 斑马史莱姆(20), new 彩虹史莱姆(18),
            new 彩虹史莱姆(3).重生(),},
    // 第 40 回合
    {new S级史莱姆(1),},
    // 第 41 回合
    {new 黑史莱姆(60), new 斑马史莱姆(60),},
    // 第 42 回合（6 再生彩虹 + 5 迷彩彩虹）
    {new 彩虹史莱姆(6).重生(), new 彩虹史莱姆(5).Camouflage(),},
    // 第 43 回合
    {new 彩虹史莱姆(10), new 陶瓷史莱姆(7),},
    // 第 44 回合
    {new 斑马史莱姆(10), new 斑马史莱姆(10), new 斑马史莱姆(10),
            new 斑马史莱姆(10), new 斑马史莱姆(10),},
    // 第 45 回合（25 彩虹 + 10 迷彩紫 + 180 粉 + 4 强化铅）
    {new 彩虹史莱姆(25), new 紫史莱姆(10).Camouflage(), new 粉史莱姆(180),
            new 铅史莱姆(4).强化(),},
    // 第 46 回合（6 强化陶瓷）
    {new 陶瓷史莱姆(6).强化(),},
    // 第 47 回合（12 陶瓷 + 70 迷彩粉）
    {new 陶瓷史莱姆(12), new 粉史莱姆(70).Camouflage(),},
    // 第 48 回合（40 重生粉 + 30 迷彩重生紫 + 40 彩虹 + 3 强化陶瓷）
    {new 粉史莱姆(40).重生(), new 紫史莱姆(30).Camouflage().重生(), new 彩虹史莱姆(40),
            new 陶瓷史莱姆(3).强化(),},
    // 第 49 回合（343 绿 + 10 再生彩虹 + 20 斑马 + 10 彩虹 + 15 彩虹）
    {new 绿史莱姆(343), new 彩虹史莱姆(10).重生(), new 斑马史莱姆(20),
            new 彩虹史莱姆(10), new 彩虹史莱姆(15),},
    // 第 50 回合（8 强化铅 + 8 绿 + 20 红 + 20 陶瓷 + 2 S级）
    {new S级史莱姆(1), new 铅史莱姆(8).强化(), new 绿史莱姆(8), new 红史莱姆(20),
            new 陶瓷史莱姆(20), new S级史莱姆(1),},
    // 第 51 回合（30 迷彩陶瓷 + 15 再生彩虹）
    {new 陶瓷史莱姆(30).Camouflage(), new 彩虹史莱姆(15).重生(),},
    // 第 52 回合
    {new 彩虹史莱姆(25), new S级史莱姆(1), new 陶瓷史莱姆(5),
            new S级史莱姆(1), new 陶瓷史莱姆(5),},
    // 第 53 回合（7 陶瓷 + 3 S级）
    {new 陶瓷史莱姆(7), new S级史莱姆(1), new S级史莱姆(1), new S级史莱姆(1),},
    // 第 54 回合（5 + 1 + 1 S级）
    {new S级史莱姆(5), new S级史莱姆(1), new S级史莱姆(1),},
    // 第 55 回合
    {new 陶瓷史莱姆(10), new 陶瓷史莱姆(10), new 陶瓷史莱姆(10),
            new 陶瓷史莱姆(15), new S级史莱姆(1),},
    // 第 56 回合（40 迷彩彩虹 + 1 S级）
    {new 彩虹史莱姆(40).Camouflage(), new S级史莱姆(1),},
    // 第 57 回合（40 彩虹 + 2 + 18 陶瓷 + 2 S级）
    {new S级史莱姆(2), new 陶瓷史莱姆(18), new S级史莱姆(2),},
    // 第 58 回合
    {new S级史莱姆(5), new 陶瓷史莱姆(15), new 陶瓷史莱姆(10),},
    // 第 59 回合（20 + 21 + 15 陶瓷）
    {new 陶瓷史莱姆(20), new 陶瓷史莱姆(21), new 陶瓷史莱姆(15),},
    // 第 60 回合
    {new SS级史莱姆(1),},
    // 第 61 回合（150 再生斑马 + 5 S级）
    {new 斑马史莱姆(150).重生(), new S级史莱姆(5),},
    // 第 62 回合（26 陶瓷 + 5 S级 + 4 S级 + 20 陶瓷）
    {new 陶瓷史莱姆(26), new S级史莱姆(5), new S级史莱姆(4), new 陶瓷史莱姆(20),},
    // 第 63 回合（16 陶瓷 + 6 + 6 + 7 S级）
    {new 陶瓷史莱姆(16), new S级史莱姆(6), new S级史莱姆(6), new S级史莱姆(7),},
    // 第 64 回合（6 + 6 S级）
    {new S级史莱姆(6), new S级史莱姆(6),},
    // 第 65 回合（21 陶瓷 + 5 + 8 + 3 S级 + 2 SS级）
    {new 陶瓷史莱姆(21), new S级史莱姆(5), new S级史莱姆(8),
            new S级史莱姆(3), new SS级史莱姆(2),},
    // 第 66 回合
    {new S级史莱姆(2), new S级史莱姆(2), new S级史莱姆(4), new S级史莱姆(6),},
    // 第 67 回合
    {new S级史莱姆(4), new S级史莱姆(13), new S级史莱姆(4),},
    // 第 68 回合
    {new S级史莱姆(4), new SS级史莱姆(1),},
    // 第 69 回合（40 强化铅 + 40 再生黑 + 50 陶瓷 + 8 S级）
    {new 铅史莱姆(40).强化(), new 黑史莱姆(40).重生(), new 陶瓷史莱姆(50),
            new S级史莱姆(8),},
    // 第 70 回合（150 彩虹 + 120 迷彩再生白 + 6 + 4 S级）
    {new 彩虹史莱姆(150), new 白史莱姆(120).Camouflage().重生(),
            new S级史莱姆(6), new S级史莱姆(4),},
    // 第 71 回合（30 陶瓷 + 10 S级）
    {new 陶瓷史莱姆(30), new S级史莱姆(10),},
    // 第 72 回合（38 再生陶瓷 + 9 S级 + 2 SS级）
    {new 陶瓷史莱姆(38).重生(), new S级史莱姆(9), new SS级史莱姆(1), new SS级史莱姆(1),},
    // 第 73 回合（7 S级 + 2 SS级 + 1 S级）
    {new S级史莱姆(7), new SS级史莱姆(2), new S级史莱姆(1),},
    // 第 74 回合（8 + 25 + 20 S级 + 1 SS级）
    {new S级史莱姆(8), new S级史莱姆(25), new SS级史莱姆(1), new S级史莱姆(20),},
    // 第 75 回合（1 SS级 + 14 强化铅 + 2 S级 + 3 SS级 + 14 强化铅 + 14 绿 + 4 S级 + 3 SS级）
    {new SS级史莱姆(1), new 铅史莱姆(14).强化(), new S级史莱姆(2), new SS级史莱姆(3),
            new 铅史莱姆(14).强化(), new 绿史莱姆(14), new S级史莱姆(4), new SS级史莱姆(3),},
    // 第 76 回合（60 再生陶瓷 + 15 S级）
    {new 陶瓷史莱姆(60).重生(), new S级史莱姆(15),},
    // 第 77 回合（11 S级 + 5 SS级）
    {new S级史莱姆(11), new SS级史莱姆(5),},
    // 第 78 回合（150 彩虹 + 75 陶瓷 + 1 S级 + 80 紫 + 72 迷彩陶瓷 + 11+12+24 S级）
    {new 彩虹史莱姆(150), new 陶瓷史莱姆(75), new S级史莱姆(1), new 紫史莱姆(80),
            new 陶瓷史莱姆(72).Camouflage(), new S级史莱姆(11), new S级史莱姆(12),
            new SS级史莱姆(1), new 彩虹史莱姆(18), new S级史莱姆(24),},
    // 第 79 回合（500 再生彩虹 + 4 S级 + 2 强化S级 + 11+4+4 SS级）
    {new 彩虹史莱姆(500).重生(), new S级史莱姆(4), new S级史莱姆(2).强化(),
            new SS级史莱姆(11), new SS级史莱姆(4), new SS级史莱姆(4),},
    // 第 80 回合
    {new SSS级史莱姆(1),},
    // 第 81 回合（9 + 8 = 17 个 BFB）
    {new SS级史莱姆(9), new SS级史莱姆(8),},
    // 第 82 回合（10 BFB + 5 强化 BFB）
    {new SS级史莱姆(10), new SS级史莱姆(5).强化(),},
    // 第 83 回合（40 陶瓷 + 40 再生陶瓷 + 40 强化陶瓷 + 30 S级）
    {new 陶瓷史莱姆(40), new 陶瓷史莱姆(40).重生(), new 陶瓷史莱姆(40).强化(),
            new S级史莱姆(30),},
    // 第 84 回合（50 S级 + 10 SS级）
    {new S级史莱姆(50), new SS级史莱姆(10),},
    // 第 85 回合（2 个 ZOMG）
    {new SSS级史莱姆(2),},
    // 第 86 回合（5 强化 BFB）
    {new SS级史莱姆(5).强化(),},
    // 第 87 回合（4 个 ZOMG）
    {new SSS级史莱姆(4),},
    // 第 88 回合（8 BFB + 18 S级 + 2 ZOMG）
    {new SS级史莱姆(8), new S级史莱姆(18), new SSS级史莱姆(2),},
    // 第 89 回合（20 强化 S级 + 8 强化 SS级）
    {new S级史莱姆(20).强化(), new SS级史莱姆(8).强化(),},
    // 第 90 回合（50 强化迷彩再生铅 + 3 迷彩 DDT）
    {new 铅史莱姆(50).Camouflage().重生().强化(),
            new 超级史莱姆(3).Camouflage(),},
    // 第 91 回合（100 强化陶瓷 + 20 SS级）
    {new 陶瓷史莱姆(100).强化(), new SS级史莱姆(20),},
    // 第 92 回合（50 强化 S级 + 4 ZOMG）
    {new S级史莱姆(50).强化(), new SSS级史莱姆(4),},
    // 第 93 回合（10 强化 BFB + 6 迷彩 DDT）
    {new SS级史莱姆(10).强化(), new 超级史莱姆(6).Camouflage(),},
    // 第 94 回合（25 SS级 + 6 SSS级）
    {new SS级史莱姆(25), new SSS级史莱姆(6),},
    // 第 95 回合（500 迷彩再生紫 + 250 迷彩再生强化铅 + 50 强化 S级 + 30 迷彩 DDT）
    {new 紫史莱姆(500).Camouflage().重生(),
            new 铅史莱姆(250).Camouflage().重生().强化(),
            new S级史莱姆(50).强化(),
            new 超级史莱姆(30).Camouflage(),},
    // 第 96 回合（10+7+10+7+10 SS级 + 6 SSS级）
    {new SS级史莱姆(10), new SS级史莱姆(7), new SS级史莱姆(10),
            new SS级史莱姆(7), new SS级史莱姆(10), new SSS级史莱姆(6),},
    // 第 97 回合（2 强化 ZOMG）
    {new SSS级史莱姆(2).强化(),},
    // 第 98 回合（30 强化 BFB + 8 ZOMG + 11+8 SSS级）
    {new SS级史莱姆(30).强化(), new SSS级史莱姆(8),
            new SSS级史莱姆(11), new SSS级史莱姆(8),},
    // 第 99 回合（60 S级 + 9 强化迷彩 DDT）
    {new S级史莱姆(60), new 超级史莱姆(9).Camouflage().强化(),},
    // 第 100 回合
    {new 究极史莱姆(1),},
    // 第 101 回合（250 紫 + 10 强化 S级 + 50 强化陶瓷 + 200 紫）
    {new 紫史莱姆(250), new S级史莱姆(10).强化(), new 陶瓷史莱姆(50).强化(),
            new 紫史莱姆(200),},
    // 第 102 回合（1 ZOMG + 1 强化 ZOMG + 18 迷彩 DDT + 3 SS级 + 2 强化 ZOMG + 12 强化迷彩 DDT + 3 强化 SS级）
    {new SSS级史莱姆(1), new SSS级史莱姆(1).强化(), new 超级史莱姆(18).Camouflage(),
            new SS级史莱姆(3), new SSS级史莱姆(2).强化(),
            new 超级史莱姆(12).Camouflage().强化(), new SS级史莱姆(3).强化(),},
    // 第 103 回合（10 强化 ZOMG + 100 S级 + 64 紫 + 50 强化 S级 + 66 紫 + 68 紫）
    {new SSS级史莱姆(10).强化(), new S级史莱姆(100), new 紫史莱姆(64),
            new S级史莱姆(50).强化(), new 紫史莱姆(66), new 紫史莱姆(68),},
    // 第 104 回合（150 强化 S级 + 10 SS级 + 100 强化铅 + 8 SS级 + 100 紫 + 7 SS级 + 100 陶瓷 + 5 强化 SS级 + 100 强化铅 + 4 强化 SS级 + 100 紫 + 5 强化 SS级 + 100 陶瓷 + 25 S级）
    {new S级史莱姆(150).强化(), new SS级史莱姆(10), new 铅史莱姆(100).强化(),
            new SS级史莱姆(8), new 紫史莱姆(100), new SS级史莱姆(7),
            new 陶瓷史莱姆(100), new SS级史莱姆(5).强化(),
            new 铅史莱姆(100).强化(), new SS级史莱姆(4).强化(),
            new 紫史莱姆(100), new SS级史莱姆(5).强化(),
            new 陶瓷史莱姆(100), new S级史莱姆(25),},
    // 第 105 回合（100 陶瓷 + 25 强化铅 + 30 SS级 + 300 强化陶瓷）
    {new 陶瓷史莱姆(100), new 铅史莱姆(25).强化(), new SS级史莱姆(30),
            new 陶瓷史莱姆(300).强化(),},
    // 第 106 回合（21 迷彩 DDT + 18 迷彩 DDT + 15 迷彩 DDT + 12 强化迷彩 DDT + 9 强化迷彩 DDT + 6 强化迷彩 DDT + 12 迷彩 DDT）
    {new 超级史莱姆(21).Camouflage(), new 超级史莱姆(18).Camouflage(),
            new 超级史莱姆(15).Camouflage(), new 超级史莱姆(12).Camouflage().强化(),
            new 超级史莱姆(9).Camouflage().强化(), new 超级史莱姆(6).Camouflage().强化(),
            new 超级史莱姆(12).Camouflage(),},
    // 第 107 回合（100 强化陶瓷 + 444 迷彩紫 + 10 强化 ZOMG）
    {new 陶瓷史莱姆(100).强化(), new 紫史莱姆(444).Camouflage(),
            new SSS级史莱姆(10).强化(),},
    // 第 108 回合（9 ZOMG + 10 强化 ZOMG）
    {new SSS级史莱姆(9), new SSS级史莱姆(10).强化(),},
    // 第 109 回合（15 ZOMG + 15 紫 + 15 SS级 + 15 强化 S级）
    {new SSS级史莱姆(15), new 紫史莱姆(15), new SS级史莱姆(15),
            new S级史莱姆(15).强化(),},
    // 第 110 回合（4 强化 ZOMG + 2 ZOMG）
    {new SSS级史莱姆(4).强化(), new SSS级史莱姆(2),},
    // 第 111 回合（200 强化陶瓷 + 20 迷彩 DDT + 10 强化 SS级）
    {new 陶瓷史莱姆(200).强化(), new 超级史莱姆(20).Camouflage(),
            new SS级史莱姆(10).强化(),},
    // 第 112 回合（18 迷彩 DDT + 12 强化迷彩 DDT + 6 强化迷彩 DDT + 3 强化迷彩 DDT）
    {new 超级史莱姆(18).Camouflage(), new 超级史莱姆(12).Camouflage().强化(),
            new 超级史莱姆(6).Camouflage().强化(), new 超级史莱姆(3).Camouflage().强化(),},
    // 第 113 回合（30 强化 BFB + 20 ZOMG + 10 强化 ZOMG）
    {new SS级史莱姆(30).强化(), new SSS级史莱姆(20),
            new SSS级史莱姆(10).强化(),},
    // 第 114 回合（60 S级 + 12 SS级 + 8 SSS级）
    {new S级史莱姆(60), new SS级史莱姆(12), new SSS级史莱姆(8),},
    // 第 115 回合（25 强化 S级 + 15 强化 SS级 + 5 强化 ZOMG）
    {new S级史莱姆(25).强化(), new SS级史莱姆(15).强化(),
            new SSS级史莱姆(5).强化(),},
    // 第 116 回合（20 迷彩 DDT + 15 强化迷彩 DDT）
    {new 超级史莱姆(20).Camouflage(), new 超级史莱姆(15).Camouflage().强化(),},
    // 第 117 回合（50 强化 S级 + 8 SSS级）
    {new S级史莱姆(50).强化(), new SSS级史莱姆(8),},
    // 第 118 回合（40 强化陶瓷 + 30 强化 SS级）
    {new 陶瓷史莱姆(40).强化(), new SS级史莱姆(30).强化(),},
    // 第 119 回合（2 强化 ZOMG + 1 ZOMG）
    {new SSS级史莱姆(2).强化(), new SSS级史莱姆(1),},
    // 第 120 回合（3 强化 BAD）
    {new 究极史莱姆(3).强化(),},
    // 第 121 回合（15 强化 ZOMG + 20 强化 SS级）
    {new SSS级史莱姆(15).强化(), new SS级史莱姆(20).强化(),},
    // 第 122 回合（30 迷彩 DDT + 20 强化迷彩 DDT）
    {new 超级史莱姆(30).Camouflage(), new 超级史莱姆(20).Camouflage().强化(),},
    // 第 123 回合（12 强化 ZOMG + 40 强化 BFB）
    {new SSS级史莱姆(12).强化(), new SS级史莱姆(40).强化(),},
    // 第 124 回合（100 强化陶瓷 + 50 强化 S级）
    {new 陶瓷史莱姆(100).强化(), new S级史莱姆(50).强化(),},
    // 第 125 回合（8 强化 BAD）
    {new 究极史莱姆(8).强化(),},
    // 第 126 回合（20 强化 ZOMG + 30 强化迷彩 DDT）
    {new SSS级史莱姆(20).强化(), new 超级史莱姆(30).Camouflage().强化(),},
    // 第 127 回合（150 强化 S级 + 50 强化陶瓷）
    {new S级史莱姆(150).强化(), new 陶瓷史莱姆(50).强化(),},
    // 第 128 回合（18 强化 ZOMG + 12 强化 BFB）
    {new SSS级史莱姆(18).强化(), new SS级史莱姆(12).强化(),},
    // 第 129 回合（25 强化 BAD）
    {new 究极史莱姆(25).强化(),},
    // 第 130 回合（100 强化 S级 + 40 强化迷彩 DDT + 20 强化 ZOMG）
    {new S级史莱姆(100).强化(), new 超级史莱姆(40).Camouflage().强化(),
            new SSS级史莱姆(20).强化(),},
    // 第 131 回合（50 强化 SS级 + 30 强化 ZOMG）
    {new SS级史莱姆(50).强化(), new SSS级史莱姆(30).强化(),},
    // 第 132 回合（60 强化迷彩 DDT + 40 强化 ZOMG）
    {new 超级史莱姆(60).Camouflage().强化(), new SSS级史莱姆(40).强化(),},
    // 第 133 回合（15 强化 BAD）
    {new 究极史莱姆(15).强化(),},
    // 第 134 回合（100 强化 ZOMG + 50 强化 SS级）
    {new SSS级史莱姆(100).强化(), new SS级史莱姆(50).强化(),},
    // 第 135 回合（200 强化陶瓷 + 80 强化迷彩 DDT）
    {new 陶瓷史莱姆(200).强化(), new 超级史莱姆(80).Camouflage().强化(),},
    // 第 136 回合（96 强化 S级 + 24 强化 SS级）
    {new S级史莱姆(96).强化(), new SS级史莱姆(24).强化(),},
    // 第 137 回合（18 ZOMG + 24 BFB + 48 S级）
    {new SSS级史莱姆(18), new SS级史莱姆(24), new S级史莱姆(48),},
    // 第 138 回合（33+27+21 强化迷彩 DDT + 18+15+12 迷彩 DDT）
    {new 超级史莱姆(33).Camouflage().强化(), new 超级史莱姆(27).Camouflage().强化(),
            new 超级史莱姆(21).Camouflage().强化(),
            new 超级史莱姆(18).Camouflage(), new 超级史莱姆(15).Camouflage(), new 超级史莱姆(12).Camouflage(),},
    // 第 139 回合（109 S级 + 18 S级 + 18 强化 S级 + 18 S级 + 18 强化 S级 + 18 S级 + 18 强化 S级 + 18 S级 + 18 强化 S级）
    {new S级史莱姆(109), new S级史莱姆(18), new S级史莱姆(18).强化(),
            new S级史莱姆(18), new S级史莱姆(18).强化(), new S级史莱姆(18),
            new S级史莱姆(18).强化(), new S级史莱姆(18), new S级史莱姆(18).强化(),},
    // 第 140 回合（1 强化 BAD + 1 BAD）
    {new 究极史莱姆(1).强化(), new 究极史莱姆(1),},
            }
			//endregion
    };

    // 第1~4关复用第5关的表，但分别截至第40/65/90/115波
    private static final int[] 截至波数 = {40, 65, 90, 115};

    private 塔防史莱姆[][] 本层表() {
        int 层 = Dungeon.相对层数();
        if (层 <= 4) {
            return Arrays.copyOfRange(刷怪表[4], 0, Math.min(截至波数[层 - 1], 刷怪表[4].length));
        }
        return 刷怪表[Math.min(层, 刷怪表.length) - 1];
    }

    private void 刷怪() {
        生成速度++;

        if (波次 > 本层表().length) {
            if(Dungeon.hero.visibleEnemies()>1)return;
            首次开始波次= false;
            生成速度 = 0;
            波次 = 0;
            组号 = 0;
            组内已生成 = 0;
            能切换楼层= true;

            if(Dungeon.更改玩法(更改玩法.塔防地牢))
                Dungeon.energy = 650;

            Sample.INSTANCE.play(Assets.Sounds.BOSS);
            GLog.绿("胜利！前往下一层！");
            return;

        }
        if (!首次开始波次) return;

        塔防史莱姆[] 本波表 = 本层表()[Math.min(波次,本层表().length)-1];
        if (组号 >= 本波表.length) return;

        // 出口周围没有空位时暂时不刷，不消耗怪表
        boolean 有空位 = false;
        for (int ofs : PathFinder.NEIGHBOURS8) {
            int cell = Dungeon.level.exit() + ofs;
            if (Actor.findChar(cell) == null && !Dungeon.level.solid[cell] && Dungeon.level.passable[cell]) {
                有空位 = true;
                break;
            }
        }
        if (!有空位) return;

        塔防史莱姆 模板 = 本波表[组号];

        Mob mob = Reflection.newInstance(模板.getClass());
        GameScene.add(mob);
        ScrollOfTeleportation.周身瞬移(mob, Dungeon.level.exit());

        mob.aggro(Dungeon.hero);
        mob.beckon(Dungeon.hero.pos);


        //这波总体数量越大，每只怪移速越快
        int 波总数=0;
        for(塔防史莱姆 m:本波表)波总数+=m.死亡分裂数量;
        if(波总数>30)Buff.affect(mob,翻3倍移速1回合.class,1);
        else if(波总数>20)Buff.affect(mob,翻2倍移速1回合.class,1);

        组内已生成++;
        if (组内已生成 >= 模板.死亡分裂数量) {
            组号++;
            组内已生成 = 0;
            if (组号 >= 本波表.length) {
                波次++;
                组号 = 0;
                组内已生成 = 0;
                生成速度 = 0;
                if (波次 <= 本层表().length) {
                    Sample.INSTANCE.play(Assets.Sounds.BOSS);
                    GLog.w("第" + 波次 + "波！" + 波次怪物名(波次));
                    特殊怪提示(波次);
                    if(波次>1)
                    Dungeon.energy(100+波次);
                }
            }
        }
    }

    private static final String 首次开始波次x= "首次开始波次";
    private static final String 能切换楼层x= "能切换楼层";
    private static final String 生成速度x = "塔防地牢生成速度";
    private static final String 波次x = "塔防地牢波次";
    private static final String 组号x = "塔防地牢组号";
    private static final String 组内已生成x = "塔防地牢组内已生成";
    private static final String 已显示属性x = "塔防地牢已显示属性";

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put(首次开始波次x,首次开始波次);
        bundle.put(能切换楼层x,能切换楼层);
        bundle.put(生成速度x, 生成速度);
        bundle.put(波次x, 波次);
        bundle.put(组号x, 组号);
        bundle.put(组内已生成x, 组内已生成);
        bundle.put(已显示属性x, 已显示属性.toArray(new String[0]));
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        首次开始波次= bundle.getBoolean(首次开始波次x);
        能切换楼层= bundle.getBoolean(能切换楼层x);
        生成速度 = bundle.getInt(生成速度x);
        波次 = bundle.getInt(波次x);
        组号 = bundle.getInt(组号x);
        组内已生成 = bundle.getInt(组内已生成x);
        String[] 属性 = bundle.getStringArray(已显示属性x);
        if (属性 != null) {
            for (String s : 属性) 已显示属性.add(s);
        }
    }
}