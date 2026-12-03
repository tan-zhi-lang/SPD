
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;

public class 下水道漏水 extends SpecialRoom {

	@Override
	public int minWidth() { return 10; }
	@Override
	public int minHeight() { return 10; }

	private static short[] 地形表= {
			4,4,4,12,12,12,12,4,4,4,
			4,20,15,29,29,29,29,29,2,4,
			4,2,15,29,29,1,29,29,29,4,
			4,29,29,29,2,15,29,15,2,4,
			4,20,15,29,0,15,29,15,20,4,
			4,1,15,0,0,15,29,29,29,4,
			4,1,0,0,0,0,0,29,2,4,
			4,2,0,0,0,20,2,15,15,4,
			4,1,15,15,2,1,1,2,15,4,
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

		level.drop(Generator.random(),level.randomItemCell(this));
		level.drop(Generator.random(),level.randomItemCell(this));

	}

}
