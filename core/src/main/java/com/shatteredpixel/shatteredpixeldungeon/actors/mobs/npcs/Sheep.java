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

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.food.MysteryMeat;
import com.shatteredpixel.shatteredpixeldungeon.journal.Bestiary;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.SheepSprite;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

public class Sheep extends NPC {

	private static final String[] LINE_KEYS = {"Baa!", "Baa?", "Baa.", "Baa...", "Baba"};

	{
		spriteClass = SheepSprite.class;
		loot = Generator.Category.SEED;
		properties.add(Property.动物);
	}

	private float lifespan;

	@Override
	protected boolean act() {
		if (Dungeon.level.heroFOV[pos]){
			Bestiary.setSeen(getClass());
		}
		HP = 0;

		destroy();
		sprite.die();
		return true;
	}

	public void initialize(float lifespan){
		this.lifespan = lifespan;
		spend( lifespan + Random.Float(-2, 2) );
	}

	@Override
	public int defenseSkill(Char enemy) {
		return Char.INFINITE;
	}

	@Override
	public void damage(float dmg, Object 来源) {
		//do nothing
	}

	@Override
	public boolean add( Buff buff ) {
		return false;
	}

	@Override
	public boolean interact(Char c) {
		Bestiary.setSeen(getClass());
//		{
//			LINE_KEYS = {"Baa!", "Baa?", "Baa.", "Baba"}
//			LINE_KEYS = {"Baa!", "Baa?", " "Baba"}
//			LINE_KEYS = {"Baa!", "Baba"}
//			LINE_KEYS = {"Baba"}
//		}
		String s = Random.element(LINE_KEYS);
		sprite.showStatus(CharSprite.中性黄,Messages.get(this,s));

		if (c == Dungeon.hero) {
			Badges.解锁兽灵();

			if(Dungeon.hero.天赋概率(Talent.群羊牵引,25)){
				s="咩咩咩";
				Dungeon.level.drop(new MysteryMeat(this).quantity(Dungeon.hero.pointsInTalent(Talent.群羊牵引)),pos).sprite.drop();
			}

			if(s.equals("咩咩咩")){
				Dungeon.hero.earnExp(Dungeon.真层数(0.5f),getClass());
			}
			if(Dungeon.符文("磨刀霍霍向猪羊"))Dungeon.hero.磨刀+=0.075f;
			Dungeon.hero.spendAndNext(1f);
			Sample.INSTANCE.play(Assets.Sounds.SHEEP, 1, Random.Float(0.91f, 1.1f));
			//sheep summoned by woolly bomb can be dispelled by interacting
			if (lifespan >= 20){
				spend(-cooldown());
			}
		}
		return true;
	}

	private static final String LIFESPAN = "lifespan";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(LIFESPAN, lifespan);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		lifespan = bundle.getInt(LIFESPAN);
	}
}