
package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.tiles.custom.铁轨;
import com.watabou.utils.Random;
import com.watabou.utils.Rect;

import java.util.ArrayList;

//深坑上架平台，平台间的桥铺铁轨
public class 铁轨平台 extends StandardRoom {

	@Override
	public int minWidth() {
		return Math.max(super.minWidth(), 6);
	}

	@Override
	public int minHeight() {
		return Math.max(super.minHeight(), 6);
	}

	@Override
	public float[] sizeCatProbs() {
		return new float[]{6, 3, 1};
	}

	@Override
	public void merge(Level l, Room other, Rect merge, int mergeTerrain) {
		if (mergeTerrain != Terrain.CHASM && connected.containsKey(other)
				&& (other instanceof PlatformRoom || other instanceof 铁轨平台 || other instanceof ChasmRoom)){
			super.merge(l, other, merge, Terrain.CHASM);
			Painter.set(l, connected.get(other), Terrain.EMPTY_SP);
		} else {
			super.merge(l, other, merge, mergeTerrain);
		}
	}

	@Override
	public void paint(Level level) {

		Painter.fill( level, this, Terrain.WALL );

		Painter.fill( level, this, 1, Terrain.CHASM );

		ArrayList<Rect> platforms = new ArrayList<>();
		ArrayList<Rect> bridges = new ArrayList<>();
		splitPlatforms( new Rect(left+2, top+2, right-2, bottom-2), platforms, bridges);

		for (Rect platform : platforms){
			Painter.fill( level, platform.left, platform.top, platform.width()+1, platform.height()+1, Terrain.EMPTY_SP);
		}

		for (Rect bridge : bridges){
			Painter.fill( level, bridge.left, bridge.top, bridge.width()+1, bridge.height()+1, Terrain.EMPTY_SP);
		}

		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
			Painter.drawInside(level, this, door, 2, Terrain.EMPTY_SP);
		}

		//平台间的桥铺铁轨
		ArrayList<Integer> railCells = new ArrayList<>();
		for (Rect bridge : bridges){
			for (int i = bridge.left; i <= bridge.right; i++){
				for (int j = bridge.top; j <= bridge.bottom; j++){
					railCells.add(i + j*level.width());
				}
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

	private void splitPlatforms( Rect curPlatform, ArrayList<Rect> allPlatforms, ArrayList<Rect> allBridges ){
		int curArea = (curPlatform.width()+1) * (curPlatform.height()+1);

		//chance to split scales between 0% and 100% between areas of 25 and 36
		if (Random.Float() < (curArea-25)/11f){
			if (curPlatform.width() > curPlatform.height() ||
					(curPlatform.width() == curPlatform.height() && Random.Int(2) == 0)){

				//split the platform
				int splitX = Random.IntRange( curPlatform.left+2, curPlatform.right-2);
				splitPlatforms( new Rect( curPlatform.left, curPlatform.top, splitX-1, curPlatform.bottom) , allPlatforms, allBridges);
				splitPlatforms( new Rect( splitX+1, curPlatform.top, curPlatform.right, curPlatform.bottom) , allPlatforms, allBridges);

				//add a bridge between
				int bridgeY = Random.NormalIntRange(curPlatform.top, curPlatform.bottom);
				Rect bridge = new Rect( splitX - 1, bridgeY, splitX + 1, bridgeY);
				allPlatforms.add( bridge );
				allBridges.add( bridge );

			} else {

				//split the platform
				int splitY = Random.IntRange( curPlatform.top+2, curPlatform.bottom-2);
				splitPlatforms( new Rect( curPlatform.left, curPlatform.top, curPlatform.right, splitY-1) , allPlatforms, allBridges);
				splitPlatforms( new Rect( curPlatform.left, splitY+1, curPlatform.right, curPlatform.bottom) , allPlatforms, allBridges);

				//add a bridge between
				int bridgeX = Random.NormalIntRange(curPlatform.left, curPlatform.right);
				Rect bridge = new Rect( bridgeX, splitY-1, bridgeX, splitY+1);
				allPlatforms.add( bridge );
				allBridges.add( bridge );

			}
		} else {
			allPlatforms.add(curPlatform);
		}
	}

}
