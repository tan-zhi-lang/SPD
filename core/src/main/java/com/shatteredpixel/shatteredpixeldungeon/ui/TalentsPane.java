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
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndHero;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TalentsPane extends ScrollPane {

	ArrayList<TalentTierPane> panes = new ArrayList<>();
	ArrayList<ColorBlock> separators = new ArrayList<>();

	ColorBlock sep;
	ColorBlock blocker;
	RenderedTextBlock blockText;

	public TalentsPane( TalentButton.Mode mode ) {
		this( mode, Dungeon.hero.talents );
	}

	public TalentsPane( TalentButton.Mode mode, ArrayList<LinkedHashMap<Talent, Integer>> talents ) {
		super(new Component());

		int tiersAvailable = 1;

		if (mode == TalentButton.Mode.INFO){
			tiersAvailable = Talent.MAX_TALENT_TIERS;
		} else {
			while (tiersAvailable < Talent.MAX_TALENT_TIERS
					&& Dungeon.hero.lvl +1 > Talent.天赋解锁[tiersAvailable+1]
			){
				tiersAvailable++;
			}
		}

		tiersAvailable = Math.min(tiersAvailable, talents.size());

		for (int i = 0; i < Math.min(tiersAvailable, talents.size()); i++){
			if (talents.get(i).isEmpty()) continue;

			TalentTierPane pane = new TalentTierPane(talents.get(i), i+1, mode);
			panes.add(pane);
			content.add(pane);

			ColorBlock sep = new ColorBlock(0, 1, 0xFF000000);
			separators.add(sep);
			content.add(sep);
		}

		sep = new ColorBlock(0, 1, 0xFF000000);
		content.add(sep);

		blocker = new ColorBlock(0, 0, 0xFF222222);
		content.add(blocker);

		if (tiersAvailable == 1) {
			blockText = PixelScene.renderTextBlock(Messages.get(this, "unlock_tier2"), 6);
			content.add(blockText);
		} else if (tiersAvailable == 2) {
			blockText = PixelScene.renderTextBlock(Messages.get(this, "unlock_tier3"), 6);
			content.add(blockText);
		} else if (tiersAvailable == 3) {
			blockText = PixelScene.renderTextBlock(Messages.get(this, "unlock_tier4"), 6);
			content.add(blockText);
		} else {
			blockText = null;
		}

		for (int i = panes.size()-1; i >= 0; i--){
			content.bringToFront(panes.get(i));
		}
	}

	@Override
	protected void layout() {
		super.layout();

		float top = 0;
		for (int i = 0; i < panes.size(); i++){
			top += 2;
			panes.get(i).setRect(x, top, width, 0);
			top = panes.get(i).bottom();

			separators.get(i).x = 0;
			separators.get(i).y = top + 2;
			separators.get(i).size(width, 1);

			top += 3;

		}

		float bottom;
		if (blockText != null) {
			bottom = Math.max(height, top + 20);

			blocker.x = 0;
			blocker.y = top;
			blocker.size(width, bottom - top);

			blockText.maxWidth((int) width);
			blockText.align(RenderedTextBlock.CENTER_ALIGN);
			blockText.setPos((width - blockText.width()) / 2f, blocker.y + (bottom - blocker.y - blockText.height()) / 2);
		} else {
			bottom = Math.max(height, top);

			blocker.visible = false;
		}

		content.setSize(width, bottom);
	}

	public static class TalentTierPane extends Component {

		private int tier;

		public RenderedTextBlock title;
		ArrayList<TalentButton> buttons;

		ArrayList<Image> stars = new ArrayList<>();
		IconButton random;

		public TalentTierPane(LinkedHashMap<Talent, Integer> talents, int tier, TalentButton.Mode mode){
			super();

			this.tier = tier;

			title = PixelScene.renderTextBlock(Messages.titleCase(Messages.get(TalentsPane.class, "tier", tier)), 9);
			title.hardlight(Window.TITLE_COLOR);
			add(title);

			if (mode == TalentButton.Mode.UPGRADE) {
				setupStars();
				if (Dungeon.hero.talentPointsAvailable(tier) > 0){

					random = new IconButton(Icons.SHUFFLE.get()){
						@Override
						protected void onClick() {
							super.onClick();
							GameScene.show(new WndOptions(
									Icons.SHUFFLE.get(),
									Messages.get(TalentsPane.class, "random_title"),
									Messages.get(TalentsPane.class, "random_sure"),
//									Messages.get(TalentsPane.class, "random_yes"),
									Messages.get(TalentsPane.class, "random_one"),
									Messages.get(TalentsPane.class, "random_no")) {
								@Override
								protected void onSelect(int index) {
									super.onSelect(index);
									//safety check to ensure previous UI is still there
									if (TalentTierPane.this.parent == null){
										return;
									}
									if (index == 0){
//									if (index == 0 || index == 1){
										while (Dungeon.hero.talentPointsAvailable(tier) > 0){
											TalentButton button = Random.element(buttons);
											if (Dungeon.hero.pointsInTalent(button.talent) < button.talent.最大点数()){
												button.upgradeTalent();
												if (index == 0){
//												if (index == 1){
													break;
												}
											}
										};
										setupStars();
										TalentTierPane.this.layout();


										WndHero.INSTANCE.hide();//防止卡分支Bug
									}
								}
							});
						};

						@Override
						public void update() {

							if (Statistics.qualifiedForRandomVictoryBadge){
								icon.tint(1, 1, 1, (float)Math.abs(Math.cos(1.5f*Math.PI*Game.timeTotal)/2f));
							}
							super.update();
						}
					};
//					if(tier==1&&!Dungeon.hero.第1层天赋)
//					add(random);//随机天赋
//
//					if(tier==2&&!Dungeon.hero.第2层天赋)
//					add(random);//随机天赋
//
//					if(tier==3)
//					add(random);//随机天赋

					add(random);//随机天赋
				}
			}

			buttons = new ArrayList<>();
			for (Talent talent : talents.keySet()){
				TalentButton btn = new TalentButton(tier, talent, talents.get(talent), mode){
					@Override
					public void upgradeTalent() {
						super.upgradeTalent();
						if (parent != null) {
							setupStars();
							TalentTierPane.this.layout();
						}
					}
				};



				// 1. 分支映射（保留全部，含您新增的点子、愚钝）
				Map<Talent, Talent[]> branchMap = new LinkedHashMap<>();
				branchMap.put(Talent.钻研精神,new Talent[]{Talent.军工艺, Talent.套装铠甲, Talent.轻便装备, Talent.经验之谈});
				branchMap.put(Talent.勇武之志,new Talent[]{Talent.攻击技巧, Talent.铁血硬抗, Talent.避他锋芒, Talent.久经沙场});
				branchMap.put(Talent.背水一战,new Talent[]{Talent.十足把握, Talent.武装部位, Talent.迅捷步伐, Talent.叠穿防具});
				branchMap.put(Talent.点子王,new Talent[]{Talent.暗藏杀招, Talent.心惊肉跳, Talent.蛇皮走位, Talent.杂物骚扰});
				branchMap.put(Talent.后起之秀,new Talent[]{Talent.生死磨练, Talent.意志坚定, Talent.后期有为, Talent.透支身体});

				branchMap.put(Talent.强健体魄,new Talent[]{Talent.大猛攻, Talent.皮糙肉厚, Talent.坚韧肌肤, Talent.心肌强大});
				branchMap.put(Talent.机敏之姿,new Talent[]{Talent.看破敌绽, Talent.快步流星, Talent.悄然静步, Talent.地牢探查});
				branchMap.put(Talent.聪慧过人,new Talent[]{ Talent.咒术之刃,Talent.敏锐感知, Talent.洞察之眼, Talent.魔能充沛});
				branchMap.put(Talent.全能天才,new Talent[]{Talent.花招佯攻, Talent.傲慢之虚, Talent.戒备之心, Talent.专精精通});
				branchMap.put(Talent.死板愚钝,new Talent[]{Talent.嫉妒全非, Talent.杞人忧天, Talent.暴饮暴食, Talent.贪婪获取});

				// 2. 分组（保留您的分组）
				List<List<Talent>> groups = Arrays.asList(
				Arrays.asList(Talent.钻研精神,Talent.勇武之志,Talent.背水一战,Talent.点子王,Talent.后起之秀),
				Arrays.asList(Talent.强健体魄,Talent.机敏之姿,Talent.聪慧过人,Talent.全能天才,Talent.死板愚钝)
														 );

				// 3. 收集被禁止的天赋
				Set<Talent> forbidden = new HashSet<>();

				if (!Dungeon.hero()) {
					// 无英雄：禁止所有分支（内联添加）
					for (Talent[] arr : branchMap.values()) {
						Collections.addAll(forbidden, arr);
					}
				} else {
					for (List<Talent> group : groups) {
						// 找出英雄在该组中拥有的主天赋
						List<Talent> owned = new ArrayList<>();
						for (Talent main : group) {
							if (Dungeon.hero.hasTalent(main)) owned.add(main);
						}

						if (!owned.isEmpty()) {
							// 拥有主天赋 → 禁止同组其他主天赋及其分支
							for (Talent main : group) {
								if (!owned.contains(main)) {
									forbidden.add(main); // 禁止主天赋本身
									Talent[] arr = branchMap.get(main);
									if (arr != null) Collections.addAll(forbidden,arr);
								}
							}
						} else {
							// 未拥有该组任何主天赋 → 禁止该组所有主天赋的分支
							for (Talent main : group) {
								Talent[] arr = branchMap.get(main);
								if (arr != null) Collections.addAll(forbidden, arr);
							}
						}
					}
				}

				// 4. 原循环判断
				if (forbidden.contains(talent)) continue;


				buttons.add(btn);
				add(btn);
			}

		}

		private void setupStars(){
			if (!stars.isEmpty()){
				for (Image im : stars){
					im.killAndErase();
				}
				stars.clear();
			}

			int totStars = Talent.天赋解锁[tier+1] - Talent.天赋解锁[tier] + Dungeon.hero.bonusTalentPoints(tier);

			int openStars = Dungeon.hero.talentPointsAvailable(tier);
			int usedStars = Dungeon.hero.talentPointsSpent(tier);
			for (int i = 0; i < totStars; i++){
				Image im = new Speck().image(Speck.STAR);
				stars.add(im);
				add(im);
				if (i >= openStars && i < (openStars + usedStars)){
					im.tint(0.75f, 0.75f, 0.75f, 0.9f);
				} else if (i >= (openStars + usedStars)){
					im.tint(0f, 0f, 0f, 0.9f);
				}
			}

			if (random != null && openStars == 0){
				random.killAndErase();
				random.destroy();
				random = null;
			}
		}

		@Override
		protected void layout() {
			super.layout();

			int regStars = Talent.天赋解锁[tier+1] - Talent.天赋解锁[tier];
//			int regStars = Talent.天赋解锁[tier+1] - Talent.天赋解锁[tier] + Dungeon.hero.bonusTalentPoints(tier);


			float titleWidth = title.width();
			titleWidth += 2 + Math.min(stars.size(), regStars)*6;
//			titleWidth += 2 + Math.min(stars.size(), regStars)*5f;
			title.setPos(x + (width - titleWidth)/2f, y);

			float left = title.right() + 2;

			float starTop = title.top();
			if (regStars < stars.size()) starTop -= 2;

			for (Image star : stars){
				star.x = left;
				star.y = starTop;
				PixelScene.align(star);
				left += 6;
				regStars--;
				if (regStars == 0){
//				if (regStars == 7){
					starTop += 6;
					left = title.right() + 2;
				}
			}

			if (random != null){
				random.setRect(width - 16, y-2, 16, 14);
			}

			float gap = (width - buttons.size()*TalentButton.WIDTH)/(buttons.size()+1);
			left = x + gap;
			for (TalentButton btn : buttons){
				btn.setPos(left, title.bottom() + 4);//+5f/*无*/
				PixelScene.align(btn);
				left += btn.width() + gap;
			}

			height = buttons.get(0).bottom() - y;//+5f/*无*/

		}

	}
}
