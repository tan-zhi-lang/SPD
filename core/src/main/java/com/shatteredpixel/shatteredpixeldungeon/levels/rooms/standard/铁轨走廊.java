
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.铁轨;
import com.watabou.utils.GameMath;
import com.watabou.utils.Point;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;
import com.watabou.utils.Rect;

import java.util.ArrayList;

//各门直线连通到房中心，路上铺铁轨，中心一圈平台
public class 铁轨走廊 extends StandardRoom {

	@Override
	public int minWidth() {
		return Math.max(5, super.minWidth());
	}

	@Override
	public int minHeight() {
		return Math.max(5, super.minHeight());
	}

	@Override
	public boolean canMerge(Level l, Room other, Point p, int mergeTerrain) {
		return (other instanceof HallwayRoom || other instanceof 铁轨走廊)
				&& super.canMerge(l, other, p, mergeTerrain);
	}

	@Override
	public void merge(Level l, Room other, Rect merge, int mergeTerrain) {
		super.merge(l, other, merge, mergeTerrain);
		Room.Door d = connected.get(other);
		if (d != null) Painter.set(l, d, Terrain.EMPTY_SP);
	}

	@Override
	public void paint(Level level) {

		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1 , Terrain.EMPTY );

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

			Painter.drawLine( level, start, mid, Terrain.EMPTY );
			Painter.drawLine( level, mid, end, Terrain.EMPTY );

		}

		//中心 3x3 平台，铺轨避开中心
		Painter.fill( level, c.left, c.top, 3, 3, Terrain.EMPTY_SP );
		if (isEntrance()){
			Painter.fill(level, c.left + 1, c.top + 1, 1, 1, Terrain.ENTRANCE_SP);
		} else if (isExit()){
			Painter.fill(level, c.left + 1, c.top + 1, 1, 1, Terrain.EXIT);
		}

		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
		}

		//铺上铁轨（按相邻格自动选直轨/弯道）
		ArrayList<Integer> pathCells = new ArrayList<>();
		for (int cell : railCells){
			int x = cell % level.width();
			int y = cell / level.width();
			if (x < c.left || x > c.right || y < c.top || y > c.bottom){
				pathCells.add(cell);
			}
		}
		if (!pathCells.isEmpty()){
			int[] cells = new int[pathCells.size()];
			for (int i = 0; i < cells.length; i++){
				cells[i] = pathCells.get(i);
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
		Point c = center();

		c.x = (int) GameMath.gate(left+2,c.x,right-2);
		c.y = (int) GameMath.gate(top+2,c.y,bottom-2);

		return new Rect(c.x-1, c.y-1, c.x+1, c.y+1);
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
		c.x = (int) GameMath.gate(left+2,c.x,right-2);
		c.y = (int)GameMath.gate(top+2,c.y,bottom-2);

		return c;
	}

}
