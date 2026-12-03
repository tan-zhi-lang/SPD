package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MissileSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.Visual;
import com.watabou.noosa.tweeners.Tweener;
import com.watabou.utils.Callback;
import com.watabou.utils.PointF;
import com.watabou.utils.RectF;

//纯渲染的飞行贴图：new出来就飞，飞到终点自动消失。
//不进回收池、不走Item.cast/busy、不依赖任何sprite存在，从根上避开MissileSprite的判null/回调丢失/卡回合问题。
//默认无回调=纯视觉随便发；带回调时也在到达处直接执行（渲染线程），完全不进Actor、不碰英雄回合。
//物品贴图自动获得与MissileSprite一致的朝向与自转（共用ANGULAR_SPEEDS表+正上/正右/正左上规则）
public class 飞行物 extends Image implements Tweener.Listener {

	private static final float SPEED = 1;
	private static final int 默认自转 = 720; //同MissileSprite的DEFAULT_ANGULAR_SPEED

	private float sx, sy;           //速度分量
	private float time;             //剩余飞行时间

	private PointF dir;             //飞行方向（给按方向翻转用）
	private Callback callback;      //到达回调，可为null

	//按物品贴图发射（取图方式同 MissileSprite.view(Item)，朝向/自转也按物品规则）
	public static 飞行物 发( Visual from, int to, Item item ){
		return 发( from, to, item, null );
	}

	public static 飞行物 发( Visual from, int to, Item item, Callback c ){
		return 发( from.center(), to, item, c );
	}

	//按任意图集key+frame发射（frame用 物品表.film.get(物品id) 之类获取）
	public static 飞行物 发( Visual from, int to, String tex, RectF frame ){
		return 发( from.center(), to, tex, frame, null );
	}

	//按起点格子发射（起点墙格用抬高弹道，同MissileSprite规则）
	public static 飞行物 发( int from, int to, Item item ){
		return 发( from, to, item, null );
	}

	public static 飞行物 发( int from, int to, Item item, Callback c ){
		return 发( Dungeon.level.solid[from]
						? DungeonTilemap.raisedTileCenterToWorld( from )
						: DungeonTilemap.tileCenterToWorld( from ),
				to, item, c );
	}

	public static 飞行物 发( PointF from, int to, Item item, Callback c ){
		//墙格用抬高弹道、平地用格中心（同MissileSprite的弹道高度规则）
		PointF dest = Dungeon.level.solid[to]
				? DungeonTilemap.raisedTileCenterToWorld( to )
				: DungeonTilemap.tileCenterToWorld( to );
		return 发( from, dest, item, c );
	}

	//按起终点坐标发射物品贴图
	public static 飞行物 发( PointF from, PointF to, Item item ){
		return 发( from, to, item, null );
	}

	public static 飞行物 发( PointF from, PointF to, Item item, Callback c ){
		return 发( from, to, Assets.Sprites.ITEMS, ItemSpriteSheet.film.get( item.image ), c, item );
	}

	public static 飞行物 发( int from, int to, String tex, RectF frame ){
		return 发( from, to, tex, frame, null );
	}

	public static 飞行物 发( int from, int to, String tex, RectF frame, Callback c ){
		return 发( Dungeon.level.solid[from]
						? DungeonTilemap.raisedTileCenterToWorld( from )
						: DungeonTilemap.tileCenterToWorld( from ),
				to, tex, frame, c );
	}

	//自定义贴图+物品朝向规则：item决定自转/角度基准，贴图用自定义frame
	public static 飞行物 发( int from, int to, String tex, RectF frame, Callback c, Item item ){
		return 发( Dungeon.level.solid[from]
						? DungeonTilemap.raisedTileCenterToWorld( from )
						: DungeonTilemap.tileCenterToWorld( from ),
				to, tex, frame, c, item );
	}

	public static 飞行物 发( Visual from, int to, String tex, RectF frame, Callback c ){
		return 发( from.center(), to, tex, frame, c );
	}

	public static 飞行物 发( PointF from, int to, String tex, RectF frame, Callback c ){
		//墙格用抬高弹道、平地用格中心（同MissileSprite的弹道高度规则）
		PointF dest = Dungeon.level.solid[to]
				? DungeonTilemap.raisedTileCenterToWorld( to )
				: DungeonTilemap.tileCenterToWorld( to );
		return 发( from, dest, tex, frame, c );
	}

	//自定义贴图+物品朝向规则（终点格子版）
	public static 飞行物 发( PointF from, int to, String tex, RectF frame, Callback c, Item item ){
		PointF dest = Dungeon.level.solid[to]
				? DungeonTilemap.raisedTileCenterToWorld( to )
				: DungeonTilemap.tileCenterToWorld( to );
		return 发( from, dest, tex, frame, c, item );
	}

	public static 飞行物 发( PointF from, PointF to, String tex, RectF frame, Callback c ){
		return 发( from, to, tex, frame, c, null );
	}

	//完全自定义入口：起终点坐标+任意图集+物品朝向规则
	public static 飞行物 发( PointF from, PointF to, String tex, RectF frame, Callback c, Item item ){
		飞行物 f = new 飞行物();
		f.texture( tex );
		f.frame( frame );
		f.setup( from, to, c, item );
		//挂场景效果层，不依赖 from.sprite.parent，sprite为null也不炸
		GameScene.飞行物( f );
		//scene==null时（场景切换瞬间）GameScene.飞行物会静默丢弃f，f永不update→回调丢失，直接按到达处理
		if (f.parent == null || f.time <= 0) f.到达(); //零距离直接到达
		return f;
	}

	//调整大小：统一缩放，围绕贴图中心（setup已originToCenter），可链式调用
	public 飞行物 缩放( float s ){
		scale.set( s );
		return this;
	}

	//调整大小：横向/纵向分别缩放
	public 飞行物 缩放( float sx, float sy ){
		scale.set( sx, sy );
		return this;
	}

	//调整大小：缩放到指定像素宽高
	public 飞行物 缩放到( float w, float h ){
		if (width() > 0 && height() > 0) {
			scale.set( w / width(), h / height() );
		}
		return this;
	}

	private void setup( PointF from, PointF to, Callback c, Item item ){
		originToCenter();

		//以贴图中心对齐起终点（同MissileSprite的center修正）
		from = new PointF( from );
		to = new PointF( to );
		from.x -= width() / 2;
		from.y -= height() / 2;
		to.x -= width() / 2;
		to.y -= height() / 2;

		this.callback = c;
		point( from );

		dir = PointF.diff( to, from );

		//自转/朝向/缩放/速度全部走MissileSprite的共用静态方法（勿在此重复实现）
		float speed = MissileSprite.弹道姿态( this, dir, item, 默认自转, SPEED );

		float len = dir.length();
		//len为0时不出无穷飞行时间（MissileSprite的老毛病）
		if (len > 0){
			sx = dir.x / len * speed;
			sy = dir.y / len * speed;
			time = len / speed;
		} else {
			sx = sy = 0;
			time = 0;
		}


	}

	@Override
	public void update() {
		//super.update里Visual.updateMotion已按angularSpeed自转，这里只管平移和到达
		super.update();
		if (alive && time > 0) {
			float d = Game.elapsed;
			x += sx * d;
			y += sy * d;
			if ((time -= d) <= 0) {
				到达();
			}
		}
	}

	//到达：先取出并置空回调防重复，再自毁；无回调就是纯视觉，直接消失，什么都不结算
	private void 到达() {
		Callback c = callback;
		callback = null;
		killAndErase();
		if (c != null) {
			//直接在渲染线程执行，不进Actor、不碰英雄回合（实测临时Actor投递反而引发卡回合）
			try {
				c.call();
			} catch (Throwable t) {
				Game.reportException(t);
			}
		}
	}

	@Override
	public void onComplete(Tweener tweener){

		//先取出并置空回调再kill，避免kill()里的补发逻辑重复执行
		Callback c = callback;
		callback = null;
		kill();
		if (c != null) {
			c.call();
		}
	}
	@Override
	public void kill() {
		if (callback != null) {
			Callback c = callback;
			callback = null;
			c.call();
		}
		super.kill();
	}

	//场景销毁走的是destroy()而非kill()（Gizmo.destroy只清parent），
	//换层时飞行中的回调会静默丢失。经kill()走同一补发逻辑
	@Override
	public void destroy() {
		kill();
		super.destroy();
	}
}
