package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.每150回合回档;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.StyledButton;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;

/**
 * 金手指各开关的实际效果。
 */
public final class 金手指效果 {

	/** 开局：把本局常驻的作弊效果挂到英雄身上 */
	public static void 开局( Hero 英雄 ) {
		if (金手指.开启( 金手指.无限回档 )) {
			Buff.affect( 英雄, 每150回合回档.class );
		}
		if (金手指.开启( 金手指.重生怪物 )) {
			重生怪物.随机( 英雄 );
		}
		if (金手指.开启( 金手指.英精英雄 )) {
			英精英雄.随机( 英雄 );
		}
	}

	/**
	 * 死亡界面的「回档」按钮；没开无限回档或没有快照时返回 null。
	 * 淡入跟随死亡横幅的按钮，位置与相机由调用方设置。
	 */
	public static StyledButton 回档按钮( final StyledButton 参考按钮 ) {

		if (!金手指.开启( 金手指.无限回档 ) || !回档.有快照()) return null;

		StyledButton 按钮 = new StyledButton( Chrome.Type.GREY_BUTTON_TR, "回档", 9 ) {
			@Override
			protected void onClick() {
				GameScene.show( new WndOptions( Icons.get( Icons.SCROLL_COLOR ),
						"无限回档",
						"回到" + 回档.快照描述() + "？\n当前进度会丢失。",
						"确认回档", "取消" ) {
					@Override
					protected void onSelect( int index ) {
						if (index == 0) 回档.执行();
					}
				} );
			}

			@Override
			public void update() {
				alpha( 参考按钮.alpha() );
				super.update();
			}
		};
		按钮.icon( Icons.get( Icons.SCROLL_COLOR ) );
		按钮.alpha( 0 );
		return 按钮;
	}

	private 金手指效果() {
	}
}
