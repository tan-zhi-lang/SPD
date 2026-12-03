package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.badlogic.gdx.graphics.Pixmap;
import com.watabou.gltextures.SmartTexture;
import com.watabou.glwrap.Quad;
import com.watabou.glwrap.Texture;
import com.watabou.glwrap.Vertexbuffer;
import com.watabou.noosa.Camera;
import com.watabou.noosa.Image;
import com.watabou.noosa.NoosaScript;
import com.watabou.utils.RectF;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.HashMap;

//真描边：按帧贴图alpha生成"仅轮廓像素"的贴图（外扩1像素，本体覆盖处不画），缓存复用
public class 真描边 {

	//描边透明度0x66（黑色40%），乘本体alpha同步淡入淡出
	public static final float 透明度 = 0x66 / 255f;

	//描边颜色（RGB），默认黑色=原描边效果
	public int 颜色 = 0x000000;

	private static final HashMap<String, SmartTexture> 贴图缓存 = new HashMap<>();

	private SmartTexture 贴图;
	private final float[] 顶点 = new float[16];
	private FloatBuffer 缓冲;
	private Vertexbuffer 顶点缓冲;
	private boolean 顶点脏 = true;
	//记录生成/建顶点时的状态，变化才重建
	private float 记帧L = -1, 记帧T, 记帧R, 记帧B;
	private float 记宽 = -1, 记高, 记缩放X, 记缩放Y;
	private boolean 记水平翻转, 记垂直翻转;

	//同步描边贴图与顶点：主体=宿主精灵，帧=宿主当前帧UV
	public void 同步( Image 主体, RectF 帧 ) {
		if (主体.texture == null || 帧 == null) {
			贴图 = null;
			return;
		}
		if (贴图 == null || 帧.left != 记帧L || 帧.top != 记帧T || 帧.right != 记帧R || 帧.bottom != 记帧B) {
			记帧L = 帧.left; 记帧T = 帧.top; 记帧R = 帧.right; 记帧B = 帧.bottom;
			贴图 = 描边贴图( 主体.texture, 帧 );
			顶点脏 = true;
		}
		if (顶点脏
				|| 主体.width != 记宽 || 主体.height != 记高
				|| 主体.scale.x != 记缩放X || 主体.scale.y != 记缩放Y
				|| 主体.flipHorizontal != 记水平翻转 || 主体.flipVertical != 记垂直翻转) {
			记宽 = 主体.width; 记高 = 主体.height;
			记缩放X = 主体.scale.x; 记缩放Y = 主体.scale.y;
			记水平翻转 = 主体.flipHorizontal; 记垂直翻转 = 主体.flipVertical;

			//描边贴图比帧四周各多1像素，顶点相应外扩（除以缩放保证世界单位1像素）
			float ox = 1f / 记缩放X, oy = 1f / 记缩放Y;
			float u0 = 记水平翻转 ? 1f : 0f, u1 = 记水平翻转 ? 0f : 1f;
			float v0 = 记垂直翻转 ? 1f : 0f, v1 = 记垂直翻转 ? 0f : 1f;
			顶点[0] = -ox;      顶点[1] = -oy;      顶点[2] = u0; 顶点[3] = v0;
			顶点[4] = 记宽 + ox; 顶点[5] = -oy;      顶点[6] = u1; 顶点[7] = v0;
			顶点[8] = 记宽 + ox; 顶点[9] = 记高 + oy; 顶点[10] = u1; 顶点[11] = v1;
			顶点[12] = -ox;     顶点[13] = 记高 + oy; 顶点[14] = u0; 顶点[15] = v1;
			顶点脏 = true;
		}
	}

	//在主体本体之前调用：以主体矩阵绘制描边层
	public void 绘制( Image 主体, NoosaScript script, Camera camera, float[] 矩阵 ) {
		if (贴图 == null) return;
		if (顶点脏) {
			if (缓冲 == null) 缓冲 = Quad.create();
			((Buffer)缓冲).position( 0 );
			缓冲.put( 顶点 );
			if (顶点缓冲 == null) 顶点缓冲 = new Vertexbuffer( 缓冲 );
			else 顶点缓冲.updateVertices( 缓冲 );
			顶点脏 = false;
		}

		贴图.bind();

		script.camera( camera );
		script.uModel.valueM4( 矩阵 );
		float r = ((颜色 >> 16) & 0xFF) / 255f;
		float g = ((颜色 >> 8) & 0xFF) / 255f;
		float b = (颜色 & 0xFF) / 255f;
		script.lighting( r, g, b, 透明度 * 主体.am,
						 0, 0, 0, 透明度 * 主体.aa );

		script.drawQuad( 顶点缓冲 );
	}

	public void destroy() {
		if (顶点缓冲 != null) 顶点缓冲.delete();
		顶点缓冲 = null;
		缓冲 = null;
		//贴图由静态缓存管理，不在此delete
		贴图 = null;
	}

	//根据源贴图与帧UV生成仅含描边像素的贴图（四周外扩1像素；原贴图不透明处不画）
	private static synchronized SmartTexture 描边贴图( SmartTexture 源, RectF 帧 ) {
		int px = Math.round( 帧.left * 源.width );
		int py = Math.round( 帧.top * 源.height );
		int pw = Math.round( 帧.width() * 源.width );
		int ph = Math.round( 帧.height() * 源.height );
		if (pw <= 0 || ph <= 0) return null;

		String key = System.identityHashCode( 源 ) + "|" + px + "," + py + "," + pw + "," + ph;
		SmartTexture 已有 = 贴图缓存.get( key );
		if (已有 != null) return 已有;

		Pixmap 结果 = new Pixmap( pw + 2, ph + 2, Pixmap.Format.RGBA8888 );
		for (int y = -1; y <= ph; y++) {
			for (int x = -1; x <= pw; x++) {
				//本体覆盖处不画
				if (x >= 0 && y >= 0 && x < pw && y < ph) {
					int 自身 = 源.getPixel( px + x, py + y );
					if ((自身 >>> 24) > 0) continue;
				}
				//8邻域存在本体像素则画描边
				boolean 贴边 = false;
				for (int dy = -1; dy <= 1 && !贴边; dy++) {
					for (int dx = -1; dx <= 1 && !贴边; dx++) {
						if (dx == 0 && dy == 0) continue;
						int nx = x + dx, ny = y + dy;
						if (nx < 0 || ny < 0 || nx >= pw || ny >= ph) continue;
						int 邻 = 源.getPixel( px + nx, py + ny );
						if ((邻 >>> 24) > 0) 贴边 = true;
					}
				}
				if (贴边) {
					结果.drawPixel( x + 1, y + 1, 0xFFFFFFFF );
				}
			}
		}
		SmartTexture tx = new SmartTexture( 结果 );
		tx.filter( Texture.NEAREST, Texture.NEAREST );
		tx.wrap( Texture.CLAMP, Texture.CLAMP );
		贴图缓存.put( key, tx );
		return tx;
	}
}
