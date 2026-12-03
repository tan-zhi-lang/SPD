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

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.NPC;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.HealthBar;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock2;
import com.shatteredpixel.shatteredpixeldungeon.ui.ResistanceIndicator;
import com.watabou.noosa.ui.Component;

public class WndInfoMob extends WndTitledMessage {
	
	public WndInfoMob( Mob mob ) {

		//元信息（备注/属性/战斗数据/战利品）独立成块，显示在描述之前
		super( new MobTitle( mob ), mob.详细信息(), mob.info() );

	}
	
	private static class MobTitle extends Component {

		private static final int GAP	= 2;
		
		private CharSprite image;
		private RenderedTextBlock2 name;
		private HealthBar health;
		private BuffIndicator buffs;
		private ResistanceIndicator resistances;

		boolean 是否显示文本框=true;
		private Mob mob;
		public MobTitle( Mob mob ) {

			this.mob = mob;
			name = PixelScene.renderTextBlock2( Messages.titleCase( mob.name() ), 9 );
//			name.hardlight( TITLE_COLOR );
			name.hardlight( 0xFFFFFF );
			
			add( name );
			
			image = mob.sprite();
			add( image );

			health = new HealthBar();
			health.level(mob);
			if (!Char.hasProp(mob, Char.Property.OBJECT)) add( health );

			buffs = new BuffIndicator( mob );
			if (!Char.hasProp(mob, Char.Property.OBJECT)) add( buffs );

			resistances = new ResistanceIndicator(mob);
			if(mob instanceof NPC) 是否显示文本框=false;
			if(mob instanceof Mimic m&&
			   m.alignment==Char.Alignment.ENEMY&&m.state!=mob.PASSIVE) 是否显示文本框=false;
			if(mob.hasbuff(Invisibility.class))
				是否显示文本框=false;

			是否显示文本框=false;
			if (!Char.hasProp(mob, Char.Property.OBJECT))
			if(是否显示文本框)
			add(resistances);
		}
		
		@Override
		protected void layout() {
			
			image.x = 0;
			image.y = Math.max( 0, name.height() + health.height() - image.height() );

			float w = width - image.width() - GAP;

			name.setPos(x + image.width() + GAP,
					image.height() > name.height() ? y +(image.height() - name.height()) / 2 : y);

			health.setRect(image.width() + GAP, name.bottom() + GAP, w, health.height());

			buffs.setPos(name.right(), name.bottom() - BuffIndicator.SIZE_SMALL-4);//4

			resistances.setRect(3f, image.y + image.height() + 6f//3
					, width - 6f, 0f);

			if(是否显示文本框)
			height = resistances.bottom();
			else
			height = Math.max(image.y + image.height(), health.bottom());
		}

		@Override
		public void update() {
			health.level(mob);
			super.update();
		}
	}
}
