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

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.secret.SecretWellRoom;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;

import java.util.ArrayList;
import java.util.Arrays;

public abstract class SpecialRoom extends Room {
	
	@Override
	public int minWidth() { return 5; }
	public int maxWidth() { return 10; }
	
	@Override
	public int minHeight() {
		return 5;
	}
	public int maxHeight() { return 10; }
	
	@Override
	public int maxConnections(int direction) {
		return 1;
	}
	
	private Door entrance;
	
	public Door entrance() {
		if (entrance == null){
			if (connected.isEmpty()){
				return null;
			} else {
				entrance = connected.values().iterator().next();
			}
		}
		return entrance;
	}
	
	private static final String ENTRANCE = "entrance";
	
	@Override
	public void storeInBundle(Bundle bundle) {
		super.storeInBundle(bundle);
		if (entrance() != null){
			bundle.put(ENTRANCE, entrance());
		}
	}
	
	@Override
	public void restoreFromBundle(Bundle bundle) {
		super.restoreFromBundle(bundle);
		if (bundle.contains(ENTRANCE)){
			entrance = (Door)bundle.get(ENTRANCE);
		}
	}

	//9 special rooms which give equipment more often than consumables (or as often as)
	private static final ArrayList<Class<? extends SpecialRoom>> EQUIP_SPECIALS = new ArrayList<>( Arrays.asList(
			WeakFloorRoom.class, CryptRoom.class, PoolRoom.class, ArmoryRoom.class, SentryRoom.class,
			StatueRoom.class, CrystalVaultRoom.class, CrystalChoiceRoom.class, SacrificeRoom.class,

			杂乱支柱.class,//

			毒气宝箱怪房.class,
			超级魔法绵羊房.class
																												));

	//10 SPECIAL ROOMS WHICH GIVE CONSUMABLES MORE OFTEN THAN EQUIPMENT
	//NOTE THAT ALCHEMY ROOMS ARE SPAWNED SEPARATELY
	private static final ArrayList<Class<? extends SpecialRoom>> CONSUMABLE_SPECIALS = new ArrayList<>( Arrays.asList(
			RunestoneRoom.class,GardenRoom.class,LibraryRoom.class,StorageRoom.class,
			TreasuryRoom.class,SecretWellRoom.class,

			SecretWellRoom.class,//新增
			MagicWellRoom.class,//新增
			干涸大井.class,//
			附魔日晷房.class,//

			粮仓.class,
			养植室.class,
			养鱼房.class,
			障碍书房.class,
			损坏房.class,

			ToxicGasRoom.class,MagicalFireRoom.class,魔法冰霜房间.class,
			TrapsRoom.class,CrystalPathRoom.class,DM0房.class
	) );

	//only one special that uses crystal keys per floor
	public static final ArrayList<Class<? extends SpecialRoom>> CRYSTAL_KEY_SPECIALS = new ArrayList<>( Arrays.asList(
			PitRoom.class, CrystalVaultRoom.class, CrystalChoiceRoom.class, CrystalPathRoom.class
	) );

	//only one special that generates a potion per floor
	private static final ArrayList<Class<? extends SpecialRoom>> POTION_SPAWN_ROOMS = new ArrayList<>( Arrays.asList(
			PoolRoom.class, SentryRoom.class, StorageRoom.class, ToxicGasRoom.class, MagicalFireRoom.class,魔法冰霜房间.class, TrapsRoom.class

	) );

	//有房间物品()的房间，简单模式不生成
	private static final ArrayList<Class<? extends SpecialRoom>> 房间物品房 = new ArrayList<>( Arrays.asList(
			PoolRoom.class, SentryRoom.class, SacrificeRoom.class,
			毒气宝箱怪房.class, 超级魔法绵羊房.class,泰拉马桶房.class,
			StorageRoom.class, 障碍书房.class,
			ToxicGasRoom.class, MagicalFireRoom.class, 魔法冰霜房间.class, TrapsRoom.class, DM0房.class
	) );

	public static ArrayList<Class<? extends Room>> runSpecials = new ArrayList<>();
	public static ArrayList<Class<? extends Room>> floorSpecials = new ArrayList<>();
	//本层已用/禁用的类型，池子重填时排除，保证每层不重复出同类
	private static final ArrayList<Class<? extends Room>> floorBanned = new ArrayList<>();
	
	private static int pitNeededDepth = -1;
	
	public static void initForRun() {
		runSpecials = new ArrayList<>();

		ArrayList<Class<?extends Room>> runEquipSpecials = (ArrayList<Class<?extends Room>>)EQUIP_SPECIALS.clone();
		ArrayList<Class<?extends Room>> runConsSpecials = (ArrayList<Class<?extends Room>>)CONSUMABLE_SPECIALS.clone();

		Random.shuffle(runEquipSpecials);
		Random.shuffle(runConsSpecials);

		// TODO currently always a consumable special first as there's 1 more of them, adjust as needed if adding more
		runSpecials.add(runConsSpecials.remove(0));

		while (!runEquipSpecials.isEmpty() || !runConsSpecials.isEmpty()){
			if (!runEquipSpecials.isEmpty())    runSpecials.add(runEquipSpecials.remove(0));
			if (!runConsSpecials.isEmpty())     runSpecials.add(runConsSpecials.remove(0));
		}

		if (Dungeon.更改玩法(更改玩法.简单模式)){
			runSpecials.removeAll(房间物品房);
		}

		pitNeededDepth = -1;
	}
	
	public static void initForFloor(){
		floorSpecials = (ArrayList<Class<?extends Room>>) runSpecials.clone();
		floorBanned.clear();
		
		//laboratory rooms spawn on floor 3 or 4 each chapter
		if (Dungeon.labRoomNeeded() && !Dungeon.更改玩法(更改玩法.简单模式)){
			Dungeon.LimitedDrops.LAB_ROOM.count++;
			floorSpecials.add(0, LaboratoryRoom.class);
		}
	}
	
	private static void useType( Class<?extends Room> type ) {
		floorSpecials.remove( type );
		if (CRYSTAL_KEY_SPECIALS.contains(type)){
			floorSpecials.removeAll(CRYSTAL_KEY_SPECIALS);
			禁用整组(CRYSTAL_KEY_SPECIALS);
		}
		if (POTION_SPAWN_ROOMS.contains(type)){
			floorSpecials.removeAll(POTION_SPAWN_ROOMS);
			禁用整组(POTION_SPAWN_ROOMS);
		}
		if (!floorBanned.contains(type)) floorBanned.add(type);
		if (runSpecials.remove( type )) {
			runSpecials.add( type );
		}
	}

	//整组记入本层禁用表
	private static void 禁用整组(ArrayList<Class<? extends SpecialRoom>> 组){
		for (Class<?extends Room> t : 组){
			if (!floorBanned.contains(t)) floorBanned.add(t);
		}
	}

	public static void resetPitRoom(int depth){
		if (pitNeededDepth == depth) pitNeededDepth = -1;
	}
	
	public static SpecialRoom createRoom(){
		if (Dungeon.depth == pitNeededDepth){
			pitNeededDepth = -1;
			
			useType( PitRoom.class );
			return new PitRoom();
			
		} else if (floorSpecials.contains(LaboratoryRoom.class)) {
		
			useType(LaboratoryRoom.class);
			return new LaboratoryRoom();
		
		} else {

			if (Dungeon.bossLevel(Dungeon.相对层数() + 1)){
				floorSpecials.remove(WeakFloorRoom.class);
				if (!floorBanned.contains(WeakFloorRoom.class)) floorBanned.add(WeakFloorRoom.class);
			}

			//池子耗尽时从 runSpecials 重填（排除本层已禁用类型），支持无上限的特殊房数量
			if (floorSpecials.isEmpty()){
				floorSpecials = (ArrayList<Class<?extends Room>>) runSpecials.clone();
				floorSpecials.removeAll(floorBanned);
			}
			if (floorSpecials.isEmpty()) return null;

			//60% chance for front of queue, 30% chance for next, 10% for one after that
			int index = Random.chances(new float[]{6, 3, 1});
			while (index >= floorSpecials.size()) index--;
			//Random.chances 在 sum=0 时返回 -1，防御
			if (index < 0 || floorSpecials.isEmpty()) return null;

			Room r = Reflection.newInstance(floorSpecials.get( index ));

			if (r instanceof WeakFloorRoom){
				pitNeededDepth = Dungeon.depth + 1;
			}
			
			useType( r.getClass() );
			return (SpecialRoom)r;
		
		}
	}
	
	private static final String ROOMS	= "special_rooms";
	private static final String PIT	    = "pit_needed";
	
	public static void restoreRoomsFromBundle( Bundle bundle ) {
		runSpecials.clear();
		if (bundle.contains( ROOMS )) {
			for (Class<? extends Room> type : bundle.getClassArray(ROOMS)) {
				runSpecials.add(type);
			}
		} else {
			initForRun();
			ShatteredPixelDungeon.reportException(new Exception("specials array didn't exist!"));
		}
		pitNeededDepth = bundle.getInt(PIT);
	}
	
	public static void storeRoomsInBundle( Bundle bundle ) {
		bundle.put( ROOMS, runSpecials.toArray(new Class[0]) );
		bundle.put( PIT, pitNeededDepth );
	}
}
