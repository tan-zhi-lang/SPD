package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.watabou.noosa.TextureFilm;

public class 泰拉马桶动画 extends MobSprite {

	public 泰拉马桶动画() {
		super();

		texture( Assets.Sprites.泰拉马桶 );

		TextureFilm frames = new TextureFilm( texture, 6, 13 );

		idle = new Animation( 1, false );
		idle.frames( frames, 0 );

		run = idle.clone();

		attack = idle.clone();

		die = idle.clone();

		play( idle );
	}

}
