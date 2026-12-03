

package com.shatteredpixel.shatteredpixeldungeon.items.weapon;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.EquipableItem;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.Wnd物品代码名;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.utils.Bundle;

import java.util.ArrayList;

public class 言刃 extends Weapon{
	
	{
		image = ItemSpriteSheet.言刃;
		hitSound = Assets.Sounds.攻击砍;
		伤害=0.8f;
		延迟=0.5f;
		Bleeding=0.15f;

		defaultAction=AC_言出法随;
		
		紫底色=true;
		tier = 5;
	}

	@Override
	public float attackProc(Char attacker,Char defender,float damage){
		if(defender!=null&&真name.equals("")){
			if(attacker instanceof Hero hero){

				if(
						hero.belongings.hasItem(言刃.class)&&
						hero.belongings.hasItem(覀虎.class)&&
						hero.belongings.hasItem(早锥.class)
				   )
					真name="谭·誓言";
			}
		}
		return super.attackProc(attacker,defender,damage);
	}

	public String 代码="";
	private static final String 代码x=        "代码";
	@Override
	public void storeInBundle( Bundle bundle) {
		super.storeInBundle(bundle);
		bundle.put(代码x,代码);
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle(bundle);
		代码= bundle.getString(代码x);
	}
	protected static final String AC_言出法随 = "言出法随";
	@Override
	public ArrayList<String> actions(Hero hero) {
		ArrayList<String> actions = super.actions( hero );
		if(真name.equals("谭·誓言"))
		actions.add( AC_言出法随 );
		return actions;
	}
	@Override
	public void execute( Hero hero, String action ){

		super.execute(hero,action);

		if(action.equals(AC_言出法随)&&真name.equals("谭·誓言")){
			GameScene.show(new Wnd物品代码名("物品生成",
											 desc(),
											 代码,
											 50,
											 false,
											 "确定",
											 "取消"){
				@Override
				public void onSelect(boolean positive, String text) {
					if (positive && !text.isEmpty()){
						if(算法.物品(text)!=null){
							代码=text;
							Item item=算法.物品(text);
							item.identify(鉴定);
							if(item instanceof EquipableItem&&诅咒){
								item.cursed=诅咒;
								item.cursedKnown=诅咒;
							}
							if(item.level()>0)
								GLog.黄("你生成了"+item.level()+"级"+item.name());
							else
								GLog.黄("你生成了"+item.quantity()+"个"+item.name());

							item.collect();
						}else
							GLog.n("你输入的代码名不存在！");
					}
				}
			});
		}
	}
}
