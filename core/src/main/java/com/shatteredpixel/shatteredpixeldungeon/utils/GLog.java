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

import com.shatteredpixel.shatteredpixeldungeon.颜色标记;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.watabou.utils.DeviceCompat;
import com.watabou.utils.Signal;

public class GLog {

	public static final String TAG = "GAME";
	
	public static final String POSITIVE		= "++ ";
	public static final String NEGATIVE		= "-- ";
	public static final String WARNING		= "** ";
	public static final String HIGHLIGHT	= "@@ ";

	public static final String 绿色 = 颜色标记.绿 + " ";
	public static final String 红色 = 颜色标记.红 + " ";
	public static final String 橙色 = 颜色标记.橙 + " ";
	public static final String 黄色 = 颜色标记.黄 + " ";
	public static final String 蓝色 = 颜色标记.蓝 + " ";
	public static final String 粉色 = 颜色标记.粉 + " ";
	public static final String 紫色 = 颜色标记.紫 + " ";
	public static final String 灰色 = 颜色标记.灰 + " ";
	public static final String 黑色 = 颜色标记.黑 + " ";
	public static final String 棕色 = 颜色标记.棕 + " ";
	public static final String 青色 = 颜色标记.青 + " ";
	public static final String 靛色 = 颜色标记.靛 + " ";

	public static final String[] 彩色前缀 = {
			绿色, 红色, 橙色, 黄色, 蓝色, 粉色, 紫色, 灰色, 黑色, 棕色, 青色, 靛色
	};

	public static final String NEW_LINE	    = "\n";
	
	public static Signal<String> update = new Signal<>();

	public static void newLine(){
		update.dispatch( NEW_LINE );
	}
	
	public static void i( String text, Object... args ) {
		
		if (args.length > 0) {
			text = Messages.format( text, args );
		}
		
		DeviceCompat.log( TAG, text );
		update.dispatch( text );
	}
	
	public static void p( String text, Object... args ) {
		i( 黄色 + text, args );
	}
	
	public static void n( String text, Object... args ) {
		i( 红色 + text, args );
	}
	
	public static void w( String text, Object... args ) {
		i( 绿色 + text, args );
	}
	
	public static void h( String text, Object... args ) {
		i( 橙色 + text, args );
	}

	public static void 白( String text, Object... args ) {
		i( text, args );
	}

	public static void 绿( String text, Object... args ) {
		i( 绿色 + text, args );
	}

	public static void 红( String text, Object... args ) {
		i( 红色 + text, args );
	}

	public static void 橙( String text, Object... args ) {
		i( 橙色 + text, args );
	}

	public static void 黄( String text, Object... args ) {
		i( 黄色 + text, args );
	}

	public static void 蓝( String text, Object... args ) {
		i( 蓝色 + text, args );
	}

	public static void 粉( String text, Object... args ) {
		i( 粉色 + text, args );
	}

	public static void 紫( String text, Object... args ) {
		i( 紫色 + text, args );
	}

	public static void 灰( String text, Object... args ) {
		i( 灰色 + text, args );
	}

	public static void 黑( String text, Object... args ) {
		i( 黑色 + text, args );
	}

	public static void 棕( String text, Object... args ) {
		i( 棕色 + text, args );
	}

	public static void 青( String text, Object... args ) {
		i( 青色 + text, args );
	}

	public static void 靛( String text, Object... args ) {
		i( 靛色 + text, args );
	}
}
