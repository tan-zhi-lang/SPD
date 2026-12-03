

package com.shatteredpixel.shatteredpixeldungeon.utils;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.MobSpawner;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Rat;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfElements;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfArcana;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.RingOfEnergy;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

//游戏日志记录器：记录玩家点击（位置+被点组件类名）与 GLog2 系统消息，
//按“最近60秒”和“最近60回合”两个窗口写盘到当前槽位存档目录（参考存档工具.当前存档日志目录()）。
public class 游戏日志{

	private static final int 窗口秒 = 60;
	private static final int 窗口回合 = 60;
	private static final int 最大条数 = 2000;
	private static final long 过期毫秒 = 120000;    // 120秒
	private static final int 过期回合 = 120;         // 120回合

	// 自动导出间隔：每1秒或每1回合导出一次日志
	private static final long 导出间隔毫秒 = 1000;
	private static final float 导出间隔回合 = 1;
	private static long 上次导出墙钟 = 0;
	private static float 上次导出回合 = 0;

	private static class 记录 {
		long 墙钟;        // System.currentTimeMillis
		float 游戏时间;    // Actor.now()
		String 类型;       // "点击" / "系统"
		String 文本;       // 仅系统消息用
	}

	private static final ArrayList<记录> 列表 = new ArrayList<>();


	// 点击记录：类=被点组件类名（地图地形点击为地形常量名，如 WATER）
	public static void 记录行为(String 头,String 文本){
		记录 r = new 记录();
		r.墙钟 = System.currentTimeMillis();
		r.游戏时间 = Actor.now();
		r.类型 = "行为";
		r.文本 = 头+文本;
		加入(r);
		// 同时在 GLog2 系统提示中显示本次点击
		GLog2.灰("[行为]" +r.文本);
	}
	public static void 记录点击(String 头,String 文本){
		记录 r = new 记录();
		r.墙钟 = System.currentTimeMillis();
		r.游戏时间 = Actor.now();
		r.类型 = "点击";
		r.文本 = 头+文本;
		加入(r);
		// 同时在 GLog2 系统提示中显示本次点击
		GLog2.灰("[点击]" + r.文本);
	}

	private static void 加入(记录 r){
		synchronized (列表){
			列表.add(r);
			if (列表.size() > 最大条数) 列表.remove(0);
		}
	}

	public static void 写出(File f, ArrayList<记录> list){
		try (BufferedWriter w = new BufferedWriter(new FileWriter(f, false))){
			for (记录 r : list){
				StringBuilder sb = new StringBuilder();
				sb.append(时间戳(r.墙钟)).append(" [").append(r.类型).append("]");

				sb.append(" ").append(r.文本);

				w.write(sb.toString());
				w.newLine();
			}
		} catch (Exception ignored){}
	}
	private static String 时间戳(long t){
		return new SimpleDateFormat("d/M/yy HH:mm", Locale.US).format(new Date(t));
	}

	// 写两个日志文件：60秒窗口 + 60回合窗口
	public static void 写日志(){
		try {
			File dir = 存档工具.当前存档日志目录();
			if (dir == null) return;
			long now = System.currentTimeMillis();
			float nowTurn = Actor.now();
			ArrayList<记录> 秒窗;
			ArrayList<记录> 回合窗;
			synchronized (列表){
				// 清理过期条目（超过 120 秒 或 超过 120 回合）
				for (int i = 列表.size()-1; i >= 0; i--){
					记录 r = 列表.get(i);
					if (now - r.墙钟 > 过期毫秒 || nowTurn - r.游戏时间 > 过期回合) 列表.remove(i);
				}
				秒窗 = new ArrayList<>();
				回合窗 = new ArrayList<>();
				for (记录 r : 列表){
					if (now - r.墙钟 <= 窗口秒 * 1000L) 秒窗.add(r);
					if (nowTurn - r.游戏时间 <= 窗口回合) 回合窗.add(r);
				}
			}
			写出(new File(dir, "60秒日志.log"), 秒窗);
			写出(new File(dir, "60回合日志.log"), 回合窗);
			写英雄日志(dir);

			// 每60秒或每60回合自动导出日志到"当前日志"目录
			if (now - 上次导出墙钟 >= 导出间隔毫秒 || nowTurn - 上次导出回合 >= 导出间隔回合) {
				上次导出墙钟 = now;
				上次导出回合 = nowTurn;
				存档工具.导出日志();
			}
		} catch (Exception ignored){}
	}


	//英雄日志：无视 WndHero 里的条件判断，全量导出属性行；再加已加点天赋（如 +2勇武之志）
	private static void 写英雄日志(File dir){
		try {
			Hero hero = Dungeon.hero;
			if (hero == null) return;
			StringBuilder sb = new StringBuilder();

			//标题：备注/子职业/蜕变/名字(职业) 等级
			String sn = "";
			if (!hero.备注.equals("")) sn += hero.备注 + ":/";
			if (hero.subClass != HeroSubClass.NONE) sn += hero.subClass.title() + ":" + hero.subClass.desc();
			if (hero.heroClass蜕变 != HeroClass.NONE) sn += hero.heroClass蜕变.title() + "/" + ":" + hero.heroClass蜕变.desc();
			if (hero.名字.equals("")) sn += hero.heroClass.title() + ":" + hero.heroClass.desc();
			else sn += hero.名字;
			sb.append("[").append(sn).append(" Lv").append(hero.lvl).append("]\n");

			//属性页1（全量，无视条件）
			sb.append("\n\n");
			sb.append("主属性:_力量_ ").append(kw2(hero.strength())).append("\n");
			sb.append("敏捷/魔力 ").append(kw2(hero.敏捷())).append("/").append(kw2(hero.魔力())).append("\n");
			sb.append("主属性:_敏捷_ ").append(kw2(hero.敏捷())).append("\n");
			sb.append("力量/魔力 ").append(kw2(hero.strength())).append("/").append(kw2(hero.魔力())).append("\n");
			sb.append("主属性:_魔力_ ").append(kw2(hero.魔力())).append("\n");
			sb.append("力量/敏捷 ").append(kw2(hero.strength())).append("/").append(kw2(hero.敏捷())).append("\n");
			sb.append("==攻击伤害/攻击== ").append(kw2(hero.attackProc(null, hero.英雄伤害()) / hero.英雄伤害())).append("倍/")
					.append(kw2(hero.min())).append("~").append(kw2(hero.max())).append("\n");
			sb.append("++物理抗性/防御++ ").append(Math.round(1 - hero.防御时(null, 100f) / 100f)).append("%/")
					.append(kw2(hero.最小防御())).append("~").append(kw2(hero.drRoll())).append("\n");
			sb.append("@@元素抗性/魔抗@@ ").append(Math.round(100 * (1 - RingOfElements.抗性(hero)))).append("%/")
					.append(kw2(hero.最小魔抗())).append("~").append(kw2(hero.最大魔抗())).append("\n");
			sb.append("_攻速/移速_ ").append(kw2(1f / hero.attackDelay())).append("/").append(kw2(hero.speed())).append("\n");
			sb.append("**攻击范围/命中** ").append(hero.攻击范围()).append("/")
					.append(kw2(hero.最小命中(null))).append("~").append(kw2(hero.attackSkill(null))).append("\n");
			sb.append("##惊醒距离/闪避## ").append(hero.惊醒距离()).append("/")
					.append(kw2(hero.最小闪避(null))).append("~").append(kw2(hero.defenseSkill(null))).append("\n");
			sb.append("_暴击率/暴击伤害_ ").append(kw2(hero.暴击率() * 100)).append("%/").append(kw2(hero.暴击伤害() * 100)).append("%\n");
			sb.append("==穿甲/护甲穿透== ").append(kw2(hero.穿甲())).append("/").append(kw2(hero.护甲穿透() * 100)).append("%\n");
			sb.append("##法穿/法术穿透## ").append(kw2(hero.法穿())).append("/").append(kw2(hero.法术穿透() * 100)).append("%\n");
			sb.append("**吸血/全能吸血** ").append(kw2(hero.吸血() * 100)).append("%/").append(kw2(hero.全能吸血() * 100)).append("%\n");
			sb.append("++治疗护盾/综合属性++ ").append(kw2(hero.治疗护盾())).append("/").append(kw2(hero.综合属性())).append("倍\n");
			sb.append("攻击/击杀效果 ").append(kw2(hero.攻击效果())).append("/").append(kw2(new Rat().击杀效果(null))).append("倍\n");
			sb.append("副武器/防具效果 ").append(kw2(hero.副武器效果())).append("/").append(kw2(hero.副防具效果())).append("倍\n");
			sb.append("@@附魔/刻印效果@@ ").append(kw2(RingOfArcana.enchantPowerMultiplier(hero))).append("倍\n");

			//属性页2（全量，无视条件）
			sb.append("\n\n");
			sb.append("地牢视野 ").append(Dungeon.level.视野范围).append("\n");
			sb.append("_视野+光照范围_ ").append(hero.视野范围()).append("+").append(hero.光照范围()).append("\n");
			sb.append("!!搜索/感知范围!! ").append(hero.搜索范围()).append("/").append(hero.感知范围()).append("\n");
			sb.append("隐匿 ").append(kw2(hero.stealth())).append("\n");
			sb.append("^^幸运值^^ ").append(kw2(hero.幸运属性())).append("\n");
			sb.append("_法杖充能倍_ ").append(kw2(RingOfEnergy.wandChargeMultiplier(hero))).append("倍\n");
			sb.append("_神器充能倍_ ").append(kw2(RingOfEnergy.artifactChargeMultiplier(hero))).append("倍\n");
			sb.append("_武器充能倍_ ").append(kw2(RingOfEnergy.weaponChargeMultiplier(hero))).append("倍\n");
			sb.append("--鉴定速度-- ").append(kw2(Talent.鉴定速度(hero, null) * 100)).append("%\n");
			sb.append("--吃饭效果-- ").append(kw2(Hunger.吃饭效果())).append("倍\n");
			sb.append("!!刷怪速度/数量!! ").append(kw2(1 / Level.刷怪速度())).append("/").append(kw2(Level.刷怪数量())).append("倍\n");
			sb.append("变异概率 ").append(kw2(MobSpawner.变异概率() * 100)).append("%\n");
			sb.append("_商店打折_ ").append(kw2(6000f / Shopkeeper.售价(100))).append("\n");

			//天赋：各层已加点天赋，格式 +点数名称（如 +2勇武之志）
			sb.append("\n\n");
			sb.append("天赋\n");
			for (LinkedHashMap<Talent, Integer> tier : hero.talents){
				for (Map.Entry<Talent, Integer> e : tier.entrySet()){
					if (e.getValue() != null && e.getValue() > 0){
						sb.append("+").append(e.getValue()).append(e.getKey().name()).append(":").append(e.getKey().desc()).append("\n");
					}
				}
			}

			//海克斯乱斗：已拥有的海克斯，格式 级:名称
			if (Dungeon.系统挂来(系统挂来.海克斯乱斗)){
				sb.append("\n\n");
				sb.append("海克斯\n");
				for (String s : hero.海克斯表.keySet()){
					if (hero.符文(s)){
						sb.append(hero.海克斯级(s)).append(":").append(s).append(":").append(hero.海克斯描述(s)).append("\n");
					}
				}
			}

			try (BufferedWriter w = new BufferedWriter(new FileWriter(new File(dir, "英雄日志.log"), false))){
				w.write(sb.toString());
			}
		} catch (Exception ignored){}
	}

	public static String 读日志(File dir,String name) {
		File f = new File(dir, name);
		if (f == null || !f.exists()) return "";
		try (BufferedReader r = new BufferedReader(new InputStreamReader(new FileInputStream(f),"UTF-8"))) {
			StringBuilder sb = new StringBuilder();
			String line;
			while ((line = r.readLine()) != null) {
				sb.append(line).append("\n");
			}
			return sb.toString();
		} catch (Exception ignored) {
			return "";
		}
	}
}
