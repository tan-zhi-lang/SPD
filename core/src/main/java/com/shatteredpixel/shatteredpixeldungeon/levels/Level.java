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

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.duelist.Challenge;
import com.badlogic.gdx.utils.IntMap;
import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Blob;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.SacrificialFire;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.SmokeScreen;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.Web;
import com.shatteredpixel.shatteredpixeldungeon.actors.blobs.WellWater;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Awareness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Blindness;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LockedFloor;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MagicalSight;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.MindVision;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Ooze;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.PinCushion;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Poison;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.RevealedArea;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Shadows;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Burning;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.塔防波次;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.huntress.SpiritHawk;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollGeomancer;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mimic;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.MobSpawner;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Piranha;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.YogFist;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Blacksmith;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Sheep;
import com.shatteredpixel.shatteredpixeldungeon.actors.虚空角色;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Pushing;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.effects.Splash;
import com.shatteredpixel.shatteredpixeldungeon.effects.TargetedCell;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.FlowParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.SacrificialParticle;
import com.shatteredpixel.shatteredpixeldungeon.effects.particles.WindParticle;
import com.shatteredpixel.shatteredpixeldungeon.items.Dewdrop;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.Stylus;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TalismanOfForesight;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SmallRation;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfLiquidFlame;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfChallenge;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.exotic.ScrollOfPassage;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfIntuition;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfEnchantment;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.DimensionalSundial;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.MossyClump;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrapMechanism;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.TrinketCatalyst;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界光源;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfRegrowth;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.WandOfWarding;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.地裂镰;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.岩砾;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.ThrowingStone;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.坠牢之星;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.奥术水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.活力水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.生命水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.神盾果;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.进阶宝典;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Chasm;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.Door;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.HighGrass;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.Room;
import com.shatteredpixel.shatteredpixeldungeon.levels.traps.Trap;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.ShadowCaster;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.plants.Firebloom;
import com.shatteredpixel.shatteredpixeldungeon.plants.Plant;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.tiles.CustomTilemap;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.简易轻松;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.shatteredpixel.shatteredpixeldungeon.高玩禁止;
import com.watabou.noosa.Game;
import com.watabou.noosa.Group;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.BArray;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.GameMath;
import com.watabou.utils.PathFinder;
import com.watabou.utils.Point;
import com.watabou.utils.Random;
import com.watabou.utils.Reflection;
import com.watabou.utils.SparseArray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;

public abstract class Level implements Bundlable {
	
	public static enum Feeling {
		NONE,
		CHASM,
		WATER,
		GRASS,
		DARK,
		LARGE,
		TRAPS,
		SECRETS;

		public String title(){
			return Messages.get(this, name()+"_title");
		}

		public String desc() {
			return Messages.get(this, name()+"_desc");
		}
	}

	protected int width;
	
	protected int height;
	protected int length;
	
	protected static final float TIME_TO_RESPAWN	= 50;

	public int version;
	
	public int[] map;
	public boolean[] visited;//参观了
	public boolean[] mapped;
	public boolean[] discoverable;
	public boolean[] 搜索过;

	public int 视野范围= 8;
	
	public boolean[] heroFOV;//英雄视野
	
	public boolean[] passable;
	public boolean[] losBlocking;
	public boolean[] flamable;
	public boolean[] secret;
	public boolean[] solid;
	public boolean[] avoid;
	public boolean[] water;
	public boolean[] pit;

	public boolean[] openSpace;
	
	public Feeling feeling = Feeling.NONE;
	
	public int entrance;
	public int exit;

	public ArrayList<LevelTransition> transitions;

	//when a boss level has become locked.
	public boolean locked = false;
	
	//mobs并发集合：渲染线程（每秒更新数据触发observe）与Actor线程并发读写，COW保证迭代永不CME
	public CopyOnWriteArraySet<Mob> mobs;
	public SparseArray<Heap> heaps;
	public HashMap<Class<? extends Blob>,Blob> blobs;
	public SparseArray<Plant> plants;
	public SparseArray<Trap> traps;
	public ArrayList<CustomTilemap> customTiles;
	public ArrayList<CustomTilemap> customTerrain;
	public ArrayList<CustomTilemap> customWalls;
	
	protected ArrayList<Item> itemsToSpawn = new ArrayList<>();

	protected Group visuals;
	protected Group wallVisuals;
	
	public int color1 = 0x004400;
	public int color2 = 0x88CC44;

	private static final String VERSION     = "version";
	private static final String WIDTH       = "width";
	private static final String HEIGHT      = "height";
	private static final String MAP			= "map";
	private static final String VISITED		= "visited";
	private static final String 搜索过x		= "搜索过";
	private static final String MAPPED		= "mapped";
	private static final String TRANSITIONS	= "transitions";
	private static final String LOCKED      = "locked";
	private static final String HEAPS		= "heaps";
	private static final String PLANTS		= "plants";
	private static final String TRAPS       = "traps";
	private static final String CUSTOM_TILES= "customTiles";
	private static final String CUSTOM_TERRAIN= "customTerrain";
	private static final String CUSTOM_WALLS= "customWalls";
	private static final String MOBS		= "mobs";
	private static final String BLOBS		= "blobs";
	private static final String FEELING		= "feeling";

	public void create() {

		TargetedCell.cells.clear();
		Random.pushGenerator( Dungeon.seedCurDepth() );

		//TODO maybe just make this part of RegularLevel?
		if (!Dungeon.bossLevel() && Dungeon.branch == 0) {
			addItemToSpawn(Generator.random(Generator.Category.FOOD));
			if (Dungeon.区域层数(3)) {
				addItemToSpawn(new SmallRation());
			}
			if (Dungeon.区域层数(3)) {
				addItemToSpawn(new PotionOfHealing());
			}
			if(Dungeon.区域()==3&&Dungeon.区域层数(3)&&!Dungeon.hero.进阶){
				addItemToSpawn(new 进阶宝典());
			}

			if(Dungeon.区域()==3&&Dungeon.区域层数(3)&&Dungeon.LimitedDrops.生命水晶.count<1){
				addItemToSpawn(new 生命水晶());
				Dungeon.LimitedDrops.生命水晶.count++;
			}
			if(Dungeon.区域()==5&&Dungeon.区域层数(3)&&Dungeon.LimitedDrops.活力水晶.count<1){
				addItemToSpawn(new 活力水晶());
				Dungeon.LimitedDrops.活力水晶.count++;
			}
			if(Dungeon.区域()==5&&Dungeon.区域层数(3)&&Dungeon.LimitedDrops.奥术水晶.count<1){
				addItemToSpawn(new 奥术水晶());
				Dungeon.LimitedDrops.奥术水晶.count++;
			}
			if(Dungeon.区域()==4&&Dungeon.区域层数(3)&&Dungeon.LimitedDrops.神盾果.count<1){
				addItemToSpawn(new 神盾果());
				Dungeon.LimitedDrops.神盾果.count++;
			}
			if(Dungeon.区域()==3){
				addItemToSpawn(new 岩砾());
				if(Random.Int(0,1)==0)
				addItemToSpawn(new 岩砾());

				addItemToSpawn(new ThrowingStone());
				if(Random.Int(2)==0)
				addItemToSpawn(new ThrowingStone());
			}

			if(算法.彩蛋("速通地牢"))
			if (Dungeon.区域层数(1)) {
				addItemToSpawn( new ScrollOfPassage());
				addItemToSpawn( new ScrollOfPassage());
				addItemToSpawn( new ScrollOfPassage());
				addItemToSpawn( new ScrollOfPassage());
				addItemToSpawn( new ScrollOfPassage());
				
//				addItemToSpawn( new 升级卷轴());
//				addItemToSpawn( new 升级卷轴());
//
//				addItemToSpawn( new 潜力药剂());
//				addItemToSpawn( new 潜力药剂());
			}
			
			if(Dungeon.相对层数()==4){
				addItemToSpawn( new Firebloom.Seed());
				addItemToSpawn( new PotionOfLiquidFlame());
			}

			if (Dungeon.潜力药剂掉落()) {
				Dungeon.LimitedDrops.STRENGTH_POTIONS.count++;
				if(Dungeon.高玩禁止(高玩禁止.潜力药剂禁止))
					addItemToSpawn( Generator.random());
				else
					addItemToSpawn( new PotionOfStrength());
			}

			if (Dungeon.升级卷轴掉落()) {
				Dungeon.LimitedDrops.UPGRADE_SCROLLS.count++;
				//every 2nd scroll of upgrade is removed with forbidden runes challenge on
				//TODO while this does significantly reduce this challenge's levelgen impact, it doesn't quite remove it
				//for 0 levelgen impact, we need to do something like give the player all SOU, but nerf them
				//or give a random scroll (from a separate RNG) instead of every 2nd SOU
				if (!Dungeon.isChallenged(Challenges.NO_SCROLLS) || Dungeon.LimitedDrops.UPGRADE_SCROLLS.count%2 != 0){

					if(Dungeon.高玩禁止(高玩禁止.升级卷轴禁止))
						addItemToSpawn( Generator.random());
					else
						addItemToSpawn(new ScrollOfUpgrade());
				}
			}
			if (Dungeon.asNeeded()) {
				Dungeon.LimitedDrops.ARCANE_STYLI.count++;
				addItemToSpawn( new Stylus() );
			}
			if ( Dungeon.附魔符石掉落() ){
				Dungeon.LimitedDrops.ENCH_STONE.drop();
				addItemToSpawn( new StoneOfEnchantment() );
			}
			if ( Dungeon.intStoneNeeded() ){
				Dungeon.LimitedDrops.INT_STONE.drop();
				addItemToSpawn( new StoneOfIntuition() );
			}
//			if ( Dungeon.trinketCataNeeded() ){
//				Dungeon.LimitedDrops.TRINKET_CATA.drop();
//				addItemToSpawn( new TrinketCatalyst());
//			}
			if ( Dungeon.trinketCataNeeded2() ){
				Dungeon.LimitedDrops.TRINKET_CATA2.drop();
				addItemToSpawn( new TrinketCatalyst());
			}
			
			if (Dungeon.相对层数() > 1) {
				//50% chance of getting a level feeling
				//~7.15% chance for each feeling
				switch (Random.Int( 14 )) {
					case 0:
						feeling = Feeling.CHASM;
						break;
					case 1:
						feeling = Feeling.WATER;
						break;
					case 2:
						feeling = Feeling.GRASS;
						break;
					case 3:
						feeling = Feeling.DARK;
						视野范围 = Math.round(5*视野范围/8f);
						break;
					case 4:
						feeling = Feeling.LARGE;
						addItemToSpawn(Generator.random(Generator.Category.FOOD));
						break;
					case 5:
						feeling = Feeling.TRAPS;
						break;
					case 6:
						feeling = Feeling.SECRETS;
						break;
					default:
						//if-else statements are fine here as only one chance can be above 0 at a time
						// we pre-generate the floats to ensure Random is called consistently
						float mossyChance = Random.Float();
						float trapMechChance = Random.Float();
						if (mossyChance < MossyClump.overrideNormalLevelChance()){
							feeling = MossyClump.getNextFeeling();
						} else if (trapMechChance < TrapMechanism.overrideNormalLevelChance()) {
							feeling = TrapMechanism.getNextFeeling();
						} else {
							feeling = Feeling.NONE;
						}
				}
				if(Dungeon.符文("陷阱的宠爱"))
					feeling = Feeling.TRAPS;
				if(Dungeon.符文("深渊的宠爱"))
					feeling = Feeling.CHASM;
				if(Dungeon.符文("流水的宠爱"))
					feeling = Feeling.WATER;
				if(Dungeon.符文("神殿的宠爱"))
					feeling = Feeling.LARGE;
				if(Dungeon.符文("草木的宠爱"))
					feeling = Feeling.GRASS;

			}
		}
		
		do {
			width = height = length = 0;

			transitions = new ArrayList<>();

			mobs = new CopyOnWriteArraySet<>();
			heaps = new SparseArray<>();
			blobs = new HashMap<>();
			plants = new SparseArray<>();
			traps = new SparseArray<>();
			customTiles = new ArrayList<>();
			customTerrain = new ArrayList<>();
			customWalls = new ArrayList<>();
			
		} while (!build());
		
		buildFlagMaps();
		cleanWalls();
		
		createMobs();
		createItems();

		Random.popGenerator();
	}
	
	public void setSize(int w, int h){
		
		width = w;
		height = h;
		length = w * h;
		
		map = new int[length];
		Arrays.fill( map, feeling == Level.Feeling.CHASM ? Terrain.CHASM : Terrain.WALL );

		搜索过     = new boolean[length];
		visited     = new boolean[length];
		mapped      = new boolean[length];
		
		heroFOV     = new boolean[length];
		
		passable	= new boolean[length];
		losBlocking	= new boolean[length];
		flamable	= new boolean[length];
		secret		= new boolean[length];
		solid		= new boolean[length];
		avoid		= new boolean[length];
		water		= new boolean[length];
		pit			= new boolean[length];

		openSpace   = new boolean[length];
		
		PathFinder.setMapSize(w, h);
	}
	
	public void reset() {
		
		for (Mob mob : mobs.toArray( new Mob[0] )) {
			if (!mob.reset()) {
				mobs.remove( mob );
			}
		}
		createMobs();
	}

	public void playLevelMusic(){
		//do nothing by default
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {

		version = bundle.getInt( VERSION );
		
		//saves from before v3.1.1 are not supported
		if (version < ShatteredPixelDungeon.v3_1_1){
			throw new RuntimeException("old save");
		}

		setSize( bundle.getInt(WIDTH), bundle.getInt(HEIGHT));
		
		mobs = new CopyOnWriteArraySet<>();
		heaps = new SparseArray<>();
		blobs = new HashMap<>();
		plants = new SparseArray<>();
		traps = new SparseArray<>();
		customTiles = new ArrayList<>();
		customTerrain = new ArrayList<>();
		customWalls = new ArrayList<>();
		
		map		= bundle.getIntArray( MAP );

		搜索过	= bundle.getBooleanArray( 搜索过x );
		visited	= bundle.getBooleanArray( VISITED );
		mapped	= bundle.getBooleanArray( MAPPED );

		transitions = new ArrayList<>();
		for (Bundlable b : bundle.getCollection( TRANSITIONS )){
			transitions.add((LevelTransition) b);
		}

		locked      = bundle.getBoolean( LOCKED );
		
		Collection<Bundlable> collection = bundle.getCollection( HEAPS );
		for (Bundlable h : collection) {
			Heap heap = (Heap)h;
			if (!heap.isEmpty())
				heaps.put( heap.pos, heap );
		}
		
		collection = bundle.getCollection( PLANTS );
		for (Bundlable p : collection) {
			Plant plant = (Plant)p;
			plants.put( plant.pos, plant );
		}

		collection = bundle.getCollection( TRAPS );
		for (Bundlable p : collection) {
			Trap trap = (Trap)p;
			traps.put( trap.pos, trap );
		}

		collection = bundle.getCollection( CUSTOM_TILES );
		for (Bundlable p : collection) {
			CustomTilemap vis = (CustomTilemap)p;
			customTiles.add(vis);
		}

		collection = bundle.getCollection( CUSTOM_TERRAIN );
		for (Bundlable p : collection) {
			CustomTilemap vis = (CustomTilemap)p;
			customTerrain.add(vis);
		}

		collection = bundle.getCollection( CUSTOM_WALLS );
		for (Bundlable p : collection) {
			CustomTilemap vis = (CustomTilemap)p;
			customWalls.add(vis);
		}
		
		collection = bundle.getCollection( MOBS );
		for (Bundlable m : collection) {
			Mob mob = (Mob)m;
			if (mob != null) {
				mobs.add( mob );
			}
		}
		
		collection = bundle.getCollection( BLOBS );
		for (Bundlable b : collection) {
			Blob blob = (Blob)b;
			blobs.put( blob.getClass(), blob );
		}

		feeling = bundle.getEnum( FEELING, Feeling.class );
		if (feeling == Feeling.DARK) {
			视野范围 = Math.round(5 * 视野范围 / 8f);
		}

		if (bundle.contains( "mobs_to_spawn" )) {
			for (Class<? extends Mob> mob : bundle.getClassArray("mobs_to_spawn")) {
				if (mob != null) mobsToSpawn.add(mob);
			}
		}

		if (bundle.contains( "respawner" )){
			respawner = (MobSpawner) bundle.get("respawner");
		}

		TargetedCell.cells.clear();
		if (bundle.contains( "targeted_cells" )){
			collection = bundle.getCollection( "targeted_cells" );
			for (Bundlable c : collection) {
				TargetedCell cell = (TargetedCell)c;
				if (cell != null) {
					TargetedCell.cells.put(cell.pos, cell);
				}
			}
		}

		buildFlagMaps();
		cleanWalls();

	}
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		bundle.put( VERSION, Game.versionCode );
		bundle.put( WIDTH, width );
		bundle.put( HEIGHT, height );
		bundle.put( MAP, map );
		bundle.put( 搜索过x, 搜索过 );
		bundle.put( VISITED, visited );
		bundle.put( MAPPED, mapped );
		bundle.put( TRANSITIONS, transitions );
		bundle.put( LOCKED, locked );
		bundle.put( HEAPS, heaps.valueList() );
		bundle.put( PLANTS, plants.valueList() );
		bundle.put( TRAPS, traps.valueList() );
		bundle.put( CUSTOM_TILES, customTiles );
		bundle.put( CUSTOM_TERRAIN, customTerrain);
		bundle.put( CUSTOM_WALLS, customWalls );
		bundle.put( MOBS, mobs );
		bundle.put( BLOBS, blobs.values() );
		bundle.put( FEELING, feeling );
		bundle.put( "mobs_to_spawn", mobsToSpawn.toArray(new Class[0]));
		bundle.put( "respawner", respawner );
		bundle.put( "targeted_cells", TargetedCell.cells.valueList() );
	}
	
	public int tunnelTile() {
		return feeling == Feeling.CHASM ? Terrain.EMPTY_SP : Terrain.EMPTY;
	}

	public int 上边(int pos2){
		return pos2-width();
	}
	public int 左上边(int pos2){
		return pos2-width()-1;
	}
	public int 右上边(int pos2){
		return pos2-width()+1;
	}
	public int 下边(int pos2){
		return pos2+width();
	}
	public int 左下边(int pos2){
		return pos2+width()-1;
	}
	public int 右下边(int pos2){
		return pos2+width()+1;
	}
	public int 左边(int pos2){
		return pos2-1;
	}
	public int width() {
		return width;
	}

	public int height() {
		return height;
	}

	public int length() {
		return length;
	}
	
	public String tilesTex() {
		return null;
	}
	
	public String waterTex() {
		return null;
	}
	
	abstract protected boolean build();
	
	private ArrayList<Class<?extends Mob>> mobsToSpawn = new ArrayList<>();



	private static final float 刷怪延迟 = 1f;

	private boolean validSpawnCell( int cell, Mob mob ){
		if(mob==null)return false;
		return cell >= 0
			   && Dungeon.level.adjacent(cell, Dungeon.hero.pos)
			   && cell < Dungeon.level.length()
			   && !Dungeon.level.solid[cell]
			   && Actor.findChar( cell ) == null
			   && (Dungeon.level.passable[cell] || Dungeon.level.avoid[cell])
			   &&  (!mob.properties().contains(Char.Property.LARGE)||Dungeon.level.openSpace[cell]);
	}

	public Mob 刷怪(Mob mob, int pos){
		if (mob == null) mob = Dungeon.level.createMob();
		if (mob == null) return null;

		ArrayList<Integer> candidates = new ArrayList<>();
		for (int n : PathFinder.NEIGHBOURS8)
			if (validSpawnCell(pos + n, mob)) candidates.add(pos + n);
		if (candidates.isEmpty()) return null; //身边没空位时直接失败

		mob.pos = Random.element(candidates);
		mob.HP = mob.HT = Math.round(mob.HT * Dungeon.难度生命(mob));

		mob.state = mob.HUNTING;

		GameScene.add(mob, 刷怪延迟);
		Actor.add(new Pushing(mob, pos, mob.pos));
		Dungeon.level.occupyCell(mob);
		return mob;
	}

	//装饰墙刷怪：从 pos 周围随机选一格装饰墙作起点把怪推出来；没有装饰墙返回null
	public Mob 装饰墙刷怪(int pos){
		ArrayList<Integer> 出口 = new ArrayList<>();
		for (int nx : PathFinder.NEIGHBOURS8)
			if (Dungeon.level.map[pos + nx] == Terrain.WALL_DECO) 出口.add(pos + nx);
		if (出口.isEmpty()) return null;

		Sample.INSTANCE.play(Assets.Sounds.STURDY);
		Mob mob=刷怪(null, Random.element(出口));

		if(mob!=null){
			Dungeon.level.drop(new Dewdrop(),mob.pos ).sprite.drop();
			GLog.w("你在下水道的通道口发现了地怪！");
		}

		return mob;
	}

	public Mob createMob() {
		if (mobsToSpawn == null || mobsToSpawn.isEmpty()) {
			mobsToSpawn = MobSpawner.getMobRotation(Dungeon.相对层数());
		}

		Mob m = Reflection.newInstance(mobsToSpawn.remove(0));

		if(Dungeon.符文("彼岸")&&Random.Int(7)==0)
		算法.修复效果(()->{
			Buff.prolong(m,Invisibility.class,25*450*2);
		});
		if(Dungeon.符文("我无限回档洞悉所有底牌")&&Random.Int(9)==0)
		算法.修复效果(()->{
			Buff.prolong(m,Invisibility.class,25*450*2);
		});
		if(Dungeon.符文("辐射"))
		Buff.affect( m, Poison.class).set(3 +Dungeon.真层数()*0.6f);

		ChampionEnemy.rollForChampion(m);
		return m;
	}

	abstract protected void createMobs();

	abstract protected void createItems();

	public int entrance(){
		LevelTransition l = getTransition(null);
		if (l != null){
			return l.cell();
		}
		return 0;
	}

	public int exit(){
		LevelTransition l = getTransition(LevelTransition.Type.REGULAR_EXIT);
		if (l != null){
			return l.cell();
		}
		return 0;
	}

	public LevelTransition getTransition(LevelTransition.Type type){
		if (transitions.isEmpty()){
			return null;
		}
		for (LevelTransition transition : transitions){
			//if we don't specify a type, prefer to return any entrance
			if (type == null &&
					(transition.type == LevelTransition.Type.REGULAR_ENTRANCE
							|| transition.type == LevelTransition.Type.BRANCH_ENTRANCE
							|| transition.type == LevelTransition.Type.SURFACE)){
				return transition;
			} else if (transition.type == type){
				return transition;
			}
		}
		return type != null ? getTransition(null) : transitions.get(0);
	}

	public LevelTransition getTransition(int cell){
		for (LevelTransition transition : transitions){
			if (transition.inside(cell)){
				return transition;
			}
		}
		return null;
	}

	//returns true if we immediately transition, false otherwise
	public boolean activateTransition(Hero hero, LevelTransition transition){

		if(Dungeon.更改玩法(更改玩法.塔防地牢))
		if (transition.type == LevelTransition.Type.REGULAR_ENTRANCE||
			transition.type == LevelTransition.Type.REGULAR_EXIT){
			塔防波次 t = hero.buff(塔防波次.class);
			if(t!=null&&t.能切换楼层){
				Dungeon.energy = 550;
				t.能切换楼层=false;
			}else return false;
		}

		if (locked){
			return false;
		}

		beforeTransition();
		InterlevelScene.curTransition = transition;
		if (transition.type == LevelTransition.Type.REGULAR_EXIT
				|| transition.type == LevelTransition.Type.BRANCH_EXIT) {
			InterlevelScene.mode = InterlevelScene.Mode.DESCEND;
		} else {
			InterlevelScene.mode = InterlevelScene.Mode.ASCEND;
		}
		Game.switchScene(InterlevelScene.class);
		return true;
	}

	//some buff effects have special logic or are cancelled from the hero before transitioning levels
	public static void beforeTransition(){

		//time freeze effects need to resolve their pressed cells before transitioning
		TimekeepersHourglass.timeFreeze timeFreeze = Dungeon.hero.buff(TimekeepersHourglass.timeFreeze.class);
		if (timeFreeze != null) timeFreeze.disarmPresses();
		Swiftthistle.TimeBubble timeBubble = Dungeon.hero.buff(Swiftthistle.TimeBubble.class);
		if (timeBubble != null) timeBubble.disarmPresses();

		//These buffs do not persist between floors
		Talent.WarriorFoodImmunity foodImmune = Dungeon.hero.buff(Talent.WarriorFoodImmunity.class);
		if (foodImmune != null) foodImmune.detach();
		ScrollOfChallenge.ChallengeArena arena = Dungeon.hero.buff(ScrollOfChallenge.ChallengeArena.class);
		if (arena != null) arena.detach();
		Challenge.DuelParticipant duel = Dungeon.hero.buff(Challenge.DuelParticipant.class);
		if (duel != null) duel.detach();
		//awareness also doesn't, honestly it's weird that it's a buff
		Awareness awareness = Dungeon.hero.buff(Awareness.class);
		if (awareness != null) awareness.detach();


		//spend the hero's partial turns,  so the hero cannot take partial turns between floors
		Dungeon.hero.spendToWhole();
		for (Actor a : Actor.all()){
			//also adjust any other actors that are now ahead of the hero due to this
			if (a.cooldown() < Dungeon.hero.cooldown()){
				a.spendToWhole();
			}
		}
	}

	public void seal(){
		if (!locked) {
			locked = true;
			Buff.affect(Dungeon.hero, LockedFloor.class);
		}
	}

	public void unseal(){
		if (locked) {
			locked = false;
			if (Dungeon.hero.buff(LockedFloor.class) != null){
				Dungeon.hero.buff(LockedFloor.class).detach();
			}
		}
	}

	public ArrayList<Item> getItemsToPreserveFromSealedResurrect(){
		ArrayList<Item> items = new ArrayList<>();
		for (Heap h : heaps.valueList()){
			if (h.type == Heap.Type.HEAP) {
				for (Item i : h.items){
					if (i instanceof Bomb){
						((Bomb) i).fuse = null;
					}
					items.add(i);
				}
			}
		}
		for (Mob m : mobs){
			for (PinCushion b : m.buffs(PinCushion.class)){
				items.addAll(b.getStuckItems());
			}
		}
		for (Weapon.CircleBack b : Dungeon.hero.buffs(Weapon.CircleBack.class)){
			if (b.activeDepth() == Dungeon.depth) items.add(b.cancel());
		}
		return items;
	}

	public Group addVisuals() {
		if (visuals == null || visuals.parent == null){
			visuals = new Group();
		} else {
			visuals.clear();
			visuals.camera = null;
		}
		for (int i=0; i < length(); i++) {
			if (pit[i]) {
				visuals.add( new WindParticle.Wind( i ) );
				if (i >= width() && water[i-width()]) {
					visuals.add( new FlowParticle.Flow( i - width() ) );
				}
			}
		}
		return visuals;
	}

	//for visual effects that should render above wall overhang tiles
	public Group addWallVisuals(){
		if (wallVisuals == null || wallVisuals.parent == null){
			wallVisuals = new Group();
		} else {
			wallVisuals.clear();
			wallVisuals.camera = null;
		}
		return wallVisuals;
	}

	
	public int mobLimit() {
		return 0;
	}

	public int mobCount(){
		float count = 0;
		for (Mob mob : Dungeon.level.mobs.toArray(new Mob[0])){
			if (mob.alignment == Char.Alignment.ENEMY && !mob.properties().contains(Char.Property.MINIBOSS)) {
				count += mob.spawningWeight();
			}
		}
		return Math.round(count);
	}

	public Mob findMob( int pos ){
		for (Mob mob : mobs){
			if (mob.pos == pos){
				return mob;
			}
		}
		return null;
	}

	private MobSpawner respawner;

	public Actor addRespawner() {
		if (respawner == null){
			respawner = new MobSpawner();
			Actor.addDelayed(respawner, respawnCooldown());
		} else {
			Actor.add(respawner);
			if (respawner.cooldown() > respawnCooldown()){
				respawner.resetCooldown();
			}
		}
		return respawner;
	}

	public static float 刷怪速度(){
		float x=DimensionalSundial.spawnMultiplierAtCurrentTime();
		if(Dungeon.符文("大赦天下")&&(Dungeon.区域层数(2)||Dungeon.区域层数(4))){
			x*=2;
		}
		if(Dungeon.符文("修罗血场")){
			x*=3;
		}
		if(Dungeon.符文("费米悖论")){
			x/=10f;
		}
		if(Dungeon.符文("你才是老鬼")){
			x*=10;
		}
		if(Dungeon.符文("升级破碎像素地牢")){
			x*=3;
		}

		x*=Dungeon.刷怪速度;
		if(Dungeon.hero())
			x*=世界光源.刷怪();
//		x*=0.75f;
		if(Dungeon.简易轻松(简易轻松.直接平推))x/=100;
		return 1f/x;
	}
	public static float 刷怪数量(){
		//并不是生成找不到位置，而是生成太多检测了，比如60x60x100，这都生成到猴年马月
		float mobs=1;

		if(Dungeon.符文("大赦天下")&&(Dungeon.区域层数(2)||Dungeon.区域层数(4))){
			mobs++;
		}
		if(Dungeon.符文("修罗血场")){
			mobs++;
		}
		if(Dungeon.符文("你才是老鬼")){
			mobs++;
		}
		if(算法.isDebug())mobs++;

		mobs*=RegularLevel.房间数量();
		mobs*=Dungeon.怪物数量;
		if(Dungeon.符文("费米悖论")){
			mobs/=5f;
		}

		return mobs;
	}
	public float respawnCooldown(){
		float cooldown=TIME_TO_RESPAWN;

		if (Statistics.amuletObtained){
			if (Dungeon.相对层数() == 1){
				//very fast spawns on floor 1! 0/2/4/6/8/10/12, etc.
				cooldown = (Dungeon.level.mobCount()) * (TIME_TO_RESPAWN / 25f);
			} else {
				//respawn time is 5/5/10/15/20/25/25, etc.
				cooldown = Math.round(GameMath.gate(TIME_TO_RESPAWN/10f,Dungeon.level.mobCount()*(TIME_TO_RESPAWN/10f),TIME_TO_RESPAWN/2f));
			}
		}else{
			if (Dungeon.相对层数() == 1){
				cooldown*=25*25;
			}else if(Dungeon.level.feeling==Feeling.DARK){
				cooldown= 2*TIME_TO_RESPAWN/3f;
			}
		}
		return GameMath.gate(1,cooldown*刷怪速度(),2400f);
	}

	//4.0.3 兼容：精英怪刷新（魔改无精英怪系统，留空）
	public void rollForChampion(Mob m){
	}

	public boolean spawnMob(int disLimit){
		PathFinder.buildDistanceMap(Dungeon.hero.pos, BArray.or(passable, avoid, null));

		Mob mob = createMob();

		rollForChampion(mob);		if (mob.state != mob.PASSIVE) {
			mob.state = mob.WANDERING;
		}
		int tries = 30;
		do {
			mob.pos = randomRespawnCell(mob);
			tries--;
		} while ((mob.pos == -1 || PathFinder.distance[mob.pos] < disLimit) && tries > 0);

		if (Dungeon.hero.isAlive() && mob.pos != -1 && PathFinder.distance[mob.pos] >= disLimit) {
			GameScene.add( mob );
			if (!mob.buffs(ChampionEnemy.class).isEmpty()){
				GLog.w(Messages.get(ChampionEnemy.class, "warn"));
			}
			return true;
		} else {
			return false;
		}
	}
	
	public int randomCell() {
		int cell;
		int count = 0;
		do {

			if (++count > 30) {
				return -1;
			}

			cell = Random.Int( length() );

		} while (!passable[cell]
				|| heaps.get(cell)==null
				|| Actor.findChar( cell ) != null);
		return cell;
	}
	public int randomItemCell(Room room) {//给的是房间的随机P
		int cell;
		int count = 0;
		do {

			if (++count > 30) {
				return pointToCell(room.random());
			}

			cell = pointToCell(room.random());

		} while((
				 map[cell] != Terrain.PEDESTAL &&
				 map[cell] != Terrain.WATER &&

				 map[cell] != Terrain.EMBERS &&
				 map[cell] != Terrain.GRASS &&

				 map[cell] != Terrain.EMPTY &&
				 map[cell] != Terrain.EMPTY_DECO &&

				 map[cell] != Terrain.EMPTY_SP) || heaps.get( cell ) != null);


		return cell;
	}
	
	public int randomRespawnCell( Char ch ) {
		int cell;
		int count = 0;
		do {

			if (++count > 30) {
				return -1;
			}

			cell = Random.Int( length() );

		} while ((Dungeon.level == this && heroFOV[cell])
				|| !passable[cell]
				|| (Char.hasProp(ch, Char.Property.LARGE) && !openSpace[cell])
				|| Actor.findChar( cell ) != null);
		return cell;
	}
	
	public int randomDestination( Char ch ) {
		int cell;
		do {
			cell = Random.Int( length() );
		} while (!passable[cell]
				|| (Char.hasProp(ch, Char.Property.LARGE) && !openSpace[cell]));
		return cell;
	}
	
	public void addItemToSpawn( Item item ) {
		if (item != null) {
			Item 转换后 = Belongings.转换物品(item);
			if (转换后 != item)
			itemsToSpawn.add( 转换后);
			else
			itemsToSpawn.add( item );
		}
	}

	public Item findPrizeItem(){ return findPrizeItem(null); }

	public Item findPrizeItem(Class<?extends Item> match){
		if (itemsToSpawn.size() == 0)
			return null;

		if (match == null){
			//if we have a trinket catalyst, always return that first
			for (Item item : itemsToSpawn){
				if (item instanceof TrinketCatalyst){
					itemsToSpawn.remove(item);
					return item;
				}
			}

			Item item = Random.element(itemsToSpawn);
			itemsToSpawn.remove(item);
			return item;
		}

		for (Item item : itemsToSpawn){
			if (match.isInstance(item)){
				itemsToSpawn.remove( item );
				return item;
			}
		}

		return null;
	}

	public void buildFlagMaps() {
		
		for (int i=0; i < length(); i++) {
			int flags = Terrain.flags[map[i]];
			passable[i]     = (flags & Terrain.PASSABLE) != 0;
			losBlocking[i]  = (flags & Terrain.LOS_BLOCKING) != 0;
			flamable[i]     = (flags & Terrain.FLAMABLE) != 0;
			secret[i]       = (flags & Terrain.SECRET) != 0;
			solid[i]        = (flags & Terrain.SOLID) != 0;
			avoid[i]        = (flags & Terrain.AVOID) != 0;
			water[i]        = (flags & Terrain.LIQUID) != 0;
			pit[i]          = (flags & Terrain.PIT) != 0;
		}

		for (Blob b : blobs.values()){
			b.onBuildFlagMaps(this);
		}
		
		int lastRow = length() - width();
		for (int i=0; i < width(); i++) {
			passable[i] = avoid[i] = false;
			losBlocking[i] = solid[i] = true;
			passable[lastRow + i] = avoid[lastRow + i] = false;
			losBlocking[lastRow + i] = solid[lastRow + i] = true;
		}
		for (int i=width(); i < lastRow; i += width()) {
			passable[i] = avoid[i] = false;
			losBlocking[i] = solid[i] = true;
			passable[i + width()-1] = avoid[i + width()-1] = false;
			losBlocking[i + width()-1] = solid[i + width()-1] = true;
		}

		//an open space is large enough to fit large mobs. A space is open when
		// it is open/passable and there is an open/passable corner with both adjacent cells open/passable.
		for (int i=0; i < length(); i++) {
			openSpace[i] = false;
			if ((!solid[i] || passable[i])){
				for (int j = 1; j < PathFinder.CIRCLE8.length; j += 2){
					if ((!solid[i+PathFinder.CIRCLE8[(j)%8]] || passable[i+PathFinder.CIRCLE8[(j)%8]])
							&& (!solid[i+PathFinder.CIRCLE8[(j+1)%8]] || passable[i+PathFinder.CIRCLE8[(j+1)%8]])
							&& (!solid[i+PathFinder.CIRCLE8[(j+2)%8]] || passable[i+PathFinder.CIRCLE8[(j+2)%8]])){
						openSpace[i] = true;
						break;
					}
				}
			}
		}

	}
	//updates open space both on the cell itself and adjacent cells
	public void updateOpenSpace(int cell){
		for (int i : PathFinder.NEIGHBOURS9) {
			if (insideMap(cell + i)) {
				if (solid[cell + i]) {
					openSpace[cell + i] = false;
				} else {
					for (int j = 1; j < PathFinder.CIRCLE8.length; j += 2) {
						if (solid[cell + i + PathFinder.CIRCLE8[j]]) {
							openSpace[cell + i] = false;
						} else if (!solid[cell + i + PathFinder.CIRCLE8[(j + 1) % 8]]
								&& !solid[cell + i + PathFinder.CIRCLE8[(j + 2) % 8]]) {
							openSpace[cell + i] = true;
							break;
						}
					}
				}
			}
		}
	}
	public void destroy( int pos ) {
		//if raw tile type is flammable or empty
		int terr = map[pos];
		if (terr == Terrain.EMPTY || terr == Terrain.EMPTY_DECO
				|| (Terrain.flags[map[pos]] & Terrain.FLAMABLE) != 0) {
			if(terr == Terrain.BOOKSHELF&&Random.Int(15)==0){//书架随机卷轴
				dropRandomCell(Generator.randomScroll(),pos);
			}
//			if(terr == Terrain.BARRICADE){//木障碍随机物品
//				dropRandomCell(Generator.random(),pos);
//			}
			set(pos, Terrain.EMBERS);
		}
		Blob web = blobs.get(Web.class);
		if (web != null){
			web.clear(pos);
		}
	}

	public void cleanWalls() {
		if (discoverable == null || discoverable.length != length) {
			discoverable = new boolean[length()];
		}

		for (int i=0; i < length(); i++) {
			
			boolean d = false;
			
			for (int j=0; j < PathFinder.NEIGHBOURS9.length; j++) {
				int n = i + PathFinder.NEIGHBOURS9[j];
				if (n >= 0 && n < length() && map[n] != Terrain.WALL && map[n] != Terrain.WALL_DECO) {
					d = true;
					break;
				}
			}
			
			discoverable[i] = d;
		}
	}
	public boolean 在地板(int pos){
		return map[pos] == Terrain.EMPTY_SP;
	}
	public boolean 在陷阱(int pos){
		return map[pos] == Terrain.TRAP|| map[pos] == Terrain.INACTIVE_TRAP;
	}
	public boolean 在余烬(int pos){
		return map[pos] == Terrain.EMBERS;
	}
	public boolean 在深渊(int pos){
		return map[pos] == Terrain.CHASM;
	}
	public boolean 在坟墓(int pos){
			Heap heap = Dungeon.level.heaps.get(pos);
			if (heap != null &&(
					heap.type==Heap.Type.TOMB||
					heap.type==Heap.Type.REMAINS||
					heap.type==Heap.Type.SKELETON
			))return true;
		return false;
	}
	public boolean 在水中(int pos){
		return map[pos] == Terrain.WATER;
	}
	public boolean 可挖矿(int pos){
		return (map[pos]==Terrain.WALL||
				map[pos]==Terrain.WALL_DECO||
				map[pos]==Terrain.MINE_CRYSTAL||
				map[pos]==Terrain.MINE_BOULDER);
	}
	public boolean 在草丛(int pos){
		return map[pos] == Terrain.GRASS||
			   map[pos] == Terrain.HIGH_GRASS||
			   map[pos] == Terrain.FURROWED_GRASS;
	}
	public boolean 在门上(int pos){
		return map[pos] == Terrain.OPEN_DOOR;
	}
	public boolean 在墙体(int pos){
		return map[pos] == Terrain.WALL||map[pos] == Terrain.WALL_DECO;
	}
	public boolean 在狭窄(int pos){
		int 墙 = 0;
		for (int i : PathFinder.NEIGHBOURS8) {
			if (solid[pos + i]) {
				墙 ++;
			}
		}
		if(墙>=5){
			return true;
		}
		return false;
	}
	public boolean 实体墙(int pos,int x){
		int 墙 = 0;
		for (int i : PathFinder.NEIGHBOURS8) {
			if (solid[pos + i]) {
				墙 ++;
			}
		}
		if(墙<=x){
			return true;
		}
		return false;
	}
	public static void set( int cell, int terrain ){
		set( cell, terrain, Dungeon.level );
	}
	
	public static void set( int cell, int terrain, Level level ) {
		Painter.set(level, cell, terrain);

		if (terrain != Terrain.TRAP && terrain != Terrain.SECRET_TRAP && terrain != Terrain.INACTIVE_TRAP) {
			level.traps.remove(cell);
		}

		level.updateCellFlags(cell);
	}

	public void updateCellFlags( int cell ){
		int terrain = map[cell];

		int flags = Terrain.flags[terrain];
		passable[cell]      = (flags & Terrain.PASSABLE) != 0;
		losBlocking[cell]   = (flags & Terrain.LOS_BLOCKING) != 0;
		flamable[cell]      = (flags & Terrain.FLAMABLE) != 0;
		secret[cell]        = (flags & Terrain.SECRET) != 0;
		solid[cell]         = (flags & Terrain.SOLID) != 0;
		avoid[cell]         = (flags & Terrain.AVOID) != 0;
		pit[cell]           = (flags & Terrain.PIT) != 0;
		water[cell]         = terrain == Terrain.WATER;

		if (this instanceof SewerLevel){
			if (map[cell] == Terrain.REGION_DECO || map[cell] == Terrain.REGION_DECO_ALT){
				flamable[cell] = true;
			}
		}

		for (Blob b : blobs.values()){
			b.onUpdateCellFlags(this, cell);
		}

		updateOpenSpace(cell);
	}
	
	public Heap drop( Item item, int cell ) {

		if (item == null || Challenges.isItemBlocked(item)){

			//create a dummy heap, give it a dummy sprite, don't add it to the game, and return it.
			//effectively nullifies whatever the logic calling this wants to do, including dropping items.
			Heap heap = new Heap();
			ItemSprite sprite = heap.sprite = new ItemSprite();
			sprite.link(heap);
			return heap;

		}
		Item 转换后 = Belongings.转换物品(item);
		if (转换后 != item)
			item=转换后;

		Heap heap = heaps.get( cell );

		//目标格是商店货架(FOR_SALE)时，改为掉到相邻的非FOR_SALE可掉落格，避免弄脏商品堆
		if (heap != null && heap.type == Heap.Type.FOR_SALE) {
			ArrayList<Integer> candidates = new ArrayList<>();
			for (int i = 0; i < 8; i++) {
				int n = cell + PathFinder.NEIGHBOURS8[i];
				if (n < 0 || n >= length()) continue;
				if ((passable[n] || avoid[n])
						&& (heaps.get(n) == null || heaps.get(n).type != Heap.Type.FOR_SALE)) {
					candidates.add(n);
				}
			}
			if (!candidates.isEmpty()) {
				return drop( item, candidates.get( Random.Int( candidates.size() ) ) );
			}
		}

		if (heap == null) {
			
			heap = new Heap();
			heap.seen = Dungeon.level == this && heroFOV[cell];
			heap.pos = cell;
			heap.drop(item);
			if (map[cell] == Terrain.CHASM || (Dungeon.level != null && pit[cell])) {
				Dungeon.dropToChasm( item );
				GameScene.discard( heap );
			} else {
				heaps.put( cell, heap );
				GameScene.add( heap );
			}
			
		} else if (heap.type == Heap.Type.LOCKED_CHEST || heap.type == Heap.Type.CRYSTAL_CHEST) {
			
			int n;
			do {
				n = cell + PathFinder.NEIGHBOURS8[Random.Int( 8 )];
			} while (!passable[n] && !avoid[n]);
			return drop( item, n );
			
		} else {
			heap.drop(item);
		}
		
		if (Dungeon.level != null && ShatteredPixelDungeon.scene() instanceof GameScene) {
			pressCell( cell );
		}
		
		return heap;
	}

	public void dropRandomCell( Item item, int cell) {
		dropRandomCell(item,1,cell);
	}
	public void dropRandomCell(Item item, int 范围, int cell) {
		int length = Dungeon.level.length();
		int[] offsets = PathFinder.x范围(范围);   // 辅助方法见下方

		for (int i = 1; i <= item.quantity(); i++) {
			int target = cell;
			int attempts = 0;
			final int MAX_ATTEMPTS = 30;

			do {
				int ofs = offsets[Random.Int(offsets.length)];
				int pos = cell + ofs;
				attempts++;

				if (pos >= 0 && pos < length &&
					!Dungeon.level.solid[pos] &&
					Dungeon.level.passable[pos] &&
					Actor.findChar(pos) == null) {
					target = pos;
					break;
				}

				if (attempts >= MAX_ATTEMPTS) {
					target = cell;   // 保底
					break;
				}
			} while (true);
			if(item instanceof 坠牢之星){
				Splash.at(target,0xFFFF00,1);
				CellEmitter.get(target).burst(Speck.factory(Speck.STAR),4);

			}
			drop(item, target).sprite().drop(target, 4);
		}
	}


	private boolean extracted(int i,int width){
		// 跳过第一行、最后一行
		if(i<width||i>=length-width){
			//						算法.调试("第"+i+"个");
			return true;
		}
		return false;
	}

	public Plant plant( Plant.Seed seed, int pos ) {

		Plant plant = plants.get( pos );
		if (plant != null) {
			plant.wither();
		}

		if (map[pos] == Terrain.HIGH_GRASS ||
				map[pos] == Terrain.FURROWED_GRASS ||
				map[pos] == Terrain.EMPTY ||
				map[pos] == Terrain.EMBERS ||
				map[pos] == Terrain.EMPTY_DECO) {
			set(pos, Terrain.GRASS, this);
			GameScene.updateMap(pos);
		}

		//we have to get this far as grass placement has RNG implications in levelgen
		if (Dungeon.isChallenged(Challenges.NO_HERBALISM)){
			return null;
		}
		
		plant = seed.couch( pos, this );
		plants.put( pos, plant );
		
		GameScene.plantSeed( pos );

		for (Char ch : Actor.chars()){
			if (ch instanceof WandOfRegrowth.Lotus
					&& ((WandOfRegrowth.Lotus) ch).inRange(pos)
					&& Actor.findChar(pos) != null){
				plant.trigger();
				return null;
			}
		}
		
		return plant;
	}
	
	public void uproot( int pos ) {
		plants.remove(pos);
		GameScene.updateMap( pos );
	}

	public Trap setTrap( Trap trap, int pos ){
		Trap existingTrap = traps.get(pos);
		if (existingTrap != null){
			traps.remove( pos );
		}
		trap.set( pos );
		traps.put( pos, trap );
		GameScene.updateMap( pos );
		return trap;
	}

	public void disarmTrap( int pos ) {
		set(pos, Terrain.INACTIVE_TRAP);
		GameScene.updateMap(pos);
	}

	public void discover( int cell ) {
		set( cell, Terrain.discover( map[cell] ) );
		Trap trap = traps.get( cell );
		if (trap != null)
			trap.reveal();
		GameScene.updateMap( cell );
	}

	public boolean setCellToWater( boolean includeTraps, int cell ){
		Point p = cellToPoint(cell);

		//if a custom tilemap is over that cell, check if it allows water
		for (CustomTilemap cust : customTiles){
			Point custPoint = new Point(p);
			custPoint.x -= cust.tileX;
			custPoint.y -= cust.tileY;
			if (custPoint.x >= 0 && custPoint.y >= 0
					&& custPoint.x < cust.tileW && custPoint.y < cust.tileH){
				if (!cust.allowWater(custPoint.x, custPoint.y)){
					return false;
				}
			}
		}

		int terr = map[cell];
		if (terr == Terrain.EMPTY || terr == Terrain.GRASS ||
				terr == Terrain.EMBERS || terr == Terrain.EMPTY_SP ||
				terr == Terrain.HIGH_GRASS || terr == Terrain.FURROWED_GRASS
				|| terr == Terrain.EMPTY_DECO){
			set(cell, Terrain.WATER);
			GameScene.updateMap(cell);
			return true;
		} else if (includeTraps && (terr == Terrain.SECRET_TRAP ||
				terr == Terrain.TRAP || terr == Terrain.INACTIVE_TRAP)){
			set(cell, Terrain.WATER);
			Dungeon.level.traps.remove(cell);
			GameScene.updateMap(cell);
			return true;
		}

		return false;
	}
	
	public int fallCell( boolean fallIntoPit ) {
		int result;
		do {
			result = randomRespawnCell( null );
			if (result == -1) return -1;
		} while (traps.get(result) != null
				|| findMob(result) != null);
		return result;
	}
	
	public void occupyCell( Char ch ){
		if (!ch.isImmune(Web.class) && Blob.volumeAt(ch.pos, Web.class) > 0){
			blobs.get(Web.class).clear(ch.pos);
			Web.affectChar( ch );
		}

		if (Blob.volumeAt(ch.pos, SacrificialFire.class) > 0 && ch.buff( SacrificialFire.Marked.class ) == null){
			if (Dungeon.level.heroFOV[ch.pos]) {
				CellEmitter.get(ch.pos).burst( SacrificialParticle.FACTORY, 5 );
			}
			Buff.prolong( ch, SacrificialFire.Marked.class, SacrificialFire.Marked.DURATION );
		}

		if (!ch.flying){

			//we call act here instead of detach in case the debuffs haven't managed to deal dmg once yet
			if (map[ch.pos] == Terrain.WATER){
				if (ch.buff(Burning.class) != null){
					ch.buff(Burning.class).act();
				}
				if (ch.buff(Ooze.class) != null){
					ch.buff(Ooze.class).act();
				}
			}

			if ( (map[ch.pos] == Terrain.GRASS || map[ch.pos] == Terrain.EMBERS)
					&& ch == Dungeon.hero && false//复春步伐
					&& ch.buff(Talent.RejuvenatingStepsCooldown.class) == null){

//				if (!再生.regenOn()){
//					set(ch.pos, Terrain.FURROWED_GRASS);
//				} else if (ch.buff(Talent.RejuvenatingStepsFurrow.class) != null && ch.buff(Talent.RejuvenatingStepsFurrow.class).count >= 200) {
//					set(ch.pos, Terrain.FURROWED_GRASS);
//				} else {
					set(ch.pos, Terrain.HIGH_GRASS);
					Buff.count(ch, Talent.RejuvenatingStepsFurrow.class, 20);
//				}
				GameScene.updateMap(ch.pos);
				Buff.affect(ch, Talent.RejuvenatingStepsCooldown.class, 20);
			}
			
			if (pit[ch.pos]){
				if (ch == Dungeon.hero) {
					Chasm.heroFall(ch.pos);
				} else if (ch instanceof Mob) {
					Chasm.mobFall( (Mob)ch );
				}
				return;
			}
			
			//characters which are not the hero or a sheep 'soft' press cells
			pressCell( ch.pos, ch instanceof Hero || ch instanceof Sheep);
		} else {
			if (map[ch.pos] == Terrain.DOOR){
				Door.enter( ch.pos );
			}
		}

		if (ch.isAlive() && ch instanceof Piranha && !water[ch.pos]){
			((Piranha) ch).dieOnLand();
		}
	}
	
	//public method for forcing the hard press of a cell. e.g. when an item lands on it
	public void pressCell( int cell ){
		pressCell( cell, true );
	}
	
	//a 'soft' press ignores hidden traps
	//a 'hard' press triggers all things
	private void pressCell( int cell, boolean hard ) {

		Trap trap = null;
		
		switch (map[cell]) {
		
		case Terrain.SECRET_TRAP:
			if (hard) {
				trap = traps.get( cell );
				GLog.i(Messages.get(Level.class, "hidden_trap", trap.name()));
			}
			break;
			
		case Terrain.TRAP:
			trap = traps.get( cell );
			break;
			
		case Terrain.HIGH_GRASS:
		case Terrain.FURROWED_GRASS:
			HighGrass.trample( this, cell);
			break;
			
		case Terrain.WELL:
			WellWater.affectCell( cell );
			break;
			
		case Terrain.DOOR:
			Door.enter( cell );
			break;
		}

		TimekeepersHourglass.timeFreeze timeFreeze =
				Dungeon.hero.buff(TimekeepersHourglass.timeFreeze.class);

		Swiftthistle.TimeBubble bubble =
				Dungeon.hero.buff(Swiftthistle.TimeBubble.class);

		if (trap != null) {
			if (bubble != null){
				Sample.INSTANCE.play(Assets.Sounds.TRAP);
				discover(cell);
				bubble.setDelayedPress(cell);
				
			} else if (timeFreeze != null){
				Sample.INSTANCE.play(Assets.Sounds.TRAP);
				discover(cell);
				timeFreeze.setDelayedPress(cell);
				
			} else {
				if (Dungeon.hero.pos == cell) {
					Dungeon.hero.interrupt();
				}
				trap.trigger();

			}
		}
		
		Plant plant = plants.get( cell );
		if (plant != null) {
			if (bubble != null){
				Sample.INSTANCE.play(Assets.Sounds.TRAMPLE, 1, Random.Float( 0.96f, 1.05f ) );
				bubble.setDelayedPress(cell);

			} else if (timeFreeze != null){
				Sample.INSTANCE.play(Assets.Sounds.TRAMPLE, 1, Random.Float( 0.96f, 1.05f ) );
				timeFreeze.setDelayedPress(cell);

			} else {
				plant.trigger();

			}
		}

		if (hard && Blob.volumeAt(cell, Web.class) > 0){
			blobs.get(Web.class).clear(cell);
		}
	}

	public void pressCellmin( int cell) {

		Trap trap = null;

		switch (map[cell]) {

		case Terrain.SECRET_TRAP:
				trap = traps.get( cell );
				GLog.i(Messages.get(Level.class,"hidden_trap",trap.name()));
			break;

		case Terrain.TRAP:
			trap = traps.get( cell );
			break;

		case Terrain.WELL:
			WellWater.affectCell( cell );
			break;
		}

		TimekeepersHourglass.timeFreeze timeFreeze =
				Dungeon.hero.buff(TimekeepersHourglass.timeFreeze.class);

		Swiftthistle.TimeBubble bubble =
				Dungeon.hero.buff(Swiftthistle.TimeBubble.class);

		if (trap != null) {
			if (bubble != null){
				Sample.INSTANCE.play(Assets.Sounds.TRAP);
				discover(cell);
				bubble.setDelayedPress(cell);

			} else if (timeFreeze != null){
				Sample.INSTANCE.play(Assets.Sounds.TRAP);
				discover(cell);
				timeFreeze.setDelayedPress(cell);

			} else {
				if (Dungeon.hero.pos == cell) {
					Dungeon.hero.interrupt();
				}
				trap.trigger();

			}
		}

		Plant plant = plants.get( cell );
		if (plant != null) {
			if (bubble != null){
				Sample.INSTANCE.play(Assets.Sounds.TRAMPLE, 1, Random.Float( 0.96f, 1.05f ) );
				bubble.setDelayedPress(cell);

			} else if (timeFreeze != null){
				Sample.INSTANCE.play(Assets.Sounds.TRAMPLE, 1, Random.Float( 0.96f, 1.05f ) );
				timeFreeze.setDelayedPress(cell);

			} else {
				plant.trigger();

			}
		}
	}

	public void pressCellgrass(int cell) {
		switch (map[cell]) {
			
			case Terrain.HIGH_GRASS:
			case Terrain.FURROWED_GRASS:
				HighGrass.trample( this, cell);
				break;
		}
	}
	public void pressCellgrasshero(int cell) {
		switch (map[cell]) {

			case Terrain.HIGH_GRASS:
			case Terrain.FURROWED_GRASS:
				HighGrass.tramplehero( this, cell);
				break;
		}
	}
	public void pressCellgrass3(int cell) {
		switch (map[cell]) {
			
			case Terrain.HIGH_GRASS:
			case Terrain.FURROWED_GRASS:
				HighGrass.trample3( this, cell);
				break;
		}
	}

	private static boolean[] heroMindFov;

	private static boolean[] modifiableBlocking;

	public void updateFieldOfView( Char c, boolean[] fieldOfView ) {

		int cx = c.pos % width();
		int cy = c.pos / width();
		
		boolean sighted = c.buff( Blindness.class ) == null && c.buff( Shadows.class ) == null
						&& c.isAlive();
		if (sighted) {
			boolean[] blocking = null;

			if (modifiableBlocking == null || modifiableBlocking.length != Dungeon.level.losBlocking.length){
				modifiableBlocking = new boolean[Dungeon.level.losBlocking.length];
			}

			//grass is see-through by some specific entities, but not during the fungi quest
			if (!(Dungeon.level instanceof  MiningLevel) || Blacksmith.Quest.Type() != Blacksmith.Quest.FUNGI){
				if ((c instanceof Hero hero&& hero.subClass == HeroSubClass.守望者)
						|| c instanceof YogFist.SoiledFist || c instanceof GnollGeomancer) {
					if (blocking == null) {
						System.arraycopy(Dungeon.level.losBlocking, 0, modifiableBlocking, 0, modifiableBlocking.length);
						blocking = modifiableBlocking;
					}
					for (int i = 0; i < blocking.length; i++) {
						// 跳过第一行、最后一行
						if(i < width || i >= blocking.length - width) {
							continue;
						}
						int col = i % width;
						// 跳过最左边列（col=0）和最右边列（col=width-1）
						if(col == 0 || col == width - 1) {
							continue;
						}
						if (blocking[i] && (Dungeon.level.map[i] == Terrain.HIGH_GRASS || Dungeon.level.map[i] == Terrain.FURROWED_GRASS)) {
							blocking[i] = false;
						}
					}
				}
			}
			if(c instanceof Hero hero&& ((hero.职业精通()&&hero.subClass(HeroSubClass.土影))||hero.belongings.weapon(地裂镰.class))){
				if(blocking==null){
					System.arraycopy(Dungeon.level.losBlocking,0,modifiableBlocking,0,modifiableBlocking.length);
					blocking=modifiableBlocking;
				}
				for(int i=0;i<blocking.length;i++){

					int width = Dungeon.level.width();
					// 跳过第一行、最后一行
					if(i < width || i >= blocking.length - width) {
						continue;
					}
					int col = i % width;
					// 跳过最左边列（col=0）和最右边列（col=width-1）
					if(col == 0 || col == width - 1) {
						continue;
					}
					if(blocking[i]&&(Dungeon.level.map[i]==Terrain.WALL||Dungeon.level.map[i]==Terrain.WALL_DECO||Dungeon.level.map[i]==Terrain.DOOR)){
						blocking[i]=false;
					}
				}
			}

			if((Dungeon.系统挂来(系统挂来.透视眼)||Dungeon.更改玩法(更改玩法.塔防地牢))&&c instanceof Hero){
				if(blocking==null){
					System.arraycopy(Dungeon.level.losBlocking,0,modifiableBlocking,0,modifiableBlocking.length);
					blocking=modifiableBlocking;
				}
				for(int i=0;i<blocking.length;i++){
					int width = Dungeon.level.width();
					// 跳过第一行、最后一行
					if(i < width || i >= blocking.length - width) {
//						算法.调试("第"+i+"个");
						continue;//小于地图大小 大于地图格子-地图大小
					}
					int col = i % width;
					// 跳过最左边列（col=0）和最右边列（col=width-1）
					if(col == 0 || col == width - 1) {
//						算法.调试("第"+col+"列");
						continue;//地图大小求宽度余之后剩下的是当前在第几列，0是最左边，宽度-1是最右边
					}

					if(blocking[i]&&(Dungeon.level.map[i] == Terrain.HIGH_GRASS || Dungeon.level.map[i] == Terrain.FURROWED_GRASS
					||Dungeon.level.map[i]==Terrain.WALL||Dungeon.level.map[i]==Terrain.WALL_DECO
					||Dungeon.level.map[i]==Terrain.DOOR)){
						blocking[i]=false;
					}
				}
			}

			//allies and specific enemies can see through shrouding fog
			if ((c.alignment != Char.Alignment.ALLY && !(c instanceof GnollGeomancer))
					&& Dungeon.level.blobs.containsKey(SmokeScreen.class)
					&& Dungeon.level.blobs.get(SmokeScreen.class).volume > 0) {
				if (blocking == null) {
					System.arraycopy(Dungeon.level.losBlocking, 0, modifiableBlocking, 0, modifiableBlocking.length);
					blocking = modifiableBlocking;
				}
				Blob s = Dungeon.level.blobs.get(SmokeScreen.class);
				for (int i = 0; i < blocking.length; i++){
					if (!blocking[i] && s.cur[i] > 0){
						blocking[i] = true;
					}
				}
			}

			if (blocking == null){
				blocking = Dungeon.level.losBlocking;
			}

			float viewDist = c.视野范围();

			ShadowCaster.castShadow( cx, cy, width(), fieldOfView, blocking, Math.round(viewDist) );

			//透视眼/塔防地牢：无视遮挡、距离截断与"独眼"octant跳过，全图可见
			if ((Dungeon.系统挂来(系统挂来.透视眼)||Dungeon.更改玩法(更改玩法.塔防地牢)) && c instanceof Hero){
				java.util.Arrays.fill(fieldOfView, true);
			}

			//视野超过ShadowCaster.MAX_DISTANCE(20)时，castShadow会把距离截断到20，
			//导致视野范围内大量格子不显示；此处按实际视野半径用discoverable补齐
			if (Math.round(viewDist) > ShadowCaster.MAX_DISTANCE){
				int r = Math.round(viewDist);
				for (int yy = Math.max(0, cy - r); yy <= Math.min(height()-1, cy + r); yy++){
					int dy = yy - cy;
					int dx = (int)Math.floor(Math.sqrt((double)r * r - (double)dy * dy));
					int left = Math.max(0, cx - dx);
					int right = Math.min(width()-1, cx + dx);
					int pos = left + yy * width();
					System.arraycopy(discoverable, pos, fieldOfView, pos, right - left + 1);
				}
			}

			//5~10层装饰墙视野：若英雄弹道能直达WALL_DECO，则提供其相邻格视野

			if(!Dungeon.高玩禁止(高玩禁止.火把禁止))
			if (c == Dungeon.hero && (Dungeon.相对层数()==1||Dungeon.区域()==2||Dungeon.区域()==4)) {//2区的装饰墙
				for (int i = width; i < map.length - width; i++) {

					//跳过最左、最右列，防止相邻格越界
					int col = i % width;

					if (col == 0 || col == width - 1) continue;
					Ballistica ray = new Ballistica(c.pos, i, Ballistica.STOP_SOLID);
					if (ray.collisionPos != null) {
						boolean 光=false;
						if(Dungeon.相对层数()==1&&map[ray.collisionPos] == Terrain.ENTRANCE)光=true;
						if(Dungeon.区域()==2&&map[ray.collisionPos] == Terrain.WALL_DECO)光=true;
						if(Dungeon.区域()==5&&(
								map[ray.collisionPos] == Terrain.REGION_DECO||
								map[ray.collisionPos] == Terrain.REGION_DECO_ALT))光=true;

						if(光){
							for(int n: PathFinder.NEIGHBOURS9)
								fieldOfView[ray.collisionPos+n]=true;
						}
					}
				}
			}
		} else {
			BArray.setFalse(fieldOfView);
		}
		
		int sense = 1;
		//Currently only the hero can get mind vision
		if (c.isAlive() && c == Dungeon.hero) {
			for (Buff b : c.buffs( MindVision.class )) {
				sense = Math.max( ((MindVision)b).distance, sense );
			}
			if (c.buff(MagicalSight.class) != null){
				sense = Math.max( MagicalSight.DISTANCE, sense );
			}
		}
		
		//uses rounding
		if (!sighted || sense > 1) {
			
			int[][] rounding = ShadowCaster.rounding;
			
			int left, right;
			int pos;
			for (int y = Math.max(0, cy - sense); y <= Math.min(height()-1, cy + sense); y++) {
				if (rounding[sense][Math.abs(cy - y)] < Math.abs(cy - y)) {
					left = cx - rounding[sense][Math.abs(cy - y)];
				} else {
					left = sense;
					while (rounding[sense][left] < rounding[sense][Math.abs(cy - y)]){
						left--;
					}
					left = cx - left;
				}
				right = Math.min(width()-1, cx + cx - left);
				left = Math.max(0, left);
				pos = left + y * width();
				System.arraycopy(discoverable, pos, fieldOfView, pos, right - left + 1);
			}
		}

		if (c instanceof SpiritHawk.HawkAlly && Dungeon.hero.pointsInTalent(Talent.EAGLE_EYE) >= 3){
			int range = 1+(Dungeon.hero.pointsInTalent(Talent.EAGLE_EYE)-2);
			for (Mob mob : mobs) {
				int p = mob.pos;
				if (!fieldOfView[p] && distance(c.pos, p) <= range) {
					for (int i : PathFinder.NEIGHBOURS9) {
						fieldOfView[mob.pos + i] = true;
					}
				}
			}
		}

		//虚空角色的视野并入英雄视野（在视野计算源头合并，换层后随本方法自然重算）
		if (c.isAlive() && c == Dungeon.hero) {
			for (虚空角色 v : 虚空角色.实例列表()){
				if (v.pos == -1 || v.pos >= length()) continue;
				if (v.fieldOfView == null || v.fieldOfView.length != length()) v.更新视野();
				if (v.fieldOfView == null || v.fieldOfView.length != length()) continue;
				for (int i = 0; i < fieldOfView.length; i++){
					if (v.fieldOfView[i]) fieldOfView[i] = true;
				}
			}
		}

		//Currently only the hero can get mind vision or awareness
		if (c.isAlive() && c == Dungeon.hero) {

			if (heroMindFov == null || heroMindFov.length != length()){
				heroMindFov = new boolean[length];
			} else {
				BArray.setFalse(heroMindFov);
			}

			Dungeon.hero.mindVisionEnemies.clear();

			if(Dungeon.符文("M4A1星象"))//感知陷阱
			for (IntMap.Entry<Trap> trap : Dungeon.level.traps){
					for(int i: PathFinder.NEIGHBOURS9){
						heroMindFov[trap.value.pos+i]=true;
					}
			}

			if(Dungeon.符文("M4A1仲达"))//感知物品
			for (Heap heap : Dungeon.level.heaps.valueList()){
					for(int i: PathFinder.NEIGHBOURS9){
						heroMindFov[heap.pos+i]=true;
					}
			}

			int mindVisRange = ((Hero) c).感知范围();

			if (c.buff( MindVision.class ) != null) {
				mindVisRange = Integer.MAX_VALUE;
			}

			if (mindVisRange >= 1) {
				for (Mob mob : mobs) {
					if ((mob instanceof Mimic && mob.alignment == Char.Alignment.NEUTRAL && ((Mimic) mob).stealthy())
						|| Char.hasProp(mob, Char.Property.OBJECT)){
							continue;
						}
						int p = mob.pos;
						if (mob.nobuff(Invisibility.class)&&!fieldOfView[p] && (distance(c.pos,p)<=mindVisRange)) {
							for (int i : PathFinder.NEIGHBOURS9) {
								heroMindFov[mob.pos + i] = true;
							}
						}
					}
				}
			
			if (c.buff( Awareness.class ) != null) {
				for (Heap heap : heaps.valueList()) {
					int p = heap.pos;
					for (int i : PathFinder.NEIGHBOURS9) heroMindFov[p+i] = true;
				}
			}

			for (TalismanOfForesight.CharAwareness a : c.buffs(TalismanOfForesight.CharAwareness.class)){
				Char ch = (Char) Actor.findById(a.charID);
				if (ch == null || !ch.isAlive() || Char.hasProp(ch, Char.Property.OBJECT)) {
					continue;
				}
				int p = ch.pos;
				for (int i : PathFinder.NEIGHBOURS9) heroMindFov[p+i] = true;
			}

			for (TalismanOfForesight.HeapAwareness h : c.buffs(TalismanOfForesight.HeapAwareness.class)){
				if (Dungeon.depth != h.depth || Dungeon.branch != h.branch) continue;
				for (int i : PathFinder.NEIGHBOURS9) heroMindFov[h.pos+i] = true;
			}

			for (Mob m : mobs){
				if (m instanceof WandOfWarding.Ward
						|| m instanceof WandOfRegrowth.Lotus
						|| m instanceof SpiritHawk.HawkAlly){
					if (m.fieldOfView == null || m.fieldOfView.length != length()){
						m.fieldOfView = new boolean[length()];
						Dungeon.level.updateFieldOfView( m, m.fieldOfView );
					}
					BArray.or(heroMindFov, m.fieldOfView, heroMindFov);
				}
			}

			for (RevealedArea a : c.buffs(RevealedArea.class)){
				if (Dungeon.depth != a.depth || Dungeon.branch != a.branch) continue;
//				if(Dungeon.hero.满天赋(Talent.SEER_SHOT)){
//					for (int i : PathFinder.范围4) heroMindFov[a.pos+i] = true;
//				}else if(Dungeon.hero.天赋点数(Talent.SEER_SHOT)==3){
//					for (int i : PathFinder.范围3) heroMindFov[a.pos+i] = true;
//				}else if(Dungeon.hero.天赋点数(Talent.SEER_SHOT)==2){
//					for (int i : PathFinder.范围2) heroMindFov[a.pos+i] = true;
//				}else if(Dungeon.hero.hasTalent(Talent.SEER_SHOT)){
//					for (int i : PathFinder.自相邻)heroMindFov[a.pos+i] = true;
//				}
			}

			//set mind vision chars
			for (Mob mob : mobs) {
				if (heroMindFov[mob.pos] && !fieldOfView[mob.pos]){
					Dungeon.hero.mindVisionEnemies.add(mob);
				}
			}

			BArray.or(heroMindFov, fieldOfView, fieldOfView);

		}

		if (c == Dungeon.hero) {
			for (Heap heap : heaps.valueList())
				if (!heap.seen && fieldOfView[heap.pos])
					heap.seen = true;
		}

	}

	public float levelExplorePercent( int depth ){
		return 0;
	}
	
	public int distance( int a, int b ) {
		int ax = a % width();
		int ay = a / width();
		int bx = b % width();
		int by = b / width();
		return Math.max( Math.abs( ax - bx ), Math.abs( ay - by ) );
	}
	
	
	public boolean adjacent(Char a,Char b) {
		return distance(a.pos,b.pos)==1;
	}
	public boolean adjacent(int a,int b) {
		return distance(a,b)==1;
	}
	
	//uses Pythagorean theorem for true distance, as if there was no movement grid
	public float trueDistance(int a, int b){
		int ax = a % width();
		int ay = a / width();
		int bx = b % width();
		int by = b / width();
		return (float)Math.sqrt(Math.pow(Math.abs( ax - bx ), 2) + Math.pow(Math.abs( ay - by ), 2));
	}

	//usually just if the base terrain of a cell is solid, but other cases exist too
	//only check on base terrain, we want to ignore temporary changes from blobs (e.g. light wall)
	public boolean invalidHeroPos( int tile ){
		int flags = Terrain.flags[map[tile]];
		return (flags & Terrain.PASSABLE) != 0 && (flags & Terrain.AVOID) != 0;
	}

	public boolean 可落地(int cell){
		return Dungeon.level.insideMap(cell)
			   && !Dungeon.level.pit[cell]
			   && !Dungeon.level.solid[cell]
			   && Dungeon.level.passable[cell]
			   && Actor.findChar(cell) == null;
	}

	public int 最近落点(int pos,int from){
		int best = -1;
		for (int i : PathFinder.NEIGHBOURS8){
			int cell = from + i;
			if (!可落地(cell)) continue;
			if (best == -1 || Dungeon.level.trueDistance(pos, cell) < Dungeon.level.trueDistance(pos, best)){
				best = cell;
			}
		}
		return best;
	}
	//returns true if the input is a valid tile within the level
	public boolean insideMap( int tile ){
				//top and bottom row and beyond
		return !((tile < width || tile >= length - width) ||
				//left and right column
				(tile % width == 0 || tile % width == width-1));
	}

	public boolean 在边缘(int tile) {
		int width= Dungeon.level.width();
		// 跳过第一行、最后一行
		if(tile<width||tile>=modifiableBlocking.length-width) {
			return true;//小于地图大小 大于地图格子-地图大小
		}
		int col =tile%width;
		// 跳过最左边列（col=0）和最右边列（col=width-1）
		if(col == 0 || col == width - 1) {
			return true;//地图大小求宽度余之后剩下的是当前在第几列，0是最左边，宽度-1是最右边
		}
		return false;
	}
	public Point cellToPoint( int cell ){
		return new Point(cell % width(), cell / width());
	}

	public int pointToCell( Point p ){
		return p.x + p.y*width();
	}
	
	public String tileName( int tile ) {
		
		switch (tile) {
			case Terrain.CHASM:
				return Messages.get(Level.class, "chasm_name");
			case Terrain.EMPTY:
			case Terrain.EMPTY_SP:
			case Terrain.EMPTY_DECO:
			case Terrain.CUSTOM_DECO_EMPTY:
			case Terrain.SECRET_TRAP:
				return Messages.get(Level.class, "floor_name");
			case Terrain.GRASS:
				return Messages.get(Level.class, "grass_name");
			case Terrain.WATER:
				return Messages.get(Level.class, "water_name");
			case Terrain.WALL:
			case Terrain.WALL_DECO:
			case Terrain.SECRET_DOOR:
				return Messages.get(Level.class, "wall_name");
			case Terrain.DOOR:
				return Messages.get(Level.class, "closed_door_name");
			case Terrain.OPEN_DOOR:
				return Messages.get(Level.class, "open_door_name");
			case Terrain.ENTRANCE:
			case Terrain.ENTRANCE_SP:
				return Messages.get(Level.class, "entrace_name");
			case Terrain.EXIT:
				return Messages.get(Level.class, "exit_name");
			case Terrain.EMBERS:
				return Messages.get(Level.class, "embers_name");
			case Terrain.FURROWED_GRASS:
				return Messages.get(Level.class, "furrowed_grass_name");
			case Terrain.LOCKED_DOOR:
			case Terrain.HERO_LKD_DR:
				return Messages.get(Level.class, "locked_door_name");
			case Terrain.CRYSTAL_DOOR:
				return Messages.get(Level.class, "crystal_door_name");
			case Terrain.PEDESTAL:
				return Messages.get(Level.class, "pedestal_name");
			case Terrain.BARRICADE:
				return Messages.get(Level.class, "barricade_name");
			case Terrain.HIGH_GRASS:
				return Messages.get(Level.class, "high_grass_name");
			case Terrain.LOCKED_EXIT:
				return Messages.get(Level.class, "locked_exit_name");
			case Terrain.UNLOCKED_EXIT:
				return Messages.get(Level.class, "unlocked_exit_name");
			case Terrain.WELL:
				return Messages.get(Level.class, "well_name");
			case Terrain.EMPTY_WELL:
				return Messages.get(Level.class, "empty_well_name");
			case Terrain.STATUE:
			case Terrain.STATUE_SP:
				return Messages.get(Level.class, "statue_name");
			case Terrain.INACTIVE_TRAP:
				return Messages.get(Level.class, "inactive_trap_name");
			case Terrain.BOOKSHELF:
				return Messages.get(Level.class, "bookshelf_name");
			case Terrain.ALCHEMY:
				return Messages.get(Level.class, "alchemy_name");
			default:
				return Messages.get(Level.class, "default_name");
		}
	}
	
	public String tileDesc( int tile ) {
		
		switch (tile) {
			case Terrain.CHASM:
				return Messages.get(Level.class, "chasm_desc");
			case Terrain.WATER:
				return Messages.get(Level.class, "water_desc");
			case Terrain.ENTRANCE:
			case Terrain.ENTRANCE_SP:
				return Messages.get(Level.class, "entrance_desc");
			case Terrain.EXIT:
			case Terrain.UNLOCKED_EXIT:
				return Messages.get(Level.class, "exit_desc");
			case Terrain.EMBERS:
				return Messages.get(Level.class, "embers_desc");
			case Terrain.HIGH_GRASS:
			case Terrain.FURROWED_GRASS:
				return Messages.get(Level.class, "high_grass_desc");
			case Terrain.LOCKED_DOOR:
			case Terrain.HERO_LKD_DR:
				return Messages.get(Level.class, "locked_door_desc");
			case Terrain.CRYSTAL_DOOR:
				return Messages.get(Level.class, "crystal_door_desc");
			case Terrain.LOCKED_EXIT:
				return Messages.get(Level.class, "locked_exit_desc");
			case Terrain.BARRICADE:
				return Messages.get(Level.class, "barricade_desc");
			case Terrain.INACTIVE_TRAP:
				return Messages.get(Level.class, "inactive_trap_desc");
			case Terrain.STATUE:
			case Terrain.STATUE_SP:
				return Messages.get(Level.class, "statue_desc");
			case Terrain.ALCHEMY:
				return Messages.get(Level.class, "alchemy_desc");
			case Terrain.EMPTY_WELL:
				return Messages.get(Level.class, "empty_well_desc");
			default:
				return "";
		}
	}
}
