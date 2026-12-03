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

package com.shatteredpixel.shatteredpixeldungeon.levels;

import com.shatteredpixel.shatteredpixeldungeon.Bones;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Blob;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.SacrificialFire;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.EbonyMimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GoldenMimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Statue;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Ghost;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.Artifact;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.DriedRose;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.DocumentPage;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.GuidePage;
import com.shatteredpixel.shatteredpixeldungeon.items.journal.RegionLorePage;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.CrystalKey;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.GoldenKey;
import com.shatteredpixel.shatteredpixeldungeon.items.keys.Key;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.CrackedSpyglass;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MimicTooth;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.journal.Document;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.levels.builders.Builder;
import com.shatteredpixel.shatteredpixeldungeon.levels.builders.FigureEightBuilder;
import com.shatteredpixel.shatteredpixeldungeon.levels.builders.LoopBuilder;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.secret.SecretRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.MagicalFireRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.PitRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.SacrificeRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.ShopRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.SpecialRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.StatueRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.下水道漏水;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.刷怪笼房;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.地狱乱葬岗;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.废弃矿车;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.异世界传送门房;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.排水室;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.星之果实神殿;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.死刑室;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.洞穴支撑;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.监狱牢笼;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.矮人传送魔法阵;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.矮人城皇室;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.special.魔法冰霜房间;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.StandardRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.entrance.EntranceRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.standard.exit.ExitRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.BlazingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.BurningTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ChillingTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.DisintegrationTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.ExplosiveTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.FrostTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.PitfallTrap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.WornDartTrap;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.ShadowCaster;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.高玩禁止;
import com.watabou.utils.BArray;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public abstract class RegularLevel extends Level {
	
	protected ArrayList<Room> rooms;
	
	protected Builder builder;
	
	protected Room roomEntrance;
	protected Room roomExit;
	
	@Override
	protected boolean build() {
		
		builder = builder();
		
		ArrayList<Room> initRooms = initRooms();
		Random.shuffle(initRooms);
		
		do {
			for (Room r : initRooms){
				r.neigbours.clear();
				r.connected.clear();
			}
			rooms = builder.build((ArrayList<Room>)initRooms.clone());
		} while (rooms == null);
		
		return painter().paint(this, rooms);
		
	}
	
	protected ArrayList<Room> initRooms() {
		ArrayList<Room> initRooms = new ArrayList<>();
		initRooms.add ( roomEntrance = EntranceRoom.createEntrance());
		initRooms.add( roomExit = ExitRoom.createExit());

		//force max standard rooms and multiple by 1.5x for large levels
		int standards = standardRooms(feeling == Feeling.LARGE);
		if (feeling == Feeling.LARGE){
			standards = (int)Math.ceil(standards * 1.5f);
		}
		standards = Math.max(1, Math.round(standards * 房间数量() ));

		for (int i = 0; i < standards; i++) {
			StandardRoom s;
			do {
				s = StandardRoom.createRoom();
			} while (!s.setSizeCat( standards-i ));
			initRooms.add(s);
		}
		if (Random.Int(3) != 0) {
			if (Random.Int(13)==0){
				if (Dungeon.bossLevel()){
					Statistics.qualifiedForBossRemainsBadge = true;
				}
				Bones.leave();
			}
		}
		if (Dungeon.shopOnLevel())
			initRooms.add(new ShopRoom());

		int 固定特殊房 = add固定特殊房(initRooms);

		//force max special rooms and add one more for large levels
		int specials = specialRooms(feeling == Feeling.LARGE);
		if (feeling == Feeling.LARGE){
			specials++;
		}
		specials = Math.max(1, Math.round(specials * 房间数量()));
		specials = Math.max(1, specials - 固定特殊房);

		SpecialRoom.initForFloor();
		int 已生成 = 0;
		while (已生成 < specials) {
			SpecialRoom s = SpecialRoom.createRoom();
			if (s == null) break;//特殊房池彻底耗尽，正常收尾
			if (s instanceof PitRoom) specials++;
			initRooms.add(s);
			已生成++;
		}
		
		int secrets = SecretRoom.secretsForFloor(Dungeon.相对层数());
		//one additional secret for secret levels
		if (feeling == Feeling.SECRETS) secrets++;
		secrets = Math.max(1, Math.round(secrets * 房间数量()));

		for (int i = 0; i < secrets; i++) {
			initRooms.add(SecretRoom.createRoom());
		}
		
		return initRooms;
	}
	
	//本层固定添加的特殊房，返回数量（占特殊房配额，specials 相应扣减，避免总房间过多 builder 布局失败）
	private int add固定特殊房(ArrayList<Room> initRooms){
		int n = 0;
		if(Dungeon.相对层数()==3){ initRooms.add(new 排水室()); n++; }
		if(Dungeon.相对层数()==8){ initRooms.add(new 死刑室()); n++; }
		if(Dungeon.相对层数()==13){ initRooms.add(new 星之果实神殿()); n++; }
		if(Random.Int(25)==0){ initRooms.add(new 刷怪笼房()); }
		if(Dungeon.相对层数()==13){ initRooms.add(new 废弃矿车()); n++; }
		if(Dungeon.相对层数()==13||Dungeon.相对层数()==18){ initRooms.add(new 矮人传送魔法阵()); n++; }
		if(Dungeon.相对层数()==23){ initRooms.add(new 异世界传送门房()); n++; }
		if(Dungeon.区域层数(3)){
			if(Dungeon.区域()==1){ initRooms.add(new 下水道漏水()); n++; }
			if(Dungeon.区域()==2){ initRooms.add(new 监狱牢笼()); n++; }
			if(Dungeon.区域()==3){ initRooms.add(new 洞穴支撑()); n++; }
			if(Dungeon.区域()==4){ initRooms.add(new 矮人城皇室()); n++; }
			if(Dungeon.区域()==5){ initRooms.add(new 地狱乱葬岗()); n++; }
		}
		return n;
	}
	
	protected static float 房间数量(){
		float x=1;
		if(算法.彩蛋("更小"))x/=2;
		if(算法.彩蛋("更大"))x*=2;
		if(算法.彩蛋("超级大"))x*=3;
		x*=Dungeon.房间数量;
		return GameMath.gate(1,x,3);
	}

	protected int standardRooms(boolean forceMax){
		return 0;
	}
	
	protected int specialRooms(boolean forceMax){
		return 0;
	}
	
	protected Builder builder(){
		if (Random.Int(2) == 0){
			return new LoopBuilder()
					.setLoopShape( 2 ,
							Random.Float(0f, 0.65f),
							Random.Float(0f, 0.50f));
		} else {
			return new FigureEightBuilder()
					.setLoopShape( 2 ,
							Random.Float(0.3f, 0.8f),
							0f);
		}

	}
	
	protected abstract Painter painter();
	
	protected int nTraps() {
		return Random.NormalIntRange( 2, 3 + (Dungeon.相对层数()/5) );
	}
	
	protected Class<?>[] trapClasses(){
		return new Class<?>[]{WornDartTrap.class};
	}

	protected float[] trapChances() {
		return new float[]{1};
	}
	
	@Override
	public int mobLimit() {
		int mobs = 3 + Dungeon.相对层数() % 5 + Random.Int(3);
		if (Dungeon.相对层数() == 1){
//			if (!Statistics.amuletObtained) mobs=0;
//			else mobs=8;
			mobs=11;
			//on floor 1, 8 pre-set mobs are created so the player can get level 2.
		}

		if (feeling == Feeling.LARGE){
			mobs = (int)Math.ceil(mobs * 1.33f);
		}
		mobs=(int)Math.ceil(Level.刷怪数量()*mobs);
		return mobs;
	}
	
	@Override
	protected void createMobs() {
		int mobsToSpawn = mobLimit();

		ArrayList<Room> stdRooms = new ArrayList<>();
		for (Room room : rooms) {
			if (room instanceof StandardRoom) {
				for (int i = 0; i < ((StandardRoom) room).mobSpawnWeight(); i++) {
					stdRooms.add(room);
				}
			}
		}
		Random.shuffle(stdRooms);
		Iterator<Room> stdRoomIter = stdRooms.iterator();

		boolean[] entranceFOV = new boolean[length()];
		Point c = cellToPoint(entrance());
		ShadowCaster.castShadow(c.x, c.y, width(), entranceFOV, losBlocking, 8);

		boolean[] entranceWalkable = BArray.not(solid, null);
		for (int y = roomEntrance.top + 1; y < roomEntrance.bottom; y++) {
			for (int x = roomEntrance.left + 1; x < roomEntrance.right; x++) {
				int cell = x + y * width();
				if (passable[cell]) entranceWalkable[cell] = true;
			}
		}
		PathFinder.buildDistanceMap(entrance(), entranceWalkable, 8);

		//0 高密度刷怪：超过此阈值改用枚举取位，避免随机重试在已塞满的房间反复失败
		boolean[] occupied = new boolean[length()];

		Mob mob = null;
		while (mobsToSpawn > 0) {
			if (mob == null) mob = createMob();

			if (!stdRoomIter.hasNext()) stdRoomIter = stdRooms.iterator();
			Room roomToSpawn = stdRoomIter.next();

			boolean placed = mobsToSpawn > 30
					? tryPlaceMobFast(mob, roomToSpawn, entranceFOV, occupied)
					: tryPlaceMob(mob, roomToSpawn, entranceFOV, 30);
			if (!placed) {
				mobsToSpawn--;
				continue;
			}

			mobsToSpawn--;
			if (mob.pos != -1) {
				mobs.add(mob);
				mob = null;
			}

			if (Dungeon.相对层数() >= 1 && mobsToSpawn > 0 && Random.Int(4) == 0) {
				mob = createMob();
				boolean bonusPlaced = mobsToSpawn > 30
						? tryPlaceMobFast(mob, roomToSpawn, entranceFOV, occupied)
						: tryPlaceMob(mob, roomToSpawn, entranceFOV, 30);
				mobsToSpawn--;
				if (bonusPlaced && mob.pos != -1) {
					mobs.add(mob);
					mob = null;
				}
			}
		}

		for (Mob m : mobs) {
			int pos = m.pos;
			if (map[pos] == Terrain.HIGH_GRASS || map[pos] == Terrain.FURROWED_GRASS) {
				map[pos] = Terrain.GRASS;
				losBlocking[pos] = false;
			}
		}
	}

	private boolean tryPlaceMob(Mob mob, Room room, boolean[] entranceFOV, int tries) {
		do {
			mob.pos = pointToCell(room.random());
			tries--;
		} while (tries >= 0 && cannotPlaceMob(mob, room, entranceFOV));
		return tries >= 0;
	}

	//0 高密度刷怪：随机起点遍历房间格子取首位合法格，O(w*h) 一次到位
	private boolean tryPlaceMobFast(Mob mob, Room room, boolean[] entranceFOV, boolean[] occupied) {
		int w = room.right - room.left;
		int h = room.bottom - room.top;
		if (w <= 0 || h <= 0) return false;

		int startX = room.left + Random.Int(w);
		int startY = room.top + Random.Int(h);
		int baseW = width();

		for (int dy = 0; dy < h; dy++) {
			int y = room.top + ((startY - room.top + dy) % h);
			for (int dx = 0; dx < w; dx++) {
				int x = room.left + ((startX - room.left + dx) % w);
				int pos = x + y * baseW;
				if (occupied[pos]) continue;
				mob.pos = pos;
				if (!cannotPlaceMob(mob, room, entranceFOV)) {
					occupied[pos] = true;
					return true;
				}
				mob.pos = -1;
			}
		}
		return false;
	}

	private boolean cannotPlaceMob(Mob mob, Room room, boolean[] entranceFOV) {
		int pos = mob.pos;
		return pos == -1
			   || findMob(pos) != null
			   || entranceFOV[pos]
			   || PathFinder.distance[pos] != Integer.MAX_VALUE
			   || !passable[pos]
			   || solid[pos]
			   || !room.canPlaceCharacter(cellToPoint(pos), this)
			   || pos == entrance()
			   || pos == exit()
			   || traps.get(pos) != null
			   || plants.get(pos) != null
			   || (!openSpace[pos] && mob.properties().contains(Char.Property.LARGE));
	}

	@Override
	public int randomRespawnCell( Char ch ) {
		int count = 0;
		int cell = -1;

		while (true) {

			if (++count > 30) {
				return -1;
			}

			Room room = randomRoom( StandardRoom.class );
			if (room == null || room == roomEntrance) {
				continue;
			}

			cell = pointToCell(room.random(1));
			if (!heroFOV[cell]
					&& Actor.findChar( cell ) == null
					&& passable[cell]
					&& !solid[cell]
					&& (!Char.hasProp(ch, Char.Property.LARGE) || openSpace[cell])
					&& room.canPlaceCharacter(cellToPoint(cell), this)
					&& cell != exit()) {
				return cell;
			}

		}
	}
	
	@Override
	public int randomDestination( Char ch ) {
		
		int count = 0;
		int cell = -1;
		
		while (true) {
			
			if (++count > 30) {
				return -1;
			}
			
			Room room = Random.element( rooms );
			if (room == null) {
				continue;
			}

			ArrayList<Point> points = room.charPlaceablePoints(this);
			if (!points.isEmpty()){
				cell = pointToCell(Random.element(points));
				if (passable[cell] && (!Char.hasProp(ch, Char.Property.LARGE) || openSpace[cell])) {
					return cell;
				}
			}
			
		}
	}
	
	@Override
	protected void createItems() {
		
		// drops 3/4/5 items 60%/30%/10% of the time
		float nItems = 3 + Random.chances(new float[]{6, 3, 1});

		if (feeling == Feeling.LARGE){
			nItems += 2;
		}
		nItems *= 房间数量();
		nItems *= Dungeon.物品数量;

		if (Dungeon.hero()) nItems *= Dungeon.hero.幸运值();
		//物品数量：全部倍率浮点累计后取整，保底1件，不设上限
		int 物品件数 = Math.max(1, Math.round(nItems));
		for (int i=0; i < 物品件数; i++) {

			Item toDrop = Generator.random();
			if (toDrop == null) continue;

			int cell = randomDropCell();

			if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
				map[cell] = Terrain.GRASS;
				losBlocking[cell] = false;
			}

			Heap.Type type = null;
			switch (Random.Int( 20 )) {
			case 0:
				type = Heap.Type.SKELETON;
				break;
			case 1:
			case 2:
			case 3:
			case 4:
				//base mimic chance is 1/20, regular chest is 4/20
				// so each +1x mimic spawn rate converts to a 25% chance here
				if (Random.Float() < (MimicTooth.mimicChanceMultiplier() - 1f)/4f  && findMob(cell) == null){
					mobs.add(Mimic.spawnAt(cell, toDrop));
					continue;
				}

				type = Heap.Type.CHEST;
				break;
			case 5:
				if (Dungeon.相对层数() > 1 && findMob(cell) == null){
					mobs.add(Mimic.spawnAt(cell, toDrop));
					continue;
				}
				type = Heap.Type.CHEST;
				break;
			default:
				type = Heap.Type.HEAP;
				break;
			}

			if ((toDrop instanceof Artifact && Random.Int(2) == 0) ||
					(toDrop.isUpgradable() &&Random.Int(4 - toDrop.level())==0)){

				float mimicChance = 1/10f * MimicTooth.mimicChanceMultiplier();
				if (Dungeon.相对层数() > 1 && Random.Float() < mimicChance && findMob(cell) == null){
					mobs.add(Mimic.spawnAt(cell, GoldenMimic.class, toDrop));
				} else {
					Heap dropped = drop(toDrop, cell);
					if (heaps.get(cell) == dropped) {
						dropped.type = Heap.Type.LOCKED_CHEST;
						addItemToSpawn(new GoldenKey(Dungeon.depth));
					}
				}
			} else {
				Heap dropped = drop( toDrop, cell );
				dropped.type = type;
				if (type == Heap.Type.SKELETON){
					dropped.setHauntedIfCursed();
				}
			}
			
		}

		for (Item item : itemsToSpawn) {
			int cell = randomDropCell();
			if (item instanceof TrinketCatalyst){
				drop( item, cell ).type = Heap.Type.LOCKED_CHEST;
				int keyCell = randomDropCell();

				drop( new GoldenKey(Dungeon.depth), keyCell ).type = Heap.Type.HEAP;
				if (map[keyCell] == Terrain.HIGH_GRASS || map[keyCell] == Terrain.FURROWED_GRASS) {
					map[keyCell] = Terrain.GRASS;
					losBlocking[keyCell] = false;
				}
			} else {
				drop( item, cell ).type = Heap.Type.HEAP;
			}
			if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
				map[cell] = Terrain.GRASS;
				losBlocking[cell] = false;
			}
		}

		//use separate generator(s) for this to prevent held items, meta progress, and talents from affecting levelgen
		//we can use a random long for these as they will be the same longs every time

		Random.pushGenerator( Random.Long() );
			if (Dungeon.isChallenged(Challenges.DARKNESS)){
				int cell = randomDropCell();
				if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
					map[cell] = Terrain.GRASS;
					losBlocking[cell] = false;
				}
				if(!Dungeon.高玩禁止(高玩禁止.火把禁止))
				drop( new Torch(), cell );
				//add a second torch to help with the larger floor
				if (feeling == Feeling.LARGE){
					cell = randomDropCell();
					if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
						map[cell] = Terrain.GRASS;
						losBlocking[cell] = false;
					}
					if(!Dungeon.高玩禁止(高玩禁止.火把禁止))
					drop( new Torch(), cell );
				}
			}
		Random.popGenerator();

		Random.pushGenerator( Random.Long() );
			ArrayList<Item> bonesItems = Bones.get();
			if (bonesItems != null) {
				int cell = randomDropCell();
				if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
					map[cell] = Terrain.GRASS;
					losBlocking[cell] = false;
				}
				for (Item i : bonesItems) {
					drop(i, cell).setHauntedIfCursed().type = Heap.Type.REMAINS;
				}
			}
		Random.popGenerator();

		Random.pushGenerator( Random.Long() );
		DriedRose rose = Dungeon.hero.belongings.getItem( DriedRose.class );
		if (rose != null && rose.isIdentified() && !rose.cursed && Ghost.Quest.completed()){
			//aim to drop 1 petal every 2 floors
			int petalsNeeded = (int) Math.ceil((float)((Dungeon.相对层数() / 2) - rose.droppedPetals) / 3);

			for (int i=1; i <= petalsNeeded; i++) {
				//the player may miss a single petal and still max their rose.
				if (rose.droppedPetals < 11) {
					Item item = new DriedRose.Petal();
					int cell = randomDropCell();
					drop( item, cell ).type = Heap.Type.HEAP;
					if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
						map[cell] = Terrain.GRASS;
						losBlocking[cell] = false;
					}
					rose.droppedPetals++;
				}
			}
		}
		Random.popGenerator();
		
//		Random.pushGenerator( Random.Long() );
//			if (Dungeon.hero.hasTalent(Talent.寻宝猎人)){
//				Talent.寻宝猎人 dropped = Buff.施加(Dungeon.hero, Talent.寻宝猎人.class);
//				int targetFloor = (int)(2 + dropped.count);
//				if (dropped.count > 4) targetFloor++;
//				if (Dungeon.相对层数() >= targetFloor && dropped.count < Dungeon.hero.天赋点数(Talent.寻宝猎人)){
//					int cell;
//					int tries = 100;
//					boolean valid;
//					do {
//						cell = randomDropCell(SpecialRoom.class);
//						valid = cell != -1 && !(room(cell) instanceof SecretRoom)
//								&& !(room(cell) instanceof ShopRoom)
//								&& map[cell] != Terrain.EMPTY_SP
//								&& map[cell] != Terrain.WATER
//								&& map[cell] != Terrain.PEDESTAL;
//					} while (tries-- > 0 && !valid);
//					if (valid) {
//						if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
//							map[cell] = Terrain.GRASS;
//							losBlocking[cell] = false;
//						}
//							drop(Generator.randomArmor(), cell).type = Heap.Type.CHEST;
//
//						dropped.set(2);
//					}
//				}
//			}
//		Random.popGenerator();

		//guide pages
		Random.pushGenerator( Random.Long() );
			Collection<String> allPages = Document.ADVENTURERS_GUIDE.pageNames();
			ArrayList<String> missingPages = new ArrayList<>();
			for ( String page : allPages){
				if (!Document.ADVENTURERS_GUIDE.isPageFound(page)){
					missingPages.add(page);
				}
			}

			//a total of 6 pages drop randomly, the rest are specially dropped or are given at the start
			missingPages.remove(Document.GUIDE_SEARCHING);

			//chance to find a page is 0/25/50/75/100% for floors 1/2/3/4/5+
			float dropChance = 0.25f*(Dungeon.相对层数()-1);
			if (!missingPages.isEmpty() && Random.Float() < dropChance){
				GuidePage p = new GuidePage();
				p.page(missingPages.get(0));
				int cell = randomDropCell();
				if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
					map[cell] = Terrain.GRASS;
					losBlocking[cell] = false;
				}
				drop( p, cell );
			}
		Random.popGenerator();

		//lore pages
		//TODO a fair bit going on here, I might want to refactor/externalize this in the future
		Random.pushGenerator( Random.Long() );
			if (Document.ADVENTURERS_GUIDE.allPagesFound()){

				int region = 1+(Dungeon.相对层数()-1)/5;

				Document regionDoc;
				switch( region ){
					default: regionDoc = null; break;
					case 1: regionDoc = Document.SEWERS_GUARD; break;
					case 2: regionDoc = Document.PRISON_WARDEN; break;
					case 3: regionDoc = Document.CAVES_EXPLORER; break;
					case 4: regionDoc = Document.CITY_WARLOCK; break;
					case 5: regionDoc = Document.HALLS_KING; break;
				}

				if (regionDoc != null && !regionDoc.allPagesFound()) {

					Dungeon.LimitedDrops limit = limitedDocs.get(regionDoc);

					if (limit == null || !limit.dropped()) {

						float totalPages = 0;
						float pagesFound = 0;
						String pageToDrop = null;
						for (String page : regionDoc.pageNames()) {
							totalPages++;
							if (!regionDoc.isPageFound(page)) {
								if (pageToDrop == null) {
									pageToDrop = page;
								}
							} else {
								pagesFound++;
							}
						}
						float percentComplete = pagesFound / totalPages;

						// initial value is the first floor in a region
						int targetFloor = 5*(region-1) + 1;
						targetFloor += Math.round(3*percentComplete);

						//TODO maybe drop last page in boss floor with custom logic?
						if (Dungeon.相对层数() >= targetFloor){
							DocumentPage page = RegionLorePage.pageForDoc(regionDoc);
							page.page(pageToDrop);
							int cell = randomDropCell();
							if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
								map[cell] = Terrain.GRASS;
								losBlocking[cell] = false;
							}
							drop(page, cell);
							if (limit != null) limit.drop();
						}

					}

				}

			}
		Random.popGenerator();

		//lore pages
		//TODO a fair bit going on here, I might want to refactor/externalize this in the future
		Random.pushGenerator( Random.Long() );
			if (Document.ADVENTURERS_GUIDE.allPagesFound()){

				int region = 1+(Dungeon.相对层数()-1)/5;

				Document regionDoc;
				switch( region ){
					default: regionDoc = null; break;
					case 1: regionDoc = Document.JANE_PAGE; break;
					case 2: regionDoc = Document.JANE_PAGE; break;
					case 3: regionDoc = Document.JANE_PAGE; break;
					case 4: regionDoc = Document.JANE_PAGE; break;
					case 5: regionDoc = Document.JANE_PAGE; break;
				}

				if (regionDoc != null && !regionDoc.allPagesFound()) {

					Dungeon.LimitedDrops limit = limitedDocs.get(regionDoc);

					if (limit == null || !limit.dropped()) {

						float totalPages = 0;
						float pagesFound = 0;
						String pageToDrop = null;
						for (String page : regionDoc.pageNames()) {
							totalPages++;
							if (!regionDoc.isPageFound(page)) {
								if (pageToDrop == null) {
									pageToDrop = page;
								}
							} else {
								pagesFound++;
							}
						}
						float percentComplete = pagesFound / totalPages;

						// initial value is the first floor in a region
						int targetFloor = 5*(region-1) + 1;
						targetFloor += Math.round(3*percentComplete);

						//TODO maybe drop last page in boss floor with custom logic?
						if (Dungeon.相对层数() >= targetFloor){
							DocumentPage page = RegionLorePage.pageForDoc(regionDoc);
							page.page(pageToDrop);
							int cell = randomDropCell();
							if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
								map[cell] = Terrain.GRASS;
								losBlocking[cell] = false;
							}
							drop(page, cell);
							if (limit != null) limit.drop();
						}

					}

				}

			}
		Random.popGenerator();

		//ebony mimics >:)
		Random.pushGenerator(Random.Long());
			if (Random.Float() < MimicTooth.ebonyMimicChance()){
				ArrayList<Integer> candidateCells = new ArrayList<>();
				if (Random.Int(2) == 0){
					for (Heap h : heaps.valueList()){
						if (h.type == Heap.Type.HEAP
								&& !(room(h.pos) instanceof SpecialRoom)
								&& findMob(h.pos) == null){
							candidateCells.add(h.pos);
						}
					}
				}

				if (candidateCells.isEmpty()) {
					if (Random.Int(5) == 0 && findMob(exit()) == null) {
						candidateCells.add(exit());
					} else {
						for (int i = 0; i < length(); i++) {
							if (map[i] == Terrain.DOOR && findMob(i) == null) {
								candidateCells.add(i);
							}
						}
					}
				}

				int pos = Random.element(candidateCells);
				mobs.add(Mimic.spawnAt(pos, EbonyMimic.class, false));
			}
		Random.popGenerator();
		//extra spyglass loot
		Random.pushGenerator(Random.Long());
		int items = (int)(Random.Float()+CrackedSpyglass.extraLootChance());
		for (int i = 0; i < items; i++){
			int cell = randomDropCell();
			if (map[cell] == Terrain.HIGH_GRASS || map[cell] == Terrain.FURROWED_GRASS) {
				map[cell] = Terrain.GRASS;
				losBlocking[cell] = false;
			}
			drop( Generator.randomUsingDefaults(), cell).hidden = true;
		}
		Random.popGenerator();
	}

	private static HashMap<Document, Dungeon.LimitedDrops> limitedDocs = new HashMap<>();
	static {
		limitedDocs.put(Document.SEWERS_GUARD, Dungeon.LimitedDrops.LORE_SEWERS);
		limitedDocs.put(Document.PRISON_WARDEN, Dungeon.LimitedDrops.LORE_PRISON);
		limitedDocs.put(Document.CAVES_EXPLORER, Dungeon.LimitedDrops.LORE_CAVES);
		limitedDocs.put(Document.CITY_WARLOCK, Dungeon.LimitedDrops.LORE_CITY);
		limitedDocs.put(Document.HALLS_KING, Dungeon.LimitedDrops.LORE_HALLS);
		limitedDocs.put(Document.JANE_PAGE, Dungeon.LimitedDrops.JANE_PAGE);
	}
	
	public ArrayList<Room> rooms() {
		return new ArrayList<>(rooms);
	}
	
	protected Room randomRoom( Class<?extends Room> type ) {
		Random.shuffle( rooms );
		return room( type );
	}

	public Room room (Class<?extends Room> type){
		for (Room r : rooms) {
			if (type.isInstance(r)) {
				return r;
			}
		}

		return null;
	}
	
	public Room room( int pos ) {
		for (Room room : rooms) {
			if (room.inside( cellToPoint(pos) )) {
				return room;
			}
		}
		
		return null;
	}

	protected int randomDropCell(){
		return randomDropCell(StandardRoom.class);
	}
	
	protected int randomDropCell( Class<?extends Room> roomType ) {
		int tries = 30;//100
		while (tries-- > 0) {
			Room room = randomRoom( roomType );
			if (room == null){
				return -1;
			}
			if (room != roomEntrance) {
				int pos = pointToCell(room.random());
				if (passable[pos] && !solid[pos]
						&& pos != entrance()
						&& pos != exit()
						&& pos != -1
//						&& heaps.get(pos) == null//物品可以在物品上
						&& room.canPlaceItem(cellToPoint(pos), this)
//						&& findMob(pos) == null//怪物可以在物品上
				) {
					
					Trap t = traps.get(pos);
					
					//items cannot spawn on traps which destroy items
					if (t == null ||
							! (t instanceof BurningTrap || t instanceof BlazingTrap
							|| t instanceof ChillingTrap || t instanceof FrostTrap
							|| t instanceof ExplosiveTrap || t instanceof DisintegrationTrap
							|| t instanceof PitfallTrap)) {
						
						return pos;
					}
				}
			}
		}
		return -1;
	}
	
	@Override
	public int fallCell( boolean fallIntoPit ) {
		if (fallIntoPit) {
			for (Room room : rooms) {
				if (room instanceof PitRoom) {
					ArrayList<Integer> candidates = new ArrayList<>();
					for (Point p : room.getPoints()){
						int cell = pointToCell(p);
						if (passable[cell] &&
								findMob(cell) == null){
							candidates.add(cell);
						}
					}

					if (!candidates.isEmpty()){
						return Random.element(candidates);
					}
				}
			}
		}
		
		return super.fallCell( fallIntoPit );
	}

	@Override
	public float levelExplorePercent( int depth ) {
		//A room is considered not explored if:
		HashSet<Room> missedRooms = new HashSet<>();

		//There are levelgen heaps which are undiscovered, in an openable container, or which contain keys
		for (Heap h : heaps.valueList()){
			if (h.autoExplored) continue;

			//we ignore crystal chests too as not all are openable
			if (!h.seen || (h.type != Heap.Type.HEAP && h.type != Heap.Type.FOR_SALE && h.type != Heap.Type.CRYSTAL_CHEST)){
				missedRooms.add(room(h.pos));
			} else {
				for (Item i : h.items){
					if (i instanceof Key){
						missedRooms.add(room(h.pos));
						break;
					}
				}
			}
		}

		//There is magical fire (blocks items) or sacrificial fire (contains items) in it
		for (Blob b : blobs.values()){
			if (b.volume > 0) {
				if (b instanceof 魔法冰霜房间.魔法冰霜) {
					missedRooms.add(room(魔法冰霜房间.class));
				} else if (b instanceof MagicalFireRoom.EternalFire) {
					missedRooms.add(room(MagicalFireRoom.class));
				} else if (b instanceof SacrificialFire) {
					missedRooms.add(room(SacrificeRoom.class));
				}
			}
		}

		//There are undefeated statues or mimics in it
		for (Mob m : mobs.toArray(new Mob[0])){
			if (m.alignment != Char.Alignment.ALLY){
				if (m instanceof Statue && ((Statue) m).levelGenStatue){
					missedRooms.add(room(StatueRoom.class)); //use room the statue came from
				} else if (m instanceof Mimic){
					missedRooms.add(room(m.pos));
				}
			}
		}

		//it contains a barricade, locked door (player locked doors are fine though), or hidden door
		for (int i = 0; i < length; i++){
			if (map[i] == Terrain.BARRICADE || map[i] == Terrain.LOCKED_DOOR || map[i] == Terrain.SECRET_DOOR){
				//we use adjacent cells to find the room this is connected to
				// we ignore connection rooms and prefer rooms already missed
				// note that if the tile borders two non-connection rooms, it only counts one
				Room candidate = null;
				for (int j : PathFinder.NEIGHBOURS4){
					if (room(i+j) != null){
						if (candidate == null || !missedRooms.contains(candidate)){
							candidate = room(i+j);
						}
					}
				}
				if (candidate != null) {
					missedRooms.add(candidate);
				}

			}
		}

		//There are unused crystal keys for this room (only one crystal key room can be on each floor)
		// we ignore regular and golden keys as earlier checks would have already caught them
		for (Notes.KeyRecord rec : Notes.getRecords(Notes.KeyRecord.class)){
			if (rec.depth() == depth && rec.type() == CrystalKey.class){
				for (Room r : rooms()){
					if (SpecialRoom.CRYSTAL_KEY_SPECIALS.contains(r.getClass())){
						missedRooms.add(r);
					}
				}
			}
		}

		//Note that it is NOT required for the player to see every tile or discover every trap.

		//score is reduced by 50%/30%/20% for each room missed
		// at 3 rooms missed this gives a score of 0 for the floor.
		//Yes this is a bit harsh, but it's to preserve balance from older versions
		// where a single missed room gave a score of 0.
		switch (missedRooms.size()){
			case 0:
				return 1f;
			case 1:
				return 0.5f;
			case 2:
				return 0.2f;
			default:
				return 0f;
		}
	}

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( "rooms", rooms );
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		
		rooms = new ArrayList<>( (Collection<Room>) ((Collection<?>) bundle.getCollection( "rooms" )) );
		for (Room r : rooms) {
			r.onLevelLoad( this );
			if (r.isEntrance()){
				roomEntrance = r;
			} else if (r.isExit()){
				roomExit = r;
			}
		}
	}
	
}
