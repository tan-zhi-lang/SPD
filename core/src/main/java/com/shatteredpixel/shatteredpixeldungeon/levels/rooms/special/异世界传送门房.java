

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.英雄断剑;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.tiles.CustomTilemap;
import com.watabou.noosa.Tilemap;
import com.watabou.utils.Point;

public class 异世界传送门房 extends SpecialRoom {

	@Override
	public int minWidth() { return 7; }
	public int minHeight() { return 7; }

	@Override
	public void paint(Level level) {
		Painter.fill(level,this,Terrain.WALL);
		Painter.fill( level, this, 1, Terrain.EMPTY );
		Point c=center();

		Door door = entrance();
		door.set( Door.Type.REGULAR );

		CustomTilemap vis=new 异世界传送门();
		if(vis!=null){
			vis.pos(c.x-1,c.y-1);
			level.customTiles.add(vis);
			GameScene.add(vis,false);
		}
		int pos=c.x + c.y * level.width();
		level.drop(new 英雄断剑(),pos);

	}

	public static class 异世界传送门 extends CustomTilemap{

		{
			texture = Assets.Environment.异世界传送门;

			tileW = tileH = 3;
		}

		final int TEX_WIDTH = 48;

		@Override
		public Tilemap create() {
			Tilemap v = super.create();
			v.map(mapSimpleImage(0, 0, TEX_WIDTH), 3);
			return v;
		}
		@Override
		public String name(int tileX, int tileY) {
			return "异世界传送门";
		}

		@Override
		public String desc(int tileX, int tileY) {
			return "这是另一个世界的传送门，不过只有物品从里面出来的份。";
		}
	}
}
