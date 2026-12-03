

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.watabou.noosa.TextureFilm;

public class 魅魔帝女动画 extends SuccubusSprite {

	public 魅魔帝女动画() {
		super();

		texture( Assets.Sprites.魅魔帝女 );

		TextureFilm frames = new TextureFilm( texture, 12, 15 );

		idle = new Animation( 8, true );
		idle.frames( frames, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1 );

		run = new Animation( 15, true );
		run.frames( frames, 3, 4, 5, 6, 7, 8 );

		attack = new Animation( 12, false );
		attack.frames( frames, 9, 10, 11 );

		die = new Animation( 10, false );
		die.frames( frames, 12 );

		play( idle );
	}
}
