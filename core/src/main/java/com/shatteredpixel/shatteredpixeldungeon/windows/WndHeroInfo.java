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

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroSubClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Talent;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.abilities.ArmorAbility;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.RatSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.WraithSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.sprites.白猫动画;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIcon;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock2;
import com.shatteredpixel.shatteredpixeldungeon.ui.TalentButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.TalentIcon;
import com.shatteredpixel.shatteredpixeldungeon.ui.TalentsPane;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.ui.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class WndHeroInfo extends WndTabbed {

	private HeroInfoTab heroInfo;
	private TalentInfoTab talentInfo;
	private SubclassInfoTab subclassInfo;
	private ArmorAbilityInfoTab abilityInfo;

	private static int WIDTH = 120;
	private static int MIN_HEIGHT = 125;
	private static int MARGIN = 2;

	public WndHeroInfo( HeroClass cl ){

		boolean 简单模式 = SPDSettings.更改玩法()[更改玩法.简单模式];

		Image tabIcon = new ItemSprite(ItemSpriteSheet.BACKPACK, null);
		

		int finalHeight = MIN_HEIGHT;

		heroInfo = new HeroInfoTab(cl);
		add(heroInfo);
		heroInfo.setSize(WIDTH, MIN_HEIGHT);
		finalHeight = (int)Math.max(finalHeight, heroInfo.height());

		add( new IconTab( tabIcon ){
			@Override
			protected void select(boolean value) {
				super.select(value);
				heroInfo.visible = heroInfo.active = value;
			}
		});

		if (!简单模式) {
			talentInfo = new TalentInfoTab(cl);
			add(talentInfo);
			talentInfo.setSize(WIDTH, MIN_HEIGHT);
			finalHeight = (int)Math.max(finalHeight, talentInfo.height());

			add( new IconTab( Icons.get(Icons.TALENT) ){
				@Override
				protected void select(boolean value) {
					super.select(value);
					talentInfo.visible = talentInfo.active = value;
				}
			});
		}

		if (!简单模式) {
			subclassInfo = new SubclassInfoTab(cl);
			add(subclassInfo);
			subclassInfo.setSize(WIDTH, MIN_HEIGHT);
			finalHeight = (int)Math.max(finalHeight, subclassInfo.height());

			add(new IconTab(new ItemSprite(ItemSpriteSheet.MASK, null)) {
				@Override
				protected void select(boolean value) {
					super.select(value);
					subclassInfo.visible = subclassInfo.active = value;
				}
			});
		}

		if (Badges.isUnlocked(Badges.Badge.BOSS_SLAIN_4) || 算法.isDebug()) {
			abilityInfo = new ArmorAbilityInfoTab(cl);
//			add(abilityInfo);
// 护甲技能
			abilityInfo.setSize(WIDTH, MIN_HEIGHT);
			finalHeight = (int)Math.max(finalHeight, abilityInfo.height());

			/*add(new IconTab(new ItemSprite(ItemSpriteSheet.CROWN, null)) {
				@Override
				protected void select(boolean value) {
					super.select(value);
					abilityInfo.visible = abilityInfo.active = value;
				}
			});*/
		}

		resize(WIDTH, finalHeight);

		layoutTabs();
		if (talentInfo != null) talentInfo.layout();

		select(0);

//		Dungeon.保存游戏();
	}

	@Override
	public void offset(int xOffset, int yOffset) {
		super.offset(xOffset, yOffset);
		if (talentInfo != null) talentInfo.layout();
	}

	private static class HeroInfoTab extends Component {

		private RenderedTextBlock title;
		private RenderedTextBlock desc;
		private RenderedTextBlock2[] info;
		private Image[] icons;

		public HeroInfoTab(HeroClass cls){
			super();
			title = PixelScene.renderTextBlock(Messages.titleCase(cls.title()), 9);
			title.hardlight(TITLE_COLOR);
			add(title);

			desc = PixelScene.renderTextBlock(cls.shortDesc(), 6);
			add(desc);

			String[] desc_entries = cls.desc().split("\n\n");

			info = new RenderedTextBlock2[desc_entries.length];

			for (int i = 0; i < desc_entries.length; i++){
				info[i] = PixelScene.renderTextBlock2(desc_entries[i], 6);
				add(info[i]);
			}

			switch (cls){
				default:
					icons = new Image[]{ new ItemSprite(ItemSpriteSheet.BACKPACK),

							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case WARRIOR:
					icons = new Image[]{ new ItemSprite(ItemSpriteSheet.BACKPACK),
							new TalentIcon(Talent.洗筋伐髓),
							new BuffIcon(BuffIndicator.HEALING, true),
							 new BuffIcon(BuffIndicator.HUNGER, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case MAGE:
					icons = new Image[]{ new ItemSprite(ItemSpriteSheet.BACKPACK),
							new ItemSprite(ItemSpriteSheet.WAND_HOLDER),
							new BuffIcon(BuffIndicator.RECHARGING, true),
							 new TalentIcon(Talent.高级魔杖),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 盗贼:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							Icons.get(Icons.上楼),
							Icons.锁门.get(),
							new BuffIcon(BuffIndicator.HASTE, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case HUNTRESS:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							Icons.GRASS.get(),
										  new BuffIcon(BuffIndicator.MIND_VISION, true),
							new ItemSprite(ItemSpriteSheet.Berry),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case DUELIST:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
										  Icons.TARGET.get(),
							  new ItemSprite(ItemSpriteSheet.巨斧),
										  Icons.TALENT.get(),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case CLERIC:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new TalentIcon(Talent.洗筋伐髓),
							new ItemSprite(ItemSpriteSheet.WAND_HOLDER),
							new BuffIcon(BuffIndicator.LIGHT, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 巫女:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							  new ItemSprite(ItemSpriteSheet.WAND_HOLDER),
							Icons.TALENT.get(),
							new BuffIcon(BuffIndicator.HEX, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 重武:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
										  new ItemSprite(ItemSpriteSheet.WEAPON_HOLDER),
							new BuffIcon(BuffIndicator.FROST, true),
							new ItemSprite(ItemSpriteSheet.ARMOR_HOLDER),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 镜魔:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
						  new BuffIcon(BuffIndicator.CORRUPT, true),
							new BuffIcon(BuffIndicator.HEALING, true),
							new BuffIcon(BuffIndicator.修理, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 道士:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new WraithSprite(),
							  new BuffIcon(BuffIndicator.HEALING, true),
										  new ItemSprite(ItemSpriteSheet.纯净粮食),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 行僧:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new BuffIcon(BuffIndicator.IMMUNITY, true),
							new BuffIcon(BuffIndicator.HASTE, true),
							new ItemSprite(ItemSpriteSheet.WEAPON_HOLDER),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 近卫:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new BuffIcon(BuffIndicator.BERSERK, true),
							new BuffIcon(BuffIndicator.ARMOR, true),
							  new BuffIcon(BuffIndicator.HEALING, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 兽灵:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new TalentIcon(Talent.蓄意轰拳),
							new BuffIcon(BuffIndicator.VULNERABLE, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 机器:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new TalentIcon(Talent.蓄意轰拳),
							new BuffIcon(BuffIndicator.IMMUNITY, true),
							new BuffIcon(BuffIndicator.FROST, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 女忍:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new BuffIcon(BuffIndicator.HASTE, true),
						  new ItemSprite(ItemSpriteSheet.MISSILE_HOLDER),
										  new BuffIcon(BuffIndicator.BLESS, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 戒老:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new TalentIcon(Talent.鹰眼远视),
										  new ItemSprite(ItemSpriteSheet.RING_HOLDER),
										  new BuffIcon(BuffIndicator.MIND_VISION, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 逐姝:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							  new BuffIcon(BuffIndicator.ARMOR, true),
							  new ItemSprite(ItemSpriteSheet.WEAPON_HOLDER),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 狼卜:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new BuffIcon(BuffIndicator.VULNERABLE, true),
									  new ItemSprite(ItemSpriteSheet.ANKH),
							new BuffIcon(BuffIndicator.HEALING, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 学士:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new ItemSprite(ItemSpriteSheet.POTION_HOLDER),
							new ItemSprite(ItemSpriteSheet.SCROLL_HOLDER),
							  new BuffIcon(BuffIndicator.HEALING, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 灵猫:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new ItemSprite(ItemSpriteSheet.ARMOR_HOLDER),
									  new 白猫动画(),
									  new RatSprite(),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 鼠弟:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new ItemSprite(ItemSpriteSheet.ARMOR_HOLDER),
							new RatSprite(),
							new ItemSprite(ItemSpriteSheet.锯齿匕首),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 凌云:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							  new BuffIcon(BuffIndicator.DUEL_EVASIVE, true),
							  new BuffIcon(BuffIndicator.THORNS, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 血鬼:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							new BuffIcon(BuffIndicator.HEALING, true),
							new BuffIcon(BuffIndicator.BLEEDING, true),
							  new BuffIcon(BuffIndicator.HEART, true),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
				case 来世:
					icons = new Image[]{  new ItemSprite(ItemSpriteSheet.BACKPACK),
							  new ItemSprite(ItemSpriteSheet.优惠卡),
										  new TalentIcon(Talent.洗筋伐髓),
							new ItemSprite(ItemSpriteSheet.SCROLL_ISAZ)};
					break;
			}
			for (Image im : icons) {
				add(im);
			}

		}

		@Override
		protected void layout() {
			super.layout();

			title.setPos((width-title.width())/2, MARGIN);
			desc.setPos(0, MARGIN*7);

			float pos = desc.bottom()+8*MARGIN;

			for (int i = 0; i < info.length; i++){
				info[i].maxWidth((int)width - 20);
				info[i].setPos(20, pos);

				icons[i].x = (20-icons[i].width())/2;
				icons[i].y = info[i].top() + (info[i].height() - icons[i].height())/2;
				PixelScene.align(icons[i]);

				pos = info[i].bottom() + 5*MARGIN;
			}

			height = Math.max(height, pos - 5*MARGIN);

		}
	}

	private static class TalentInfoTab extends Component {

		private RenderedTextBlock2 title;
		private RenderedTextBlock2 message;
		private TalentsPane talentPane;

		public TalentInfoTab( HeroClass cls ){
			super();
			title = PixelScene.renderTextBlock2(Messages.titleCase(Messages.get(WndHeroInfo.class, "talents")), 9);
			title.hardlight(TITLE_COLOR);
			add(title);

			message = PixelScene.renderTextBlock2(Messages.get(WndHeroInfo.class, "talents_msg"), 6);
			add(message);

			ArrayList<LinkedHashMap<Talent, Integer>> talents = new ArrayList<>();
			Talent.initClassTalents(cls, talents);
			talents.get(2).clear(); //we show T3 talents with subclasses

			talentPane = new TalentsPane(TalentButton.Mode.INFO, talents);
			add(talentPane);
		}

		@Override
		protected void layout() {
			super.layout();

			title.setPos((width-title.width())/2, MARGIN);
			message.maxWidth((int)width);
			message.setPos(0, title.bottom()+5*MARGIN);

			talentPane.setRect(0, message.bottom() + 3*MARGIN, width, 85);

			height = Math.max(height, talentPane.bottom());
		}
	}

	private static class SubclassInfoTab extends Component {

		private RenderedTextBlock2 title;
		private RenderedTextBlock2 message;
		private RenderedTextBlock2[] subClsDescs;
		private IconButton[] subClsInfos;

		public SubclassInfoTab( HeroClass cls ){
			super();
			title = PixelScene.renderTextBlock2(Messages.titleCase(Messages.get(WndHeroInfo.class, "subclasses")), 9);
			title.hardlight(TITLE_COLOR);
			add(title);

			message = PixelScene.renderTextBlock2(Messages.get(WndHeroInfo.class, "subclasses_msg"), 6);
			add(message);

			HeroSubClass[] subClasses = cls.subClasses();

			subClsDescs = new RenderedTextBlock2[subClasses.length];
			subClsInfos = new IconButton[subClasses.length];

			for (int i = 0; i < subClasses.length; i++){
				subClsDescs[i] = PixelScene.renderTextBlock2(subClasses[i].shortDesc(), 6);
				int finalI = i;
				subClsInfos[i] = new IconButton( Icons.get(Icons.INFO) ){
					@Override
					protected void onClick() {
						Game.scene().addToFront(new WndInfoSubclass(cls, subClasses[finalI]));
					}
				};
				add(subClsDescs[i]);
				add(subClsInfos[i]);
			}

		}

		@Override
		protected void layout() {
			super.layout();

			title.setPos((width-title.width())/2, MARGIN);
			message.maxWidth((int)width);
			message.setPos(0, title.bottom()+5*MARGIN);

			float pos = message.bottom()+5*MARGIN;

			for (int i = 0; i < subClsDescs.length; i++){
				subClsDescs[i].maxWidth((int)width - 20);
				subClsDescs[i].setPos(0, pos);

				subClsInfos[i].setRect(width-20, subClsDescs[i].top() + (subClsDescs[i].height()-20)/2, 20, 20);

				pos = subClsDescs[i].bottom() + 5*MARGIN;
			}

			height = Math.max(height, pos - 5*MARGIN);

		}
	}

	private static class ArmorAbilityInfoTab extends Component {

		private RenderedTextBlock2 title;
		private RenderedTextBlock2 message;
		private RenderedTextBlock2[] abilityDescs;
		private IconButton[] abilityInfos;

		public ArmorAbilityInfoTab(HeroClass cls){
			super();
			title = PixelScene.renderTextBlock2(Messages.titleCase(Messages.get(WndHeroInfo.class, "abilities")), 9);
			title.hardlight(TITLE_COLOR);
			add(title);

			message = PixelScene.renderTextBlock2(Messages.get(WndHeroInfo.class, "abilities_msg"), 6);
			add(message);

			ArmorAbility[] abilities = cls.armorAbilities();

			abilityDescs = new RenderedTextBlock2[abilities.length];
			abilityInfos = new IconButton[abilities.length];

			for (int i = 0; i < abilities.length; i++){
				abilityDescs[i] = PixelScene.renderTextBlock2(abilities[i].shortDesc(), 6);
				int finalI = i;
				abilityInfos[i] = new IconButton( Icons.get(Icons.INFO) ){
					@Override
					protected void onClick() {
						Game.scene().addToFront(new WndInfoArmorAbility(cls, abilities[finalI]));
					}
				};
				add(abilityDescs[i]);
				add(abilityInfos[i]);
			}

		}

		@Override
		protected void layout() {
			super.layout();

			title.setPos((width-title.width())/2, MARGIN);
			message.maxWidth((int)width);
			message.setPos(0, title.bottom()+5*MARGIN);

			float pos = message.bottom()+5*MARGIN;

			for (int i = 0; i < abilityDescs.length; i++){
				abilityDescs[i].maxWidth((int)width - 20);
				abilityDescs[i].setPos(0, pos);

				abilityInfos[i].setRect(width-20, abilityDescs[i].top() + (abilityDescs[i].height()-20)/2, 20, 20);

				pos = abilityDescs[i].bottom() + 5*MARGIN;
			}

			height = Math.max(height, pos - 5*MARGIN);

		}
	}

}
