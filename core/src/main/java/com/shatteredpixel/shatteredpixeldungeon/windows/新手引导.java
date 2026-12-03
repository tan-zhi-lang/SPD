package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;

public class 新手引导 extends Window{

	protected static final int WIDTH_P = 120;
	protected static final int WIDTH_L = 144;

	protected static final int MARGIN 		= 2;
	protected static final int BUTTON_HEIGHT	= 18;
	private float elapsed = 0f;
	public float 显示多久 = 1.2f;

	public 新手引导(Image icon,String title,String message,String... options) {
		super();

		int width = PixelScene.横屏() ? WIDTH_L : WIDTH_P;

		float pos = 0;
		if (title != null) {
			IconTitle tfTitle = new IconTitle(icon, title);
			tfTitle.setRect(0, pos, width, 0);
			add(tfTitle);

			pos = tfTitle.bottom() + 2*MARGIN;
		}

		layoutBody(pos, message, options);
	}

	public 新手引导(String title,String message,String... options) {
		super();
		message="最少看"+显示多久+"秒\n\n"+message;

		int width = PixelScene.横屏() ? WIDTH_L : WIDTH_P;

		float pos = MARGIN;
		if (title != null) {
			RenderedTextBlock tfTitle = PixelScene.renderTextBlock(title,9);
			tfTitle.hardlight(TITLE_COLOR);
			tfTitle.setPos(MARGIN, pos);
			tfTitle.maxWidth(width - MARGIN * 2);
			add(tfTitle);

			pos = tfTitle.bottom() + 2*MARGIN;
		}

		layoutBody(pos, message, options);
	}
	//静态提示弹窗：点"确定"后执行 next，可在 next 里继续调 显示() 一直套娃
	public static void 显示(String title,String message){
		显示(title,message,()->{});
	}
	public static void 显示(String title,String message,Runnable next){
		Game.runOnRenderThread(()->
			GameScene.show(new 新手引导(title,message,"确定"){
				@Override
				protected void onSelect(int index){
					if(index==0 && next!=null) next.run();
				}
			})
		);
	}

	public static void 快速显示(String title,String message){
		快速显示(title,message,()->{});
	}
	public static void 快速显示(String title,String message,Runnable next){
		Game.runOnRenderThread(()->
			GameScene.show(new 新手引导(title,message,"确定"){
				{
					显示多久=0;
				}
				@Override
				protected void onSelect(int index){
					if(index==0 && next!=null) next.run();
				}
			})
		);
	}

	@Override
	public synchronized void update() {
		if (SPDSettings.新手引导()&&Dungeon.更改玩法(更改玩法.简单模式)) {

		}else{
			super.hide();
			return;
		}
		super.update();
		elapsed += Game.elapsed;
	}

	@Override
	public void hide() {
		if (elapsed > 显示多久){
			super.hide();
		}
	}
	protected void layoutBody(float pos, String message, String... options){
		int width = PixelScene.横屏() ? WIDTH_L : WIDTH_P;

		RenderedTextBlock tfMesage = PixelScene.renderTextBlock( 6 );
		tfMesage.text(message, width);
		tfMesage.setPos( 0, pos );
		add( tfMesage );

		pos = tfMesage.bottom() + 2*MARGIN;

		for (int i=0; i < options.length; i++) {
			final int index = i;
			RedButton btn = new RedButton(options[i] ) {
				@Override
				protected void onClick() {
					if (elapsed <= 显示多久) return;
					hide();
					onSelect( index );
				}
			};
			if (hasIcon(i)) btn.icon(getIcon(i));
			btn.multiline = true;

			add( btn );

			if (!hasInfo(i)) {
				btn.setRect(0, pos, width, BUTTON_HEIGHT);
			} else {
				btn.setRect(0, pos, width - BUTTON_HEIGHT, BUTTON_HEIGHT);
				IconButton info = new IconButton(Icons.get(Icons.INFO)){
					@Override
					protected void onClick() {
						onInfo( index );
					}
				};
				info.setRect(width-BUTTON_HEIGHT, pos, BUTTON_HEIGHT, BUTTON_HEIGHT);
				add(info);
			}

			btn.enable(enabled(i));

			pos += BUTTON_HEIGHT + MARGIN;
		}

		resize( width, (int)(pos - MARGIN) );
	}

	protected boolean enabled( int index ){
		return true;
	}

	protected void onSelect( int index ) {}

	protected boolean hasInfo( int index ) {
		return false;
	}

	protected void onInfo( int index ) {}

	protected boolean hasIcon( int index ) {
		return false;
	}

	protected Image getIcon( int index ) {
		return null;
	}
	public void onBackPressed() {
//		hide();
	}
}
