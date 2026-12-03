

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.watabou.noosa.TextureFilm;

public class 刷怪笼动画 extends MobSprite {

	public 刷怪笼动画() {
		super();

		texture( Assets.Sprites.刷怪笼 );

		TextureFilm frames = new TextureFilm( texture, 16, 16 );

		idle = new Animation( 1, false );
		idle.frames( frames, 0);

		run = idle.clone();

		attack = idle.clone();

		die = idle.clone();

		play( idle );
	}

}
