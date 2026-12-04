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

import com.shatteredpixel.shatteredpixeldungeon.sprites.贴图描边;
import com.watabou.noosa.Image;

/**
 * 带描边的图标：用法和 Image 完全一致，绘制时先画本体轮廓外的一圈描边像素。
 */
public class 描边图标 extends Image {

	//描边开关，默认开启
	public boolean 描边 = true;
	//描边颜色（RGB），默认黑色
	public int 描边颜色 = 0x000000;

	private final 贴图描边 描边层 = new 贴图描边();

	public 描边图标( Object 贴图 ) {
		super( 贴图 );
	}

	public 描边图标( Image 源图 ) {
		super( 源图 );
	}

	@Override
	public void draw() {
		if (texture == null || (!dirty && buffer == null))
			return;

		if (描边) {
			描边层.颜色 = 描边颜色;
			描边层.同步( this, frame );
			updateMatrix();
			描边层.绘制( this, camera(), matrix );
		}

		super.draw();
	}

	@Override
	public void destroy() {
		super.destroy();
		描边层.销毁();
	}
}
