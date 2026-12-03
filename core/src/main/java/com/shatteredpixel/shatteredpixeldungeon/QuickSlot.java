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

package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.watabou.utils.Bundlable;
import com.watabou.utils.Bundle;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Collection;

public class QuickSlot implements Bundlable {

	/**
	 * Slots contain objects which are also in a player's inventory. The one exception to this is when quantity is 0,
	 * which can happen for a stackable item that has been 'used up', these are referred to as placeholders.
	 */

	//note that the current max size is coded at 6, due to UI constraints, but it could be much much bigger with no issue.
	public static int SIZE = 6;
	private Item[] slots = new Item[SIZE];


	//direct array interaction methods, everything should build from these methods.
	public void setSlot(int slot, Item item){
		clearItem(item); //we don't want to allow the same item in multiple slots.
		slots[slot] = item;
	}

	public void clearSlot(int slot){
		slots[slot] = null;
	}

	public void reset(){
		slots = new Item[SIZE];
	}

	public Item getItem(int slot){
		return slots[slot];
	}

	//utility methods, for easier use of the internal array.
	public int getSlot(Item item) {
		for (int i = 0; i < SIZE; i++) {
			if (getItem(i) == item) {
				return i;
			}
		}
		return -1;
	}

	public Boolean isPlaceholder(int slot){
		if(getItem(slot) != null){
			if(Dungeon.hero()&&Dungeon.hero.belongings.hasItem(getItem(slot).getClass())){
				return true;
			}else{
				return false;
			}
//			return getItem(slot).数量()==0;
		}
		return false;
	}

	public Boolean isNonePlaceholder(int slot){
		if(getItem(slot) != null){
			if(Dungeon.hero()&&Dungeon.hero.belongings.hasItem(getItem(slot).getClass())){
				return true;
			}else{
				return false;
			}
//			return getItem(slot).数量()>0;
		}
		return false;
	}

	public void clearItem(Item item){
		if (contains(item)) {
			clearSlot(getSlot(item));
		}
	}
	public void alphaItem(Item item,boolean 不显示){
		item.alpha=不显示;
	}

	public boolean contains(Item item){
		return getSlot(item) != -1;
	}

	public void replacePlaceholder(Item item) {
		for (int i = 0; i < SIZE; i++) {
			//占位符的判定用数量==0，不能用isPlaceholder（那是按背包同类物品判定的，投掷物落地时同类不存在，会漏替换）
			if (getItem(i) != null && getItem(i).quantity() == 0 && item.isSimilar(getItem(i))) {
				setSlot(i, item);
			}
		}
	}

	public void convertToPlaceholder(Item item){
		
		if (contains(item)) {
			Item placeholder = item.virtual();
			if (placeholder == null) return;
			
			for (int i = 0; i < SIZE; i++) {
				if (getItem(i) == item) setSlot(i, placeholder);
			}
		}
	}

	public Item randomNonePlaceholder(){

		ArrayList<Item> result = new ArrayList<>();
		for (int i = 0; i < SIZE; i ++) {
			if (getItem(i) != null && !isPlaceholder(i)) {
				result.add(getItem(i));
			}
		}
		return Random.element(result);
	}

	private final String PLACEHOLDERS = "placeholders";
	private final String PLACEMENTS = "placements";

	private static final String SLOTS = "slots";
	private static final String SLOT_PLACEMENTS = "slot_placements";

	//整体存取全部快捷位物品（含占位符），占位符在背包物品恢复时会被 Item.restoreFromBundle 的快捷位索引覆盖回真身
	@Override
	public void storeInBundle(Bundle bundle) {
		ArrayList<Item> stored = new ArrayList<>(SIZE);
		boolean[] placements = new boolean[SIZE];
		for (int i = 0; i < SIZE; i++) {
			if (slots[i] != null) {
				stored.add(slots[i]);
				placements[i] = true;
			}
		}
		bundle.put(SLOTS, stored);
		bundle.put(SLOT_PLACEMENTS, placements);
	}

	@Override
	public void restoreFromBundle(Bundle bundle) {
		slots = new Item[SIZE];
		boolean[] placements = bundle.getBooleanArray(SLOT_PLACEMENTS);
		if (placements == null || placements.length != SIZE) {
			return; //旧存档无此数据，走原有的物品索引恢复
		}
		int i = 0;
		for (Bundlable b : bundle.getCollection(SLOTS)) {
			while (i < SIZE && !placements[i]) {
				i++;
			}
			if (i >= SIZE) {
				break;
			}
			slots[i] = (Item) b;
			i++;
		}
	}

	/**
	 * Placements array is used as order is preserved while bundling, but exact index is not, so if we
	 * bundle both the placeholders (which preserves their order) and an array telling us where the placeholders are,
	 * we can reconstruct them perfectly.
	 */

	public void storePlaceholders(Bundle bundle){
		ArrayList<Item> placeholders = new ArrayList<>(SIZE);
		boolean[] placements = new boolean[SIZE];

		for (int i = 0; i < SIZE; i++) {
			//同replacePlaceholder：存档时按数量==0判定占位符，否则投掷物落地期间存档会丢快捷位
			if (getItem(i) != null && getItem(i).quantity() == 0) {
				placeholders.add(getItem(i));
				placements[i] = true;
			}
		}
		bundle.put( PLACEHOLDERS, placeholders );
		bundle.put( PLACEMENTS, placements );
	}

	public void restorePlaceholders(Bundle bundle){
		Collection<Bundlable> placeholders = bundle.getCollection(PLACEHOLDERS);
		boolean[] placements = bundle.getBooleanArray( PLACEMENTS );
		int i = 0;
		for (Bundlable item : placeholders){
			while (!placements[i]){
				i++;
			}
			setSlot( i, (Item)item );
			i++;
		}

	}

}
