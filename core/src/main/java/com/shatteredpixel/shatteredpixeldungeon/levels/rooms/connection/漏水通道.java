

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.connection;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.GameMath;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Point;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;
import com.watabou.utils.Rect;

//房内全铺地板，四周长草；顶墙漏口流水到底部积水；各门直线连通到门中心，路最后铺，永不被水草堵住
public class 漏水通道 extends ConnectionRoom {

	public void paint(Level level) {

		int floor = level.tunnelTile();

		Rect c = getConnectionSpace();

		for (Door door : connected.values()) {

			Point start;
			Point mid;
			Point end;

			start = new Point(door);
			if (start.x == left)        start.x++;
			else if (start.y == top)    start.y++;
			else if (start.x == right)  start.x--;
				else if (start.y == bottom) start.y--;

			int rightShift;
			int downShift;

			if (start.x < c.left)           rightShift = c.left - start.x;
			else if (start.x > c.right)     rightShift = c.right - start.x;
			else                            rightShift = 0;

			if (start.y < c.top)            downShift = c.top - start.y;
			else if (start.y > c.bottom)    downShift = c.bottom - start.y;
			else                            downShift = 0;

			//always goes inward first
			if (door.x == left || door.x == right){
				mid = new Point(start.x + rightShift, start.y);
				end = new Point(mid.x, mid.y + downShift);

			} else {
				mid = new Point(start.x, start.y + downShift);
				end = new Point(mid.x + rightShift, mid.y);

			}

			Painter.drawLine( level, start, mid, floor );
			Painter.drawLine( level, mid, end, floor );
		}

		//fill in an extra diagonal tile at center randomly if we're a larger room with many connections
		//this makes the shape a bit more varied in these cases
		if (width() >= 7 && height() >= 7 && connected.size() >= 4 && c.square() == 0){
			int cell = level.pointToCell(new Point(c.left, c.top));
			int ofs = 2*Random.Int(4);

			//check that it doesn't create and extra tile of tunnel before doing so
			if (level.map[cell+PathFinder.CIRCLE8[(ofs+7)%8]]==floor
				&& level.map[cell + PathFinder.CIRCLE8[(ofs+1)%8]] == floor){
				Painter.set(level, cell + PathFinder.CIRCLE8[ofs], floor);
			}
		}

		//四周内圈撒草、被踩踏的草、装饰地板
		for (int x = left + 1; x <= right - 1; x++) {
			撒草(level, x, top + 1);
			撒草(level, x, bottom - 1);
		}
		for (int y = top + 2; y <= bottom - 2; y++) {
			撒草(level, left + 1, y);
			撒草(level, right - 1, y);
		}

		//顶墙开漏口(装饰墙)：顶墙该格不是门才设装饰墙，下方可以放水的地方放水，水周围可以放草丛的地方放草丛
		for (int i = Random.IntRange(1, 3); i > 0; i--) {
			//漏口x夹在房间内部，绝不画出墙外
			int x = GameMath.gate(left + 1, Random.IntRange(left + 1, right - 1), right - 1);

			//顶墙该格是门(关门/开门/锁门/骷髅锁门/秘密门/水晶门)就跳过，绝不画出墙上
			int 顶格 = level.map[x + top * level.width()];
			boolean 是门格 = 顶格 == Terrain.DOOR || 顶格 == Terrain.OPEN_DOOR
					|| 顶格 == Terrain.LOCKED_DOOR || 顶格 == Terrain.HERO_LKD_DR
					|| 顶格 == Terrain.SECRET_DOOR || 顶格 == Terrain.CRYSTAL_DOOR;
			for (Door door : connected.values()) {
				if (door.x == x && door.y == top) 是门格 = true;
			}
			if (是门格) continue;

			Painter.set(level, x, top, Terrain.WALL_DECO);

			//下方可以放水的地方放水：只铺在地板/装饰地板/草丛上，绝不画出墙外和墙
			for (int y = top + 1; y <= bottom - 1; y++) {
				int 地面 = level.map[x + y * level.width()];
				if (地面 != Terrain.EMPTY && 地面 != Terrain.EMPTY_DECO
						&& 地面 != Terrain.GRASS && 地面 != Terrain.HIGH_GRASS) continue;
				Painter.set(level, x, y, Terrain.WATER);

				//水周围可以放草丛的地方放草丛：只撒在地板/装饰地板上
				int[][] 偏移 = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
				for (int[] d : 偏移) {
					int nx = x + d[0];
					int ny = y + d[1];
					if (nx <= left || nx >= right || ny <= top || ny >= bottom) continue;
					int 邻地 = level.map[nx + ny * level.width()];
					if (邻地 == Terrain.EMPTY || 邻地 == Terrain.EMPTY_DECO) 撒草(level, nx, ny);
				}
			}

			//水洼夹在房间内部，小房间自动缩小，绝不画出墙外
			int ex = GameMath.gate(left + 1, x - 1, right - 2);
			int ey = GameMath.gate(top + 1, bottom - 3, bottom - 1);
			Painter.fillEllipse(level, ex, ey,
								Math.max(1, Math.min(3, right - ex)),
								Math.max(1, Math.min(3, bottom - ey)), Terrain.WATER);
		}

		for (Door door : connected.values()) {
			door.set( Door.Type.TUNNEL );
		}
	}

	//returns the space which all doors must connect to (usually 1 cell, but can be more)
	//Note that, like rooms, this space is inclusive to its right and bottom sides
	protected Rect getConnectionSpace(){
		Point c = getDoorCenter();

		return new Rect(c.x, c.y, c.x, c.y);
	}

	//returns a point equidistant from all doors this room has
	protected final Point getDoorCenter(){
		PointF doorCenter = new PointF(0, 0);

		for (Door door : connected.values()) {
			doorCenter.x += door.x;
			doorCenter.y += door.y;
		}

		Point c = new Point((int)doorCenter.x / connected.size(), (int)doorCenter.y / connected.size());
		if (Random.Float() < doorCenter.x % 1) c.x++;
		if (Random.Float() < doorCenter.y % 1) c.y++;
		c.x = (int)GameMath.gate(left+1,c.x,right-1);
		c.y = (int)GameMath.gate(top+1,c.y,bottom-1);

		return c;
	}


	private void 撒草(Level level, int x, int y) {
		switch (Random.Int(5)) {
			case 0: case 1: Painter.set(level, x, y, Terrain.HIGH_GRASS); break;
			case 2: case 3: Painter.set(level, x, y, Terrain.GRASS); break;
			default: Painter.set(level, x, y, Terrain.EMPTY_DECO); break;
		}
	}

}
