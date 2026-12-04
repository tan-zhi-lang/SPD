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
import com.watabou.noosa.Game;
import com.watabou.noosa.ui.Component;

public class HealthBar extends Component {

	private static final int COLOR_BG	= 0xFFAA0000;
	private static final int COLOR_HP	= 0xFF00EE00;
	//残影条：与血条同色压暗，用来显示刚刚失去的血量
	private static final int 残影色 = 0xFF008800;
	private static final int COLOR_SHLD = 0xFFFFFFFF;
	private static final int COLOR_DOT	= 0x66000000;
	
	private static final int HEIGHT	= 2;
	
	//the value text has to fit inside the 2px bar, so it is scaled down, see StatusPane
	private static final float 文字缩放 = 0.3f;
	private static final float 文字透明 = 0.6f;
	
	private ColorBlock Bg;
	private ColorBlock 残影色块;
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
	
	//hp 的显示值，主条即时跟随，残影延迟收缩
	private final 缓冲条 血缓冲 = new 缓冲条();
	private Char 观察目标;
	
	@Override
	protected void createChildren() {
		Bg = new ColorBlock( 1, 1, COLOR_BG );
		add( Bg );

		//drawn under the hp bar, only sticks out while the lagging value is catching up
		残影色块 = new ColorBlock( 1, 1, 残影色 );
		残影色块.visible = false;
		add( 残影色块 );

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
		
		Bg.x = 残影色块.x = Shld.x = Hp.x = Dot.x = x;
		Bg.y = 残影色块.y = Shld.y = Hp.y = Dot.y = y;
		
		Bg.size( width, height );
		
		//logic here rounds up to the nearest pixel
		float pixelWidth = width;
		if (camera() != null) pixelWidth *= camera().zoom;
		//盾条跟着主条走，免得回血时白条先窜出去
		float 仅护盾 = Math.max(0f, shield - health);
		Shld.size( width * (float)Math.ceil((血缓冲.主条() + 仅护盾) * pixelWidth)/pixelWidth, height );
		Hp.size( width * (float)Math.ceil(血缓冲.主条() * pixelWidth)/pixelWidth, height );
		残影色块.size( width * (float)Math.ceil(血缓冲.残影() * pixelWidth)/pixelWidth, height );
		残影色块.visible = Bg.visible && 血缓冲.残影可见();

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
		//第一次设置值时直接对齐，不要从空条开始涨
		if (!血缓冲.已就绪()) 血缓冲.对齐(health);
		layout();
	}

	public void level(Char c){
		if (c != null) {
			float health = c.HP;
			float shield = c.shielding();
			float incomingDot = c.incomingDOT();
			float max = Math.max(health + shield, c.HT);
			float healthPercent = health / max;

			//换观察对象时直接对齐，避免新条闪出上一个目标的残影
			if (c != 观察目标) {
				观察目标 = c;
				血缓冲.对齐(healthPercent);
			}

			level(healthPercent, (health + shield) / max, incomingDot / max);
			
			if (显示数值) 更新数值( c );
		}
	}
	
	@Override
	public void update() {
		super.update();
		if (血缓冲.更新(health, Game.elapsed)) {
			layout();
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
		//hide right away; layout() re-evaluates the trail while the bar is visible
		if (!value) 残影色块.visible = false;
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
