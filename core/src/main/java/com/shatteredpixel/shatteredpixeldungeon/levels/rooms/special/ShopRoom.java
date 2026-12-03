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
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Shopkeeper;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.商士;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.商机;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.商鼠;
import com.shatteredpixel.shatteredpixeldungeon.items.Ankh;
import com.shatteredpixel.shatteredpixeldungeon.items.Generator;
import com.shatteredpixel.shatteredpixeldungeon.items.Heap;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.Stylus;
import com.shatteredpixel.shatteredpixeldungeon.items.Torch;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.Armor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ClothArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.LeatherArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.MailArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.PlateArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.armor.ScaleArmor;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.TimekeepersHourglass;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.MagicalHolster;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.PotionBandolier;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.ScrollHolder;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.宝物袋;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.VelvetPouch;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.food.SmallRation;
import com.shatteredpixel.shatteredpixeldungeon.items.food.面包;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfPurity;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHaste;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfHealing;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfStrength;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.PotionOfInvisibility;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.六神之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfUpgrade;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTransmutation;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfMagicMapping;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfRemoveCurse;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfIdentify;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfAugmentation;
import com.shatteredpixel.shatteredpixeldungeon.items.stones.StoneOfIntuition;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;
import com.shatteredpixel.shatteredpixeldungeon.items.Waterskin;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.护甲修理工具包;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯秘卷;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.血药;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.高玩禁止;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.HashMap;

public class ShopRoom extends SpecialRoom {

	protected ArrayList<Item> itemsToSpawn;
	
	@Override
	public int minWidth() {
		return Math.max(7, (int)(Math.sqrt(spacesNeeded())+3));
	}
	
	@Override
	public int minHeight() {
		return Math.max(7, (int)(Math.sqrt(spacesNeeded())+3));
	}

	public int spacesNeeded(){
		if (itemsToSpawn == null) itemsToSpawn = generateItems();

		//sandbags spawn based on current level of an hourglass the player may be holding
		// so, to avoid rare cases of min sizes differing based on that, we ignore all sandbags
		// and then add 4 items in all cases, which is max number of sandbags that can be in the shop
		int spacesNeeded = itemsToSpawn.size();
		for (Item i : itemsToSpawn){
			if (i instanceof TimekeepersHourglass.sandBag){
				spacesNeeded--;
			}
		}
		spacesNeeded += 4;

		//we also add 1 more space, for the shopkeeper
		spacesNeeded++;
		return spacesNeeded;
	}
	
	public void paint( Level level ) {
		
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1, Terrain.EMPTY_SP );

		placeShopkeeper( level );

		placeItems( level );
		
		for (Door door : connected.values()) {
			door.set( Door.Type.REGULAR );
		}

	}

	@Override
	public boolean canPlaceCharacter(Point p, Level l) {
		return false; //no wandering or teleporting into shops
	}

	protected void placeShopkeeper(Level level ) {

		int pos = level.pointToCell(center());

		Mob shopkeeper = new 商鼠();
		if(Dungeon.区域()==2)shopkeeper=new Shopkeeper();
		if(Dungeon.区域()==3)shopkeeper=new 商机();
		if(Dungeon.区域()==4)shopkeeper=new 商士();

		shopkeeper.pos = pos;
		level.mobs.add( shopkeeper );

//		if(算法.isDebug()){
//			Mob 交易NPC= new 交易NPC();
//			交易NPC.pos=pos+1;
//			level.mobs.add(交易NPC);
//		}
	}

	protected void placeItems( Level level ){

		if (itemsToSpawn == null){
			itemsToSpawn = generateItems();
		}

		Point entryInset = new Point(entrance());
		if (entryInset.y == top){
			entryInset.y++;
		} else if (entryInset.y == bottom) {
			entryInset.y--;
		} else if (entryInset.x == left){
			entryInset.x++;
		} else {
			entryInset.x--;
		}

		Point curItemPlace = entryInset.clone();

		int inset = 1;

		for (Item item : itemsToSpawn.toArray(new Item[0])) {

			//place items in a clockwise pattern
			if (curItemPlace.x == left+inset && curItemPlace.y != top+inset){
				curItemPlace.y--;
			} else if (curItemPlace.y == top+inset && curItemPlace.x != right-inset){
				curItemPlace.x++;
			} else if (curItemPlace.x == right-inset && curItemPlace.y != bottom-inset){
				curItemPlace.y++;
			} else {
				curItemPlace.x--;
			}

			//once we get to the inset from the entrance again, move another cell inward and loop
			if (curItemPlace.equals(entryInset)){

				if (entryInset.y == top+inset){
					entryInset.y++;
				} else if (entryInset.y == bottom-inset){
					entryInset.y--;
				}
				if (entryInset.x == left+inset){
					entryInset.x++;
				} else if (entryInset.x == right-inset){
					entryInset.x--;
				}
				inset++;

				if (inset > (Math.min(width(), height())-3)/2){
					break; //out of space!
				}

				curItemPlace = entryInset.clone();

				//make sure to step forward again
				if (curItemPlace.x == left+inset && curItemPlace.y != top+inset){
					curItemPlace.y--;
				} else if (curItemPlace.y == top+inset && curItemPlace.x != right-inset){
					curItemPlace.x++;
				} else if (curItemPlace.x == right-inset && curItemPlace.y != bottom-inset){
					curItemPlace.y++;
				} else {
					curItemPlace.x--;
				}
			}

			int cell = level.pointToCell(curItemPlace);
			//prevents high grass from being trampled, potentially dropping dew/seeds onto shop items
			if (level.map[cell] == Terrain.HIGH_GRASS){
				Level.set(cell, Terrain.GRASS, level);
				GameScene.updateMap(cell);
			}
			level.drop( item, cell ).type = Heap.Type.FOR_SALE;
			itemsToSpawn.remove(item);
		}

		//we didn't have enough space to place everything neatly, so now just fill in anything left
		if (!itemsToSpawn.isEmpty()){
			for (Point p : getPoints()){
				int cell = level.pointToCell(p);
				if ((level.map[cell] == Terrain.EMPTY_SP || level.map[cell] == Terrain.EMPTY)
						&& level.heaps.get(cell) == null && level.findMob(cell) == null){
					level.drop( itemsToSpawn.remove(0), level.pointToCell(p) ).type = Heap.Type.FOR_SALE;
				}
				if (itemsToSpawn.isEmpty()){
					break;
				}
			}
		}

		if (!itemsToSpawn.isEmpty()){
			ShatteredPixelDungeon.reportException(new RuntimeException("failed to place all items in a shop!"));
		}

	}
	
	protected static ArrayList<Item> generateItems() {

		ArrayList<Item> itemsToSpawn = new ArrayList<>();

		Weapon w;
		Armor a;
		switch (Dungeon.depth) {
		case 1: default:
			w = (Weapon) Generator.random(Generator.wepTiers[0]);
			a=new ClothArmor();
			break;
		case 6:
			w = (Weapon) Generator.random(Generator.wepTiers[1]);
			a=new LeatherArmor();
			break;
			
		case 11:
			w = (Weapon) Generator.random(Generator.wepTiers[2]);
			a=new MailArmor();
			break;
			
		case 16:
			w = (Weapon) Generator.random(Generator.wepTiers[3]);
			a=new ScaleArmor();
			break;

		case 20: case 21:
			w = (Weapon) Generator.random(Generator.wepTiers[4]);
			a = new PlateArmor();
			if(!Dungeon.高玩禁止(高玩禁止.火把禁止)){
				itemsToSpawn.add(new Torch());
				itemsToSpawn.add(new Torch());
				itemsToSpawn.add(new Torch());
			}
			break;
		}
		int n = 0;
		if(Dungeon.更改玩法(更改玩法.鬼怨地牢)){
			if (Random.Int(0,1)==0){
				n++;
				if(Random.Int(2)==0){
					n++;
					if(Random.Int(3)==0){
						n++;
						if(Random.Int(4)==0){
							n++;
							if(Random.Int(5)==0){
								n++;
							}
						}
					}
				}
			}
		}else{
			if(Random.Int(4)==0){
				n++;
				if(Random.Int(5)==0){
					n++;
				}
			}
		}
		int n2 = 0;
		if(Dungeon.更改玩法(更改玩法.鬼怨地牢)){
			if (Random.Int(0,1)==0){
				n2++;
				if(Random.Int(2)==0){
					n2++;
					if(Random.Int(3)==0){
						n2++;
						if(Random.Int(4)==0){
							n2++;
							if(Random.Int(5)==0){
								n2++;
							}
						}
					}
				}
			}
		}else{
			if(Random.Int(4)==0){
				n2++;
				if(Random.Int(5)==0){
					n2++;
				}
			}
		}
		if(Dungeon.相对层数()>3&&w!=null){
			w.enchant(null);
			w.cursed = false;
			w.升级(n);
			w.identify(true);
			itemsToSpawn.add(w);
		}
		if(Dungeon.相对层数()>3&&a!=null){
			a.inscribe(null);
			a.cursed=false;
			a.升级(n2);
			a.identify(true);
			itemsToSpawn.add(a);
		}
		
		if(Dungeon.更改玩法(更改玩法.循环周目)&&Dungeon.区域()==1){
			itemsToSpawn.add(new 宝物袋());
			Dungeon.LimitedDrops.杂物袋.drop();
			itemsToSpawn.add(new ScrollHolder());
			Dungeon.LimitedDrops.SCROLL_HOLDER.drop();
			itemsToSpawn.add(new PotionBandolier());
			Dungeon.LimitedDrops.POTION_BANDOLIER.drop();
			itemsToSpawn.add(new MagicalHolster());
			Dungeon.LimitedDrops.MAGICAL_HOLSTER.drop();
		}else{
			Bag bag=ChooseBag(Dungeon.hero.belongings);
			if(bag!=null){
				itemsToSpawn.add(bag);
			}
		}

		if(Dungeon.hero()&&!Dungeon.hero.heroClass(HeroClass.WARRIOR)) {
			if(Dungeon.depth==3)
				itemsToSpawn.add(new Waterskin());
		}

		if(Dungeon.符文("海克斯获取:贸易"))
			itemsToSpawn.add( new 海克斯秘卷(true));

		if(Dungeon.符文("黑市:潜力药剂"))
		itemsToSpawn.add( new PotionOfStrength().quantity(2));

		if(Dungeon.符文("黑市:升级卷轴"))
		itemsToSpawn.add( new ScrollOfUpgrade().quantity(3));

		if(Dungeon.符文("黑市:六神之戒"))
		itemsToSpawn.add( new 六神之戒());

		if(Dungeon.相对层数()>3)
		itemsToSpawn.add( new Ankh() );


		if(Dungeon.相对层数()>3){
			itemsToSpawn.add(new 血药().quantity(3));

			if(!Dungeon.更改玩法(更改玩法.简单模式))
			itemsToSpawn.add( new 护甲修理工具包().quantity(1+Dungeon.区域()));

			itemsToSpawn.add(new Stylus());
			itemsToSpawn.add(new StoneOfAugmentation());

			if(!Dungeon.更改玩法(更改玩法.简单模式))
			itemsToSpawn.add( new StoneOfIntuition());
		}

		itemsToSpawn.add( new PotionOfHealing());
		itemsToSpawn.add( new PotionOfPurity());
		itemsToSpawn.add( new PotionOfInvisibility());
		itemsToSpawn.add( new PotionOfHaste());

		if(!Dungeon.更改玩法(更改玩法.简单模式))
		itemsToSpawn.add( new ScrollOfIdentify() );

		itemsToSpawn.add( new ScrollOfTransmutation() );
		itemsToSpawn.add( new ScrollOfRemoveCurse() );
		itemsToSpawn.add( new ScrollOfMagicMapping() );

//		for (int i=0; i < 2; i++)
//			itemsToSpawn.add( Random.Int(2) == 0 ?
//					Generator.randomUsingDefaults( Generator.Category.POTION ) :
//					Generator.randomUsingDefaults( Generator.Category.SCROLL ) );


		if(Dungeon.相对层数()>3){
			itemsToSpawn.add(new 面包());
			if(Random.Int(0,1)==0)
			itemsToSpawn.add(new SmallRation());
		}

		if(Dungeon.相对层数()>3)
		switch (Random.Int(4)){
			case 0:
				itemsToSpawn.add( new Bomb() );
				break;
			case 1:
			case 2:
				itemsToSpawn.add( new Bomb.DoubleBomb() );
				break;
			case 3:
				itemsToSpawn.add( new Honeypot() );
				break;
		}

		TimekeepersHourglass hourglass = Dungeon.hero.belongings.getItem(TimekeepersHourglass.class);
		if (hourglass != null && hourglass.isIdentified() && !hourglass.cursed){
			int bags = 0;
			//creates the given float percent of the remaining bags to be dropped.
			//this way players who get the hourglass late can still max it, usually.
			switch (Dungeon.depth) {
				case 6:
					bags = (int)Math.ceil(( 5-hourglass.sandBags) * 0.20f ); break;
				case 11:
					bags = (int)Math.ceil(( 5-hourglass.sandBags) * 0.25f ); break;
				case 16:
					bags = (int)Math.ceil(( 5-hourglass.sandBags) * 0.50f ); break;
				case 20: case 21:
					bags = (int)Math.ceil(( 5-hourglass.sandBags) * 0.80f ); break;
			}

			for(int i = 1; i <= bags; i++){
				itemsToSpawn.add( new TimekeepersHourglass.sandBag());
				hourglass.sandBags ++;
			}
		}

		Item rare;
		int l = 1;
		if(Dungeon.更改玩法(更改玩法.鬼怨地牢)){
			if (Random.Int(0,1)==0){
				l++;
				if(Random.Int(2)==0){
					l++;
					if(Random.Int(3)==0){
						l++;
						if(Random.Int(4)==0){
							l++;
							if(Random.Int(5)==0){
								l++;
							}
						}
					}
				}
			}
		}else{
			if(Random.Int(3)==0){
				l++;
				if(Random.Int(5)==0){
					l++;
				}
			}
		}
		switch (Random.Int(10)){
			case 0:
				rare = Generator.random( Generator.Category.WAND );
				rare.升级( l );
				break;
			case 1:
				rare = Generator.random(Generator.Category.RING);
				rare.升级( l );
				break;
			case 2:
				rare = Generator.random( Generator.Category.ARTIFACT );
				break;
			default:
				rare = Random.oneOf(Generator.randomArtifact(),
									Generator.randomWand(),Generator.randomRing());
		}
		if(Dungeon.相对层数()>3&&rare!=null){
			rare.cursed=false;
			rare.identify(true);
			itemsToSpawn.add(rare);
		}

		//use a new generator here to prevent items in shop stock affecting levelgen RNG (e.g. sandbags)
		//we can use a random long for the seed as it will be the same long every time
		Random.pushGenerator(Random.Long());
			Random.shuffle(itemsToSpawn);
		Random.popGenerator();

		return itemsToSpawn;
	}

	protected static Bag ChooseBag(Belongings pack){

		//generate a hashmap of all valid bags.
		HashMap<Bag, Integer> bags = new HashMap<>();
		if (!Dungeon.LimitedDrops.VELVET_POUCH.dropped()) bags.put(new VelvetPouch(), 3);
		if (!Dungeon.LimitedDrops.杂物袋.dropped()) bags.put(new 宝物袋(),2);//优先级
		if (!Dungeon.LimitedDrops.SCROLL_HOLDER.dropped()) bags.put(new ScrollHolder(), 0);
		if (!Dungeon.LimitedDrops.POTION_BANDOLIER.dropped()) bags.put(new PotionBandolier(), 0);
		if (!Dungeon.LimitedDrops.MAGICAL_HOLSTER.dropped()) bags.put(new MagicalHolster(), 0);

		if (bags.isEmpty()) return null;

		//count up items in the main bag
		for (Item item : pack.backpack.items) {
			for (Bag bag : bags.keySet()){
				if (bag.canHold(item)){
					bags.put(bag, bags.get(bag)+1);
				}
			}
		}

		//find which bag will result in most inventory savings, drop that.
		Bag bestBag = null;
		for (Bag bag : bags.keySet()){
			if (bestBag == null){
				bestBag = bag;
			} else if (bags.get(bag) > bags.get(bestBag)){
				bestBag = bag;
			}
		}

		if (bestBag instanceof VelvetPouch){
			Dungeon.LimitedDrops.VELVET_POUCH.drop();
		}else if (bestBag instanceof 宝物袋){
			Dungeon.LimitedDrops.杂物袋.drop();
		} else if (bestBag instanceof ScrollHolder) {
			Dungeon.LimitedDrops.SCROLL_HOLDER.drop();
		} else if (bestBag instanceof PotionBandolier){
			Dungeon.LimitedDrops.POTION_BANDOLIER.drop();
		} else if (bestBag instanceof MagicalHolster){
			Dungeon.LimitedDrops.MAGICAL_HOLSTER.drop();
		}

		return bestBag;

	}

}
