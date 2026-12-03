

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.交互.泰拉马桶;
import com.shatteredpixel.shatteredpixeldungeon.items.food.大便;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Point;

public class 泰拉马桶房 extends SpecialRoom {

	public void paint( Level level ) {

		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1, Terrain.EMPTY );

		Point c = center();
		int cx = c.x;
		int cy = c.y;

		Door door = entrance();
		door.set( Door.Type.REGULAR );

		泰拉马桶 statue = new 泰拉马桶();
		statue.pos = cx + cy * level.width();
		level.mobs.add( statue );


		level.drop(new 大便(),level.randomItemCell(this));
		level.drop(new 大便(),level.randomItemCell(this));
	}
}
