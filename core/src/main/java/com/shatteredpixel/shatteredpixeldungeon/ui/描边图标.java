package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.sprites.真描边;
import com.watabou.noosa.Image;
import com.watabou.noosa.NoosaScript;

//带真描边的图标：绘制本体轮廓外的描边像素，用法与Image完全一致
public class 描边图标 extends Image {

	//描边效果开关，需要关闭时置false
	public boolean 描边 = true;
	//真描边层：仅绘制本体轮廓外的像素，不重复、不覆盖本体
	private final 真描边 描边层 = new 真描边();

	public 描边图标( Object tx ) {
		super( tx );
	}

	public 描边图标( Image src ) {
		super( src );
	}

	@Override
	public void draw() {
		if (texture == null || (!dirty && buffer == null)) return;

		//真描边：按当前帧生成轮廓贴图，绘制本体覆盖之外的轮廓像素
		if (描边) {
			描边层.同步( this, frame );
			updateMatrix();
			描边层.绘制( this, NoosaScript.get(), camera(), matrix );
		}

		super.draw();
	}

	@Override
	public void destroy() {
		super.destroy();
		描边层.destroy();
	}
}
