package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.杰克南瓜;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.watabou.noosa.Game;
import com.watabou.noosa.Group;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

//无头骑士剑专属飞剑特效：小吞噬怪贴图，单发命中目标结算伤害，不分裂
public class 无头骑士杰克南瓜 extends Group{

	public 无头骑士杰克南瓜() {
		super();
	}

	//无头骑士剑专用入口：确保场景里常驻的是本特效（不是就替换），然后配置并触发一轮
	public static void 配置( Char 攻击者, float 每发伤害, int 总数量 ){
		无头骑士杰克南瓜 效果;
		if (无头骑士杰克南瓜.INSTANCE instanceof 无头骑士杰克南瓜){
			效果 =  无头骑士杰克南瓜.INSTANCE;
		} else {
			效果 = new 无头骑士杰克南瓜();
			if (无头骑士杰克南瓜.INSTANCE != null && 无头骑士杰克南瓜.INSTANCE.parent != null){
				无头骑士杰克南瓜.INSTANCE.parent.erase( 无头骑士杰克南瓜.INSTANCE );
			}
			Game.scene().add( 效果 );
		}
		效果.攻击者( 攻击者 );
		效果.伤害( 每发伤害 );
		效果.设置总数量( 总数量 );
	}


	//方便在别处调用设置方法
	public static 无头骑士杰克南瓜 INSTANCE;

	//发射总量/每波数量/波间隔
	private int 总数量 = 0;
	private int 每波数量 = 3;
	private float 波间隔 = 0.4f;
	private int 已发射 = 0;
	private float 伤害 = 0;

	//伤害来源，null时用英雄
	private Char 攻击者;

	//飞剑贴图
	private Item 贴图= new 杰克南瓜();

	//起点/落点随机散布半径（像素）
	private static final float 起点散布 = 12f;
	private static final float 落点散布 = 8f;

	private float 计时 = 0;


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

	//伤害来源
	public void 攻击者( Char c ) {
		攻击者 = c;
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
			发射( 目标.pos );
			已发射++;
		}
	}

	private void 发射(int 目标格) {
		发射(Dungeon.hero.pos,目标格);
	}

	//飞行物.发 是静态方法且每次new（设计即不复用），不能用recycle（静态调用会导致回收对象永远闲置、每波泄漏一个）
	protected void 发射(int 起始格,int 目标格) {
		PointF from = DungeonTilemap.tileCenterToWorld(起始格);
		from.x += Random.Float( -起点散布, 起点散布 );
		from.y += Random.Float( -起点散布, 起点散布 );

		PointF to = DungeonTilemap.tileCenterToWorld( 目标格 );
		to.x += Random.Float( -落点散布, 落点散布 );
		to.y += Random.Float( -落点散布, 落点散布 );

		飞行物.发(from,to,贴图,() -> 到达处理(目标格));
	}

	//飞剑到达目标格时调用（渲染线程回调）：结算伤害
	protected void 到达处理( int 格 ) {
		if (伤害 > 0) {
			final Char 来源 = 攻击者 != null ? 攻击者 : Dungeon.hero;
			Char hit = Actor.findChar(格);
			if (hit != null && hit.alignment != 来源.alignment && hit.isAlive()){
				hit.damage( 伤害, 来源 );
			}
		}
	}
}
