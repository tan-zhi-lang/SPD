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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.connection;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public abstract class ConnectionRoom extends Room {
	
	@Override
	public int minWidth() { return 3; }
	public int maxWidth() { return 10; }
	
	@Override
	public int minHeight() { return 3; }
	public int maxHeight() { return 10; }
	
	@Override
	public int minConnections(int direction) {
		if (direction == ALL)   return 2;
		else                    return 0;
	}
	
	//FIXME this is a very messy way of handing variable connection rooms
	private static ArrayList<Class<?extends ConnectionRoom>> rooms = new ArrayList<>();
	static {
		rooms.add(TunnelRoom.class);      //0隧道——笔直走廊连接各门
		rooms.add(BridgeRoom.class);      //1桥——深渊上架一条桥
		rooms.add(漏水通道.class);        //2漏水通道——顶墙漏口向下流水，周边长草

		rooms.add(PerimeterRoom.class);   //3环形回廊——沿房边一圈通道
		rooms.add(WalkwayRoom.class);     //4天桥——悬崖上架一条栈道

		rooms.add(RingTunnelRoom.class);  //5环形隧道——围墙围成环圈通道
		rooms.add(RingBridgeRoom.class);  //6环形桥——深渊上环圈桥
		rooms.add(雕像通道.class);        //7雕像通道——隧道两侧立一排雕像
		rooms.add(铁轨通道.class);        //8铁轨通道——隧道各门直线连通，路上铺铁轨
	}
	
	private static float[][] chances = new float[27][];
	static {
		//1
		chances[1] =  new float[]{10, 1, 10,
				0, 2,
				2, 1, 0, 0};
		chances[4] =  chances[3] = chances[2] = chances[1];
		chances[5] =  new float[]{10, 0, 10,
				0, 0,
				0, 0, 0, 0};
		//2
		chances[6] =  new float[]{0, 0, 0,
				11, 3,
				0, 0, 11, 0};
		chances[10] = chances[9] = chances[8] = chances[7] = chances[6];
		//3
		chances[11] = new float[]{3, 0, 0,
				0, 5,
				5, 3, 0, 9};
		chances[15] = chances[14] = chances[13] = chances[12] = chances[11];
		//4
		chances[16] = new float[]{0, 0, 0,
				9, 3,
				3, 1, 9, 0};
		chances[20] = chances[19] = chances[18] = chances[17] = chances[16];
		
		chances[21] = chances[5];
		//5
		chances[22] = new float[]{7.5f, 4, 0,
				0, 2,
				3, 2, 7.5f, 0};
		chances[26] = chances[25] = chances[24] = chances[23] = chances[22];
	}
	
	public static ConnectionRoom createRoom(){
		int depth=Dungeon.相对层数();//区域房间类型连接
		return Reflection.newInstance(rooms.get(Random.chances(chances[depth])));
	}
}
