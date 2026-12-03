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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.exit;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.StandardRoom;
import com.watabou.utils.Point;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public class ExitRoom extends StandardRoom {
	
	@Override
	public int minWidth() {
		return Math.max(super.minWidth(), 5);
	}
	
	@Override
	public int minHeight() {
		return Math.max(super.minHeight(), 5);
	}

	@Override
	public boolean isExit() {
		return true;
	}

	public void paint(Level level) {

		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1, Terrain.EMPTY );
		
		for (Room.Door door : connected.values()) {
			door.set( Room.Door.Type.REGULAR );
		}
		
		int exit = level.pointToCell(random( 2 ));
		Painter.set( level, exit, Terrain.EXIT );
		level.transitions.add(new LevelTransition(level, exit, LevelTransition.Type.REGULAR_EXIT));
	}
	
	@Override
	public boolean canPlaceCharacter(Point p, Level l) {
		return super.canPlaceCharacter(p, l) && l.pointToCell(p) != l.exit();
	}

	private static ArrayList<Class<?extends StandardRoom>> rooms = new ArrayList<>();
	static {
		rooms.add(WaterBridgeExitRoom.class);        //0水桥——水面上一条木桥
		rooms.add(RegionDecoPatchExitRoom.class);    //1装饰补丁——地面散布装饰地块
		rooms.add(RingExitRoom.class);               //2环形——围墙围成一圈
		rooms.add(CircleBasinExitRoom.class);        //3圆形水池——房中央一个圆形水池

		rooms.add(RegionDecoLineExitRoom.class);     //4装饰线条——地面一排装饰地块
		rooms.add(ChasmBridgeExitRoom.class);        //5深渊桥——悬崖上架一座桥
		rooms.add(PillarsExitRoom.class);            //6柱厅——房内立着方形柱子
		rooms.add(CellBlockExitRoom.class);          //7牢房——隔墙分成小牢房格子

		rooms.add(CaveExitRoom.class);               //8洞穴——不规则石墙填出洞窟
		rooms.add(RegionDecoBridgeExitRoom.class);   //9装饰桥——装饰地块铺成的桥
		rooms.add(CavesFissureExitRoom.class);       //10岩缝——地面裂开一条深坑缝
		rooms.add(CircleWallExitRoom.class);         //11圆墙——房中央一圈椭圆围墙

		rooms.add(HallwayExitRoom.class);            //12走廊——一条空走廊穿过房间
		rooms.add(StatuesExitRoom.class);            //13雕像厅——雕像群对称摆放
		rooms.add(LibraryHallExitRoom.class);        //14图书馆大厅——四周书架环绕
		rooms.add(LibraryRingExitRoom.class);        //15环形图书馆——书架围成一圈

		rooms.add(RegionDecoPatchExitRoom.class);    //16装饰补丁——地面散布装饰地块
		rooms.add(RuinsExitRoom.class);              //17废墟——残墙断壁散落
		rooms.add(ChasmExitRoom.class);              //18深渊——中央大片悬崖裂谷
		rooms.add(RitualExitRoom.class);             //19仪式房——中央祭祀坛
	}

	private static float[][] chances = new float[27][];
	static {
		//floor 1 only uses simpler exit rooms
		chances[1] =  new float[]{4,3,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0};
		chances[2] =  new float[]{4,3,2,1, 0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0};
		chances[5] =  chances[4] = chances[3] = chances[2];

		chances[6] = new float[]{0,0,0,0,  4,3,2,1, 0,0,0,0, 0,0,0,0, 0,0,0,0};
		chances[10] = chances[9] = chances[8] = chances[7] = chances[6];

		chances[11] = new float[]{0,0,0,0, 0,0,0,0, 4,3,2,1, 0,0,0,0, 0,0,0,0};
		chances[15] = chances[14] = chances[13] = chances[12] = chances[11];

		chances[16] = new float[]{0,0,0,0, 0,0,0,0, 0,0,0,0, 4,3,2,1, 0,0,0,0};
		chances[20] = chances[19] = chances[18] = chances[17] = chances[16];

		chances[21] = new float[]{0,0,0,0, 0,0,0,0, 0,0,0,0, 0,0,0,0, 4,3,2,1};
		chances[26] = chances[25] = chances[24] = chances[23] = chances[22] = chances[21];
	}

	public static StandardRoom createExit(){
		int depth=Dungeon.相对层数();//区域房间类型出口
		return Reflection.newInstance(rooms.get(Random.chances(chances[depth])));
	}
}
