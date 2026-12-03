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

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDAction;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.MagicalHolster;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.PotionBandolier;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.ScrollHolder;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.宝物袋;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.VelvetPouch;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.InventorySlot;
import com.shatteredpixel.shatteredpixeldungeon.ui.QuickSlotButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.RightClickMenu;
import com.shatteredpixel.shatteredpixeldungeon.utils.游戏日志;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.input.GameAction;
import com.watabou.input.KeyBindings;
import com.watabou.input.KeyEvent;
import com.watabou.input.PointerEvent;
import com.watabou.noosa.BitmapText;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.PointF;

public class WndBag extends WndTabbed {
	
	//only one bag window can appear at a time
	public static Window INSTANCE;

	protected static final int COLS_P   = 5;
	protected static final int COLS_L   = 5;
	
	protected static int SLOT_WIDTH_P   = 26;
	protected static int SLOT_HEIGHT_P	= 26;

	protected static int SLOT_WIDTH_L   = 22;
	protected static int SLOT_HEIGHT_L	= 22;

	protected static final int SLOT_MARGIN	= 1;
	
	protected static final int TITLE_HEIGHT	= 14;
	
	private ItemSelector selector;

	private int nCols;
	private int nRows;

	private int slotWidth;
	private int slotHeight;

	protected int count;
	protected int col;
	protected int row;

	private Component itemsGrid;

	private static Bag lastBag;

	public WndBag( Bag bag ) {
		this(bag, null);
	}

	public WndBag( Bag bag, ItemSelector selector ) {
		
		super();
		
		if( INSTANCE != null ){
			INSTANCE.hide();
		}
		INSTANCE = this;
		
		this.selector = selector;
		
		lastBag = bag;

		//容量变动时把超出 capacity 的物品 drop 到地面（背包/绒布袋等）；
		//当前选中的 Bag 除外（避免打开瞬间里面的东西被 drop）
		for (Bag b : Dungeon.hero.belongings.getBags()) {
			b.处理容量();
		}

		slotWidth = PixelScene.横屏() ? SLOT_WIDTH_L : SLOT_WIDTH_P;
		slotHeight = PixelScene.横屏() ? SLOT_HEIGHT_L : SLOT_HEIGHT_P;

		nCols = PixelScene.横屏() ? COLS_L : COLS_P;
		int totalSlots = 20 + bag.capacity();
		nRows = (int)Math.ceil( totalSlots / (float)nCols );
		int desiredRows = COLS_P+3;//背包高度
		if (nRows > desiredRows-1) nRows = desiredRows;
//		if (nRows < 4) nRows = 4;

		int windowWidth = slotWidth * nCols + SLOT_MARGIN * (nCols - 1);
		int windowHeight = TITLE_HEIGHT + slotHeight * nRows + SLOT_MARGIN * (nRows - 1);

		while (slotWidth >= 26 && (windowWidth + chrome.marginHor()) > PixelScene.uiCamera.width){
			slotWidth--;slotHeight--;
			windowWidth -= nCols;
			windowHeight -= nRows;
		}

		itemsGrid = new Component();
		itemsGrid.setSize( windowWidth, slotHeight * nRows + SLOT_MARGIN * (nRows - 1) );
		placeItems( bag );   // placeItem 通过 Math.max 把 itemsGrid 扩展到容纳所有物品

		placeTitle( bag, windowWidth );

		resize( windowWidth, windowHeight );   // 先把 Window.camera 放到正确位置

		ScrollPane scroll = new ScrollPane( itemsGrid );
		scroll.neverBlockPointer();   // 物品格先于滚动面板创建，需放行指针事件才能点击
		add( scroll );   // 先 add 进父链（camera() 才能向上找到 Window.camera），再 setRect 触发 layout
		scroll.setRect( 0, TITLE_HEIGHT, windowWidth, windowHeight - TITLE_HEIGHT );

		int i = 1;
		for (Bag b : Dungeon.hero.belongings.getBags()) {
			if (b != null) {
				BagTab tab = new BagTab( b, i++ );
				add( tab );
				tab.select( b == bag );
				if  (b == bag){
					selected = tab;
				}
			}
		}

		layoutTabs();


//		Dungeon.保存游戏();
	}
	
	public ItemSelector getSelector() {
		return selector;
	}
	public static WndBag lastBag(ItemSelector selector) {
		
		if (lastBag != null && Dungeon.hero.belongings.backpack.contains( lastBag )) {
			
			return new WndBag( lastBag, selector );
			
		} else {
			
			return new WndBag( Dungeon.hero.belongings.backpack, selector );
			
		}
	}

	public static WndBag getBag( ItemSelector selector ) {
		if (selector.preferredBag() == Belongings.Backpack.class){
			return new WndBag( Dungeon.hero.belongings.backpack, selector );

		} else if (selector.preferredBag() != null){
			Bag bag = Dungeon.hero.belongings.getItem( selector.preferredBag() );
			if (bag != null)    return new WndBag( bag, selector );
			//if a specific preferred bag isn't present, then the relevant items will be in backpack
			else                return new WndBag( Dungeon.hero.belongings.backpack, selector );
		}

		return lastBag( selector );
	}
	
	protected void placeTitle( Bag bag, int width ){

		float titleWidth;
		if (Dungeon.energy == 0) {
			ItemSprite gold = new ItemSprite(ItemSpriteSheet.GOLD, null);
			gold.x = width - gold.width();
			gold.y = (TITLE_HEIGHT - gold.height()) / 2f;
			PixelScene.align(gold);
			add(gold);

			BitmapText amt = new BitmapText(Integer.toString(Dungeon.gold), PixelScene.pixelFont);
			amt.hardlight(TITLE_COLOR);
			amt.measure();
			amt.x = width - gold.width() - amt.width() - 1;
			amt.y = (TITLE_HEIGHT - amt.baseLine()) / 2f - 1;
			PixelScene.align(amt);
			add(amt);

			titleWidth = amt.x;
		} else {

			Image gold = Icons.get(Icons.COIN_SML);
			gold.x = width - gold.width() - 0.5f;
			gold.y = 0;
			PixelScene.align(gold);
			add(gold);

			BitmapText amt = new BitmapText(Integer.toString(Dungeon.gold), PixelScene.pixelFont);
			amt.hardlight(TITLE_COLOR);
			amt.measure();
			amt.x = width - gold.width() - amt.width() - 2f;
			amt.y = 0;
			PixelScene.align(amt);
			add(amt);

			titleWidth = amt.x;

			Image energy = Icons.get(Icons.ENERGY_SML);
			energy.x = width - energy.width();
			energy.y = gold.height();
			PixelScene.align(energy);
			add(energy);

			amt = new BitmapText(Integer.toString(Dungeon.energy), PixelScene.pixelFont);
			amt.hardlight(0x44CCFF);
			amt.measure();
			amt.x = width - energy.width() - amt.width() - 1;
			amt.y = energy.y;
			PixelScene.align(amt);
			add(amt);

			titleWidth = Math.min(titleWidth, amt.x);
		}

		String title = selector != null ? selector.textPrompt() : null;
		RenderedTextBlock txtTitle = PixelScene.renderTextBlock(
				title != null ? Messages.titleCase(title) : Messages.titleCase( bag.name() ), 8 );
		txtTitle.hardlight( TITLE_COLOR );
		txtTitle.maxWidth( (int)titleWidth - 2 );
		txtTitle.setPos(
				1,
				(TITLE_HEIGHT - txtTitle.height()) / 2f - 1
		);
		PixelScene.align(txtTitle);
		add( txtTitle );
	}
	
	protected void placeItems( Bag container ) {
		
		// Equipped items
		Belongings stuff = Dungeon.hero.belongings;
		//固定20格装备区，顺序与 InventoryPane.updateInventory 一致
		placeItem(stuff.weapon == null ? new Placeholder( ItemSpriteSheet.WEAPON_HOLDER ) : stuff.weapon);
		placeItem(stuff.主手套 == null ? new Placeholder( ItemSpriteSheet.手套 ) : stuff.主手套);
		placeItem(new Placeholder( ItemSpriteSheet.NULL ));
		placeItem(stuff.副手套 == null ? new Placeholder( ItemSpriteSheet.手套2 ) : stuff.副手套);
		placeItem(stuff.secondWep == null ? new Placeholder( ItemSpriteSheet.WEAPON_HOLDER2 ) : stuff.secondWep);

		placeItem(stuff.misc == null ? new Placeholder( ItemSpriteSheet.ITEM) : stuff.misc);
		placeItem(stuff.misc2 == null ? new Placeholder( ItemSpriteSheet.ITEM) : stuff.misc2);
		placeItem(stuff.armor == null ? new Placeholder( ItemSpriteSheet.ARMOR_HOLDER ) : stuff.armor);
		placeItem(stuff.misc3 == null ? new Placeholder( ItemSpriteSheet.ITEM) : stuff.misc3);
		placeItem(stuff.misc4 == null ? new Placeholder( ItemSpriteSheet.ITEM) : stuff.misc4);

		placeItem(stuff.misc5 == null ? new Placeholder( ItemSpriteSheet.ITEM) : stuff.misc5);
		placeItem(stuff.misc6 == null ? new Placeholder(ItemSpriteSheet.ITEM) : stuff.misc6);
		placeItem(stuff.armor2 == null ? new Placeholder( ItemSpriteSheet.ARMOR_HOLDER ) : stuff.armor2);
		placeItem(stuff.misc7 == null ? new Placeholder(ItemSpriteSheet.ITEM) : stuff.misc7);
		placeItem(stuff.misc8 == null ? new Placeholder(ItemSpriteSheet.ITEM) : stuff.misc8);

		placeItem(stuff.misc9 == null ? new Placeholder(ItemSpriteSheet.ITEM) : stuff.misc9);
		placeItem(new Placeholder( ItemSpriteSheet.NULL ));
		if(Dungeon.hero.男人()) placeItem(stuff.Lucky == null ? new Placeholder(ItemSpriteSheet.感叹) : stuff.Lucky);
		else placeItem(new Placeholder( ItemSpriteSheet.NULL ));
		placeItem(new Placeholder( ItemSpriteSheet.NULL ));
		placeItem(stuff.misc10==null? new Placeholder(ItemSpriteSheet.ITEM):stuff.misc10);

		int equipped = 20;

		//the container itself if it's not the root backpack
		if (container != Dungeon.hero.belongings.backpack){
			placeItem(container);
			count--; //don't count this one, as it's not actually inside of itself
		}

		// Items in the bag, except other containers (they have tags at the bottom)
		for (Item item : container.items.toArray(new Item[0])) {
			if (!(item instanceof Bag)) {
				placeItem( item );
			} else {
				count++;
			}
		}
		
		// Free Space
		while ((count - equipped) < container.capacity()) {
			placeItem( null );
		}
	}
	
	protected void placeItem( final Item item ) {

		count++;
		
		int x = col * (slotWidth + SLOT_MARGIN);
		int y = row * (slotHeight + SLOT_MARGIN);

		if (item == null) {
			//空格子只画底色：空位不可点击，完整InventorySlot(Button+ItemSprite+4个BitmapText)
			//在大容量背包(符文/戒指可达200+格)下开包会因创建数百个重控件而卡顿
			ColorBlock empty = new ColorBlock( slotWidth, slotHeight, 0x9953564D );
			empty.x = x;
			empty.y = y;
			itemsGrid.add( empty );
		} else {

		InventorySlot slot = new InventorySlot( item ){
			@Override
			protected void onClick() {
				游戏日志.记录点击("物品",item.name());
				if (lastBag != item && !lastBag.contains(item) && !item.isEquipped(Dungeon.hero)){

						hide();

					} else if (selector != null) {

						if (selector.hideAfterSelecting()){
							hide();
						}
						selector.onSelect( item );

					} else {

						Game.scene().addToFront(new WndUseItem( WndBag.this, item ) );

					}
				}

				@Override
				protected void onRightClick() {
					if (lastBag != item && !lastBag.contains(item) && !item.isEquipped(Dungeon.hero)){

						hide();

					} else if (selector != null) {

						if (selector.hideAfterSelecting()){
							hide();
						}
						selector.onSelect( item );

					} else {

						RightClickMenu r = new RightClickMenu(item){
							@Override
							public void onSelect(int index) {
								WndBag.this.hide();
							}
						};
						Game.scene().addToFront(r);
						r.camera = camera();
						PointF mousePos = PointerEvent.currentHoverPos();
						mousePos = camera.screenToCamera((int)mousePos.x, (int)mousePos.y);
						r.setPos(mousePos.x-3, mousePos.y-3);

					}
				}

				@Override
				protected boolean onLongClick() {
					if (selector == null && item.defaultAction() != null) {
						hide();
						QuickSlotButton.set( item );
						return true;
					} else if (selector != null) {
						Game.scene().addToFront(new WndInfoItem(item));
						return true;
					} else {
						return false;
					}
				}
			};
			slot.setRect( x, y, slotWidth, slotHeight );
			itemsGrid.add(slot);

			if (selector != null && !selector.itemSelectable(item)){
				slot.enable(false);
			}
		}

		itemsGrid.setSize( Math.max(itemsGrid.width(), x + slotWidth),
				Math.max(itemsGrid.height(), y + slotHeight) );

		if (++col >= nCols) {
			col = 0;
			row++;
		}

	}

	@Override
	public boolean onSignal(KeyEvent event) {
		if (event.pressed && KeyBindings.getActionForKey( event ) == SPDAction.INVENTORY) {
			onBackPressed();
			return true;
		} else {
			return super.onSignal(event);
		}
	}
	
	@Override
	public void onBackPressed() {
		if (selector != null) {
			selector.onSelect( null );
		}
		super.onBackPressed();
	}
	
	@Override
	protected void onClick( Tab tab ) {
		hide();
		Window w = new WndBag(((BagTab) tab).bag, selector);
		if (Game.scene() instanceof GameScene){
			GameScene.show(w);
		} else {
			Game.scene().addToFront(w);
		}
	}
	
	@Override
	public void hide() {
		super.hide();
		if (INSTANCE == this){
			INSTANCE = null;
		}
	}
	
	@Override
	protected int tabHeight() {
		return 20;
	}
	
	private Image icon( Bag bag ) {
		if (bag instanceof VelvetPouch) {
			return Icons.get( Icons.SEED_POUCH );
		} else if (bag instanceof ScrollHolder) {
			return Icons.get( Icons.SCROLL_HOLDER );
		} else if (bag instanceof MagicalHolster) {
			return Icons.get( Icons.WAND_HOLSTER );
		} else if (bag instanceof PotionBandolier) {
			return Icons.get( Icons.POTION_BANDOLIER );
		} else if (bag instanceof 宝物袋) {
			return Icons.get( Icons.宝物袋);
		} else {
			return Icons.get( Icons.BACKPACK );
		}
	}
	
	private class BagTab extends IconTab {

		private Bag bag;
		private int index;
		
		public BagTab( Bag bag, int index ) {
			super( icon(bag) );
			
			this.bag = bag;
			this.index = index;
		}

		@Override
		public GameAction keyAction() {
			switch (index){
				case 1: default:
					return SPDAction.BAG_1;
				case 2:
					return SPDAction.BAG_2;
				case 3:
					return SPDAction.BAG_3;
				case 4:
					return SPDAction.BAG_4;
				case 5:
					return SPDAction.BAG_5;
				case 6:
					return SPDAction.BAG_6;
			}
		}

		@Override
		protected String hoverText() {
			return Messages.titleCase(bag.name());
		}
	}
	
	public static class Placeholder extends Item {

		public Placeholder(int image ) {
			this.image = image;
		}

		@Override
		public String name() {
			return null;
		}

		@Override
		public boolean isIdentified() {
			return true;
		}
		
		@Override
		public boolean isEquipped( Hero hero ) {
			return true;
		}
	}

	public abstract static class ItemSelector {
		public abstract String textPrompt();
		public Class<?extends Bag> preferredBag(){
			return null; //defaults to last bag opened
		}
		public boolean hideAfterSelecting(){
			return true; //defaults to hiding the window when an item is picked
		}
		public abstract boolean itemSelectable( Item item );
		public abstract void onSelect( Item item );
	}
}
