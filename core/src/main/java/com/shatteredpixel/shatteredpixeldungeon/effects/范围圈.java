

package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.gltextures.SmartTexture;
import com.watabou.gltextures.TextureCache;
import com.watabou.glwrap.Blending;
import com.watabou.noosa.Game;
import com.watabou.noosa.NoosaScript;
import com.watabou.noosa.Visual;
import com.watabou.utils.PointF;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

//范围边界圈：只绘制一圈外围边线，不填充内部；同一精灵重复调用会替换旧圈，不会叠色
public class 范围圈 extends Visual {

	private CharSprite target;

	//边线粗细（像素）
	private static final float THICK = 1.5f;

	//淡出控制，putOut 后约 0.25 秒渐隐
	private float phase = 1;

	private boolean dirty;

	private SmartTexture texture;

	protected float[] vertices;
	private FloatBuffer verticesBuffer;
	private ShortBuffer indices;

	private int nSeg;
	private float rad;

	public 范围圈( CharSprite sprite, int color, float range ) {

		super( 0, 0, 0, 0 );

		texture = TextureCache.createSolid( 0xFFFFFFFF );

		target = sprite;
		nSeg = 64;

		if (range <= 0) {
			//无指定范围时贴着本体轮廓画一圈
			rad = (float)Math.sqrt(Math.pow(sprite.width() / 2f, 2) + Math.pow(sprite.height() / 2f, 2)) + 1f;
		} else {
			//半径=range格：刚好盖到最外圈地板的外沿（每格16px，外圈多出半格）
			rad = (range + 0.5f) * DungeonTilemap.SIZE;
		}

		hardlight( color );

		vertices = new float[4];
		verticesBuffer = ByteBuffer.
				allocateDirect( nSeg * 4 * 4 * (Float.SIZE / 8) ).
				order( ByteOrder.nativeOrder() ).
				asFloatBuffer();

		indices = ByteBuffer.
				allocateDirect( nSeg * 6 * Short.SIZE / 8 ).
				order( ByteOrder.nativeOrder() ).
				asShortBuffer();

		updateRing();
	}

	private void putVert( double x, double y ) {
		vertices[0] = (float)x;
		vertices[1] = (float)y;
		vertices[2] = 0.5f;
		vertices[3] = 0.5f;
		verticesBuffer.put( vertices );
	}

	private void updateRing() {

		dirty = false;

		((Buffer)verticesBuffer).position( 0 );
		((Buffer)indices).position( 0 );

		float inner = Math.max( rad - THICK, rad * 0.5f );

		for (int i = 0; i < nSeg; i++) {
			double a0 = 2 * Math.PI * i / nSeg;
			double a1 = 2 * Math.PI * (i + 1) / nSeg;

			putVert( Math.cos( a0 ) * inner, Math.sin( a0 ) * inner );
			putVert( Math.cos( a0 ) * rad,   Math.sin( a0 ) * rad );
			putVert( Math.cos( a1 ) * inner, Math.sin( a1 ) * inner );
			putVert( Math.cos( a1 ) * rad,   Math.sin( a1 ) * rad );

			short base = (short)(i * 4);
			indices.put( base );
			indices.put( (short)(base + 1) );
			indices.put( (short)(base + 2) );
			indices.put( (short)(base + 1) );
			indices.put( (short)(base + 3) );
			indices.put( (short)(base + 2) );
		}

		((Buffer)verticesBuffer).position( 0 );
		((Buffer)indices).position( 0 );
	}

	@Override
	public void update() {
		super.update();

		if (target != null) {
			visible = target.visible;
			if (target.ch != null) {
				//圆心对齐所在格子中心，保证和地板对齐
				PointF c = DungeonTilemap.tileCenterToWorld( target.ch.pos );
				x = c.x;
				y = c.y;
			} else {
				PointF p = target.center();
				x = p.x;
				y = p.y + 4.5f;
			}
		}

		if (phase < 1) {
			if ((phase -= Game.elapsed * 4) <= 0) {
				killAndErase();
			} else {
				am = phase;
			}
		}
	}

	@Override
	public void draw() {

		super.draw();

		if (dirty) {
			updateRing();
		}

		Blending.setLightMode();

		NoosaScript script = NoosaScript.get();

		texture.bind();

		script.uModel.valueM4( matrix );
		script.lighting(
				rm, gm, bm, am,
				ra, ga, ba, aa );

		script.camera( camera );
		script.drawElements( verticesBuffer, indices, nSeg * 6 );

		Blending.setNormalMode();
	}

	public void putOut() {
		phase = 0.999f;
	}

}
