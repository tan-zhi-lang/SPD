package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.金手指;

import java.util.ArrayList;

/**
 * 金手指开关窗。editable=false 时只读展示，用于查看进行中的存档。
 */
public class Wnd金手指 extends Window {

	private static final int 宽度		= 120;
	private static final int 标题高度	= 16;
	private static final int 行高度		= 16;
	private static final int 行间距		= 1;

	private final boolean 可编辑;
	private final ArrayList<CheckBox> 复选框表 = new ArrayList<>();

	public Wnd金手指( int 已选掩码, boolean 可编辑 ) {

		super();

		this.可编辑 = 可编辑;

		RenderedTextBlock 标题 = PixelScene.renderTextBlock( 金手指.标题, 12 );
		标题.hardlight( TITLE_COLOR );
		标题.setPos(
				(宽度 - 标题.width()) / 2,
				(标题高度 - 标题.height()) / 2
		);
		PixelScene.align( 标题 );
		add( 标题 );

		float 顶部 = 标题高度;
		for (int i = 0; i < 金手指.掩码表.length; i++) {

			final String 名称 = 金手指.名称表[i];
			final String 描述 = 金手指.描述表[i];

			CheckBox 复选框 = new CheckBox( 名称 );
			复选框.checked( (已选掩码 & 金手指.掩码表[i]) != 0 );
			复选框.active = 可编辑;

			if (i > 0) {
				顶部 += 行间距;
			}
			复选框.setRect( 0, 顶部, 宽度 - 行高度, 行高度 );

			add( 复选框 );
			复选框表.add( 复选框 );

			IconButton 说明按钮 = new IconButton( Icons.get( Icons.INFO ) ){
				@Override
				protected void onClick() {
					super.onClick();
					ShatteredPixelDungeon.scene().add(
							new WndMessage( 名称 + ":\n" + 描述 )
					);
				}
			};
			说明按钮.setRect( 复选框.right(), 顶部, 行高度, 行高度 );
			add( 说明按钮 );

			顶部 = 复选框.bottom();
		}

		resize( 宽度, (int)顶部 );
	}

	@Override
	public void onBackPressed() {

		if (可编辑) {
			int 新掩码 = 0;
			for (int i = 0; i < 复选框表.size(); i++) {
				if (复选框表.get( i ).checked()) {
					新掩码 |= 金手指.掩码表[i];
				}
			}
			SPDSettings.金手指表( 新掩码 );
		}

		super.onBackPressed();
	}
}
