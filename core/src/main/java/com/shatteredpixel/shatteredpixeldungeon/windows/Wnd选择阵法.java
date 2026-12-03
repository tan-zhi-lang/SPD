

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.塔防波次;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.冰霜阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.利刃阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.回旋镖阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.塔防阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.大炮阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.引灵阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.炸弹阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.狙击阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.超级阵法;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防.飞镖阵法;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;

//阵法级别选择，先弹级别窗口，再按级别显示对应阵法列表
public class Wnd选择阵法 extends WndOptions {

	private final int target;
	private final Hero hero;

	public Wnd选择阵法(int target, Hero hero) {
		super("选择阵法级别",
				"",//6级后解锁中级，16级后解锁高级
				"初级",
				"中级",
				"高级",
				"取消");
		this.target = target;
		this.hero = hero;
	}

	@Override
	protected void onSelect(int index) {

		if (index == 0) {
			GameScene.show(new Wnd初级阵法(target, hero));
		}else if (index == 1) {
			GameScene.show(new Wnd中级阵法(target, hero));
		} else if (index == 2) {
			GameScene.show(new Wnd高级阵法(target, hero));
		}
		//取消不处理
	}
}

//阵法列表窗口基类，按传入的阵法数组生成按钮
class Wnd阵法列表 extends Window {

	private static final int WIDTH_P = 120;

	private static final int MARGIN  = 2;

	//结晶信息按钮，点击弹出该结晶的说明
	private IconButton 结晶信息(Mob c){
		IconButton info = new IconButton(Icons.get(Icons.INFO)){
			@Override
			protected void onClick(){
				GameScene.show(new WndTitledMessage(c.sprite(), c.name(), c.description()));
			}
		};
		return info;
	}

	public Wnd阵法列表(int target, Hero hero, 塔防阵法[] towers) {

		int width = WIDTH_P;
		float pos = MARGIN;

		RenderedTextBlock title = PixelScene.renderTextBlock("选择阵法", 9);
		title.hardlight(TITLE_COLOR);
		title.setPos((width - title.width()) / 2, pos);
		title.maxWidth(width - MARGIN * 2);
		add(title);

		pos = title.bottom() + 3 * MARGIN;

		for (塔防阵法 tower : towers) {
			pos = addTowerButton(tower, target, hero, width, pos);
		}

		resize(width, (int) pos);
	}

	private float addTowerButton(塔防阵法 tower,int target,Hero hero,int width,float pos) {
		RedButton btn = new RedButton("-" + tower.energy + tower.name()) {
			@Override
			protected void onClick() {
				super.onClick();
					Dungeon.energy(-tower.energy);
					GameScene.add(tower);
					ScrollOfTeleportation.瞬移(tower, target);
					塔防波次.开始波次(hero);
					hide();

			}
		};

		btn.enable(Dungeon.energy >= tower.energy);
		btn.leftJustify = true;
		btn.multiline = true;
		btn.setSize(width, btn.reqHeight());
		btn.setRect(0, pos, width - 16, btn.reqHeight() + 6);
		add(btn);

		IconButton info = 结晶信息(tower);
		info.setRect(width - 17, btn.top() + (btn.height() - 20) / 2, 20, 20);
		add(info);

		return btn.bottom() + MARGIN;
	}

}


//初级：暂用飞镖阵法占位
class Wnd初级阵法 extends Wnd阵法列表 {
	public Wnd初级阵法(int target, Hero hero) {
		super(target, hero, new 塔防阵法[]{
//				new 石头阵法(),//100
				new 飞镖阵法(),//200 OK
//				new 黏液阵法(),//225

				new 利刃阵法(),//250 OK
				new 回旋镖阵法(),//315 OK
				new 狙击阵法(),//350 OK
				new 炸弹阵法(),//375 OK
				new 冰霜阵法(),//400
		});
	}
}

//中级：暂用飞镖阵法占位
class Wnd中级阵法 extends Wnd阵法列表 {
	public Wnd中级阵法(int target, Hero hero) {
		super(target, hero, new 塔防阵法[]{

//				new 法杖阵法(),//250

//				new 手里剑阵法(),//400
//				new 丛林阵法(),//400
				new 大炮阵法(),//600
//				new 机枪阵法(),//850

		});
	}
}

//高级：暂用飞镖阵法占位
class Wnd高级阵法 extends Wnd阵法列表 {
	public Wnd高级阵法(int target, Hero hero) {
		super(target, hero, new 塔防阵法[]{
				//				new 锤子阵法(),//350
//				new 钉子阵法(),//1000
//				new 核心阵法(),//1200

				new 引灵阵法(),//1250
//				new 激光阵法(),//1750
				new 超级阵法(),//2500
		});
	}
}
