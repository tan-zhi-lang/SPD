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

/**
 * 条形图的缓冲值。
 * 数值下降时主条立即到位，残影条停在旧值，停留一段时间后收缩到新值；
 * 数值上升时主条在固定时长内涨到新值，残影条跟随主条。
 * 所有数值都是 0~1 的比例。
 */
public class 缓冲条 {

	//数值下降后，残影在原地停留的时长（秒）
	private static final float 停留时长 = 0.2f;
	//残影收缩、或主条上涨走完一段缺口所用的时长（秒）
	private static final float 行进时长 = 0.35f;
	//浮点比较的容差，避免同一个数值被判成变化
	private static final float 容差 = 1e-4f;
	//单次下降小于满条的这个比例时，视为连续流失（饥饿、持续伤害）
	private static final float 小步阈值 = 0.02f;
	//连续流失时残影最多落后的比例，约合满条 2 像素，超出就不再拖长
	private static final float 残影上限 = 0.02f;
	//连续小步流失时残影的停留时长（秒）
	private static final float 小步停留时长 = 1.2f;

	private float 真实值;      //真实比例
	private float 主条;        //主条当前显示的比例
	private float 残影;      //残影当前显示的比例，始终不小于主条
	private float 残影速度; //残影每秒收缩的比例
	private float 主条速度;   //主条每秒上涨的比例
	private float 剩余停留;       //残影剩余的停留时长
	private boolean 就绪;

	public 缓冲条() {
		作废();
	}

	//丢弃当前状态，下一次 更新 直接对齐到传入值
	public void 作废() {
		就绪 = false;
		真实值 = 主条 = 残影 = 0f;
		残影速度 = 主条速度 = 剩余停留 = 0f;
	}

	public void 对齐(float 新值) {
		真实值 = 主条 = 残影 = 限幅(新值);
		残影速度 = 主条速度 = 剩余停留 = 0f;
		就绪 = true;
	}

	public boolean 已就绪() {
		return 就绪;
	}

	//返回 true 表示显示值发生了变化，调用方需要重新布局
	public boolean 更新(float 新值, float 时间差) {
		新值 = 限幅(新值);

		if (!就绪) {
			对齐(新值);
			return true;
		}

		if (新值 <= 0f) {
			//空值不做缓冲：主条与残影直接清零，避免残影停在半路不收缩
			boolean 有变化 = 主条 > 容差 || 残影 > 容差;
			真实值 = 主条 = 残影 = 0f;
			残影速度 = 主条速度 = 剩余停留 = 0f;
			就绪 = true;
			return 有变化;
		}

		float 旧主条 = 主条;
		float 旧残影 = 残影;

		if (新值 < 真实值 - 容差) {
			//下降：主条立即到位，残影接管旧值
			残影 = Math.max(残影, 主条);
			float 原差距 = 残影 - 主条;
			主条 = 新值;
			//连续的小步下降只让残影滞后一小段，避免残影越拖越长；大段掉血的残影不受这个上限约束
			if (真实值 - 新值 < 小步阈值 && 原差距 <= 残影上限 + 容差
					&& 残影 - 主条 > 残影上限) {
				残影 = 主条 + 残影上限;
			}
			//小步流失的停留要长于两次流失的间隔，否则每一点都会立刻追平，看不出残影
			剩余停留 = 真实值 - 新值 < 小步阈值 ? 小步停留时长 : 停留时长;
			残影速度 = 0f;
		} else if (新值 > 真实值 + 容差) {
			//上升：主条在 行进时长 内涨满这段缺口
			主条速度 = (新值 - 主条) / 行进时长;
			剩余停留 = 0f;
		}
		真实值 = 新值;

		if (主条 < 真实值) {
			主条 = Math.min(真实值, 主条 + 主条速度 * 时间差);
		}

		if (残影 > 主条 + 容差) {
			if (剩余停留 > 0f) {
				剩余停留 = Math.max(0f, 剩余停留 - 时间差);
				残影速度 = 0f;
			} else {
				if (残影速度 <= 0f) 残影速度 = (残影 - 主条) / 行进时长;
				残影 = Math.max(主条, 残影 - 残影速度 * 时间差);
			}
		} else {
			残影 = 主条;
			残影速度 = 0f;
		}

		return Math.abs(主条 - 旧主条) > 容差 || Math.abs(残影 - 旧残影) > 容差;
	}

	public float 主条() {
		return 主条;
	}

	public float 残影() {
		return 残影;
	}

	//残影是否露出主条之外，为 false 时不必绘制
	public boolean 残影可见() {
		return 残影 > 主条 + 容差;
	}

	private static float 限幅(float 值) {
		//除零等异常输入按空值处理，避免 NaN 污染后续状态
		if (Float.isNaN(值)) return 0f;
		if (值 < 0f) return 0f;
		if (值 > 1f) return 1f;
		return 值;
	}
}
