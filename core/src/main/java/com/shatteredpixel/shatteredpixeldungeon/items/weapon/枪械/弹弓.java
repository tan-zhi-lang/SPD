

package com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Belongings;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Ankh;
import com.shatteredpixel.shatteredpixeldungeon.items.Honeypot;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.Bomb;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.石子;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.Toolbar;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndBag;

import java.util.ArrayList;

public class 弹弓 extends 枪械{
	
	{
		image = ItemSpriteSheet.弹弓;
		
		tier = 1;

		枪伤=0.7f;
		射速=1;
		子弹 = new 石子();
		image2 = ItemSpriteSheet.石子;
		hitSound2 = Assets.Sounds.弹弓;
		换弹声音 = Assets.Sounds.拉弓;
		掉落子弹=true;
		箭矢发射=true;
		开火效果=false;
	}
	private static final String AC_选择一次弹药 = "选择一次弹药";

	@Override
	public ArrayList<String> actions(Hero hero){
		ArrayList<String> actions = super.actions( hero );
		actions.add( AC_选择一次弹药 );
		return actions;
	}

	@Override
	public void execute(Hero hero,String action){
		if(action.equals(AC_选择一次弹药)){

			GameScene.selectItem(new WndBag.ItemSelector() {

				@Override
				public String textPrompt() {
					return Messages.get(Toolbar.class,"item_prompt");
				}

				@Override
				public Class<?extends Bag> preferredBag(){
					return Belongings.Backpack.class;
				}

				@Override
				public boolean itemSelectable(Item item) {
					return !(item instanceof 弹弓)&&(
							item instanceof Potion||
							item instanceof Bomb||
							item instanceof Honeypot||
							item instanceof Ankh
							);
				}

				@Override
				public void onSelect(Item item) {

					if(item!=null){
						弹药表.add(0, item.detach());
					}
				}
			});
		}
		super.execute(hero,action);
	}

	@Override
	public float 枪伤(){
		if(Dungeon.符文("升级弹弓"))
			return super.枪伤()*4.5f;
		return super.枪伤();
	}

	@Override
	public int initialCharges() {
		return 1;
	}
	@Override
	public float 换弹回合() {
		return 0;
	}
}
