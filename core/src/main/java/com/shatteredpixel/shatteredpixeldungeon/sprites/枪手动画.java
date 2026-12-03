

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.枪手;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.FlameParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.ShadowParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.枪械;
import com.watabou.noosa.TextureFilm;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Callback;
import com.watabou.utils.GameMath;
import com.watabou.utils.Random;

public class 枪手动画 extends MobSprite {

	private int cellToAttack;

	public 枪手动画() {
		super();

		texture(Assets.Sprites.STATUE);

		TextureFilm frames = new TextureFilm( texture, 12, 15 );

		idle = new Animation( 2, true );
		idle.frames( frames, 0, 0, 0, 0, 0, 1, 1 );

		run = new Animation( 15, true );
		run.frames( frames, 2, 3, 4, 5, 6, 7 );

		attack = new Animation( 12, false );
		attack.frames( frames, 8, 9, 10 );

		//远程射击沿用 attack 帧
		zap = attack.clone();

		die = new Animation( 5, false );
		die.frames( frames, 11, 12, 13, 14, 15, 15 );

		play( idle );
	}

	private static int[] tierFrames = {0, 21, 32, 43, 54, 65};


	public void setArmor( int tier ){
		int c = tierFrames[(int)GameMath.gate(0,tier,5)];

		TextureFilm frames = new TextureFilm( texture, 12, 15 );

		idle.frames( frames, 0+c, 0+c, 0+c, 0+c, 0+c, 1+c, 1+c );
		run.frames( frames, 2+c, 3+c, 4+c, 5+c, 6+c, 7+c );
		attack.frames( frames, 8+c, 9+c, 10+c );
		//death animation is always armorless

		play( idle, true );

	}

	@Override
	public int blood() {
		return 0xFFcdcdb7;
	}

	@Override
	public void attack( int cell ) {
		if (!Dungeon.level.adjacent( cell, ch.pos )) {
			//远程：抬枪动画，播完发子弹弹道（Scorpio式）
			cellToAttack = cell;
			zap( cell );
		} else {
			super.attack( cell );
		}
	}

	@Override
	public void onComplete( Animation anim ) {
		if (anim == zap) {
			idle();
			if (ch instanceof 枪手 && ((枪手) ch).枪 != null) {
				枪手 g = (枪手) ch;
				枪械 枪 = g.枪;

				if (枪.开火效果) {
					CellEmitter.get(ch.pos).burst(FlameParticle.FACTORY, 6);
				}
				Sample.INSTANCE.play(枪.hitSound2, Random.Float(0.9f, 1.1f));

				//子弹贴图取当发弹药，弹道到达后回调结算
				Item 本发 = 枪.knockArrow();
				((MissileSprite) parent.recycle( MissileSprite.class )).reset(
						this, cellToAttack, 本发, new Callback() {
							@Override
							public void call() {
								g.onZapComplete();
							}
						} );
			}
		} else {
			super.onComplete( anim );
		}
	}

	@Override
	public void play( Animation anim ) {
		if (anim == die) {
			emitter().burst( ShadowParticle.UP, 4 );
		}
		super.play( anim );
	}
}