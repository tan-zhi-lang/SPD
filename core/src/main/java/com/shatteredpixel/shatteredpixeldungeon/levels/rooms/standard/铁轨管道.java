
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.铁轨;
import com.watabou.utils.Point;

import java.util.ArrayList;

//管道房水路改成铁轨
public class 铁轨管道 extends SewerPipeRoom {

	@Override
	public void paint(Level level) {
		super.paint(level);

		//水路改成铁轨
		ArrayList<Integer> railCells = new ArrayList<>();
		for (Point p : getPoints()){
			int cell = level.pointToCell(p);
			if (level.map[cell] == Terrain.WATER){
				Painter.set(level, cell, Terrain.EMPTY);
				railCells.add(cell);
			}
		}

		//水门改普通门
		for (Room r : connected.keySet()){
			if (r instanceof SewerPipeRoom){
				connected.get(r).set( Door.Type.REGULAR );
			}
		}

		if (!railCells.isEmpty()){
			level.customTiles.add(铁轨.铺设(level, railCells));
		}
	}
}
