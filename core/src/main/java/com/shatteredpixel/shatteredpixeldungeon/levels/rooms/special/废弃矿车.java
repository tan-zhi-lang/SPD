

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.铁轨;
import com.watabou.utils.Random;

public class 废弃矿车 extends SpecialRoom {

	@Override
	public int minWidth() { return 7; }
	public int minHeight() { return 7; }

	@Override
	public void paint(Level level) {
		Painter.fill(level,this,Terrain.WALL);
		Painter.fill( level, this, 1, Terrain.EMPTY );
		Door door = entrance();
		door.set( Door.Type.REGULAR );


		//铁轨：横穿房间随机一行（不再固定中间行）
		int railLeft = this.left + 1, railRight = this.right - 1;
		int railY = Random.Int(this.top + 1, this.bottom);
		int[] railCells = new int[railRight - railLeft + 1];
		for (int i = 0; i < railCells.length; i++){
			railCells[i] = railLeft + i + railY * level.width();
		}
		铁轨 rail = 铁轨.铺设(level, railCells);
		level.customTiles.add(rail);
		GameScene.add(rail, false);

		level.drop(new 秘银(),level.randomItemCell(this));

		if(Random.Int(0,1)==0)
		level.drop(new 秘银(),level.randomItemCell(this));
	}

}
