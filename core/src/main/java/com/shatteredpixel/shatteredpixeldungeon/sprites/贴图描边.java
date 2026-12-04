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

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.badlogic.gdx.graphics.Pixmap;
import com.watabou.gltextures.SmartTexture;
import com.watabou.glwrap.Quad;
import com.watabou.glwrap.Vertexbuffer;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Image;
import com.watabou.noosa.NoosaScript;
import com.watabou.utils.RectF;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.HashMap;

/**
 * 描边层：按宿主当前帧贴图的 alpha 生成"只有轮廓像素"的贴图（四周外扩 1 像素，本体覆盖处不画），
 * 由宿主在绘制本体之前调用，同一帧的贴图在静态缓存里复用。
 */
public class 贴图描边 {

	//描边透明度（0x66，即 40%），再乘宿主 alpha，随本体一起淡入淡出
	public static final float 透明度 = 0x66 / 255f;

	//描边在每侧外扩的像素数
	private static final int 外扩像素 = 1;

	//生成贴图里描边像素的值（RGBA），实际颜色由绘制时的光照决定
	private static final int 描边像素值 = 0xFFFFFFFF;

	//同一张源贴图、同一个帧只生成一次
	private static final HashMap<String, SmartTexture> 贴图缓存 = new HashMap<>();

	//描边颜色（RGB），默认黑色
	public int 颜色 = 0x000000;

	private SmartTexture 贴图;
	private final float[] 顶点数组 = new float[16];
	private FloatBuffer 顶点数据;
	private Vertexbuffer 顶点缓冲;
	private boolean 需重建 = true;

	//记录下来生成贴图/顶点时用过的状态，变了才重建
	private float 帧左 = -1, 帧上, 帧右, 帧下;
	private float 宿主宽 = -1, 宿主高, 宿主横缩放, 宿主纵缩放;
	private boolean 宿主横翻, 宿主纵翻;

	//同步描边贴图与顶点：帧取自宿主当前帧，尺寸/缩放/翻转取自宿主
	public void 同步( Image 宿主, RectF 帧 ) {
		if (宿主.texture == null || 帧 == null) {
			贴图 = null;
			return;
		}

		if (贴图 == null
				|| 帧.left != 帧左 || 帧.top != 帧上
				|| 帧.right != 帧右 || 帧.bottom != 帧下) {
			帧左 = 帧.left;
			帧上 = 帧.top;
			帧右 = 帧.right;
			帧下 = 帧.bottom;
			贴图 = 生成描边贴图( 宿主.texture, 帧 );
			需重建 = true;
		}

		if (需重建
				|| 宿主.width != 宿主宽 || 宿主.height != 宿主高
				|| 宿主.scale.x != 宿主横缩放 || 宿主.scale.y != 宿主纵缩放
				|| 宿主.flipHorizontal != 宿主横翻
				|| 宿主.flipVertical != 宿主纵翻) {
			宿主宽 = 宿主.width;
			宿主高 = 宿主.height;
			宿主横缩放 = 宿主.scale.x;
			宿主纵缩放 = 宿主.scale.y;
			宿主横翻 = 宿主.flipHorizontal;
			宿主纵翻 = 宿主.flipVertical;

			构建顶点( 宿主 );
			需重建 = true;
		}
	}

	//在宿主本体之前调用，用宿主矩阵绘制描边层
	public void 绘制( Image 宿主, Camera 相机, float[] 矩阵 ) {
		if (贴图 == null) return;

		if (需重建) {
			if (顶点数据 == null) 顶点数据 = Quad.create();
			((Buffer)顶点数据).position( 0 );
			顶点数据.put( 顶点数组 );
			if (顶点缓冲 == null) 顶点缓冲 = new Vertexbuffer( 顶点数据 );
			else 顶点缓冲.updateVertices( 顶点数据 );
			需重建 = false;
		}

		NoosaScript 着色器 = NoosaScript.get();
		贴图.bind();
		着色器.camera( 相机 );
		着色器.uModel.valueM4( 矩阵 );

		float r = ((颜色 >> 16) & 0xFF) / 255f;
		float g = ((颜色 >> 8) & 0xFF) / 255f;
		float b = (颜色 & 0xFF) / 255f;
		着色器.lighting( r, g, b, 透明度 * 宿主.am,
						 0, 0, 0, 透明度 * 宿主.aa );

		着色器.drawQuad( 顶点缓冲 );
	}

	public void 销毁() {
		if (顶点缓冲 != null) 顶点缓冲.delete();
		顶点缓冲 = null;
		顶点数据 = null;
		//描边贴图归静态缓存管理，这里不删
		贴图 = null;
	}

	//顶点比本体四边各外扩 1 个屏幕像素（除以缩放换算回宿主单位）
	private void 构建顶点( Image 宿主 ) {
		float 横外扩 = 外扩像素 / 宿主横缩放;
		float 纵外扩 = 外扩像素 / 宿主纵缩放;

		float u0 = 宿主横翻 ? 1f : 0f;
		float u1 = 宿主横翻 ? 0f : 1f;
		float v0 = 宿主纵翻 ? 1f : 0f;
		float v1 = 宿主纵翻 ? 0f : 1f;

		顶点数组[0]  = -横外扩;            顶点数组[1]  = -纵外扩;
		顶点数组[2]  = u0;                  顶点数组[3]  = v0;
		顶点数组[4]  = 宿主宽 + 横外扩; 顶点数组[5]  = -纵外扩;
		顶点数组[6]  = u1;                  顶点数组[7]  = v0;
		顶点数组[8]  = 宿主宽 + 横外扩; 顶点数组[9]  = 宿主高 + 纵外扩;
		顶点数组[10] = u1;                  顶点数组[11] = v1;
		顶点数组[12] = -横外扩;            顶点数组[13] = 宿主高 + 纵外扩;
		顶点数组[14] = u0;                  顶点数组[15] = v1;
	}

	//按源贴图与帧生成只有描边像素的贴图：四周各外扩一圈像素，源贴图不透明处不画
	private static synchronized SmartTexture 生成描边贴图( SmartTexture 源贴图, RectF 帧 ) {
		int px = Math.round( 帧.left * 源贴图.width );
		int py = Math.round( 帧.top * 源贴图.height );
		int pw = Math.round( 帧.width() * 源贴图.width );
		int ph = Math.round( 帧.height() * 源贴图.height );
		if (pw <= 0 || ph <= 0) return null;

		String 键 = System.identityHashCode( 源贴图 ) + "|" + px + "," + py + "," + pw + "," + ph;
		SmartTexture 缓存项 = 贴图缓存.get( 键 );
		if (缓存项 != null) return 缓存项;

		Pixmap 像素图 = new Pixmap( pw + 外扩像素 * 2, ph + 外扩像素 * 2, Pixmap.Format.RGBA8888 );
		for (int y = -外扩像素; y < ph + 外扩像素; y++) {
			for (int x = -外扩像素; x < pw + 外扩像素; x++) {
				//本体覆盖处不画
				if (x >= 0 && y >= 0 && x < pw && y < ph) {
					if ((源贴图.getPixel( px + x, py + y ) >>> 24) > 0) continue;
				}
				if (邻接本体( 源贴图, px, py, pw, ph, x, y )) {
					像素图.drawPixel( x + 外扩像素, y + 外扩像素, 描边像素值 );
				}
			}
		}

		SmartTexture 描边贴图 = new SmartTexture( 像素图 );
		贴图缓存.put( 键, 描边贴图 );
		return 描边贴图;
	}

	//8 邻域内是否存在本体像素
	private static boolean 邻接本体( SmartTexture 源贴图, int px, int py, int pw, int ph, int x, int y ) {
		for (int dy = -1; dy <= 1; dy++) {
			for (int dx = -1; dx <= 1; dx++) {
				if (dx == 0 && dy == 0) continue;
				int 邻横 = x + dx;
				int 邻纵 = y + dy;
				if (邻横 < 0 || 邻纵 < 0 || 邻横 >= pw || 邻纵 >= ph) continue;
				if ((源贴图.getPixel( px + 邻横, py + 邻纵 ) >>> 24) > 0) return true;
			}
		}
		return false;
	}
}
