package com.shatteredpixel.shatteredpixeldungeon.sprites;


import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.塔防阵法;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.Dart;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.HeavyBoomerang;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.炮弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.口径762子弹;
import com.watabou.noosa.Game;
import com.watabou.noosa.tweeners.AlphaTweener;

public abstract class 阵法动画 extends MobSprite {

	private Animation tierIdles[] = new Animation[14];

	public 阵法动画(){
		super();

		texture(Assets.Sprites.阵法);

		int row = texOffset();
		for (int i = 1; i <= 13; i++){
			tierIdles[i] = new Animation( 1, true );
			tierIdles[i].frames(texture.uvRect((i-1)*16, row*16, i*16, row*16+16));
		}
	}

	@Override
	public void zap( int pos ) {
		idle();
		flash();

		投掷(pos);

		((塔防阵法)ch).onZapComplete();
	}

	protected void 投掷(int pos){}

	@Override
	public void turnTo(int from, int to) {
		//do nothing
	}

	@Override
	public void die() {
		super.die();
		//cancels die animation and fades out immediately
		play(idle, true);

		parent.add( new AlphaTweener(this,0,0.5f ) {
			@Override
			protected void onComplete() {
				阵法动画.this.killAndErase();
				parent.erase( this );
			}
		} );
	}

	@Override
	public void linkVisuals(Char ch){

		if (ch == null) return;

		updateTier( ((塔防阵法)ch).tier());

	}

	public void updateTier(int tier){

		idle = tierIdles[tier];
		run = idle.clone();
		attack = idle.clone();
		die = idle.clone();

		//always render first
		if (parent != null) {
			parent.sendToBack(this);
		}

		resetColor();
		if (ch != null) place(ch.pos);
		idle();

		shadowWidth     = 1.2f;
		shadowHeight    = 0.25f;
		perspectiveRaise = 6 / 16f; //6 pixels
	}

	private float baseY = Float.NaN;

	@Override
	public void place(int cell) {
		super.place(cell);
		baseY = y;
	}

	@Override
	public void update() {
		super.update();
		//if tier is greater than 3
		if (perspectiveRaise >= 6 / 16f && !paused){
			if (Float.isNaN(baseY)) baseY = y;
			y = baseY + (float) Math.sin(Game.timeTotal);
			shadowOffset = 0.25f - 0.8f*(float) Math.sin(Game.timeTotal);
		}
	}

	@Override
	public int blood() {
		return 0xFFCC33FF;
	}

	//texOffset: 图集行号，每行4帧16x16
	protected abstract int texOffset();

	public static class 飞镖阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 0;
		}
		@Override
		protected void 投掷(int pos){
			ch.扔出(pos, new Dart(), ()->{});
		}
	}


	public static class 利刃阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 2;
		}
	}

	public static class 回旋镖阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 3;
		}
		@Override
		protected void 投掷(int pos){
			ch.扔出(pos,new HeavyBoomerang(),()->{});
		}
	}
	public static class 冰霜阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 5;
		}
	}

	public static class 炸弹阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 6;
		}
		@Override
		protected void 投掷(int pos){
			ch.扔出(pos, new Bomb(), ()->{});
		}
	}


	public static class 狙击阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 7;
		}
		@Override
		protected void 投掷(int pos){
			ch.扔出(pos,new 口径762子弹(),()->{});
		}
	}

	public static class 大炮阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 9;
		}
		@Override
		protected void 投掷(int pos){
			ch.扔出(pos,new 炮弹(),()->{});
		}
	}
	public static class 引灵阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 11;
		}
	}

	public static class 魔法阵法 extends 阵法动画 {
		@Override
		protected int texOffset() {
			return 13;
		}
		@Override
		protected void 投掷(int pos){
			ch.扔出(pos,new Dart(),()->{});
		}
	}
}
