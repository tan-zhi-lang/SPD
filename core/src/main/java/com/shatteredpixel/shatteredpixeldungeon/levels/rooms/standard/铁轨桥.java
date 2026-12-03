
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.铁轨;

import java.util.ArrayList;

//装饰深谷上架一条铁轨桥
public class 铁轨桥 extends StandardBridgeRoom {

	//can be large because the line breaks the space up
	public float[] sizeCatProbs(){
		return new float[]{2, 1, 0};
	}

	protected int maxBridgeWidth( int roomDimension ) {
		return 1;
	}

	protected int spaceTile(){
		return Terrain.REGION_DECO_ALT;
	}

	@Override
	protected int bridgeTile() {
		return Terrain.EMPTY_SP;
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
			int[] cells = new int[railCells.size()];
			for (int i = 0; i < cells.length; i++){
				cells[i] = railCells.get(i);
			}
			level.customTiles.add(铁轨.铺设(level, cells));
		}
	}
}
