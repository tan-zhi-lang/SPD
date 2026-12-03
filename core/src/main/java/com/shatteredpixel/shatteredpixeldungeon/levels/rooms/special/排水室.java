
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.items.Dewdrop;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Random;

public class 排水室 extends SpecialRoom {

	@Override
	public int minWidth() { return 10; }
	@Override
	public int minHeight() { return 10; }

	private static short[] 地形表= {
			4,12,12,12,12,12,12,12,12,4,
			4,29,29,29,29,29,29,29,29,4,
			4,4,12,29,12,12,29,12,4,4,
			4,0,0,29,29,29,29,0,0,4,
			4,29,4,12,29,29,12,4,29,4,
			4,29,29,29,29,29,29,29,29,4,
			4,4,12,29,12,12,29,12,4,4,
			4,29,29,29,29,29,29,29,29,4,
			4,29,29,29,0,0,29,29,29,4,
			4,4,4,4,4,4,4,4,4,4,



	};

	@Override
	public void paint(Level level) {
		铺地图连通(level,地形表,10);


		Door door = entrance();
		if (door != null) {
			door.set( Door.Type.REGULAR );
			//门内侧保证可通行，防止地形表用墙/雕像/木障碍/水晶堵住门
			int dx = door.x == left ? left + 1 : door.x == right ? right - 1 : door.x;
			int dy = door.y == top ? top + 1 : door.y == bottom ? bottom - 1 : door.y;
			int 门内格 = dx + dy * level.width();
			if ((Terrain.flags[level.map[门内格]] & Terrain.PASSABLE) == 0) {
				Painter.set(level, 门内格, Terrain.EMPTY);
			}
		}

		level.drop(new Dewdrop(),level.randomItemCell(this));
		level.drop(new Dewdrop(),level.randomItemCell(this));
		level.drop(new Dewdrop(),level.randomItemCell(this));

		level.drop(new Dewdrop(),level.randomItemCell(this));
		level.drop(new Dewdrop(),level.randomItemCell(this));

		if(Random.Int(0,1)==0)
		level.drop(new Dewdrop(),level.randomItemCell(this));
		if(Random.Int(0,1)==0)
		level.drop(new Dewdrop(),level.randomItemCell(this));
		if(Random.Int(0,1)==0)
		level.drop(new Dewdrop(),level.randomItemCell(this));

		if(Random.Int(0,1)==0)
		level.drop(new Dewdrop(),level.randomItemCell(this));
		if(Random.Int(0,1)==0)
		level.drop(new Dewdrop(),level.randomItemCell(this));

	}

}
