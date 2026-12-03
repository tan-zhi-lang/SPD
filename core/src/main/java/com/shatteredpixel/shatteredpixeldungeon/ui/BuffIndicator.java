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
import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.effects.CircleArc;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndInfoBuff;
import com.watabou.gltextures.TextureCache;
import com.watabou.noosa.BitmapText;
import com.watabou.noosa.Image;
import com.watabou.noosa.audio.Sample;
import com.watabou.noosa.tweeners.AlphaTweener;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.GameMath;
import com.watabou.utils.PointF;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;

public class BuffIndicator extends Component {
	
	//transparent icon
	public static final int NONE    = 127;

	//FIXME this is becoming a mess, should do a big cleaning pass on all of these
	//and think about tinting options
	public static final int MIND_VISION = 0;
	public static final int LEVITATION  = 1;
	public static final int FIRE        = 2;
	public static final int POISON      = 3;
	public static final int PARALYSIS   = 4;
	public static final int HUNGER      = 5;
	public static final int STARVATION  = 6;
	public static final int TIME        = 7;
	public static final int OOZE        = 8;
	public static final int AMOK        = 9;
	public static final int TERROR      = 10;
	public static final int ROOTS       = 11;
	public static final int INVISIBLE   = 12;
	public static final int SHADOWS     = 13;
	public static final int WEAKNESS    = 14;
	public static final int FROST       = 15;

	public static final int BLINDNESS   = 16;
	public static final int COMBO       = BLINDNESS+1;
	public static final int FURY        = BLINDNESS+2;
	public static final int HERB_HEALING= BLINDNESS+3;
	public static final int ARMOR       = BLINDNESS+4;
	public static final int HEART       = BLINDNESS+5;
	public static final int LIGHT       = BLINDNESS+6;
	public static final int CRIPPLE     = BLINDNESS+7;
	public static final int BARKSKIN    = BLINDNESS+8;
	public static final int IMMUNITY    = BLINDNESS+9;
	public static final int BLEEDING    = BLINDNESS+10;
	public static final int MARK        = BLINDNESS+11;
	public static final int DEFERRED    = BLINDNESS+12;
	public static final int DROWSY      = BLINDNESS+13;
	public static final int MAGIC_SLEEP = BLINDNESS+14;
	public static final int THORNS      = BLINDNESS+15;

	public static final int FORESIGHT   = 32;
	public static final int VERTIGO     = FORESIGHT+1;
	public static final int RECHARGING  = FORESIGHT+2;
	public static final int LOCKED_FLOOR= FORESIGHT+3;
	public static final int CORRUPT     = FORESIGHT+4;
	public static final int BLESS       = FORESIGHT+5;
	public static final int 连杀状态        = FORESIGHT+6;
	public static final int SACRIFICE   = FORESIGHT+7;
	public static final int BERSERK     = FORESIGHT+8;
	public static final int HASTE       = FORESIGHT+9;
	public static final int PREPARATION = FORESIGHT+10;
	public static final int WELL_FED    = FORESIGHT+11;
	public static final int HEALING     = FORESIGHT+12;
	public static final int WEAPON      = FORESIGHT+13;
	public static final int VULNERABLE  = FORESIGHT+14;
	public static final int HEX         = FORESIGHT+15;

	public static final int DEGRADE     = 48;
	public static final int PINCUSHION  = DEGRADE+1;
	public static final int UPGRADE     = DEGRADE+2;
	public static final int MOMENTUM    = DEGRADE+3;
	public static final int ANKH        = DEGRADE+4;
	public static final int NOINV       = DEGRADE+5;
	public static final int TARGETED    = DEGRADE+6;
	public static final int IMBUE       = DEGRADE+7;
	public static final int 火毒      = DEGRADE+8;
	public static final int INVERT_MARK = DEGRADE+9;
	public static final int 燥热 = DEGRADE+10;

	public static final int AMULET      = DEGRADE+11;
	public static final int 修理 = DEGRADE+12;
	public static final int 静止  = DEGRADE+13;
	public static final int WAND   = DEGRADE+14;
	public static final int THROWN_WEP = DEGRADE+15;

	public static final int CHALLENGE  = 64;
	public static final int MONK_ENERGY = CHALLENGE+1;
	public static final int DAZE        = CHALLENGE+2;
	public static final int DISGUISE    = CHALLENGE+3;
	public static final int HOLY_WEAPON = CHALLENGE+4;
	public static final int SPELL_FOOD  = CHALLENGE+5;
	public static final int PROT_AURA= CHALLENGE+6;
	public static final int 白天= CHALLENGE+7;
	public static final int 夜晚= CHALLENGE+8;


	public static final int SIZE_SMALL  = 7;
	public static final int SIZE_LARGE  = 16;

	//===== 4.0.3 缺失常量（自上游复制）=====
	public static final int RAGE        = 38;
	public static final int ENDURE      = 56;
	public static final int NATURE_POWER= 58;
	public static final int DUEL_CLEAVE = 60;
	public static final int DUEL_GUARD  = 61;
	public static final int DUEL_SPIN   = 62;
	public static final int DUEL_EVASIVE= 63;
	public static final int DUEL_DANCE  = 64;
	public static final int DUEL_BRAWL  = 65;
	public static final int DUEL_XBOW   = 66;
	public static final int DUEL_COMBO  = 69;
	public static final int HOLY_ARMOR  = 74;
	public static final int LIGHT_SHIELD= 76;
	public static final int HOLY_SIGHT  = 77;
	public static final int GLYPH_RECALL= 78;
	public static final int ASCEND      = 79;
	public static final int ILLUMINATED = 81;
	public static final int TRINITY_FORM= 82;
	public static final int MANY_POWER  = 83;
	public static final int SEAL_SHIELD = 84;
	
	private static BuffIndicator heroInstance;
	private static BuffIndicator bossInstance;
	
	private LinkedHashMap<Buff, BuffButton> buffButtons = new LinkedHashMap<>();
	private boolean needsRefresh;
	private Char ch;

	private boolean large = false;

	//display size of a small icon and the gap between icons, defaults to 7px + 1px gap
	public int 图标尺寸 = SIZE_SMALL;
	public int 图标间距 = 1;

	//in some cases we want to limit some rows but not all by just reducing width
	public float[] rowWidthLimits = new float[9]; //0 = no limit
	//sometimes we also need to slightly lower a row, to avoid having to cut off width
	public float[] rowHeightAdjusts = new float[9]; //0 = default adjust of 1
	
	public BuffIndicator( Char ch ) {
		super();
		
		this.ch = ch;
		if (ch == Dungeon.hero) {
			heroInstance = this;
		}
	}
	
	@Override
	public void destroy() {
		super.destroy();
		
		if (this == heroInstance) {
			heroInstance = null;
		}
	}

	@Override
	public synchronized void update() {
		super.update();
		if (needsRefresh){
			needsRefresh = false;
			layout();
		}
	}

	private boolean buffsHidden = false;
	public int maxBuffs = 14; //by default

	@Override
	protected void layout() {

		ArrayList<Buff> newBuffs = new ArrayList<>();
		for (Buff buff : ch.buffs()) {
			if (buff.icon() != NONE) {
				newBuffs.add(buff);
			}
		}

		int 尺寸 = large ? SIZE_LARGE : 图标尺寸;

		//remove any icons no longer present
		for (Buff buff : buffButtons.keySet().toArray(new Buff[0])){
			if (!newBuffs.contains(buff)){
				Image icon = buffButtons.get( buff ).icon;
				icon.originToCenter();
				icon.alpha(0.6f);
				add( icon );
				add( new AlphaTweener( icon, 0, 0.6f ) {
					@Override
					protected void updateValues( float progress ) {
						super.updateValues( progress );
						image.scale.set( 1 + 5 * progress );
					}
					
					@Override
					protected void onComplete() {
						image.killAndErase();
					}
				} );
				
				buffButtons.get( buff ).destroy();
				remove(buffButtons.get( buff ));
				buffButtons.remove( buff );
			}
		}
		
		//add new icons
		for (Buff buff : newBuffs) {
			if (!buffButtons.containsKey(buff)) {
				BuffButton icon = new BuffButton(buff, large, 尺寸);
				add(icon);
				buffButtons.put( buff, icon );
			}
		}

		//layout
		int row = 1;
		float rowTop = 0;
		int pos = 0;
		float lastIconRight = 0;
		int total = 0;
		for (BuffButton icon : buffButtons.values()){
			if (total >= maxBuffs){
				icon.visible = false;
				continue;
			}
			icon.visible = true;

			//offset is needed to handle adjusting oversized click boxes on multiple rows
			icon.topOffset = (row > 1 && !large) ? -1 : 0;
			icon.updateIcon();
			//button areas are slightly oversized, especially on small buttons
			icon.setRect(x + pos * (尺寸 + 图标间距), y + rowTop-icon.topOffset, 尺寸 + 图标间距, 尺寸 + (large ? 0 : 5));
			PixelScene.align(icon);
			pos++;

			lastIconRight = icon.right()-1;

			//if we're out of overall width but have more height, or this row has hits its limit
			if ((rowTop+2*尺寸+2 <= height && (pos * (尺寸 + 图标间距) + 尺寸 > width))
					|| (rowWidthLimits[row] != 0 && pos * (尺寸 + 图标间距) + 尺寸 > rowWidthLimits[row])){
				row++;
				rowTop += 尺寸+1 + rowHeightAdjusts[row];
				pos = 0;
			}
			total++;
		}

		buffsHidden = false;
		//squish buff icons together if there isn't enough room
		float excessWidth = lastIconRight - right();

		if (excessWidth > 0) {
			//if multiple rows, only compress last row
			ArrayList<BuffButton> buttons = new ArrayList<>();
			float lastRowY = PixelScene.align(y + rowTop);
			int i = 1;
			for (BuffButton button : buffButtons.values()){
				if (i > maxBuffs){
					button.visible = false;
					buffsHidden = true;
					continue;
				}
				if (button.top()+button.topOffset == lastRowY){
					buttons.add(button);
				}
				i++;
			}

			float leftAdjust = excessWidth/(buttons.size()-1);
			//can't squish by more than 50%
			if (leftAdjust >= 尺寸*0.48f) leftAdjust = 尺寸*0.5f;
			float cumulativeAdjust = leftAdjust * (buttons.size()-1);

			Collections.reverse(buttons);
			for (BuffButton icon : buttons) {
				icon.setPos(icon.left() - cumulativeAdjust, icon.top());
				icon.visible = icon.right() <= right()+1;
				if (!icon.visible) buffsHidden = true;
				PixelScene.align(icon);
				bringToFront(icon);
				icon.givePointerPriority();
				cumulativeAdjust -= leftAdjust;
			}
		}

		if (this == heroInstance && buffButtons.size() >= 10){
			Badges.validateManyBuffs();
		}
	}

	public boolean allBuffsVisible(){
		return !buffsHidden;
	}

	private static class BuffButton extends IconButton {

		private Buff buff;

		private boolean large;
		private int topOffset = 0;

		public Image grey; //only for small
		public BitmapText text; //only for large
		private CircleArc counter;

		public BuffButton( Buff buff, boolean large, int 显示尺寸 ){
			super( new BuffIcon(buff, large));
			this.buff = buff;
			this.large = !large;//之前没有!
			icon.scale.set((float)显示尺寸 / icon.width, (float)显示尺寸 / icon.height);

			bringToFront(grey);
			bringToFront(text);
		}

		@Override
		protected void createChildren() {
			super.createChildren();
			grey = new Image( TextureCache.createSolid(0xCC666666));
			add( grey );

			text = new BitmapText(PixelScene.pixelFont);
			add( text );
//			counter = new CircleArc(18, 4.25f);
//			counter.color( 0xAAAAAA, true );
			//		counter.color( 0x808080, true );
		}

		public void updateIcon(){
			((BuffIcon)icon).refresh(buff);
			//round up to the nearest pixel if <50% faded, otherwise round down
			if (!large || buff.iconTextDisplay().isEmpty()) {
				text.visible = false;
				grey.visible = true;
				float fadeHeight = GameMath.gate(0, buff.iconFadePercent(), 1) * icon.height();
				float zoom = (camera() != null) ? camera().zoom : 1;
				if (fadeHeight < icon.height() / 2f) {
					grey.scale.set(icon.width(), (float) Math.ceil(zoom * fadeHeight) / zoom);
				} else {
					grey.scale.set(icon.width(), (float) Math.floor(zoom * fadeHeight) / zoom);
				}
			} else if (!buff.iconTextDisplay().isEmpty()) {
				text.visible = true;
				grey.visible = false;
				if (buff.type == Buff.buffType.POSITIVE)        text.hardlight(CharSprite.增强绿);
				else if (buff.type == Buff.buffType.NEGATIVE)   text.hardlight(CharSprite.削弱红);
				text.alpha(0.7f);

				text.text(buff.iconTextDisplay());
				//buff数值太长

//				counter.show(this, icon.center(), 0f);
//				counter.setSweep(buff.iconFadePercent());
				if(buff.iconTextDisplay().equals("2147483647"))
					text.alpha(0);

				text.scale=new PointF(2f/buff.iconTextDisplay().length(),
									  2f/buff.iconTextDisplay().length());
				text.measure();
			}
		}

		@Override
		protected void layout() {
			super.layout();
			grey.x = icon.x = this.x + (large ? 0 : 1);
			grey.y = icon.y = this.y + (large ? 0 : 2) + topOffset;

//			counter.point(icon.center());
//			if (text.width > width()){
//				text.scale.set(PixelScene.align(0.5f));
//			} else {
//				text.scale.set(1f);
//			}

			text.scale.set(0.75f);

			text.x = this.x + width() - text.width() - 1;
			text.y = this.y + width() - text.baseLine() - 2;

			if (!large || buff.iconTextDisplay().isEmpty()) {
				text.y+=8;
			}else{
				text.y+=6;
			}
		}

		@Override
		protected void onClick() {
			if (buff.icon() != NONE) GameScene.show(new WndInfoBuff(buff));
		}

		@Override
		protected void onPointerDown() {
			//don't affect buff color
			Sample.INSTANCE.play( Assets.Sounds.CLICK );
		}

		@Override
		protected void onPointerUp() {
			//don't affect buff color
		}

		@Override
		protected String hoverText() {
			return Messages.titleCase(buff.name());
		}
	}
	
	public static void refreshHero() {
		if (heroInstance != null) {
			heroInstance.needsRefresh = true;
		}
	}

	public static void refreshBoss(){
		if (bossInstance != null) {
			bossInstance.needsRefresh = true;
		}
	}

	public static void setBossInstance(BuffIndicator boss){
		bossInstance = boss;
	}
}
