package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.connection;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.铁轨;
import com.watabou.utils.GameMath;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Point;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;
import com.watabou.utils.Rect;

import java.util.ArrayList;

//隧道沿房间中心直线连通各门，路上铺铁轨
public class 铁轨通道 extends ConnectionRoom {

	public void paint(Level level) {

		int floor = level.tunnelTile();

		Rect c = getConnectionSpace();

		ArrayList<Integer> railCells = new ArrayList<>();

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

			铺轨沿线(railCells, level, start, mid);
			铺轨沿线(railCells, level, mid, end);

			Painter.drawLine(level,start,mid,floor);
			Painter.drawLine( level, mid, end, floor );

			door.set( Door.Type.TUNNEL );
		}

		//多门大房间中央随机补一格对角隧道（同 TunnelRoom）
		if (width() >= 7 && height() >= 7 && connected.size() >= 4 && c.square() == 0){
			int cell = level.pointToCell(new Point(c.left, c.top));
			int ofs = 2*Random.Int(4);

			if (level.map[cell+PathFinder.CIRCLE8[(ofs+7)%8]]==floor
					&& level.map[cell + PathFinder.CIRCLE8[(ofs+1)%8]] == floor){
				Painter.set(level, cell + PathFinder.CIRCLE8[ofs], floor);
			}
		}

		//铺上铁轨（按相邻格自动选直轨/弯道）
		if (!railCells.isEmpty()){
			int[] cells = new int[railCells.size()];
			for (int i = 0; i < cells.length; i++){
				cells[i] = railCells.get(i);
			}
			level.customTiles.add(铁轨.铺设(level, cells));
		}
	}

	//收集线段上每一格（含端点）为铁轨格
	private void 铺轨沿线(ArrayList<Integer> railCells, Level level, Point from, Point to){
		int dx = Integer.compare(to.x, from.x);
		int dy = Integer.compare(to.y, from.y);
		Point p = new Point(from);
		railCells.add(p.x + p.y * level.width());
		while (p.x != to.x || p.y != to.y) {
			p.x += dx;
			p.y += dy;
			railCells.add(p.x + p.y * level.width());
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
}
