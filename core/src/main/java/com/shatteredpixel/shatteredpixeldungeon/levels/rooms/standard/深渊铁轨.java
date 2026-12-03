
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.铁轨;

import java.util.ArrayList;

//深渊上架铁轨桥
public class 深渊铁轨 extends StandardBridgeRoom {

	protected int maxBridgeWidth( int roomDimension ) {
		return roomDimension >= 7 ? 2 : 1;
	}

	protected int spaceTile(){
		return Terrain.CHASM;
	}

	@Override
	public void paint(Level level) {
		super.paint(level);

		//桥面铺铁轨
		ArrayList<Integer> railCells = new ArrayList<>();
		for (int i = bridgeRect.left; i < bridgeRect.right; i++){
			for (int j = bridgeRect.top; j < bridgeRect.bottom; j++){
				railCells.add(i + j*level.width());
			}
		}
		if (!railCells.isEmpty()){
			level.customTiles.add(铁轨.铺设(level, railCells));
		}
	}
}
