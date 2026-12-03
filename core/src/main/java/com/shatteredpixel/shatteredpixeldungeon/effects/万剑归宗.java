package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Longsword;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.watabou.noosa.Game;
import com.watabou.noosa.Group;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

import java.util.ArrayList;

//仿视野连线的MissileSprite版：向视野内敌人发射飞剑，模拟万剑归宗
//总数量/每波数量/波间隔均可设置，发射完总数量即停止
//无目标时不消耗数量，等出现目标再继续发
//可随时用更改贴图()换外观：传Item用物品外观，传纹理键+RectF用任意贴图的一帧
//伤害(float)设置每发飞剑到达目标格时的伤害，在到达时结算（投递回actor线程，避免卡回合）
//子类可覆盖分裂处理(格)实现到达后分裂
public class 万剑归宗 extends Group {

	//方便在别处调用设置方法
	public static 万剑归宗 INSTANCE;

	//发射总量/每波数量/波间隔
	private int 总数量 = 0;
	private int 每波数量 = 3;
	private float 波间隔 = 0.4f;
	private int 已发射 = 0;
	private float 伤害 = 0;


	//决定飞剑朝向/转速的兜底参照物，贴图表为空时用它
	private Item 剑贴图 = new Longsword();

	//剑贴图表：每次发射从中随机选一个外观
	//条目可以是 Item（物品外观），也可以是 Object[]{纹理键, RectF帧}（自定义贴图）
	private final ArrayList<Item> 剑贴图表 = new ArrayList<>();

	//起点/落点随机散布半径（像素）
	private static final float 起点散布 = 12f;
	private static final float 落点散布 = 8f;

	private float 计时 = 0;

	public 万剑归宗() {
		super();
		INSTANCE = this;
	}

	@Override
	public synchronized void destroy() {
		if (INSTANCE == this) {
			INSTANCE = null;
		}
		super.destroy();
	}

	//输入总把数；已发射计数清零（可再次触发一轮）
	public void 设置总数量( int n ) {
		if (n <= 0) return;
		总数量 = n;
		已发射 = 0;
	}

	//每波发射多少把（波内多个目标轮流分摊）
	public void 设置每波数量( int n ) {
		每波数量 = Math.max( 1, n );
	}

	public void 设置波间隔( float 秒 ) {
		波间隔 = Math.max( 0.05f, 秒 );
	}

	//每发飞剑到达目标格时的伤害（<=0为纯视觉效果）
	public void 伤害(float 伤害) {
		this.伤害=伤害;
	}


	//用物品外观换贴图，例如 更改贴图(new 圣剑())
	//加入贴图表（随机池），想要固定外观只加一个条目即可
	public void 更改贴图( Item item ) {
		if (item == null) return;
		剑贴图表.add( item );
	}

	//清空贴图表（之后回退到兜底剑贴图）
	public void 清空贴图表() {
		剑贴图表.clear();
	}

	@Override
	public void update() {
		super.update();
		if (Dungeon.hero == null || Dungeon.level == null) return;
		if (已发射 >= 总数量||总数量<=0) {
			return;   //发射完，停止；已发射只由设置总数量()清零来开启新一轮
		}

		计时 -= Game.elapsed;
		if (计时 > 0) return;
		计时 = 波间隔;

		//本波发射量：不超过剩余量，按目标优先级自动选取目标（残血/最近/最远/满血）
		int 本波 = Math.min( 每波数量, 总数量 - 已发射 );
		for (int i = 0; i < 本波; i++) {
			Char 目标 = QuickSlotButton.自动选目标();
			if (目标 == null) break;   //无目标不消耗数量，等下个波次
			发剑( 目标.pos );
			if (伤害 > 0) {
				目标.damage(伤害);
			}
			已发射++;
		}
	}

	private void 发剑( int 目标格 ) {
		发剑( Dungeon.hero.pos, 目标格 );
	}

	//从起始格向目标格发一把剑
	//注意：飞行物.发 是静态方法且每次new（设计即不复用），不能用recycle（曾因静态调用导致回收对象永远闲置、每波泄漏一个）
	protected void 发剑( int 起始格, int 目标格 ) {
		//从贴图表随机选一个外观；表为空时用兜底剑贴图
		Item 选 = 剑贴图表.isEmpty() ? 剑贴图 :
				(Item)剑贴图表.get(Random.Int(剑贴图表.size()));


		PointF from = DungeonTilemap.tileCenterToWorld( 起始格 );
		from.x += Random.Float( -起点散布, 起点散布 );
		from.y += Random.Float( -起点散布, 起点散布 );

		PointF to = DungeonTilemap.tileCenterToWorld( 目标格 );
		to.x += Random.Float( -落点散布, 落点散布 );
		to.y += Random.Float( -落点散布, 落点散布 );

		飞行物.发( from, to, 选, () ->{});
	}
}
