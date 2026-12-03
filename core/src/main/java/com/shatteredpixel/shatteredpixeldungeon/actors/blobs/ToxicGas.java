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

package com.shatteredpixel.shatteredpixeldungeon.actors.blobs;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.BlobEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Bundle;

import java.util.Arrays;

public class ToxicGas extends Blob implements Hero.Doom {

	//每格独立的 strength（替代原来的全局 strength），调用 setStrength 时只更新当前有气体的格子
	protected float[] curStrength;

	//Corrosion.set / 死亡逻辑只接受单一来源，保留全局 source
	private Class source;

	@Override
	protected void evolve() {
		super.evolve();

		int len = cur != null ? cur.length : 0;
		if (len == 0) return;
		if (curStrength == null || curStrength.length != len) {
			curStrength = new float[len];
		}

		if (volume == 0) {
			Arrays.fill(curStrength, 0f);
			source = null;
			return;
		}

		Char ch;
		int cell;
		float baseDmg = 1 +Dungeon.真层数()/5f;

		for (int i = area.left; i < area.right; i++){
			for (int j = area.top; j < area.bottom; j++){
				cell = i + j*Dungeon.level.width();
				//off 是本回合新扩散后的状态；off[cell]==0 表示该格已无毒气，清除过期 strength
				if (off[cell] == 0) {
					curStrength[cell] = 0f;
				}
				if (cur[cell] > 0 && (ch = Actor.findChar( cell )) != null) {
					if (!ch.isImmune(this.getClass())) {
						float damage = curStrength[cell] > 0 ? curStrength[cell] : baseDmg;
						ch.damage(damage,this);
					}
				}
			}
		}
	}

	public ToxicGas setStrength(float str){
		return setStrength(str, null);
	}

	public ToxicGas setStrength(float str, Class source){
		if (cur == null) return this;
		if (curStrength == null || curStrength.length != cur.length) {
			curStrength = new float[cur.length];
		}
		//仅对当前有气体的格子按 max-wins 设入 strength，其它格保持原值不变
		for (int i = area.left; i < area.right; i++){
			for (int j = area.top; j < area.bottom; j++){
				int cell = i + j*Dungeon.level.width();
				if (cur[cell] > 0 && str > curStrength[cell]) {
					curStrength[cell] = str;
				}
			}
		}
		this.source = source;
		return this;
	}

	private static final String STRENGTHS	= "strengths";
	private static final String STRENGTH_S	= "strength_s";
	private static final String SOURCE		= "source";
	private static final String STRENGTH_OLD	= "strength";

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		source = bundle.getClass(SOURCE);
		if (cur == null) return;
		curStrength = new float[cur.length];
		if (bundle.contains(STRENGTHS)) {
			float[] data = bundle.getFloatArray(STRENGTHS);
			int start = bundle.getInt(STRENGTH_S);
			for (int i = 0; i < data.length; i++) {
				int idx = i + start;
				if (idx >= 0 && idx < curStrength.length) curStrength[idx] = data[i];
			}
		} else if (bundle.contains(STRENGTH_OLD)) {
			//旧存档全局 strength：按当时的 cur 状态回填每个 cell
			float oldStr = bundle.getFloat(STRENGTH_OLD);
			if (oldStr > 0) {
				for (int i = 0; i < cur.length; i++) {
					if (cur[i] > 0) curStrength[i] = oldStr;
				}
			}
		}
	}

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(SOURCE, source);
		if (curStrength != null && cur != null && cur.length == curStrength.length) {
			int start = -1, end = -1;
			for (int i = 0; i < curStrength.length; i++) {
				if (curStrength[i] > 0) {
					if (start == -1) start = i;
					end = i;
				}
			}
			if (start != -1) {
				int len = end - start + 1;
				float[] data = new float[len];
				System.arraycopy(curStrength, start, data, 0, len);
				bundle.put(STRENGTH_S, start);
				bundle.put(STRENGTHS, data);
			}
		}
	}

	@Override
	public void fullyClear() {
		super.fullyClear();
		if (curStrength != null) Arrays.fill(curStrength, 0f);
		source = null;
	}

	@Override
	public void use( BlobEmitter emitter ) {
		super.use( emitter );

		emitter.pour( Speck.factory( Speck.TOXIC ), 0.4f );
	}
	
	@Override
	public String tileDesc() {
		return Messages.get(this, "desc");
	}
	
	@Override
	public void onDeath() {
		
		Badges.validateDeathFromGas();
		
		Dungeon.fail( this );
		GLog.n( Messages.get(this, "ondeath") );
	}
}
