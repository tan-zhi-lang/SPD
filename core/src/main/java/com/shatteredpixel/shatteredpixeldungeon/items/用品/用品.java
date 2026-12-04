package com.shatteredpixel.shatteredpixeldungeon.items.用品;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.journal.Catalog;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;

import java.util.ArrayList;

/**
 * 用品基类：携带 USE 动作的消耗品，对应魔改的「用品」体系。
 * <p>阶段接入说明：图标统一走 ItemSpriteSheet.MISC_CONSUMABLE 空槽位；
 * 可堆叠=stackable、已鉴定=isIdentified 直接覆盖基类语义。
 */
public class 用品 extends Item{

	protected static final String AC_USE = "USE";

	{
		defaultAction = AC_USE;

		stackable = true;
	}

	public boolean 完全消耗=false;
	boolean 重复使用=false;
	boolean 动作=true;

	@Override
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = super.actions( hero );
		actions.add( AC_USE );
		return actions;
	}

	@Override
	public void execute( Hero hero, String action ) {

		super.execute( hero, action );

		if (action.equals(AC_USE)) {
			if(动作){
				Catalog.countUse(getClass());
				hero.sprite.operate(hero.pos);
				hero.spend(1f);
				hero.busy();
			}

			if(!重复使用){
				if(完全消耗)detachAll(hero.belongings.backpack);
				else
				detach(hero.belongings.backpack);
			}
			使用(hero);
		}
	}

	/** 用品的实际效果，子类覆盖 */
	public void 使用(Hero hero){

	}

	/** 放入英雄背包（魔改 API 别名） */
	public boolean 放背包(){
		return collect( Dungeon.hero.belongings.backpack );
	}

	@Override
	public boolean isIdentified() {
		return true;
	}
}
