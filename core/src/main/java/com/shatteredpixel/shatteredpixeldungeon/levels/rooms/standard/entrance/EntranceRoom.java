/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.entrance;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.GuidePage;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.Guidebook;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.StandardRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.exit.CircleWallEntranceRoom;
import com.watabou.utils.Point;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public class EntranceRoom extends StandardRoom {
	
	@Override
	public int minWidth() {
		return Math.max(super.minWidth(), 5);
	}
	
	@Override
	public int minHeight() {
		return Math.max(super.minHeight(), 5);
	}

	@Override
	public boolean isEntrance() {
		return true;
	}

	@Override
	public boolean canMerge(Level l, Room other, Point p, int mergeTerrain) {
		if (Dungeon.depth <= 2) {
			return false;
		} else {
			return super.canMerge(l, other, p, mergeTerrain);
		}
	}

	@Override
	public boolean canPlaceTrap(Point p) {
		if (Dungeon.depth == 1) {
			return false;
		} else {
			return super.canPlaceTrap(p);
		}
	}

	public void paint(Level level ) {
		
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1, Terrain.EMPTY );
		
		for (Room.Door door : connected.values()) {
			door.set( Room.Door.Type.REGULAR );
		}

		int entrance;
		do {
			entrance = level.pointToCell(random(2));
		} while (level.findMob(entrance) != null);
		Painter.set( level, entrance, Terrain.ENTRANCE );

		if (Dungeon.depth == 1){
			level.transitions.add(new LevelTransition(level, entrance, LevelTransition.Type.SURFACE));
		} else {
			level.transitions.add(new LevelTransition(level, entrance, LevelTransition.Type.REGULAR_ENTRANCE));
		}

		placeEarlyGuidePages(level, this);

	}

	public static void placeEarlyGuidePages(Level level, Room r){
		//use a separate generator here so meta progression doesn't affect levelgen
		Random.pushGenerator();

		//places the first guidebook page on floor 1
		if (Dungeon.depth == 1 &&
				(!Document.ADVENTURERS_GUIDE.isPageRead(Document.GUIDE_INTRO) || SPDSettings.intro() )){
			int pos;
			do {
				//can't be on bottom row of tiles
				pos = level.pointToCell(new Point( Random.IntRange( r.left + 1, r.right - 1 ),
						Random.IntRange( r.top + 1, r.bottom - 2 )));
			} while (pos == level.entrance() || level.map[pos] == Terrain.REGION_DECO);
			level.drop( new Guidebook(), pos );
			Document.ADVENTURERS_GUIDE.deletePage(Document.GUIDE_INTRO);
		}

		//places the third guidebook page on floor 2
		if (Dungeon.depth == 2 && !Document.ADVENTURERS_GUIDE.isPageFound(Document.GUIDE_SEARCHING)){
			int pos;
			do {
				//can't be on bottom row of tiles
				pos = level.pointToCell(new Point( Random.IntRange( r.left + 1, r.right - 1 ),
						Random.IntRange( r.top + 1, r.bottom - 2 )));
			} while (pos == level.entrance() || level.map[pos] == Terrain.REGION_DECO);
			GuidePage p = new GuidePage();
			p.page(Document.GUIDE_SEARCHING);
			level.drop( p, pos );
		}

		Random.popGenerator();
	}

	private static ArrayList<Class<?extends StandardRoom>> rooms = new ArrayList<>();
	static {
		rooms.add(WaterBridgeEntranceRoom.class);        //0水桥——水面上一条木桥
		rooms.add(RegionDecoPatchEntranceRoom.class);    //1装饰补丁——地面散布装饰地块
		rooms.add(RingEntranceRoom.class);               //2环形——围墙围成一圈
		rooms.add(CircleBasinEntranceRoom.class);        //3圆形水池——房中央一个圆形水池

		rooms.add(RegionDecoLineEntranceRoom.class);     //4装饰线条——地面一排装饰地块
		rooms.add(ChasmBridgeEntranceRoom.class);        //5深渊桥——悬崖上架一座桥
		rooms.add(PillarsEntranceRoom.class);            //6柱厅——房内立着方形柱子
		rooms.add(CellBlockEntranceRoom.class);          //7牢房——隔墙分成小牢房格子

		rooms.add(CaveEntranceRoom.class);               //8洞穴——不规则石墙填出洞窟
		rooms.add(RegionDecoBridgeEntranceRoom.class);   //9装饰桥——装饰地块铺成的桥
		rooms.add(CavesFissureEntranceRoom.class);       //10岩缝——地面裂开一条深坑缝
		rooms.add(CircleWallEntranceRoom.class);         //11圆墙——房中央一圈椭圆围墙

		rooms.add(HallwayEntranceRoom.class);            //12走廊——一条空走廊穿过房间
		rooms.add(StatuesEntranceRoom.class);            //13雕像厅——雕像群对称摆放
		rooms.add(LibraryHallEntranceRoom.class);        //14图书馆大厅——四周书架环绕
		rooms.add(LibraryRingEntranceRoom.class);        //15环形图书馆——书架围成一圈

		rooms.add(RegionDecoPatchEntranceRoom.class);    //16装饰补丁——地面散布装饰地块
		rooms.add(RuinsEntranceRoom.class);              //17废墟——残墙断壁散落
		rooms.add(ChasmEntranceRoom.class);              //18深渊——中央大片悬崖裂谷
		rooms.add(RitualEntranceRoom.class);             //19仪式房——中央祭祀坛
	}

	private static float[][] chances = new float[27][];
	static {
		//first 2 floors only use simpler entrance rooms
		chances[1] =  new float[]{4,3,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0};
		chances[2] =  chances[1];
		chances[3] =  new float[]{4,3,2,1, 0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0};
		chances[5] =  chances[4] = chances[3];

		chances[6] = new float[]{0,0,0,0,  4,3,2,1, 0,0,0,0, 0,0,0,0, 0,0,0,0};
		chances[10] = chances[9] = chances[8] = chances[7] = chances[6];

		chances[11] = new float[]{0,0,0,0, 0,0,0,0, 4,3,2,1, 0,0,0,0, 0,0,0,0};
		chances[15] = chances[14] = chances[13] = chances[12] = chances[11];

		chances[16] = new float[]{0,0,0,0, 0,0,0,0, 0,0,0,0, 4,3,2,1, 0,0,0,0};
		chances[20] = chances[19] = chances[18] = chances[17] = chances[16];

		chances[21] = new float[]{0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0, 4,3,2,1};
		chances[26] = chances[25] = chances[24] = chances[23] = chances[22] = chances[21];
	}

	public static StandardRoom createEntrance(){
		int depth=Dungeon.相对层数();//区域房间类型入口
		return Reflection.newInstance(rooms.get(Random.chances(chances[depth])));
	}

}
