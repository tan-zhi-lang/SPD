


package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.connection;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.GameMath;
import com.watabou.utils.Point;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;
import com.watabou.utils.Rect;

//隧道两侧立一排雕像；各门直线连通到门中心
public class 雕像通道 extends ConnectionRoom {

	@Override
	public void paint(Level level) {
		int floor = level.tunnelTile();

		//门中心，所有门连通到这一点
		PointF dc = new PointF(0, 0);
		for (Door door : connected.values()) {
			dc.x += door.x;
			dc.y += door.y;
		}
		Point c = new Point((int) dc.x / connected.size(), (int) dc.y / connected.size());
		if (Random.Float() < dc.x % 1) c.x++;
		if (Random.Float() < dc.y % 1) c.y++;
		c.x = (int) GameMath.gate(left + 1, c.x, right - 1);
		c.y = (int) GameMath.gate(top + 1, c.y, bottom - 1);
		Rect connSpace = new Rect(c.x, c.y, c.x, c.y);

		for (Door door : connected.values()) {
			Point start = new Point(door);
			if (start.x == left)        start.x++;
			else if (start.y == top)    start.y++;
			else if (start.x == right)  start.x--;
			else if (start.y == bottom) start.y--;

			int rightShift = start.x < connSpace.left   ? connSpace.left  - start.x
					: start.x > connSpace.right  ? connSpace.right - start.x : 0;
			int downShift  = start.y < connSpace.top    ? connSpace.top   - start.y
					: start.y > connSpace.bottom ? connSpace.bottom - start.y : 0;

			Point mid;
			Point end;
			if (door.x == left || door.x == right) {
				mid = new Point(start.x + rightShift, start.y);
				end = new Point(mid.x, mid.y + downShift);
			} else {
				mid = new Point(start.x, start.y + downShift);
				end = new Point(mid.x + rightShift, mid.y);
			}

			Painter.drawLine(level, start, mid, floor);
			Painter.drawLine(level, mid, end, floor);
			立雕像沿线(level, start, mid, floor);
			立雕像沿线(level, mid, end, floor);

			door.set(Door.Type.TUNNEL);
		}
	}

	//沿隧道段两侧立雕像，只立在墙上，遇到隧道地面就跳过，不堵路
	private void 立雕像沿线(Level level, Point from, Point to, int floor) {
		int dx = Integer.compare(to.x, from.x);
		int dy = Integer.compare(to.y, from.y);
		Point p = new Point(from);
		立雕像(level, p, floor);
		while (p.x != to.x || p.y != to.y) {
			p.x += dx;
			p.y += dy;
			立雕像(level, p, floor);
		}
	}

	private void 立雕像(Level level, Point p, int floor) {
		int[][] 偏移 = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
		for (int[] d : 偏移) {
			int x = p.x + d[0];
			int y = p.y + d[1];
			if (x <= left || x >= right || y <= top || y >= bottom) continue;
			int cell = x + y * level.width();
			if (level.map[cell] == floor) continue;
			Painter.set(level, x, y, Terrain.STATUE);
		}
	}

}
