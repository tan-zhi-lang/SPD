
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.plants.Firebloom;

public class 障碍书房 extends SpecialRoom {

	@Override
	public int minWidth() { return 10; }
	@Override
	public int minHeight() { return 10; }

	private static short[] 地形表= {
			4,4,4,4,4,4,4,4,4,4,
			4,1,1,1,1,1,1,1,1,4,
			4,1,4,4,4,4,4,4,1,4,
			4,1,4,27,27,27,27,4,1,4,
			4,1,4,27,14,14,27,4,1,4,
			4,1,4,27,14,14,27,4,1,4,
			4,13,4,27,14,27,27,4,1,4,
			4,15,4,4,5,4,12,4,1,4,
			4,15,15,15,15,15,15,13,1,4,
			4,4,4,4,4,4,4,4,4,4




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


		level.addItemToSpawn( new PotionOfLiquidFlame().房间物品());
		level.addItemToSpawn( new Firebloom.Seed().房间物品());

		level.drop(Generator.randomScroll(),level.randomItemCell(this));
		level.drop(Generator.randomScroll(),level.randomItemCell(this));
	}

}
