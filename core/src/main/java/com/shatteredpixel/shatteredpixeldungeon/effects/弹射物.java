package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.utils.Callback;
import com.watabou.utils.PointF;

//常见游戏那种跳弹效果：向目标格直线飞行，撞墙按镜像角度反弹，最多弹指定次数。
//轨迹用 Ballistica 求（第一腿STOP_SOLID直射，后续腿PROJECTILE），每一段动画用 飞行物 播放。
//纯视觉：不进Actor、不碰回合；每个关键节点都有回调（弹射点/撞角色点/最终落点，均带格子坐标）。
public class 弹射物 {

	//事件监听：按需覆写，不用全实现
	public static abstract class 监听 {
		public void 每次弹射( int 弹射点格, int 剩余次数 ){} //撞墙反弹时
		public void 撞到角色( int 格 ){}                     //被角色截断时
		public void 到达( int 最终落点格 ){}                  //正常飞到目标格/弹光次数时
	}

	//仅最终回调的简版
	public static void 弹( int from, int to, Item item, int 弹射次数 ){
		弹( from, to, item, 弹射次数, (Callback) null );
	}

	public static void 弹( int from, int to, Item item, int 弹射次数, Callback 每次弹 ){
		//Callback简版：每次弹射（撞墙/撞角色）触发一次，参数为弹射点格子
		弹( from, to, item, 弹射次数, 每弹(每次弹) );
	}

	//带伤害版：每次撞到敌人时对敌人造成伤害
	public static void 弹( int from, int to, Item item, int 弹射次数, final float dmg ){
		弹( from, to, item, 弹射次数, dmg, (Callback) null );
	}

	public static void 弹( int from, int to, Item item, int 弹射次数, final float dmg, Callback 每次弹 ){
		弹( from, to, item, 弹射次数, dmg, 每弹(每次弹) );
	}

	public static void 弹( int from, int to, Item item, int 弹射次数, final float dmg, final 监听 listener ){
		弹( from, to, item, 弹射次数, new 监听() {
			@Override
			public void 撞到角色( int 格 ) {
				//伤害统一在撞到角色时结算（反弹决策之前）：击杀→穿透，存活→反弹
				//不能放 每次弹射 里——反弹分支在穿透判定之后才触发，反弹那刀打死也只会弹走尸体
				伤害( 格, dmg );
				if (listener != null) listener.撞到角色( 格 );
			}
			@Override
			public void 每次弹射( int 格, int 剩余次数 ) {
				if (listener != null) listener.每次弹射( 格, 剩余次数 );
			}
			@Override
			public void 到达( int 格 ) {
				if (listener != null) listener.到达( 格 );
			}
		});
	}

	//对格子上的敌人结算伤害（来源=英雄）
	private static void 伤害( int 格, float dmg ){
		if (dmg <= 0) return;
		Char ch = Actor.findChar( 格 );
		if (ch != null && ch.alignment == Char.Alignment.ENEMY){
			ch.damage( dmg);
		}
	}

	//完整监听版
	public static void 弹( int from, int to, Item item, int 弹射次数, final 监听 listener ){
		if (from == to || Dungeon.level == null){
			通知到达( listener, to );
			return;
		}
		//第一腿：from 直射 to，撞墙截断；中途撞到角色（含英雄）则提前截断并反弹
		Ballistica ray = new Ballistica( from, to, Ballistica.STOP_SOLID );
		下一腿( 起点(from), ray, item, 弹射次数, listener, 0, 0 );
	}

	//Callback 转监听：挂在每次弹射上
	public static 监听 每弹( final Callback c ){
		return new 监听() {
			@Override
			public void 每次弹射( int 格, int 剩余次数 ) {
				if (c != null) c.call();
			}
		};
	}

	//墙格起点用抬高弹道（同飞行物/MissileSprite规则）
	private static PointF 起点( int pos ){
		return Dungeon.level.solid[pos]
				? DungeonTilemap.raisedTileCenterToWorld( pos )
				: DungeonTilemap.tileCenterToWorld( pos );
	}

	//播放一腿：从ray起点飞到落点，落地后决定反弹或结束。
	//来dx/来dy：上一段的飞行方向，退化弹道（path只有起点一格）时兜底用
	private static void 下一腿( final PointF fromP, final Ballistica ray, final Item item, final int 剩余, final 监听 listener, final int 来dx, final int 来dy ){
		final int w = Dungeon.level.width();

		//扫描路径：首个存活角色格提前截断（跳过起点格自身；墙格之后不在扫描范围）
		//角色检查在 collisionPos 之前：贴墙站的敌人恰好在 collisionPos 上也要命中，不能穿过去撞墙
		int 截断格 = -1;
		Char 截断者 = null;
		for (int i = 1; i < ray.path.size(); i++){
			int cell = ray.path.get( i );
			Char ch = Actor.findChar( cell );
			if (ch != null){ 截断格 = cell; 截断者 = ch; break; }
			if (cell == ray.collisionPos) break;
		}
		final Char f截断者 = 截断者;

		//本段飞行落点
		int idx;
		if (截断格 != -1){
			idx = ray.path.indexOf( 截断格 );
		} else {
			//STOP_SOLID 在墙前一格碰撞（Ballistica里 collide(path.get(size-1))），
			//下一格是墙则把落点推到墙格本身，否则 solid[end] 恒为 false，撞墙反弹永不触发
			idx = ray.path.indexOf( ray.collisionPos );
			if (idx + 1 < ray.path.size() && Dungeon.level.solid[ ray.path.get(idx + 1) ]){
				idx++;
			}
		}
		int end = ray.path.get( idx );

		//本段飞行方向 = 路径中落点前一步的格差
		int prev = idx >= 1 ? ray.path.get( idx - 1 ) : end;
		int dx = Integer.signum( (end % w) - (prev % w) );
		int dy = Integer.signum( (end / w) - (prev / w) );
		if (dx == 0 && dy == 0){
			//退化弹道（如敌人死在贴墙格，穿透射线第一步就撞墙，path只剩起点）：用来向兜底，
			//并把落点推到紧邻的墙格，保证还能撞墙反弹，而不是停在原地结束
			dx = 来dx;
			dy = 来dy;
			int 墙 = end + dx + dy*w;
			if (dx != 0 || dy != 0){
				if (Dungeon.level.insideMap( 墙 ) && Dungeon.level.solid[ 墙 ]){
					end = 墙;
				}
			}
		}
		final int fEnd = end;
		final int fdx = dx, fdy = dy;

		飞行物.发( fromP, fEnd, item, new Callback() {
			@Override
			public void call() {
				if (fdx == 0 && fdy == 0){ 通知到达( listener, fEnd ); return; }
				//撞角色判定取伤害结算前的状态；规划时截断在此格的角色若已死亡（如发射它的近战这一刀
				//先把敌人砍死，球才飞到），findChar 已为 null，按击杀穿透处理，否则球会停在尸体格上
				Char 被撞 = Actor.findChar( fEnd );
				if (被撞 == null && f截断者 != null && f截断者.pos == fEnd && !f截断者.isAlive()){
					被撞 = f截断者;
				}
				boolean 撞角色 = 被撞 != null;
				//每次撞到角色都触发（含最后一击），伤害在回调内结算
				if (listener != null && 撞角色) listener.撞到角色( fEnd );
				//敌人被打死 → 直接穿透：沿原方向继续，不反弹、不耗弹射次数
				if (撞角色 && !被撞.isAlive()){
					Ballistica next = 沿方向( fEnd, fdx, fdy );
					if (next == null){ 通知到达( listener, fEnd ); return; }
					下一腿( 起点(fEnd), next, item, 剩余, listener, fdx, fdy );
					return;
				}
				//撞墙或撞存活角色且还有弹射次数 → 按镜像角度反弹
				//撞到英雄必反弹：剩余耗尽也弹且不耗次数（撞墙在弹光后仍会终止，不会死循环）
				boolean 反弹 = (剩余 > 0 && (Dungeon.level.solid[fEnd] || 撞角色))
						|| (剩余 <= 0 && 被撞 instanceof Hero);
				if (反弹){
					int 镜像Y = fEnd + fdx - fdy*w;   //只反射竖直分量
					int 镜像X = fEnd - fdx + fdy*w;   //只反射水平分量
					int nx, ny;
					if (fdy == 0){                    //纯水平：竖直反射是空操作（镜像Y会取到墙后格），只能反弹水平
						nx = -fdx; ny = 0;
					} else if (fdx == 0){             //纯垂直：水平反射是空操作，只能反弹竖直
						nx = 0; ny = -fdy;
					} else if (通( 镜像Y )){ nx = fdx;  ny = -fdy; }
					else if (通( 镜像X )){ nx = -fdx; ny = fdy; }
					else { nx = -fdx; ny = -fdy; }   //墙角双堵 → 原路弹回
					if (listener != null) listener.每次弹射( fEnd, 剩余 );
					Ballistica next = 沿方向( fEnd, nx, ny );
					if (next == null){ 通知到达( listener, fEnd ); return; }
					下一腿( 起点(fEnd), next, item, Math.max(0, 剩余 - 1), listener, nx, ny );
					return;
				}
				通知到达( listener, fEnd );
			}
		});
	}

	//沿格方向直线延伸到图内最远处，再取该方向上的弹道（只撞墙截断，角色格由下一腿扫描）
	private static Ballistica 沿方向( int cur, int dx, int dy ){
		int w = Dungeon.level.width();
		int far = cur;
		int step = dx + dy*w;
		for (int i = 1; i <= 24; i++){
			int n = cur + step*i;
			if (!Dungeon.level.insideMap(n)) break;
			far = n;
		}
		if (far == cur) return null;
		return new Ballistica( cur, far, Ballistica.STOP_SOLID );
	}

	private static boolean 通( int cell ){
		return Dungeon.level.insideMap( cell ) && !Dungeon.level.solid[ cell ];
	}

	private static void 通知到达( 监听 listener, int 格 ){
		if (listener != null) listener.到达( 格 );
	}
}
