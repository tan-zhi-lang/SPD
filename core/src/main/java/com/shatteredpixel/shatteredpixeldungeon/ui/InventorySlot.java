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

package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.Wand;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.watabou.gltextures.TextureCache;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Game;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.ColorMath;

public class InventorySlot extends ItemSlot {

	private static final int NORMAL		= 0x9953564D;
	private static final int EQUIPPED	= 0x9991938C;
	private static final int 首次高亮		= 0xFFFFD700;

	private ColorBlock bg;
	private ColorBlock 框上, 框下, 框左, 框右;

	public InventorySlot( Item item ) {

		super( item );
	}

	@Override
	protected void createChildren() {
		bg = new ColorBlock( 1, 1, NORMAL );
		add( bg );

		super.createChildren();

		框上 = new ColorBlock( 1, 1, 首次高亮 );
		框下 = new ColorBlock( 1, 1, 首次高亮 );
		框左 = new ColorBlock( 1, 1, 首次高亮 );
		框右 = new ColorBlock( 1, 1, 首次高亮 );
		add( 框上 ); add( 框下 ); add( 框左 ); add( 框右 );
		框上.visible = 框下.visible = 框左.visible = 框右.visible = false;
	}

	@Override
	protected void layout() {
		bg.size(width, height);
		bg.x = x;
		bg.y = y;

		框上.size(width, 1);        框上.x = x;          框上.y = y;
		框下.size(width, 1);        框下.x = x;          框下.y = y + height - 1;
		框左.size(1, height);       框左.x = x;          框左.y = y;
		框右.size(1, height);       框右.x = x + width - 1; 框右.y = y;

		super.layout();
	}

	@Override
	public void alpha(float value) {
		super.alpha(value);
		bg.alpha(value);
		框上.alpha(value); 框下.alpha(value); 框左.alpha(value); 框右.alpha(value);
	}

	@Override
	public void item( Item item ) {

		super.item( item );

		bg.visible = !(item instanceof Gold || item instanceof Bag);

		if (item != null) {

			boolean equipped = item.isEquipped(Dungeon.hero) ||
					item == Dungeon.hero.belongings.weapon ||
					item == Dungeon.hero.belongings.armor ||
					item == Dungeon.hero.belongings.armor2 ||
					item == Dungeon.hero.belongings.misc ||
					item == Dungeon.hero.belongings.misc2 ||
					item == Dungeon.hero.belongings.misc3 ||
					item == Dungeon.hero.belongings.misc4 ||
					item == Dungeon.hero.belongings.misc5 ||
					item == Dungeon.hero.belongings.misc6 ||
					item == Dungeon.hero.belongings.misc7 ||
					item == Dungeon.hero.belongings.misc8 ||
					item == Dungeon.hero.belongings.misc9 ||
					item == Dungeon.hero.belongings.misc10 ||
					item == Dungeon.hero.belongings.secondWep||
					item == Dungeon.hero.belongings.主手套||
					item == Dungeon.hero.belongings.副手套;

			bg.texture( TextureCache.createSolid( equipped ? EQUIPPED : NORMAL ) );
			bg.resetColor();
			if (item.cursed && item.cursedKnown) {
				bg.诅咒();
			} else if (!item.isIdentified()) {
				if((item instanceof EquipableItem || item instanceof Wand)){
					if (item.cursedKnown){
						bg.无诅咒();
					} else {
						bg.诅咒未知();
					}
				}else{
					bg.无诅咒();//非装备是必定无诅咒
				}
			}
			//底色
			if(true){
				if(item.黑底色()){
					bg.黑色();
				}
				if(item.白底色()){
					bg.白色();
				}
				if(item.黄底色()){
					bg.黄色();
				}
				if(item.红底色()){
					bg.红色();
				}
				if(item.绿底色()){
					bg.绿色();
				}
				if(item.蓝底色()){
					bg.蓝色();
				}
				if(item.紫底色()){
					bg.紫色();
				}
				if(item.青底色()){
					bg.青色();
				}
				if(item.橙底色()){
					bg.橙色();
				}
				if(item.棕底色()){
					bg.棕色();
				}
				if(item.粉底色()){
					bg.粉色();
				}
				if(item.靛底色()){
					bg.靛色();
				}
				//彩底色由 update() 逐帧彩虹流光实现
			}
			if (item.name() == null) {
				enable( false );
			} else if (Dungeon.hero.belongings.lostInventory()
					&& !item.keptThroughLostInventory()){
				enable(false);
			}
		} else {
			bg.texture( TextureCache.createSolid( NORMAL ) );
			bg.resetColor();
		}
	}

	@Override
	public void update() {
		super.update();

		框上.visible = 框下.visible = 框左.visible = 框右.visible =
				item != null && item.首次拾取显示 && !(item instanceof Bag);

		if (item == null) return;

		//彩色：背景格彩虹流光，2 秒一循环
		if (item.彩底色()) {
			bg.color( ColorMath.rainbow( Game.timeTotal / 2f ) );
		}

		//彩光：物品图标彩虹流光，2 秒一循环；其余单色光走统一入口
		if (item.彩光()) {
			int c = ColorMath.rainbow( Game.timeTotal / 2f );
			sprite.rm = sprite.gm = sprite.bm = 1f;
			sprite.ra = ((c >> 16) & 0xFF) / 255f * 0.6f;
			sprite.ga = ((c >> 8) & 0xFF) / 255f * 0.6f;
			sprite.ba = (c & 0xFF) / 255f * 0.6f;
		} else {
			ItemSprite.单色流光( sprite, item );
		}
	}

	public Item item(){
		return item;
	}

	@Override
	protected void onPointerDown() {
		bg.brightness( 1.5f );
		Sample.INSTANCE.play( Assets.Sounds.CLICK, 0.7f, 0.7f, 1.2f );
	}

	protected void onPointerUp() {
		bg.brightness( 1.0f );
	}

}
