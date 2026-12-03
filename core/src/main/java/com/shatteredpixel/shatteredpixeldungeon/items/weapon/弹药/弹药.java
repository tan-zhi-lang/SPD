package com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药;

import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Weapon;

public class 弹药 extends Weapon{
	{

		stackable= true;
		炼金全放=true;
		伤害=0.2f;
	}
	@Override
	public boolean isUpgradable() {
		return false;
	}
	@Override
	public boolean isIdentified() {
		return true;
	}
	//弹药无升级/附魔等状态差异，只要同类即stackable；
	//按具体类比对（instanceof 弹药 会让所有子弹互通合并，掉落/捡取时霰弹枪子弹会并进手枪子弹堆）
	@Override
	public boolean isSimilar( Item item ) {
		return item != null && getClass() == item.getClass();
	}
	@Override
	public String status() {
		return quantity != 1 ? Integer.toString( quantity ) : null;
	}
}
