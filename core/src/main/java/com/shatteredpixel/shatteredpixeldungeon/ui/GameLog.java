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

package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invulnerability;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.plants.Swiftthistle;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTextInput;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.input.PointerEvent;
import com.watabou.noosa.PointerArea;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.Signal;

import java.util.ArrayList;
import java.util.regex.Pattern;

public class GameLog extends Component implements Signal.Listener<String> {

	private static final Pattern PUNCTUATION = Pattern.compile( ".*[.,;?! ]$" );

	private RenderedTextBlock lastEntry;
	private int lastColor;

	private PointerArea clickArea;//点击日志弹出输入窗口

	private static ArrayList<Entry> entries = new ArrayList<>();

	public GameLog() {
		super();
		GLog.update.replace( this );

		recreateLines();
	}

	@Override
	protected void createChildren() {
		super.createChildren();
		if(算法.彩蛋("命令")||算法.isDebug()) {
			clickArea = new PointerArea(0, 0, 0, 0){
				@Override
				protected void onClick(PointerEvent event) {
					GameScene.show(new WndTextInput("发送文本", "以 / 开头执行命令，如 /帮助", "", 120, false, "发送", "取消"){
						@Override
						public void onSelect(boolean positive, String text) {
							if (!positive || text.isEmpty()) return;
							if (text.startsWith("/")) {
								执行命令(text);
							} else {
								GLog.p(text);
							}
						}
					});
				}
			};
		}

		//clickArea 不加入 members，避免干扰日志文本管理
	}

	@Override
	public synchronized void destroy() {
		if (clickArea != null) clickArea.destroy();
		super.destroy();
	}

	//类MC命令识别
	private static void 执行命令(String input){
		String[] parts = input.substring(1).trim().split("\\s+");
		try {
			switch (parts[0].toLowerCase()) {
				case "帮助":
					GLog.p("可用命令: /帮助 /时停 <回合>/无敌 <回合>/物品 <代码名>/生命 <数值>/护甲 <数值>/金币 <数量>/能量 <数量>"
						  );
					break;
				case "物品":
					String s=parts[1];
					if(算法.物品(s)!=null){
						Item item=算法.物品(s);
						if(item.level()>0)
							GLog.黄("你生成了"+item.level()+"级"+item.name());
						else
							GLog.黄("你生成了"+item.quantity()+"个"+item.name());

						item.collect();
					}else
						GLog.n("你输入的代码名不存在！");
					break;
				case "生命":
					int h = Integer.parseInt(parts[1]);
					Dungeon.hero.回血(h);
					GLog.p(h+"生命");
					break;
				case "时停":
					int f = Integer.parseInt(parts[1]);
					Buff.affect(Dungeon.hero, Swiftthistle.TimeBubble.class).reset(f);
					GLog.p(f+"回合时停");
					break;
				case "无敌":
					int f2 = Integer.parseInt(parts[1]);
					Buff.affect(Dungeon.hero,Invulnerability.class,10);
					GLog.p(f2+"回合无敌");
					break;
				case "护甲":
					int j = Integer.parseInt(parts[1]);
					Dungeon.hero.护甲(j);
					GLog.p(j+"护甲");
					break;
				case "金币":
					int n = Integer.parseInt(parts[1]);
					Dungeon.gold(n);
					GLog.p(n + "金币");
					break;
				case "能量":
					int e = Integer.parseInt(parts[1]);
					Dungeon.energy(e);
					GLog.p(e + "能量");
					break;
//				case "tp": {///传送 <x> <y>
//					int tx = Integer.parseInt(parts[1]);
//					int ty = Integer.parseInt(parts[2]);
//					int cell = Dungeon.level.width() * ty + tx;
//					if (cell < 0 || cell >= Dungeon.level.length() || !Dungeon.level.passable[cell]) {
//						GLog.p("无效的目标位置");
//					} else {
//						Dungeon.hero.pos = cell;
//						Dungeon.level.occupyCell(Dungeon.hero);
//						Dungeon.observe();
//						GameScene.updateFog();
//						GLog.p("已传送");
//					}
//					break;
//				}
				default:
					GLog.p("未知命令: " + parts[0]);
			}
		} catch (Exception e) {
			GLog.p("命令格式错误");
		}
	}
	
	private static ArrayList<String> textsToAdd = new ArrayList<>();
	
	@Override
	public synchronized void update() {
		try{
			synchronized(textsToAdd){
				if(!textsToAdd.isEmpty()){
					int maxLines=switch(SPDSettings.提示行数()){//提示文本行
						default ->1;
						case 0->0;
						case 1->1;
						case 2->2;
						case 3->3;
						case 4->4;
						case 5->5;
						case 6->6;
						case 7->7;

					};

					if(maxLines!=0)
					for(String text: textsToAdd){
						if(length!=entries.size()){
							clear();
							recreateLines();
						}

						if(text.equals(GLog.NEW_LINE)){
							lastEntry=null;
							continue;
						}

						int color=0xFFFFFF;
						if(text.startsWith(GLog.绿色)){
							text=text.substring(GLog.绿色.length());
							color=0x00FF00;
						}else if(text.startsWith(GLog.红色)){
								text=text.substring(GLog.红色.length());
								color=0xFF4444;
						}else if(text.startsWith(GLog.橙色)){
									text=text.substring(GLog.橙色.length());
									color=0xFF8800;
						}else if(text.startsWith(GLog.黄色)){
										text=text.substring(GLog.黄色.length());
										color=0xFFFF00;
						}else if(text.startsWith(GLog.蓝色)){
											text=text.substring(GLog.蓝色.length());
											color=0x3399FF;
						}else if(text.startsWith(GLog.粉色)){
												text=text.substring(GLog.粉色.length());
												color=0xFF4488;
						}else if(text.startsWith(GLog.紫色)){
													text=text.substring(GLog.紫色.length());
													color=0x8800FF;
						}else if(text.startsWith(GLog.灰色)){
														text=text.substring(GLog.灰色.length());
														color=0x999999;
						}else if(text.startsWith(GLog.黑色)){
															text=text.substring(GLog.黑色.length());
															color=0x000000;
						}else if(text.startsWith(GLog.棕色)){
																text=text.substring(GLog.棕色.length());
																color=0x8F4E35;
						}else if(text.startsWith(GLog.青色)){
																	text=text.substring(GLog.青色.length());
																	color=0xb2f2ff;
						}else if(text.startsWith(GLog.靛色)){
																		text=text.substring(GLog.靛色.length());
																		color=0x2c0d49;
						}

						if(lastEntry!=null&&color==lastColor&&lastEntry.nLines<maxLines){

							String lastMessage=lastEntry.text();
							lastEntry.text(lastMessage.length()==0?
												   text:
												   lastMessage+" "+text);

							entries.get(entries.size()-1).text=lastEntry.text();

						}else{
							lastEntry=PixelScene.renderTextBlock(text,6);
							lastEntry.hardlight(color);
							lastColor=color;
							add(lastEntry);

							entries.add(new Entry(text,color));
						}

						if(length>0){
							int nLines;
							do
							{
								nLines=0;
								for(int i=0;i<length-1;i++){
									nLines+=((RenderedTextBlock)members.get(i)).nLines;
								}

							if (nLines > maxLines) {
								RenderedTextBlock r = ((RenderedTextBlock) members.get(0));
								remove(r);
								r.destroy();

									entries.remove(0);
								}
							}while(nLines>maxLines);
							if(entries.isEmpty()){
								lastEntry=null;
							}
						}
					}

					layout();
					textsToAdd.clear();
				}
			}
		}catch(Exception e){
			//新手教程会出现崩溃
		}
		super.update();
	}
	
	private synchronized void recreateLines() {
		for (Entry entry : entries) {
			lastEntry = PixelScene.renderTextBlock( entry.text, 6 );
			lastEntry.hardlight( lastColor = entry.color );
			add( lastEntry );
		}
	}

	public synchronized void newLine() {
		lastEntry = null;//修复
	}

	@Override
	public boolean onSignal( String text ) {
		synchronized (textsToAdd) {
			textsToAdd.add(text);
		}
		return false;
	}

	@Override
	protected void layout() {
		if (clickArea != null) {
			clickArea.camera = camera();
		}
		float pos = y;
		for (int i=length-1; i >= 0; i--) {
			RenderedTextBlock entry = (RenderedTextBlock)members.get( i );
			entry.setHightlighting(false);
			entry.maxWidth((int)width);
			entry.setPos(x, pos-entry.height());
			pos -= entry.height()+2;
		}
		//外部传入高度为0(文本向上画)，点击区按实际文本高度计算
		if (clickArea != null) {
			clickArea.x = x-2;
			clickArea.y = pos;
			clickArea.width = width+4;
			clickArea.height = y-pos+6;
		}
	}

	private static class Entry {
		public String text;
		public int color;
		public Entry( String text, int color ) {
			this.text = text;
			this.color = color;
		}
	}

	public static void wipe() {
		synchronized (textsToAdd) {
			entries.clear();
			textsToAdd.clear();
		}
	}
}
