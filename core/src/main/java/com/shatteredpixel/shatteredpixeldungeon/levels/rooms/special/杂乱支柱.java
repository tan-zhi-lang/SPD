
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.items.weapon.岩砾;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.ThrowingStone;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.watabou.utils.Random;

public class 杂乱支柱 extends SpecialRoom {

	@Override
	public int minWidth() { return 10; }
	@Override
	public int minHeight() { return 10; }

	private static short[] 地形表= {
			4,4,4,4,4,4,4,4,4,4,
			4,25,1,2,2,2,2,1,25,4,
			4,1,2,1,1,1,1,2,1,4,
			4,2,1,15,4,15,4,1,2,4,
			4,2,1,4,1,4,15,1,2,4,
			4,2,1,15,4,15,4,1,2,4,
			4,2,1,4,15,4,15,1,2,4,
			4,1,2,1,1,1,1,2,1,4,
			4,25,1,2,2,2,2,1,25,4,
			4,4,4,4,4,4,4,4,4,4,



	};

	@Override
	public void paint(Level level) {
		铺地图连通(level,地形表,10);

		Door door = entrance();
		if (door != null) {
			door.set( Door.Type.EMPTY );
		}

		level.drop(Random.oneOf(new ThrowingStone(),new 岩砾()),level.randomItemCell(this));
	}

}
