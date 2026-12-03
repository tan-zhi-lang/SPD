package com.shatteredpixel.shatteredpixeldungeon.tiles.custom;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.tiles.CustomTilemap;
import com.watabou.noosa.Tilemap;
import com.watabou.utils.Bundle;
import com.watabou.utils.SparseArray;

import java.util.ArrayList;
import java.util.HashSet;

public class 铁轨 extends CustomTilemap {

	{
		texture = Assets.Environment.铁轨;
	}

	protected SparseArray<Integer> tileOverrides = new SparseArray<>();

	public static final int SKIP = -1;
	//铁轨.png 32x48，共6格16x16：两格直轨 + 四格弯道
	public static final int 竖直 = 0; //连接 上+下
	public static final int 横向 = 1; //连接 左+右
	public static final int 右下 = 2; //连接 下+右
	public static final int 左下 = 3; //连接 下+左
	public static final int 右上 = 4; //连接 上+右
	public static final int 左上 = 5; //连接 上+左

	//ArrayList 重载，直接传收集好的格子
	public static 铁轨 铺设(Level level, ArrayList<Integer> railCells){
		int[] cells = new int[railCells.size()];
		for (int i = 0; i < cells.length; i++){
			cells[i] = railCells.get(i);
		}
		return 铺设(level, cells);
	}

	//按相邻铁轨格自动选直轨/弯道，cells 为关卡 map index，返回可直接 add 的铁轨
	public static 铁轨 铺设(Level level, int... cells){
		铁轨 rail = new 铁轨();
		int w = level.width();
		int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE, maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
		HashSet<Integer> set = new HashSet<>();
		for (int c : cells){
			set.add(c);
			minX = Math.min(minX, c%w);
			maxX = Math.max(maxX, c%w);
			minY = Math.min(minY, c/w);
			maxY = Math.max(maxY, c/w);
		}
		rail.setRect(minX, minY, maxX-minX+1, maxY-minY+1);
		//路径外的格子（含外接矩形空隙）不渲染，避免铁轨铺到墙上
		for (int y = minY; y <= maxY; y++){
			for (int x = minX; x <= maxX; x++){
				if (!set.contains(x + y*w)){
					rail.overrideTile(x, y, SKIP);
				}
			}
		}
		for (int c : cells){
			boolean up = set.contains(c-w), down = set.contains(c+w);
			boolean left = set.contains(c-1), right = set.contains(c+1);
			int tile;
			if (up && down) tile = 竖直;
			else if (left && right) tile = 横向;
			else if (down && right) tile = 右下;
			else if (down && left) tile = 左下;
			else if (up && right) tile = 右上;
			else if (up && left) tile = 左上;
			else if (up || down) tile = 竖直; //端点按延伸方向
			else tile = 横向;
			rail.overrideTile(level, c%w, c/w, tile);
		}
		return rail;
	}

	//specify a tile (in rail coordinates) to override. 0,0 is top-left
	public void overrideTile(int x, int y, int override){
		tileOverrides.put(x + tileW*y, override);
	}

	//specify a tile (int level coords) to override
	public void overrideTile(Level level, int x, int y, int override){
		x -= tileX;
		y -= tileY;
		tileOverrides.put(x + tileW*y, override);
	}

	//specify a tile (int level map index) to override
	public void overrideTile(int tile, Level level, int override){
		int x = tile % level.width() - tileX;
		int y = tile / level.width() - tileY;
		tileOverrides.put(x + tileW*y, override);
	}

	@Override
	public Tilemap create() {
		Tilemap v = super.create();
		int[] data = new int[tileW*tileH];
		int i = 0;
		for (int y = 0; y < tileH; y++){
			for (int x = 0; x < tileW; x++){
				if (tileOverrides.containsKey(i)){
					data[i] = tileOverrides.get(i);
				} else {
					data[i] = SKIP; //未指定的格不渲染
				}
				i++;
			}
		}
		v.map( data, tileW );
		return v;
	}

	@Override
	public String name(int tileX, int tileY) {
		int cell = tileX + tileW*tileY;
		if (tileOverrides.containsKey(cell) && tileOverrides.get(cell) == SKIP){
			return null;
		}
		return Messages.get(this, "name");
	}

	@Override
	public String desc(int tileX, int tileY) {
		int cell = tileX + tileW*tileY;
		if (tileOverrides.containsKey(cell) && tileOverrides.get(cell) == SKIP){
			return null;
		}
		return Messages.get(this, "desc");
	}

	public static final String OVERRIDES_KEYS = "overrides_keys";
	public static final String OVERRIDES_VALUES = "overrides_values";

	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		int[] keys = tileOverrides.keyArray();
		int[] values = new int[keys.length];
		for (int i = 0; i < keys.length; i++){
			values[i] = tileOverrides.get(keys[i]);
		}
		bundle.put(OVERRIDES_KEYS, keys);
		bundle.put(OVERRIDES_VALUES, values);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		tileOverrides.clear();
		int[] keys = bundle.getIntArray(OVERRIDES_KEYS);
		int[] values = bundle.getIntArray(OVERRIDES_VALUES);
		for (int i = 0; i < keys.length; i++){
			tileOverrides.put(keys[i], values[i]);
		}
	}
}
