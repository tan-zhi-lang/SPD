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

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.watabou.noosa.BitmapText;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.ui.Component;

public class HealthBar extends Component {

	private static final int COLOR_BG	= 0xFFAA0000;
	private static final int COLOR_HP	= 0xFF00EE00;
	private static final int COLOR_SHLD = 0xFFFFFFFF;
	private static final int COLOR_DOT	= 0x66000000;
	
	private static final int HEIGHT	= 2;
	
	//the value text has to fit inside the 2px bar, so it is scaled down, see StatusPane
	private static final float 文字缩放 = 0.3f;
	private static final float 文字透明 = 0.6f;
	
	private ColorBlock Bg;
	private ColorBlock Shld;
	private ColorBlock Hp;
	private ColorBlock Dot;
	
	private BitmapText 数值文本;
	private String 已显示值 = "";
	//not initialized on purpose: Component() runs createChildren() before field initializers,
	//an initializer here would override a 设显示值() call made during construction
	private boolean 显示数值;
	
	private float health;
	private float shield;
	private float incomingDOT;
	
	@Override
	protected void createChildren() {
		Bg = new ColorBlock( 1, 1, COLOR_BG );
		add( Bg );

		Shld = new ColorBlock( 1, 1, COLOR_SHLD );
		add( Shld );
		
		Hp = new ColorBlock( 1, 1, COLOR_HP );
		add( Hp );

		Dot = new ColorBlock( 1, 1, COLOR_DOT );
		add( Dot );
		
		//drawn on top of the bar, only used if 显示数值 is enabled
		数值文本 = new BitmapText( PixelScene.pixelFont );
		数值文本.scale.set( 文字缩放 );
		数值文本.alpha( 文字透明 );
		数值文本.visible = false;
		add( 数值文本 );
		
		height = HEIGHT;
	}
	
	@Override
	protected void layout() {
		
		Bg.x = Shld.x = Hp.x = Dot.x = x;
		Bg.y = Shld.y = Hp.y = Dot.y = y;
		
		Bg.size( width, height );
		
		//logic here rounds up to the nearest pixel
		float pixelWidth = width;
		if (camera() != null) pixelWidth *= camera().zoom;
		Shld.size( width * (float)Math.ceil(shield * pixelWidth)/pixelWidth, height );
		Hp.size( width * (float)Math.ceil(health * pixelWidth)/pixelWidth, height );

		Dot.size( width * (float)Math.ceil(incomingDOT * pixelWidth)/pixelWidth, height );
		Dot.scale.x = Math.min(Dot.scale.x, Shld.scale.x); //DOT darken can't go outside of HP bar
		Dot.x += Shld.width() - Dot.width();
	}
	
	public void level( float value ) {
		level( value, 0f, 0f );
	}

	public void level( float health, float shield, float DOT ){
		this.health = health;
		this.shield = shield;
		this.incomingDOT = DOT;
		layout();
	}

	public void level(Char c){
		if (c != null) {
			float health = c.HP;
			float shield = c.shielding();
			float incomingDot = c.incomingDOT();
			float max = Math.max(health + shield, c.HT);

			level(health / max, (health + shield) / max, incomingDot / max);
			
			if (显示数值) 更新数值( c );
		}
	}
	
	//enables/disables the "current/max" HP text inside the bar
	public void 设显示值( boolean value ) {
		显示数值 = value;
		if (!value) 数值文本.visible = false;
	}
	
	//used when only the bar's state is needed and the bar itself is drawn elsewhere
	protected void 设条可见( boolean value ) {
		Bg.visible = Shld.visible = Hp.visible = Dot.visible = value;
	}
	
	//shows current HP (including shielding) and the effective maximum, e.g. "24/40"
	private void 更新数值( Char c ) {
		int hp = c.HP + c.shielding();
		int max = Math.max( hp, c.HT );
		String value = hp + "/" + max;
		
		if (!value.equals( 已显示值 )) {
			数值文本.text( value );
			数值文本.measure();
			已显示值 = value;
		}
		
		数值文本.visible = visible;
		数值文本.x = x + (width - 数值文本.width())/2f;
		数值文本.y = y + (height - (数值文本.baseLine() + 数值文本.scale.y))/2f;
		数值文本.y -= 0.001f; //prefer to be slightly higher
		PixelScene.align( 数值文本 );
	}
}
