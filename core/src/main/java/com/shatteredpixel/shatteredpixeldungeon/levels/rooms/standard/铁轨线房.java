
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.铁轨;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

//靠墙一排铁轨线
public class 铁轨线房 extends StatueLineRoom {

	private static final int N = 0;
	private static final int E = 1;
	private static final int S = 2;
	private static final int W = 3;

	@Override
	public void paint(Level level) {
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1 , Terrain.EMPTY );

		float[] sidePreferences = new float[]{1, 1, 1, 1};

		//try to place the rail line along a wall without doors
		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
			if (door.y == top) sidePreferences[N] -= 2;
			if (door.y == top+1) sidePreferences[N] -= 1;

			if (door.y == bottom) sidePreferences[S] -= 2;
			if (door.y == bottom-1) sidePreferences[S] -= 1;

			if (door.x == left) sidePreferences[W] -= 2;
			if (door.x == left+1) sidePreferences[W] -= 1;

			if (door.x == right) sidePreferences[E] -= 2;
			if (door.x == right-1) sidePreferences[E] -= 1;
		}

		//if there are no walls with no doors, prefer fewer doors (corner doors count for half)
		int chosenSide = Random.chances(sidePreferences);
		while (chosenSide == -1) {
			sidePreferences[N]++;
			sidePreferences[E]++;
			sidePreferences[S]++;
			sidePreferences[W]++;
			chosenSide = Random.chances(sidePreferences);
		}

		ArrayList<Integer> railCells = new ArrayList<>();
		铺线沿边(chosenSide, level, railCells);
		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
			Painter.drawInside(level, this, door, 1, Terrain.EMPTY);
		}

		if (!railCells.isEmpty()){
			level.customTiles.add(铁轨.铺设(level, railCells));
		}
	}

	private void 铺线沿边(Integer side, Level level, ArrayList<Integer> railCells){
		switch (side){
			case 0: //N
				铺线(level, railCells, new Point(left+1, top+1), new Point(right-1, top+1));
				break;
			case 1: //E
				铺线(level, railCells, new Point(right-1, top+1), new Point(right-1, bottom-1));
				break;
			case 2: //S
				铺线(level, railCells, new Point(left+1, bottom-1), new Point(right-1, bottom-1));
				break;
			case 3: //W
				铺线(level, railCells, new Point(left+1, top+1), new Point(left+1, bottom-1));
				break;
		}
	}

	//画地板线并收集每格为铁轨格
	private void 铺线(Level level, ArrayList<Integer> railCells, Point from, Point to){
		Painter.drawLine(level, from, to, Terrain.EMPTY);
		int dx = Integer.compare(to.x, from.x);
		int dy = Integer.compare(to.y, from.y);
		Point p = new Point(from);
		railCells.add(p.x + p.y*level.width());
		while (p.x != to.x || p.y != to.y){
			p.x += dx;
			p.y += dy;
			railCells.add(p.x + p.y*level.width());
		}
	}

}
