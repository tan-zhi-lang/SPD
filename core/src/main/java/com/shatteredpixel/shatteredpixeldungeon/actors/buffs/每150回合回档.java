package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.回档;
import com.watabou.utils.Bundle;

/**
 * 无限回档的计时器：挂在英雄身上，每 {@link 回档#回合间隔} 回合存一次盘并做一次快照。
 * 自身不显示图标，只是后台计时。
 */
public class 每150回合回档 extends FlavourBuff {

	private int 计数 = 0;

	private static final String 计数键 = "count";

	@Override
	public boolean act() {

		if (计数 % 回档.回合间隔 == 0 && Dungeon.level != null) {
			try {
				Dungeon.saveAll();
			} catch (Exception e) {
				ShatteredPixelDungeon.reportException( e );
			}
			回档.备份( 计数 );
		}

		计数++;
		spend( 1 );
		return true;
	}

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( 计数键, 计数 );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		计数 = bundle.getInt( 计数键 );
	}
}
