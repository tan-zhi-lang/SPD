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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.watabou.utils.Point;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;

public abstract class StandardRoom extends Room {
	
	public enum SizeCategory {
		
		NORMAL(4, 10, 1),
		LARGE(10, 14, 2),
		GIANT(14, 18, 3);
		
		public final int minDim, maxDim;
		public final int roomValue;
		
		SizeCategory(int min, int max, int val){
			minDim = min;
			maxDim = max;
			roomValue = val;
		}
		
	}
	
	public SizeCategory sizeCat;
	{ setSizeCat(); }
	
	//Note that if a room wishes to allow itself to be forced to a certain size category,
	//but would (effectively) never roll that size category, consider using Float.MIN_VALUE
	public float[] sizeCatProbs(){
		//always normal by default
		return new float[]{1, 0, 0};
	}
	
	public boolean setSizeCat(){
		return setSizeCat(0, SizeCategory.values().length-1);
	}
	
	//assumes room value is always ordinal+1
	public boolean setSizeCat( int maxRoomValue ){
		return setSizeCat(0, maxRoomValue-1);
	}
	
	//returns false if size cannot be set
	public boolean setSizeCat( int minOrdinal, int maxOrdinal ) {
		float[] probs = sizeCatProbs();
		SizeCategory[] categories = SizeCategory.values();
		
		if (probs.length != categories.length) return false;
		
		for (int i = 0; i < minOrdinal; i++)                    probs[i] = 0;
		for (int i = maxOrdinal+1; i < categories.length; i++)  probs[i] = 0;
		
		int ordinal = Random.chances(probs);
		
		if (ordinal != -1){
			sizeCat = categories[ordinal];
			return true;
		} else {
			return false;
		}
	}
	
	@Override
	public int minWidth() { return sizeCat.minDim; }
	public int maxWidth() { return sizeCat.maxDim; }
	
	@Override
	public int minHeight() { return sizeCat.minDim; }
	public int maxHeight() { return sizeCat.maxDim; }

	//larger standard rooms generally count as multiple rooms for various counting/weighting purposes
	//but there can be exceptions
	public int sizeFactor(){
		return sizeCat.roomValue;
	}

	public int mobSpawnWeight(){
		if (isEntrance()){
			return 1; //entrance rooms don't have higher mob spawns even if they're larger
		}
		return sizeFactor();
	}

	public int connectionWeight(){
		return sizeFactor() * sizeFactor();
	}

	@Override
	public boolean canMerge(Level l, Room other, Point p, int mergeTerrain) {
		int cell = l.pointToCell(pointInside(p, 1));
		return (Terrain.flags[l.map[cell]] & Terrain.SOLID) == 0;
	}

	//FIXME this is a very messy way of handing variable standard rooms
	private static ArrayList<Class<?extends StandardRoom>> rooms = new ArrayList<>();
	static {
		rooms.add(SewerPipeRoom.class);        //0下水道管道——两排平行墙夹一条弯道
		rooms.add(RingRoom.class);             //1环形——围墙围成一圈
		rooms.add(WaterBridgeRoom.class);      //2水桥——水面上一条木桥
		rooms.add(RegionDecoPatchRoom.class);  //3装饰补丁——地面散布装饰地块
		rooms.add(CircleBasinRoom.class);      //4圆形水池——房中央一个圆形水池

		rooms.add(RegionDecoLineRoom.class);   //5装饰线条——地面一排装饰地块
		rooms.add(SegmentedRoom.class);        //6分段房——隔墙把房间分成几块
		rooms.add(PillarsRoom.class);          //7柱厅——房内立着方形柱子
		rooms.add(ChasmBridgeRoom.class);      //8深渊桥——悬崖上架一座桥
		rooms.add(CellBlockRoom.class);        //9牢房——隔墙分成小牢房格子

		rooms.add(CaveRoom.class);             //10洞穴——不规则石墙填出洞窟
		rooms.add(RegionDecoBridgeRoom.class); //11装饰桥——装饰地块铺成的桥
		rooms.add(CavesFissureRoom.class);     //12岩缝——地面裂开一条深坑缝
		rooms.add(CirclePitRoom.class);        //13圆坑——房中央圆形深坑
		rooms.add(CircleWallRoom.class);       //14圆墙——房中央一圈椭圆围墙

		rooms.add(HallwayRoom.class);          //15走廊——一条空走廊穿过房间
		rooms.add(LibraryHallRoom.class);      //16图书馆大厅——四周书架环绕
		rooms.add(LibraryRingRoom.class);      //17环形图书馆——书架围成一圈
		rooms.add(StatuesRoom.class);          //18雕像厅——雕像群对称摆放
		rooms.add(SegmentedLibraryRoom.class); //19分段图书馆——书架分成几段

		rooms.add(RuinsRoom.class);            //20废墟——残墙断壁散落
		rooms.add(RegionDecoPatchRoom.class);  //21装饰补丁——地面散布装饰地块
		rooms.add(ChasmRoom.class);            //22深渊——中央大片悬崖裂谷
		rooms.add(SkullsRoom.class);           //23骷髅坑——环形石堆围绕中心
		rooms.add(RitualRoom.class);           //24仪式房——中央祭祀坛


		rooms.add(PlantsRoom.class);           //25植物房——地面长满草和植物
		rooms.add(AquariumRoom.class);         //26水族房——环形水池中间平台
		rooms.add(PlatformRoom.class);         //27平台房——深坑上架几块平台
		rooms.add(BurnedRoom.class);           //28烧毁房——烧焦地板与残骸
		rooms.add(FissureRoom.class);          //29裂缝房——地面细小裂缝
		rooms.add(GrassyGraveRoom.class);      //30草地墓园——长草上立墓碑
		rooms.add(StripedRoom.class);          //31条纹房——地板条纹装饰
		rooms.add(StudyRoom.class);            //32书房——书架围墙中间书桌
		rooms.add(SuspiciousChestRoom.class);  //33可疑宝箱房——中央基座放宝箱
		rooms.add(MinefieldRoom.class);        //34雷区——地面布满隐藏陷阱

		rooms.add(铁轨桥.class);               //35铁轨桥——深谷上架一条铁轨桥
		rooms.add(铁轨平台.class);             //36铁轨平台——深坑上架平台，桥铺铁轨
		rooms.add(铁轨走廊.class);             //37铁轨走廊——各门直线连通铺铁轨，中心平台
		rooms.add(深渊铁轨.class);             //38深渊铁轨——深渊上架铁轨桥
		rooms.add(铁轨线房.class);             //39铁轨线房——靠墙一排铁轨
		rooms.add(铁轨管道.class);             //40铁轨管道——管道房水路铺铁轨
	}
	
	private static float[][] chances = new float[27][];
	static {
		chances[1] =  new float[]{16,8,8,4,4,   0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0,  1,0,1,0,1,0,1,1,0,0, 0,0,0,0,0,0};
		chances[2] =  new float[]{16,8,8,4,4,   0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0,  1,1,1,1,1,1,1,1,1,1, 0,0,0,0,0,0};
		chances[4] =  chances[3] = chances[2];
		chances[5] =  new float[]{16,8,8,4,0,   0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0,  0,0,0,0,0,0,0,0,0,0, 0,0,0,0,0,0};

		chances[6] =  new float[]{0,0,0,0,0, 10,10,10,5,5, 0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0,  1,1,1,1,1,1,1,1,1,1, 0,0,0,0,0,0};
		chances[10] = chances[9] = chances[8] = chances[7] = chances[6];

		chances[11] = new float[]{0,0,0,0,0, 0,0,0,0,0, 16,8,8,4,4,   0,0,0,0,0, 0,0,0,0,0,  1,1,1,1,1,1,1,1,1,1, 3,3,3,3,3,3};
		chances[15] = chances[14] = chances[13] = chances[12] = chances[11];

		chances[16] = new float[]{0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0, 10,10,10,5,5, 0,0,0,0,0,  1,1,1,1,1,1,1,1,1,1, 0,0,0,0,0,0};
		chances[20] = chances[19] = chances[18] = chances[17] = chances[16];

		chances[21] = new float[]{0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0, 0,0,0,0,0, 10,10,10,5,5,  1,1,1,1,1,1,1,1,1,1, 0,0,0,0,0,0};
		chances[26] = chances[25] = chances[24] = chances[23] = chances[22] = chances[21];
	}
	
	
	public static StandardRoom createRoom(){
		int depth=Dungeon.相对层数();//区域房间类型标准
		return Reflection.newInstance(rooms.get(Random.chances(chances[depth])));
	}
	
}
