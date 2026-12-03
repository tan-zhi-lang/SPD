package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.塔防;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;

//防御塔升级窗口，点击路线按钮弹出确认框，确定后才升级
public class Wnd阵法交互 extends Window {

	private static final int WIDTH_P = 100;
	private static final int MARGIN  = 2;

	static Wnd阵法交互 INSTANCE;

	private final 塔防阵法 tower;

	public Wnd阵法交互(塔防阵法 tower) {
		this.tower = tower;
		INSTANCE = this;

		int width = WIDTH_P;
		float pos = MARGIN;

		RenderedTextBlock title = PixelScene.renderTextBlock(tower.name(), 9);
		title.hardlight(TITLE_COLOR);
		title.setPos((width - title.width()) / 2, pos);
		title.maxWidth(width - MARGIN * 2);
		add(title);

		pos = title.bottom() + 2 * MARGIN;

		RenderedTextBlock desc = PixelScene.renderTextBlock(tower.description(), 6);
		desc.maxWidth(width - MARGIN * 2);
		desc.setPos(0, pos);
		add(desc);
		pos = desc.bottom() + 3 * MARGIN;

		for(int i = 1; i <= 3; i++){
			//被规则锁定的路线不添加按钮
			if(锁定(i)) continue;
			pos = addRouteButton(i, width, pos);
		}
		RedButton recycle = new RedButton("回收阵法+@@" + tower.回收energy() + "能量@@"){
			@Override
			protected void onClick(){
				super.onClick();
				Dungeon.energy(tower.回收energy());
				tower.die(null);
				hide();
			}
		};
		pos = addButton(recycle, width, pos, -1);


		//切换选敌优先级：最近 / 层级最高 / 移速最高（狙击/大炮多一档"入口最近"），循环切换
		RedButton prio = new RedButton("先打:" + tower.优先级名()){
			@Override
			protected void onClick(){
				super.onClick();
				int 档数 = (tower instanceof 狙击阵法||tower instanceof 大炮阵法)?4:3;
				tower.优先级=(tower.优先级+1)%档数;
				INSTANCE.hide();
				GameScene.show(new Wnd阵法交互(tower));
			}
		};
		pos = addButton(prio, width, pos, -1);


		RedButton cancel = new RedButton("取消"){
			@Override
			protected void onClick(){
				super.onClick();
				hide();
			}
		};
		pos = addButton(cancel, width, pos, -1);

		resize(width, (int) pos);
	}

	private float addRouteButton(int i, int width, float pos){
		int lv = 路线(i);
		int 花费 = 花费(i);
		String 名 = 名(i);

		String label = "满级";
		if(lv != 5) label =  名+"-@@" + 花费+"能量@@";
		if(名.equals("")) label = "暂无";

		RedButton btn = new RedButton(label){
			@Override
			protected void onClick(){
				super.onClick();
				GameScene.show(new WndOptions(tower.name(), 升级信息(i), "确定", "取消"){
					@Override
					protected void onSelect(int index){
						if(index != 0) return;
						Dungeon.energy(-花费(i));
						if(i == 1) tower.a++;
						else if(i == 2) tower.b++;
						else tower.c++;
						tower.升级时();
						if(路线(i) == 3||路线(i) == 5) tower.upgrade();
						INSTANCE.hide();
						//INSTANCE方式重建窗口，防止刷出多个窗口
						GameScene.show(new Wnd阵法交互(tower));
					}

					@Override
					protected boolean enabled(int index){
						if(index==0)return Dungeon.energy >= 花费(i);
						return super.enabled(index);
					}
				});
			}
		};
		pos = addButton(btn, width, pos, i);

		return pos;
	}

	private float addButton(RedButton btn, int width, float pos, int route){
		if(route > 0) btn.enable(enabled(route));
		btn.leftJustify = true;
		btn.multiline = true;
		btn.setSize(width, btn.reqHeight() + 6);
		btn.setRect(0, pos, width, btn.reqHeight() + 6);
		add(btn);
		return btn.bottom() + MARGIN;
	}

	private int 路线(int i){
		return i == 1 ? tower.a:i==2 ? tower.b: tower.c;
	}
	private int 花费(int i){
		return i == 1 ? tower.升级1() : i == 2 ? tower.升级2() : tower.升级3();
	}
	private String 名(int i){
		return i == 1 ? "A路线+"+(tower.a+1)+"级"
				: i == 2 ? "B路线+"+(tower.b+1)+"级"
				: "C路线+"+(tower.c+1)+"级";
	}

	//确认框正文：直接调塔自己的路线信息
	private String 升级信息(int i){
		if(i == 1) return tower.a1();
		if(i == 2) return tower.b2();
		return tower.c3();
	}

	//文本缺失：properties里没配key时返回含类名的key本身，配了但值为空时返回""，两种都算缺失
	private boolean 信息缺失(int i){
		String t = 升级信息(i);
		return t.isEmpty() || t.contains(tower.getClass().getSimpleName());
	}

	//规则锁定（与能量无关）：锁定的路线按钮直接不添加
	private boolean 锁定(int i){
		if(路线(i) == 5 || 名(i).equals("") || 信息缺失(i)) return true;
		int 其他1 = i % 3 + 1;
		int 其他2 = (i + 1) % 3 + 1;
		int l1 = 路线(其他1), l2 = 路线(其他2);
		//升到5级：其他同种塔已有5阶则锁定
		if(路线(i) == 4){
			for(Char m : Dungeon.level.mobs){
				if(m instanceof 塔防阵法 t&&t!=tower&&t.getClass()==tower.getClass()
				   &&(t.a == 5 || t.b == 5 || t.c == 5)) return true;
			}
		}
		//只有一条路线能到3级+：其他路线已有3级，本路线的3级锁定
		if(路线(i) >= 2 && (l1 >= 3 || l2 >= 3)) return true;
		//只能同时升级2条路线：其余两条都有升级，第三条锁定
		if(路线(i) == 0 && l1 >= 1 && l2 >= 1) return true;
		return false;
	}

	//按钮可点：能量够就行（规则锁定的按钮不会出现在窗口里）
	private boolean enabled(int i){
		return true;
	}
}
