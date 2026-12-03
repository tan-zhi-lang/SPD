/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.badlogic.gdx.Gdx;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.GamesInProgress;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.ScrollOfTeleportation;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.HeroSelectScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.RankingsScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.TitleScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.HeroIcon;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.utils.存档工具;
import com.shatteredpixel.shatteredpixeldungeon.utils.游戏日志;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.shatteredpixel.shatteredpixeldungeon.邮件系统;
import com.shatteredpixel.shatteredpixeldungeon.高玩禁止;
import com.watabou.noosa.Game;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class WndGame extends Window {

	private static final int WIDTH		= 120;
	private static final int BTN_HEIGHT	= 20;
	private static final int GAP		= 2;
	
	private int pos;
	
	public WndGame() {
		
		super();

		//settings
		RedButton curBtn;
		addButton( curBtn = new RedButton( Messages.get(this, "settings") ) {
			@Override
			protected void onClick() {
				hide();
				GameScene.show(new WndSettings());
			}
		});
		curBtn.icon(Icons.get(Icons.PREFS));

		addButton( curBtn = new RedButton("点击解决回合卡死") {
			@Override
			protected void onClick() {
				hide();
				if(算法.isDebug()){
						for(Mob m : new ArrayList<>(Dungeon.level.mobs)){
							if(m.alignment==Char.Alignment.ENEMY) {
								m.damage(m.HT);
							}
						}
						ScrollOfTeleportation.teleportPreferringUnseen(Dungeon.hero);
				}
				ShatteredPixelDungeon.seamlessResetScene();
			}
		} );
		curBtn.icon(new HeroIcon(HeroSubClass.时间刺客));


		addButton( curBtn = new RedButton("爱发电赞助") {
			@Override
			protected void onClick() {
				hide();

				Game.runOnRenderThread(()->{
					GameScene.show(new 赞助());

				});
			}
		} );
		curBtn.icon(Icons.get(Icons.GOLD));

		addButton( curBtn = new RedButton("去查看/下载新版") {
			@Override
			protected void onClick() {
				hide();

				Gdx.net.openURI("https://ttttt.link/vx_dir/6ae044576b960");
//				GameScene.show(
//						new WndOptions("密码:4bia",
//										"如果遇到需要会员，把浏览器改成PC标识(自己百度)",
//										"去查看/下载") {
//
//							@Override
//							protected void onSelect( int index ) {
//								super.hide();
//								Gdx.net.openURI("https://tanzl.lanzn.com/b009hejrtc");
//							}
//						}
//							  );

			}
		} );
		curBtn.icon(Icons.get(Icons.下载));

		if(Dungeon.系统挂来(系统挂来.海克斯乱斗)){
			addButton(curBtn=new RedButton("海克斯大全"){
				@Override
				protected void onClick(){
					hide();
					Gdx.net.openURI("https://docs.qq.com/sheet/DTFdVU0xOZHB1WHpy");
				}
			});
			curBtn.icon(Icons.get(Icons.海克斯));
		}

		// ========== 模式按钮：自动每行排 2 个 ==========
		java.util.ArrayList<RedButton> modeBtns = new java.util.ArrayList<>();

		modeBtns.add(new RedButton("问题反馈") {
			@Override
			protected void onClick() {
				hide();
				//PC/Android统一走邮件系统，由平台后端拉起对应邮件客户端
				StringBuilder body = new StringBuilder();
				File 日志目录 = 存档工具.当前存档日志目录();
				if (日志目录 != null) {
					String 回合日志 = 游戏日志.读日志(日志目录, "60回合日志.log");
					String 秒日志 = 游戏日志.读日志(日志目录, "60秒日志.log");
					String 英雄日志 = 游戏日志.读日志(日志目录, "英雄日志.log");
					if (!回合日志.isEmpty()) body.append("[60回合日志]\n").append(回合日志).append("\n\n");
					if (!秒日志.isEmpty()) body.append("[60秒日志]\n").append(秒日志).append("\n\n");
					if (!英雄日志.isEmpty()) body.append("[英雄日志]\n").append(英雄日志).append("\n\n");
				}

				// 使用邮件系统发送邮件
				邮件系统.发送邮件(body.toString());
//				邮件系统.发送邮件();//问题/建议
			}
		});
		modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.邮件));

		modeBtns.add(new RedButton("缝合Q群") {
			@Override
			protected void onClick() {
				hide();
				Gdx.net.openURI("https://qm.qq.com/q/klecbPsZiw");
			}
		});
		modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.QQ));

		modeBtns.add(new RedButton("备注存档") {
			@Override
			protected void onClick() {
				hide();
				GameScene.show(new WndTextInput("备注存档",
												"我的存档是无敌哒！",
												Dungeon.hero.备注,
												50,
												false,
												"确定",
												"取消"){
					@Override
					public void onSelect(boolean positive, String text) {
						if (positive && !text.isEmpty()){
							Dungeon.hero.备注=text;
						}

					}
				});
			}
		});
		modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.RANKINGS));

		//存档导出/导入
		modeBtns.add(new RedButton("导出存档") {
				@Override
				protected void onClick() {
					try {
						Dungeon.saveAll();
					} catch (IOException e) {
						ShatteredPixelDungeon.reportException(e);
					}
					java.io.File dst = 存档工具.导出();
					if (dst != null) GLog.黄("已导出到：" + 存档工具.友好路径(dst.getAbsolutePath()));
					else GLog.w("导出失败");
				}
			}
		);
		modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.存档));

		//日志导出：仅导出当前存档的 60秒/60回合 日志
		modeBtns.add(new RedButton("导出日志") {
				@Override
				protected void onClick() {
					游戏日志.写日志();
					java.io.File dst = 存档工具.导出日志();
					if (dst != null) GLog.黄("已导出日志到：" + 存档工具.友好路径(dst.getAbsolutePath()));
					else GLog.w("导出日志失败");
				}
			}
		);
		modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.JOURNAL));


		if (系统挂来.使用(Dungeon.系统挂来表)>0) {
			modeBtns.add(new RedButton( Messages.get(Wnd系统挂来.class, "title") ) {
				@Override
				protected void onClick() {
					hide();
					GameScene.show( new Wnd系统挂来(Dungeon.系统挂来表,false ));
				}
			});
			modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.系统挂来开));
		}
		if (更改玩法.使用(Dungeon.更改玩法表)>0) {
			modeBtns.add(new RedButton( Messages.get(Wnd更改玩法.class, "title") ) {
				@Override
				protected void onClick() {
					hide();
					GameScene.show( new Wnd更改玩法(Dungeon.更改玩法表,false ));
				}
			});
			modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.更改玩法开));
		}
		if (Challenges.activeChallenges()>0) {
			modeBtns.add(new RedButton( Messages.get(WndChallenges.class, "title") ) {
				@Override
				protected void onClick() {
					hide();
					GameScene.show( new WndChallenges( Dungeon.挑战表, false ) );
				}
			});
			modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.CHALLENGE_COLOR));
		}
		if (高玩禁止.使用(Dungeon.高玩禁止表)>0) {
			modeBtns.add(new RedButton( Messages.get(Wnd高玩禁止.class,"title") ) {
				@Override
				protected void onClick() {
					hide();
					GameScene.show( new Wnd高玩禁止(Dungeon.高玩禁止表,false ));
				}
			});
			modeBtns.get(modeBtns.size()-1).icon(Icons.get(Icons.高玩禁止开));
		}

		//两列布局：奇数个时最后一行占半宽靠左
		if (!modeBtns.isEmpty()) {
			pos += GAP;
			float colW = (WIDTH - GAP) / 2f;
			for (int i = 0; i < modeBtns.size(); i += 2) {
				RedButton left = modeBtns.get(i);
				left.setRect(0, pos, colW, BTN_HEIGHT);
				add(left);

				if (i + 1 < modeBtns.size()) {
					RedButton right = modeBtns.get(i + 1);
					right.setRect(left.right() + GAP, pos, WIDTH - left.right() - GAP, BTN_HEIGHT);
					add(right);
				}
				pos += BTN_HEIGHT+ GAP;
			}
			pos -= GAP;
		}

		// Restart
		if (Dungeon.hero == null || !Dungeon.hero.isAlive()) {

			addButton( curBtn = new RedButton( Messages.get(this, "start") ) {
				@Override
				protected void onClick() {
					GamesInProgress.selectedClass = Dungeon.hero.heroClass;
					GamesInProgress.curSlot = GamesInProgress.firstEmpty();
					ShatteredPixelDungeon.switchScene(HeroSelectScene.class);
				}
			} );
			curBtn.icon(Icons.get(Icons.下楼));
			curBtn.textColor(Window.TITLE_COLOR);
			
			addButton( curBtn = new RedButton( Messages.get(this, "rankings") ) {
				@Override
				protected void onClick() {
					InterlevelScene.mode = InterlevelScene.Mode.DESCEND;
					Game.switchScene( RankingsScene.class );
				}
			} );
			curBtn.icon(Icons.get(Icons.RANKINGS));
		}

		// Main menu
		addButton(curBtn = new RedButton(Messages.get(this, "menu")) {
			@Override
			protected void onClick() {
				try {
					Dungeon.saveAll();
				} catch (IOException e) {
					ShatteredPixelDungeon.reportException(e);
				}
				Game.switchScene(TitleScene.class);
			}
		});
//		curBtn.icon(Icons.get(Icons.DISPLAY));
		if (SPDSettings.intro()) curBtn.enable(false);

		resize( WIDTH, pos );
	}
	
	private void addButton( RedButton btn ) {
		add( btn );
		btn.setRect( 0, pos > 0 ? pos += GAP : 0, WIDTH, BTN_HEIGHT );
		pos += BTN_HEIGHT;
	}

	private void addButtons( RedButton btn1, RedButton btn2 ) {
		add( btn1 );
		btn1.setRect( 0, pos > 0 ? pos += GAP : 0, (WIDTH - GAP) / 2, BTN_HEIGHT );
		add( btn2 );
		btn2.setRect( btn1.right() + GAP, btn1.top(), WIDTH - btn1.right() - GAP, BTN_HEIGHT );
		pos += BTN_HEIGHT;
	}
}
