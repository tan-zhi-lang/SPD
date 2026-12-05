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

package com.shatteredpixel.shatteredpixeldungeon.utils;

import com.watabou.utils.Random;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * FSPD：数值区间统一按“合计值”展示（最小 + 最大），实际随机范围改为 0~合计值。
 * 这样界面上只出现一个数字，而它就是这一项能达到的上限。
 */
public class 数值合计 {

	//纯数字文本里的区间，例如 1-10；不匹配负数，也不会把多位数拆开
	private static final Pattern 文本区间 = Pattern.compile("(?<![\\d-])(\\d+)-(\\d+)");

	//区间是否可以直接折算成 0~合计值，负数和倒挂区间保持原有行为
	public static boolean 可合计(int 最小, int 最大) {
		return 最小 >= 0 && 最大 >= 最小;
	}

	public static int 合计(int 最小, int 最大) {
		return 最小 + 最大;
	}

	//掷点结果能取到的上界：可合计时是 0~合计值 的合计值，否则取两端里较大的那个
	public static int 上界(int 最小, int 最大) {
		return 可合计(最小, 最大) ? 合计(最小, 最大) : Math.max(最小, 最大);
	}

	//按 0~合计值 掷点，无法合计的区间维持原样
	public static int 掷骰(int 最小, int 最大) {
		if (!可合计(最小, 最大)) {
			return Random.NormalIntRange(最小, 最大);
		}
		return Random.NormalIntRange(0, 合计(最小, 最大));
	}

	//按 0~合计值 掷点（浮点数值，例如流血）
	public static float 掷骰(float 最小, float 最大) {
		if (最小 < 0 || 最大 < 最小) {
			return Random.NormalFloat(最小, 最大);
		}
		return Random.NormalFloat(0, 最小 + 最大);
	}

	//把纯数字文本里的区间合并，例如 "1-10" -> "11"
	public static String 合并文本区间(CharSequence 文本) {
		if (文本 == null) {
			return null;
		}
		String 原文本 = 文本.toString();
		if (原文本.indexOf('-') < 0) {
			return 原文本;
		}
		Matcher 匹配器 = 文本区间.matcher(原文本);
		StringBuffer 结果 = new StringBuffer();
		while (匹配器.find()) {
			int 合计值 = 合计(Integer.parseInt(匹配器.group(1)), Integer.parseInt(匹配器.group(2)));
			匹配器.appendReplacement(结果, Matcher.quoteReplacement(Integer.toString(合计值)));
		}
		匹配器.appendTail(结果);
		return 结果.toString();
	}
}
