package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.watabou.noosa.TextureFilm;

public class 附魔日晷动画 extends MobSprite {

	public 附魔日晷动画() {
		super();

		texture( Assets.Sprites.附魔日晷 );

		TextureFilm frames = new TextureFilm( texture, 9, 19 );

		idle = new Animation( 1, false );
		idle.frames( frames, 0 );

		run = idle.clone();

		attack = idle.clone();

		die = idle.clone();

		play( idle );
	}

}
