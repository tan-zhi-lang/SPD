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

package com.shatteredpixel.shatteredpixeldungeon.scenes;

import static com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero.tier;
import static com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite.avatar;
import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Challenges;
import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.GamesInProgress;
import com.shatteredpixel.shatteredpixeldungeon.Rankings;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.journal.Journal;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.ui.ActionIndicator;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.ExitButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.OptionSlider;
import com.shatteredpixel.shatteredpixeldungeon.ui.RedButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.StyledButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.utils.DungeonSeed;
import com.shatteredpixel.shatteredpixeldungeon.windows.IconTitle;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndChallenges;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndHeroInfo;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndKeyBindings;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndMessage;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTextInput;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndTitledMessage;
import com.shatteredpixel.shatteredpixeldungeon.windows.Wnd更改玩法;
import com.shatteredpixel.shatteredpixeldungeon.windows.Wnd简易轻松;
import com.shatteredpixel.shatteredpixeldungeon.windows.Wnd系统挂来;
import com.shatteredpixel.shatteredpixeldungeon.windows.Wnd高玩禁止;
import com.shatteredpixel.shatteredpixeldungeon.高玩禁止;
import com.shatteredpixel.shatteredpixeldungeon.简易轻松;
import com.shatteredpixel.shatteredpixeldungeon.系统挂来;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.gltextures.TextureCache;
import com.watabou.input.PointerEvent;
import com.watabou.noosa.Camera;
import com.watabou.noosa.ColorBlock;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.NinePatch;
import com.watabou.noosa.PointerArea;
import com.watabou.noosa.SkinnedBlock;
import com.watabou.noosa.tweeners.Tweener;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.GameMath;
import com.watabou.utils.PlatformSupport;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class HeroSelectScene extends PixelScene {

	private static boolean heroWasRandomized = true;
	private static boolean chalWasRandomized = false;
	private static boolean 随机高玩禁止开关= false;
	private static boolean 随机简易轻松开关= false;
	private static boolean 随机系统挂来开关= false;
	private static boolean 随机更改玩法开关= false;
    private Image background;
    private Image fadeLeft, fadeRight;
    private IconButton btnFade; //only on landscape
    //fading UI elements
    private RenderedTextBlock title;
    private ArrayList<StyledButton> heroBtns = new ArrayList<>();
    private RenderedTextBlock heroName; //only on landscape
    private RenderedTextBlock heroDesc; //only on landscape
    private StyledButton startBtn;
    private IconButton infoButton;
    private IconButton 改动按钮;
    private IconButton 排行榜;
    private IconButton btnOptions;
    private GameOptions optionsPane;
    private IconButton btnExit;
    private float uiAlpha;

    @Override
    public void create() {
        super.create();

        Dungeon.hero = null;

        Badges.loadGlobal();
        Journal.loadGlobal();

        background = new Image(TextureCache.createSolid(0xFF2d2f31), 0, 0, 800, 450) {
            @Override
            public void update() {
                if (GamesInProgress.selectedClass != null) {
                    if (rm > 1f) {
                        rm -= Game.elapsed;
                        gm = bm = rm;
                    } else {
                        rm = gm = bm = 1;
                    }
                }
            }
        };
        background.scale.set(Camera.main.height / background.height);

        background.x = (Camera.main.width - background.width()) / 2f;
        background.y = (Camera.main.height - background.height()) / 2f;
        PixelScene.align(background);
        add(background);

        fadeLeft = new Image(TextureCache.createGradient(0xFF000000, 0xFF000000, 0x00000000));
        fadeLeft.x = background.x - 2;
        fadeLeft.scale.set(3, background.height());
        add(fadeLeft);

        fadeRight = new Image(fadeLeft);
        fadeRight.x = background.x + background.width() + 2;
        fadeRight.y = background.y + background.height();
        fadeRight.angle = 180;
        add(fadeRight);

        title = PixelScene.renderTextBlock(Messages.get(this, "title"), 12);
        title.hardlight(Window.TITLE_COLOR);
        PixelScene.align(title);
        add(title);

        startBtn = new StyledButton(Chrome.Type.GREY_BUTTON_TR, "") {
            @Override
            protected void onClick() {
                super.onClick();

                if (GamesInProgress.selectedClass == null) return;

                Dungeon.hero = null;
                Dungeon.daily = Dungeon.dailyReplay = false;
                Dungeon.initSeed();
                ActionIndicator.clearAction();
                InterlevelScene.mode = InterlevelScene.Mode.DESCEND;

                Game.switchScene(InterlevelScene.class);
            }
        };
        startBtn.icon(Icons.get(Icons.下楼));
        startBtn.setSize(80, 21);
        startBtn.textColor(Window.TITLE_COLOR);
        add(startBtn);
        startBtn.visible = startBtn.active = false;

        infoButton = new IconButton(Icons.get(Icons.INFO)) {
            @Override
            protected void onClick() {
                super.onClick();
                HeroClass cls = GamesInProgress.selectedClass;
                if (cls != null) {
                    Window w = new WndHeroInfo(GamesInProgress.selectedClass);
                    if (横屏()) {
                        w.offset(Camera.main.width / 6, 0);
                    }
                    ShatteredPixelDungeon.scene().addToFront(w);
                }
            }

            @Override
            protected String hoverText() {
                return Messages.titleCase(Messages.get(WndKeyBindings.class, "hero_info"));
            }
        };
        infoButton.visible = infoButton.active = false;
        infoButton.setSize(20, 21);
        add(infoButton);

        改动按钮 = new IconButton(Icons.get(Icons.CHANGES)) {
            @Override
            protected void onClick() {
                ShatteredPixelDungeon.switchNoFade(ChangesScene.class);
            }

            @Override
            protected String hoverText() {
                return Messages.titleCase(Messages.get(TitleScene.class, "changes"));
            }
        };
        改动按钮.setSize(20, 21);
        add(改动按钮);

        排行榜 = new IconButton(new ItemSprite(ItemSpriteSheet.REMAINS)) {
            @Override
            protected void onClick() {
                ShatteredPixelDungeon.switchNoFade(RankingsScene.class);
            }

            @Override
            protected String hoverText() {
                return Messages.titleCase(Messages.get(TitleScene.class, "rankings"));
            }
        };
        排行榜.setSize(20, 21);
        add(排行榜);
        int x=0;
        for (HeroClass cl : HeroClass.values()) {
            //隐藏英雄
            ++x;
//            if(x==6)continue;
//            if(x==7)continue;
//            if(x==10)continue;
//            if(x==15)continue;
            if(x>24)break;
            HeroBtn button = new HeroBtn(cl);
            add(button);
            heroBtns.add(button);
        }

        optionsPane = new GameOptions();
        optionsPane.visible = optionsPane.active = false;
        optionsPane.layout();
        add(optionsPane);

        btnOptions = new IconButton(Icons.get(Icons.PREFS)) {
            @Override
            protected void onClick() {
                super.onClick();
                optionsPane.visible = !optionsPane.visible;
                optionsPane.active = !optionsPane.active;
            }

            @Override
            protected void onPointerDown() {
                super.onPointerDown();
            }

            @Override
            protected void onPointerUp() {
                updateOptionsColor();
            }

            @Override
            protected String hoverText() {
                return Messages.get(HeroSelectScene.class, "options");
            }
        };
        updateOptionsColor();
        btnOptions.visible = false;

        if (!SPDSettings.intro()) {
            add(btnOptions);
        }

        if (false) {
            java.util.Arrays.fill(Dungeon.挑战表, false);
            SPDSettings.challenges(new boolean[Challenges.MAX_CHALS+1]);
            SPDSettings.customSeed("");
        }

        if (横屏()) {//没优化横屏选英雄
            float leftArea = Math.max(100, Camera.main.width / 3f);
            float uiHeight = Math.min(Camera.main.height - 20, 300);
            float uiSpacing = (uiHeight - 120) / 2f;

            background.x += leftArea / 6f;

            float fadeLeftScale = 47 * (leftArea - background.x) / leftArea;
            fadeLeft.scale = new PointF(3 + Math.max(0, fadeLeftScale), background.height());

            title.setPos((leftArea - title.width()) / 2f+24+2, (Camera.main.height - uiHeight) / 2f);
            align(title);

            int btnHeight = HeroBtn.HEIGHTL;

            int cols = (int) Math.ceil(4 / 2f);
            //1
            int btnWidth = HeroBtn.MIN_WIDTHL + 15;
            float curX = (leftArea - btnWidth * cols + (cols - 1)) / 2f;
            float curY = title.bottom() -btnHeight*2+uiSpacing;
            //2
            int btnWidth2 = HeroBtn.MIN_WIDTHL + 15;
            float curX2 = (leftArea - btnWidth2 * cols + (cols - 1)) / 2f;
            float curY2 = title.bottom() -btnHeight*2 + uiSpacing+btnHeight*(2-1);
            //3
            int btnWidth3 = HeroBtn.MIN_WIDTHL + 15;
            float curX3 = (leftArea - btnWidth * cols + (cols - 1)) / 2f;
            float curY3 = title.bottom() -btnHeight*2 + uiSpacing+btnHeight*(3-1);
            //4
            int btnWidth4 = HeroBtn.MIN_WIDTHL + 15;
            float curX4 = (leftArea - btnWidth * cols + (cols - 1)) / 2f;
            float curY4 = title.bottom() -btnHeight*2 + uiSpacing+btnHeight*(4-1);
            //5
            int btnWidth5 = HeroBtn.MIN_WIDTHL + 15;
            float curX5 = (leftArea - btnWidth * cols + (cols - 1)) / 2f;
            float curY5 = title.bottom() -btnHeight*2 + uiSpacing+btnHeight*(5-1);
            //6
            int btnWidth6 = HeroBtn.MIN_WIDTHL + 15;
            float curX6 = (leftArea - btnWidth * cols + (cols - 1)) / 2f;
            float curY6 = title.bottom() -btnHeight*2 + uiSpacing+btnHeight*(6-1);

            int count = 0;
            for (StyledButton button : heroBtns) {
                count++;
                if (count > 20) {

                    button.setRect(curX6, curY6, btnWidth6, btnHeight);
                    align(button);
                    curX6 += btnWidth6 + 1;
                }else if (count > 16) {

                    button.setRect(curX5, curY5, btnWidth5, btnHeight);
                    align(button);
                    curX5 += btnWidth5 + 1;
                }else if (count > 12) {

                    button.setRect(curX4, curY4, btnWidth4, btnHeight);
                    align(button);
                    curX4 += btnWidth4 + 1;
                }else if (count > 8) {

                    button.setRect(curX3, curY3, btnWidth3, btnHeight);
                    align(button);
                    curX3 += btnWidth3 + 1;
                } else if (count > 4) {

                    button.setRect(curX2, curY2, btnWidth2, btnHeight);
                    align(button);
                    curX2 += btnWidth2 + 1;
                } else {
                    button.setRect(curX, curY, btnWidth, btnHeight);
                    align(button);
                    curX += btnWidth + 1;
                }
            }

            heroName = renderTextBlock(9);
            heroName.setPos(0, heroBtns.get(heroBtns.size() - 1).bottom() + 5);
            add(heroName);

            if (uiHeight >= 160) {
                heroDesc = renderTextBlock(6);
            } else {
                heroDesc = renderTextBlock(5);
            }
            heroDesc.align(RenderedTextBlock.CENTER_ALIGN);
            heroDesc.setPos(0, heroName.bottom() + 5);
            add(heroDesc);

            startBtn.text(Messages.titleCase(Messages.get(this, "start")));
            startBtn.setSize(startBtn.reqWidth() + 8, 21);
            startBtn.setPos((leftArea - startBtn.width()) / 2f+100, title.top() + uiHeight - startBtn.height());
            align(startBtn);

            btnFade = new IconButton(Icons.CHEVRON.get()) {
                @Override
                protected void onClick() {
                    enable(false);
                    parent.add(new Tweener(parent, 0.5f) {
                        @Override
                        protected void updateValues(float progress) {
                            uiAlpha = 1 - progress;
                            updateFade();
                        }
                    });
                }
            };
            btnFade.icon().originToCenter();
            btnFade.icon().angle = 270f;
            btnFade.visible = btnFade.active = false;
            btnFade.setRect(startBtn.left() - 20, startBtn.top(), 20, 21);
            align(btnFade);
            add(btnFade);

            btnOptions.setRect(startBtn.right(), startBtn.top(), 20, 21);
            改动按钮.setRect(btnOptions.right(), startBtn.top(), 20, 21);
            排行榜.setRect(改动按钮.right(), startBtn.top(), 20, 21);

            optionsPane.setPos(btnOptions.right(), btnOptions.top() - optionsPane.height() - 2);
            align(optionsPane);

            btnExit = new ExitButton();
            btnExit.setPos(Camera.main.width - btnExit.width(), 0);
            add(btnExit);
            btnExit.visible = btnExit.active = !SPDSettings.intro();
        } else {//竖屏
            background.visible = false;

            //1
            int btnWidth = HeroBtn.MIN_WIDTH;
            float curX = (Camera.main.width - btnWidth * 4) / 2f;
            if (curX > 0) {
                btnWidth += Math.min(curX / (4 / 2f), 15);
                curX = (Camera.main.width - btnWidth * 4) / 2f;
            }
            float curY = Camera.main.height - HeroBtn.HEIGHT + 3;

            //2
            int btnWidth2 = HeroBtn.MIN_WIDTH;
            float curX2 = (Camera.main.width - btnWidth2 * 4) / 2f;
            if (curX2 > 0) {
                btnWidth2 += Math.min(curX2 / (4 / 2f), 15);
                curX2 = (Camera.main.width - btnWidth2 * 4) / 2f;
            }
            float curY2 = 0;

            //3
            int btnWidth3 = HeroBtn.MIN_WIDTH;
            float curX3 = (Camera.main.width - btnWidth3 * 4) / 2f;
            if (curX3 > 0) {
                btnWidth3 += Math.min(curX3 / (4 / 2f), 15);
                curX3 = (Camera.main.width - btnWidth3 * 4) / 2f;
            }
            float curY3 = HeroBtn.HEIGHT;

            //4
            int btnWidth4 = HeroBtn.MIN_WIDTH;
            float curX4 = (Camera.main.width - btnWidth4 * 4) / 2f;
            if (curX4 > 0) {
                btnWidth4 += Math.min(curX4 / (4 / 2f), 15);
                curX4 = (Camera.main.width - btnWidth4 * 4) / 2f;
            }
            float curY4 = HeroBtn.HEIGHT * 2;

            //5
            int btnWidth5 = HeroBtn.MIN_WIDTH;
            float curX5 = (Camera.main.width - btnWidth5 * 4) / 2f;
            if (curX5 > 0) {
                btnWidth5 += Math.min(curX5 / (4 / 2f), 15);
                curX5 = (Camera.main.width - btnWidth5 * 4) / 2f;
            }
            float curY5 = HeroBtn.HEIGHT * 3;

            //6
            int btnWidth6 = HeroBtn.MIN_WIDTH;
            float curX6 = (Camera.main.width - btnWidth6 * 4) / 2f;
            if (curX6 > 0) {
                btnWidth6 += Math.min(curX6 / (4 / 2f), 15);
                curX6 = (Camera.main.width - btnWidth6 * 4) / 2f;
            }
            float curY6 = HeroBtn.HEIGHT * 4;

            int count = 0;
            for (StyledButton button : heroBtns) {
                count++;
                if (count > 20) {
                    button.setRect(curX6, curY6, btnWidth6, HeroBtn.HEIGHT);
                    curX6 += btnWidth6;
                }else if (count > 16) {
                    button.setRect(curX5, curY5, btnWidth5, HeroBtn.HEIGHT);
                    curX5 += btnWidth5;
                } else if (count > 12) {
                    button.setRect(curX4, curY4, btnWidth4, HeroBtn.HEIGHT);
                    curX4 += btnWidth4;
                } else if (count > 8) {
                    button.setRect(curX3, curY3, btnWidth3, HeroBtn.HEIGHT);
                    curX3 += btnWidth3;
                } else if (count > 4) {
                    button.setRect(curX2, curY2, btnWidth2, HeroBtn.HEIGHT);
                    curX2 += btnWidth2;
                } else {
                    button.setRect(curX, curY, btnWidth, HeroBtn.HEIGHT);
                    curX += btnWidth;
                }
            }

            title.setPos((Camera.main.width - title.width()) / 2f, (Camera.main.height - HeroBtn.HEIGHT - title.height() - 4));

            btnOptions.setRect(heroBtns.get(0).left() + 16, Camera.main.height - HeroBtn.HEIGHT - 16, 20, 21);
            改动按钮.setRect((Camera.main.width - 1.5f * title.width()) / 2f-1.5f, btnOptions.top()-3, 20, 21);

            排行榜.setRect((Camera.main.width - title.width()) / 2f+排行榜.width()*1.5f, (Camera.main.height - HeroBtn.HEIGHT - title.height() -改动按钮.height()*1.5f), 20, 21);

            optionsPane.setPos(heroBtns.get(0).left(), 0);

            btnExit = new ExitButton();
            btnExit.setRect(heroBtns.get(0).left() + 16*7+3.5f, Camera.main.height - HeroBtn.HEIGHT - 14.5f, 20, 16);
            add(btnExit);
//            btnExit.visible = btnExit.active = !SPDSettings.intro();
        }


//		IconButton 进入游戏 = new IconButton(Icons.get(Icons.JOURNAL)){
//			@Override
//			protected void onClick() {
//				super.onClick();
//
//			}
//		};
//		进入游戏.setRect(进入游戏.right(), 16, 16, 16);
//		add(进入游戏);

        PointerArea fadeResetter = new PointerArea(0, 0, Camera.main.width, Camera.main.height) {
            @Override
            public boolean onSignal(PointerEvent event) {
                if (event != null && event.type == PointerEvent.Type.UP) {
                    if (uiAlpha == 0 && 横屏()) {
                        parent.add(new Tweener(parent, 0.5f) {
                            @Override
                            protected void updateValues(float progress) {
                                uiAlpha = progress;
                                updateFade();
                            }

                            @Override
                            protected void onComplete() {
                                resetFade();
                            }
                        });
                    } else {
                        resetFade();
                    }
                }
                return false;
            }
        };
        add(fadeResetter);
        resetFade();

        if (GamesInProgress.selectedClass != null) {
            setSelectedHero(GamesInProgress.selectedClass);
        }

        if (Badges.isUnlocked(Badges.Badge.VICTORY) && !SPDSettings.victoryNagged()) {
            SPDSettings.victoryNagged(true);
//			add(new WndVictoryCongrats());
        }

        fadeIn();

    }

    private void updateOptionsColor() {
        if (!SPDSettings.customSeed().isEmpty()) {
            btnOptions.icon().hardlight(1f, 1.5f, 0.67f);
        } else if (系统挂来.使用(SPDSettings.系统挂来())>0||
                   Challenges.activeChallenges(SPDSettings.challenges())>0||
                   高玩禁止.使用(SPDSettings.高玩禁止())>0||
                   更改玩法.使用(SPDSettings.更改玩法())>0) {
            btnOptions.icon().hardlight(2f, 1.33f, 0.5f);
        } else {
            btnOptions.icon().resetColor();
        }
    }

    private void setSelectedHero(HeroClass cl) {
        GamesInProgress.selectedClass = cl;

        try {
            //loading these big jpgs fails sometimes, so we have a catch for it
            background.texture(cl.splashArt());
        } catch (Exception e) {
            Game.reportException(e);
            background.texture(TextureCache.createSolid(0xFF2d2f31));
            background.frame(0, 0, 800, 450);
        }
        background.visible = true;
        background.hardlight(1.5f, 1.5f, 1.5f);

        float leftPortion = Math.max(100, Camera.main.width / 3f);

        if (横屏()) {//没优化横屏选英雄

            heroName.text(Messages.titleCase(cl.title()));
            heroName.hardlight(Window.TITLE_COLOR);
            heroName.setPos((leftPortion - heroName.width() - 20) / 2f+25, heroName.top());
            align(heroName);

            heroDesc.text(cl.shortDesc());
            heroDesc.maxWidth(80);
            heroDesc.setPos((leftPortion - heroDesc.width()) / 2f+25, heroName.bottom() + 5);
            align(heroDesc);


            btnFade.visible = btnFade.active = true;

            startBtn.visible = startBtn.active = true;

            infoButton.visible = infoButton.active = true;
            infoButton.setPos(heroName.right(), heroName.top() + (heroName.height() - infoButton.height()) / 2f);
            align(infoButton);

            btnOptions.visible = btnOptions.active = !SPDSettings.intro();

        } else {
            title.visible = false;

            startBtn.visible = startBtn.active = true;
            startBtn.text(Messages.titleCase(cl.title()));
            startBtn.setSize(startBtn.reqWidth() + 8, 21);

            startBtn.setPos((Camera.main.width - startBtn.width()) / 2f, (Camera.main.height - HeroBtn.HEIGHT + 2 - startBtn.height()));
            PixelScene.align(startBtn);

            infoButton.visible = infoButton.active = true;
            infoButton.setPos(startBtn.right()+1, startBtn.top()-1);

            btnOptions.visible = btnOptions.active = !SPDSettings.intro();
            btnOptions.setPos(startBtn.left() - btnOptions.width(), startBtn.top());

            optionsPane.setPos(heroBtns.get(0).left(), startBtn.top() - optionsPane.height() - 2);
            align(optionsPane);
        }

        updateOptionsColor();
    }

    @Override
    public void update() {
        super.update();
        if (SPDSettings.intro() && Rankings.INSTANCE.totalNumber > 0) {
            SPDSettings.intro(false);
        }
//        btnExit.visible = btnExit.active = !SPDSettings.intro();
        //do not fade when a window is open
        for (Object v : members) {
            if (v instanceof Window) resetFade();
        }
        if (!PixelScene.横屏() && GamesInProgress.selectedClass != null) {
            if (uiAlpha > 0f) {
                uiAlpha -= Game.elapsed / 4f;
            }
            updateFade();
        }
    }

    private void updateFade() {
        float alpha = GameMath.gate(0f,uiAlpha,1f);
        title.alpha(alpha);
        for (StyledButton b : heroBtns) {
            b.enable(alpha != 0);
            b.alpha(alpha);
        }
        if (heroName != null) {
            heroName.alpha(alpha);
            heroDesc.alpha(alpha);
            btnFade.enable(alpha != 0);
            btnFade.icon().alpha(alpha);
        }
        startBtn.enable(alpha != 0);
        startBtn.alpha(alpha);
//        btnExit.enable(btnExit.visible && alpha != 0);
//        btnExit.icon().alpha(alpha);
        optionsPane.active = optionsPane.visible && alpha != 0;
        optionsPane.alpha(alpha);
        btnOptions.enable(alpha != 0);
        btnOptions.icon().alpha(alpha);
        infoButton.enable(alpha != 0);
        infoButton.icon().alpha(alpha);

        fadeLeft.x = background.x - 5;
        fadeRight.x = background.x + background.width() + 5;

        fadeLeft.visible = background.x > 0 || (alpha > 0 && 横屏());
        fadeRight.visible = background.x + background.width() < Camera.main.width;
    }

    private void resetFade() {
        //starts fading after 4 seconds, fades over 4 seconds.
        uiAlpha = 2f;
        updateFade();
    }

    @Override
    protected void onBackPressed() {
        if (btnExit.active) {
            ShatteredPixelDungeon.switchScene(StartScene.class);
        } else {
            super.onBackPressed();
        }
    }

    private class HeroBtn extends StyledButton {

        private static final int MIN_WIDTHL = 10;
        private static final int MIN_WIDTH = 20;
        private static final int HEIGHTL = 24;
        private static final int HEIGHT = 24;
        private HeroClass cl;

        HeroBtn(HeroClass cl) {
            super(Chrome.Type.GREY_BUTTON_TR, "");

            this.cl = cl;

            icon(new Image(avatar(cl, tier(cl))));//0, 90, 12, 15

        }

        @Override
        public void update() {
            super.update();
            if (cl != GamesInProgress.selectedClass) {
                if (!cl.isUnlocked()) {
                    icon.brightness(0.1f);
                } else {
                    icon.brightness(0.6f);
                }
            } else {
                icon.brightness(1f);
            }
        }

        @Override
        protected void onClick() {
            super.onClick();

            if (!cl.isUnlocked()) {
                ShatteredPixelDungeon.scene().addToFront(new WndMessage(cl.unlockMsg()));
            } else if (GamesInProgress.selectedClass == cl) {
                Window w = new WndHeroInfo(cl);
                if (横屏()) {
                    w.offset(Camera.main.width / 6, 0);
                }
                ShatteredPixelDungeon.scene().addToFront(w);
            } else {
                setSelectedHero(cl);
            }
        }
    }

    private class GameOptions extends Component {

        private NinePatch bg;
        private ArrayList<StyledButton> buttons;
        private ArrayList<ColorBlock> spacers;

        @Override
        protected void createChildren() {

            bg = Chrome.get(Chrome.Type.GREY_BUTTON_TR);
            add(bg);

            buttons = new ArrayList<>();
            spacers = new ArrayList<>();

            StyledButton seedButton = new StyledButton(Chrome.Type.BLANK, Messages.get(HeroSelectScene.class, "custom_seed"), 6) {
                @Override
                protected void onClick() {
//					if (true){
//						ShatteredPixelDungeon.scene().addToFront( new WndTitledMessage(
//								Icons.get(Icons.SEED),
//								Messages.get(HeroSelectScene.class, "custom_seed"),
//								Messages.get(HeroSelectScene.class, "custom_seed_nowin"))
//						);
//						return;
//					}

                    String existingSeedtext = SPDSettings.customSeed();
                    ShatteredPixelDungeon.scene().addToFront(new WndTextInput(Messages.get(HeroSelectScene.class, "custom_seed_title"),
                            Messages.get(HeroSelectScene.class, "custom_seed_desc"),
                            existingSeedtext,
                            20,
                            false,
                            Messages.get(HeroSelectScene.class, "custom_seed_set"),
                            Messages.get(HeroSelectScene.class, "custom_seed_clear")) {
                        @Override
                        public void onSelect(boolean positive, String text) {
                            text = DungeonSeed.formatText(text);
                            long seed = DungeonSeed.convertFromText(text);

                            if (positive && seed != -1) {

                                for (GamesInProgress.Info info : GamesInProgress.checkAll()) {
                                    if (info.customSeed.isEmpty() && info.seed == seed) {
                                        SPDSettings.customSeed("");
                                        icon.resetColor();
                                        ShatteredPixelDungeon.scene().addToFront(new WndMessage(Messages.get(HeroSelectScene.class, "custom_seed_duplicate")));
                                        return;
                                    }
                                }

                                SPDSettings.customSeed(text);
                                icon.hardlight(1f, 1.5f, 0.67f);
                            } else {
                                SPDSettings.customSeed("");
                                icon.resetColor();
                            }
                            updateOptionsColor();
                        }
                    });
                }
            };
            seedButton.leftJustify = true;
            seedButton.icon(Icons.get(Icons.SEED));
            if (!SPDSettings.customSeed().isEmpty()) seedButton.icon().hardlight(1f, 1.5f, 0.67f);

            buttons.add(seedButton);
            add(seedButton);

            StyledButton dailyButton = new StyledButton(Chrome.Type.BLANK, Messages.get(HeroSelectScene.class, "daily"), 6) {

                private static final long SECOND = 1000;
                private static final long MINUTE = 60 * SECOND;
                private static final long HOUR = 60 * MINUTE;
                private static final long DAY = 24 * HOUR;
                private final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss", Locale.ROOT);
                private long timeToUpdate = 0;

                {
                    dateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                }

                @Override
                protected void onClick() {
                    super.onClick();

                    if (false) {
                        ShatteredPixelDungeon.scene().addToFront(new WndTitledMessage(
                                Icons.get(Icons.CALENDAR),
                                Messages.get(HeroSelectScene.class, "daily"),
                                Messages.get(HeroSelectScene.class, "daily_nowin"))
                        );
                        return;
                    }

                    long diff = (SPDSettings.lastDaily() + DAY) - Game.realTime;
                    if (diff > 24 * HOUR) {
                        ShatteredPixelDungeon.scene().addToFront(new WndMessage(Messages.get(HeroSelectScene.class, "daily_unavailable_long", (diff / DAY) + 1)));
                        return;
                    }

                    for (GamesInProgress.Info game : GamesInProgress.checkAll()) {
                        if (game.daily) {
                            ShatteredPixelDungeon.scene().addToFront(new WndMessage(Messages.get(HeroSelectScene.class, "daily_existing")));
                            return;
                        }
                    }

                    Image icon = Icons.get(Icons.CALENDAR);
                    if (diff <= 0) icon.hardlight(0.5f, 1f, 2f);
                    else icon.hardlight(1f, 0.5f, 2f);
                    ShatteredPixelDungeon.scene().addToFront(new WndOptions(
                            icon,
                            Messages.get(HeroSelectScene.class, "daily"),
                            diff > 0 ?
                                    Messages.get(HeroSelectScene.class, "daily_repeat") :
                                    Messages.get(HeroSelectScene.class, "daily_desc"),
                            Messages.get(HeroSelectScene.class, "daily_yes"),
                            Messages.get(HeroSelectScene.class, "daily_no")) {
                        @Override
                        protected void onSelect(int index) {
                            if (index == 0) {
                                if (diff <= 0) {
                                    long time = Game.realTime - (Game.realTime % DAY);
                                    //earliest possible daily for v4.0 is Apr 01 2026
                                    //which is 20,544 days after Jan 1 1970
                                    time = Math.max(time, 20_544 * DAY);

                                    SPDSettings.lastDaily(time);
                                    Dungeon.dailyReplay = false;
                                } else {
                                    Dungeon.dailyReplay = true;
                                }

                                Dungeon.hero = null;
                                Dungeon.daily = true;
                                Dungeon.initSeed();
                                ActionIndicator.clearAction();
                                InterlevelScene.mode = InterlevelScene.Mode.DESCEND;

                                Game.switchScene(InterlevelScene.class);
                            }
                        }
                    });
                }

                @Override
                public void update() {
                    super.update();

                    if (Game.realTime > timeToUpdate && visible) {
                        long diff = (SPDSettings.lastDaily() + DAY) - Game.realTime;

                        if (diff > 0) {
                            if (diff > 30 * HOUR) {
                                text("30:00:00+");
                            } else {
                                text(dateFormat.format(new Date(diff)));
                            }
                            timeToUpdate = Game.realTime + SECOND;
                        } else {
                            text(Messages.get(HeroSelectScene.class, "daily"));
                            timeToUpdate = Long.MAX_VALUE;
                        }
                    }

                }
            };
            dailyButton.leftJustify = true;
            dailyButton.icon(Icons.get(Icons.CALENDAR));
            add(dailyButton);
            buttons.add(dailyButton);

            StyledButton 改玩法= new StyledButton(Chrome.Type.BLANK,Messages.get(Wnd更改玩法.class,"title"),6) {
                @Override
                protected void onClick() {
                    if (false) {
                        ShatteredPixelDungeon.scene().addToFront(new WndTitledMessage(
                                Icons.get(Icons.更改玩法关),
                                Messages.get(Wnd更改玩法.class,"title"),
                                Messages.get(HeroSelectScene.class, "更改玩法_nowin")
                        ));
                        return;
                    }

                    ShatteredPixelDungeon.scene().addToFront(new Wnd更改玩法(SPDSettings.更改玩法(),true) {
                        public void onBackPressed() {
                            super.onBackPressed();
                            icon(Icons.get(更改玩法.使用(SPDSettings.更改玩法())>0 ? Icons.更改玩法开: Icons.更改玩法关));
                            updateOptionsColor();
                        }
                    });
                }
            };
            改玩法.leftJustify = true;
            改玩法.icon(Icons.get(更改玩法.使用(SPDSettings.更改玩法())>0 ? Icons.更改玩法开: Icons.更改玩法关));
            buttons.add(改玩法);
            add(改玩法);

            StyledButton 更简单= new StyledButton(Chrome.Type.BLANK,"更简单",6) {
                @Override
                protected void onClick() {
                    ShatteredPixelDungeon.scene().addToFront(new Wnd简单有趣());

                }
                @Override
                public void update(){
                    icon((
                            简易轻松.使用(SPDSettings.简易轻松())>0||
                                    系统挂来.使用(SPDSettings.系统挂来())>0
                         )?Icons.真好的.get():Icons.好的.get());
                    super.update();
                }
            };
            更简单.leftJustify = true;
            更简单.icon((
                                    简易轻松.使用(SPDSettings.简易轻松())>0||
                                    系统挂来.使用(SPDSettings.系统挂来())>0
                            )?Icons.真好的.get():Icons.好的.get());
            buttons.add(更简单);
            add(更简单);

            StyledButton 更困难= new StyledButton(Chrome.Type.BLANK,"更困难",6) {
                @Override
                protected void onClick() {
                    ShatteredPixelDungeon.scene().addToFront(new Wnd困难复杂());
                }

                @Override
                public void update(){
                    icon((
                                 Challenges.activeChallenges(SPDSettings.challenges())>0||
                                 高玩禁止.使用(SPDSettings.高玩禁止())>0
                         )?Icons.真坏的.get():Icons.坏的.get());
                    super.update();
                }
            };
            更困难.leftJustify = true;
            更困难.icon((
                                    Challenges.activeChallenges(SPDSettings.challenges())>0||
                                    高玩禁止.使用(SPDSettings.高玩禁止())>0
                            )?Icons.真坏的.get():Icons.坏的.get());
            buttons.add(更困难);
            add(更困难);


            StyledButton 英雄设置= new StyledButton(Chrome.Type.BLANK,"英雄设置",6) {
                @Override
                protected void onClick() {
                    ShatteredPixelDungeon.scene().addToFront(new Wnd英雄设置());
                }
            };
            英雄设置.leftJustify = true;
            英雄设置.icon(Icons.TALENT.get());
            buttons.add(英雄设置);
            add(英雄设置);

            StyledButton 怪物设置= new StyledButton(Chrome.Type.BLANK,"怪物设置",6) {
                @Override
                protected void onClick() {
                    ShatteredPixelDungeon.scene().addToFront(new Wnd怪物设置());
                }
            };
            怪物设置.leftJustify = true;
            怪物设置.icon(Icons.SKULL.get());
            buttons.add(怪物设置);
            add(怪物设置);

            StyledButton 地牢设置= new StyledButton(Chrome.Type.BLANK,"地牢设置",6) {
                @Override
                protected void onClick() {
                    ShatteredPixelDungeon.scene().addToFront(new Wnd地牢设置());
                }
            };
            地牢设置.leftJustify = true;
            地牢设置.icon(Icons.锁门.get());
            buttons.add(地牢设置);
            add(地牢设置);

            StyledButton randomButton = new StyledButton(Chrome.Type.BLANK, Messages.get(HeroSelectScene.class, "randomize"), 6) {
                @Override
                protected void onClick() {

//                        if (Badges.isUnlocked(Badges.Badge.VICTORY)||DeviceCompat.isDebug()){
                        ShatteredPixelDungeon.scene().addToFront(new WndRandomize());

//                        } else {
//
//                            HeroClass randomCls;
//                            do {
//                                randomCls = Random.oneOf(HeroClass.values());
//                            } while (!randomCls.isUnlocked());
//                            setSelectedHero(randomCls);
//                            GamesInProgress.randomizedClass = true;
//                        }
                }
            };
            randomButton.leftJustify = true;
            randomButton.icon(Icons.SHUFFLE.get());
            buttons.add(randomButton);
            add(randomButton);



            StyledButton 重命名英雄 = new StyledButton(Chrome.Type.BLANK, "重命名英雄", 6) {
                @Override
                protected void onClick() {

                    ShatteredPixelDungeon.scene().addToFront(new WndTextInput("重命名英雄",
                                                                              "该命名将被用作该英雄的默认名。",
                                                                              SPDSettings.重命名英雄(),
                                                                              20,
                                                                              false,
                                                                              "确认",
                                                                              "取消") {
                        @Override
                        public void onSelect(boolean positive, String text) {
                            if (positive && !text.equals("")) {
                                SPDSettings.重命名英雄(text);
                            } else {
                                SPDSettings.重命名英雄("");
                            }
                            updateOptionsColor();
                        }
                    });
                }
            };
            重命名英雄.leftJustify = true;
            重命名英雄.icon(Icons.get(!SPDSettings.重命名英雄().equals("") ? Icons.SCROLL_COLOR : Icons.SCROLL_GREY));

//            buttons.add(重命名英雄);
//            add(重命名英雄);


            for (int i = 1; i < buttons.size(); i++) {
                ColorBlock spc = new ColorBlock(1, 1, 0xFF000000);
                add(spc);
                spacers.add(spc);
            }
        }

        @Override
        protected void layout() {
            super.layout();

            bg.x = x;
            bg.y = y;

            int width = 0;
            for (StyledButton btn : buttons) {
                if (width < btn.reqWidth()) width = (int) btn.reqWidth();
            }
            width += bg.marginHor();

            int top = (int) y + bg.marginTop() - 1;
            int i = 0;
            for (StyledButton btn : buttons) {
                btn.setRect(x + bg.marginLeft(), top, width - bg.marginHor(), 16);
                top = (int) btn.bottom();
                if (i < spacers.size()) {
                    spacers.get(i).size(btn.width(), 1);
                    spacers.get(i).x = btn.left();
                    spacers.get(i).y = PixelScene.align(btn.bottom() - 0.5f);
                    i++;
                }
            }

            this.width = width;
            this.height = top + bg.marginBottom() - y - 1;
            bg.size(this.width, this.height);

        }

        private void alpha(float value) {
            bg.alpha(value);

            for (StyledButton btn : buttons) {
                btn.alpha(value);
            }

            for (ColorBlock spc : spacers) {
                spc.alpha(value);
            }
        }

        private class WndRandomize extends Window {

            CheckBox chkHero;
            CheckBox chkChals;
            OptionSlider optChals;
            CheckBox 随机高玩禁止;
            OptionSlider 高玩禁止个数;
            CheckBox 随机简易轻松;
            OptionSlider 简易轻松个数;
            CheckBox 随机系统挂来;
            CheckBox 随机更改玩法;

            public WndRandomize(){
                super();

				chkHero = new CheckBox(Messages.get(HeroSelectScene.class, "randomize_hero")){
					@Override
					public void checked(boolean value) {
						super.checked(value);
						heroWasRandomized = value;
					}
				};
                chkHero.setRect(0, 0, 120, 16);
				chkHero.checked(heroWasRandomized);
                add(chkHero);

                chkChals = new CheckBox(Messages.get(HeroSelectScene.class, "randomize_title")+
                                        Messages.get(WndChallenges.class, "title")){
                    @Override
                    public void checked(boolean value) {
                        super.checked(value);
                        optChals.enable(value);
						chalWasRandomized = value;
                    }
                };
                chkChals.setRect(0, chkHero.bottom()+1, 120, 16);
                add(chkChals);

                int max = Challenges.MAX_CHALS;
                optChals = new OptionSlider(Messages.get(WndChallenges.class, "title")+
                                            Messages.get(HeroSelectScene.class, "randomize_size"), "0", Integer.toString(max), 0, max) {
                    @Override
                    protected void onChange() {
                        //do nothing immediately
                    }
                };
                optChals.enable(false);
                optChals.setSelectedValue(Challenges.activeChallenges(SPDSettings.challenges()));
                optChals.setRect(0, chkChals.bottom()+1, 120, 22);
                add(optChals);

				chkChals.checked(chalWasRandomized);

                随机高玩禁止= new CheckBox(Messages.get(HeroSelectScene.class,"randomize_title")+
                                           Messages.get(Wnd高玩禁止.class, "title")){
                    @Override
                    public void checked(boolean value) {
                        super.checked(value);
                        高玩禁止个数.enable(value);
                        随机高玩禁止开关= value;
                    }
                };
                随机高玩禁止.setRect(0,optChals.bottom()+1,120,16);
                add(随机高玩禁止);

                int max2 = 高玩禁止.MAX_CHALS;
                高玩禁止个数= new OptionSlider(Messages.get(Wnd高玩禁止.class,"title")+
                                               Messages.get(HeroSelectScene.class, "randomize_size"),"0",Integer.toString(max2),0,max2) {
                    @Override
                    protected void onChange() {
                        //do nothing immediately
                    }
                };
                高玩禁止个数.enable(false);
                高玩禁止个数.setSelectedValue(高玩禁止.使用(SPDSettings.高玩禁止()));
                高玩禁止个数.setRect(0,随机高玩禁止.bottom()+1,120,22);
                add(高玩禁止个数);

                随机高玩禁止.checked(随机高玩禁止开关);

                随机简易轻松= new CheckBox(Messages.get(HeroSelectScene.class,"randomize_title")+
                                           Messages.get(Wnd简易轻松.class, "title")){
                    @Override
                    public void checked(boolean value) {
                        super.checked(value);
                        简易轻松个数.enable(value);
                        随机简易轻松开关= value;
                    }
                };
                随机简易轻松.setRect(0,高玩禁止个数.bottom()+1,120,16);
                add(随机简易轻松);

                int max3 = 简易轻松.MAX_CHALS;
                简易轻松个数= new OptionSlider(Messages.get(Wnd简易轻松.class,"title")+
                                               Messages.get(HeroSelectScene.class, "randomize_size"),"0",Integer.toString(max3),0,max3) {
                    @Override
                    protected void onChange() {
                        //do nothing immediately
                    }
                };
                简易轻松个数.enable(false);
                简易轻松个数.setSelectedValue(简易轻松.使用(SPDSettings.简易轻松()));
                简易轻松个数.setRect(0,随机简易轻松.bottom()+1,120,22);
                add(简易轻松个数);

                随机简易轻松.checked(随机简易轻松开关);

                随机系统挂来= new CheckBox(Messages.get(HeroSelectScene.class,"randomize_title")+
                                           Messages.get(Wnd系统挂来.class, "title")){
                    @Override
                    public void checked(boolean value) {
                        super.checked(value);
                        随机系统挂来开关= value;
                    }
                };
                随机系统挂来.setRect(0,简易轻松个数.bottom()+1,120,16);
                add(随机系统挂来);

                随机系统挂来.checked(随机系统挂来开关);

                随机更改玩法= new CheckBox(Messages.get(HeroSelectScene.class,"randomize_title")+
                                           Messages.get(Wnd更改玩法.class, "title")){
                    @Override
                    public void checked(boolean value) {
                        super.checked(value);
                        随机更改玩法开关= value;
                    }
                };
                随机更改玩法.setRect(0,随机系统挂来.bottom()+1,120,16);
                add(随机更改玩法);

                随机更改玩法.checked(随机更改玩法开关);

				RedButton btnCancel = new RedButton(Messages.get(HeroSelectScene.class, "randomize_cancel")){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61,随机更改玩法.bottom()+1,60,16);
                add(btnCancel);

                RedButton btnConfirm = new RedButton(Messages.get(HeroSelectScene.class, "randomize_confirm")){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();

                        if (chkChals.checked()){
                            int chals = optChals.getSelectedValue();
                            ArrayList<Integer> idxs = new ArrayList<>();
                            for (int i=0;i<Challenges.MAX_CHALS;i++){
                                idxs.add(Challenges.MASKS[i]);
                            }
                            Random.shuffle(idxs);
                            boolean[] 表 = new boolean[Challenges.MAX_CHALS+1];
                            for (int i = 0; i < chals; i++){
                                表[idxs.remove(0)] = true;
                            }
                            SPDSettings.challenges(表);
//                            challengeButton.icon(Icons.get(SPDSettings.challenges() > 0 ? Icons.CHALLENGE_COLOR : Icons.CHALLENGE_GREY));
                            ShatteredPixelDungeon.scene().addToFront(new WndChallenges(表, false));
                        }

                        if (随机高玩禁止.checked()){
                            int chals = 高玩禁止个数.getSelectedValue();
                            ArrayList<Integer> idxs = new ArrayList<>();
                            for (int i=0;i<高玩禁止.MAX_CHALS;i++){
                                idxs.add(高玩禁止.MASKS[i]);
                            }
                            Random.shuffle(idxs);
                            boolean[] 表 = new boolean[高玩禁止.MAX_CHALS+1];
                            for (int i = 0; i < chals; i++){
                                表[idxs.remove(0)] = true;
                            }
                            SPDSettings.高玩禁止(表);
//                            炼狱按钮.icon(Icons.get(SPDSettings.炼狱() > 0 ? Icons.炼狱开 : Icons.炼狱关));
                            ShatteredPixelDungeon.scene().addToFront(new Wnd高玩禁止(表,false));
                        }

                        if (随机简易轻松.checked()){
                            int chals = 简易轻松个数.getSelectedValue();
                            ArrayList<Integer> idxs = new ArrayList<>();
                            for (int i=0;i<简易轻松.MAX_CHALS;i++){
                                idxs.add(简易轻松.MASKS[i]);
                            }
                            Random.shuffle(idxs);
                            boolean[] 表 = new boolean[简易轻松.MAX_CHALS+1];
                            for (int i = 0; i < chals; i++){
                                表[idxs.remove(0)] = true;
                            }
                            SPDSettings.简易轻松(表);
                            ShatteredPixelDungeon.scene().addToFront(new Wnd简易轻松(表,false));
                        }

                        if (随机系统挂来.checked()){
                            //只能开一个：随机取一项，整体覆盖旧值（其余全关）
                            boolean[] 表 = new boolean[系统挂来.MAX_CHALS+1];
                            表[系统挂来.MASKS[Random.Int(系统挂来.MASKS.length)]] = true;
                            SPDSettings.系统挂来(表);
                            ShatteredPixelDungeon.scene().addToFront(new Wnd系统挂来(表,false));
                        }

                        if (随机更改玩法.checked()){
                            //只能开一个：随机取一项，整体覆盖旧值（其余全关）；跳过永久禁用的塔防地牢（下标0）
                            boolean[] 表 = new boolean[更改玩法.MAX_CHALS+1];
                            表[更改玩法.MASKS[Random.Int(1, 更改玩法.MASKS.length)]] = true;
                            SPDSettings.更改玩法(表);
                            ShatteredPixelDungeon.scene().addToFront(new Wnd更改玩法(表,false));
                        }

                        if (chkHero.checked()){
                            HeroClass randomCls;
                            do {
                                randomCls = Random.oneOf(HeroClass.values());
                            } while (!randomCls.isUnlocked()||randomCls == HeroClass.NONE);
                            setSelectedHero(randomCls);
                            GamesInProgress.randomizedClass = true;
                        } else {
                            setSelectedHero(GamesInProgress.selectedClass);
                        }
                    }
                };
                btnConfirm.setRect(0,随机更改玩法.bottom()+1,60,16);
                add(btnConfirm);

                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd简单有趣 extends Window {

            public Wnd简单有趣(){
                super();



                CheckBox 简单= new CheckBox(Messages.get(Wnd简易轻松.class,"title")) {
                    @Override
                    protected void onClick() {
                        if (false) {
                            ShatteredPixelDungeon.scene().addToFront(new WndTitledMessage(
                                    Icons.get(Icons.简易轻松关),
                                    Messages.get(Wnd简易轻松.class,"title"),
                                    Messages.get(HeroSelectScene.class, "轻松_nowin")
                            ));
                            return;
                        }

                        ShatteredPixelDungeon.scene().addToFront(new Wnd简易轻松(SPDSettings.简易轻松(),true) {
                            public void onBackPressed() {
                                super.onBackPressed();
                                icon(Icons.get(简易轻松.使用(SPDSettings.简易轻松())>0 ? Icons.简易轻松开: Icons.简易轻松关));
                                updateOptionsColor();
                            }
                        });
                    }
                };
                简单.leftJustify = true;
                简单.icon(Icons.get(简易轻松.使用(SPDSettings.简易轻松())>0 ? Icons.简易轻松开: Icons.简易轻松关));
                简单.setRect(0,0,120,16);
                add(简单);

                CheckBox 金手指= new CheckBox(Messages.get(Wnd系统挂来.class,"title")) {
                    @Override
                    protected void onClick() {
                        if (false) {
                            ShatteredPixelDungeon.scene().addToFront(new WndTitledMessage(
                                    Icons.get(Icons.系统挂来关),
                                    Messages.get(Wnd系统挂来.class,"title"),
                                    Messages.get(HeroSelectScene.class, "系统_nowin")
                            ));
                            return;
                        }

                        ShatteredPixelDungeon.scene().addToFront(new Wnd系统挂来(SPDSettings.系统挂来(),true) {
                            public void onBackPressed() {
                                super.onBackPressed();
                                icon(Icons.get(系统挂来.使用(SPDSettings.系统挂来())>0 ? Icons.系统挂来开: Icons.系统挂来关));
                                updateOptionsColor();
                            }
                        });
                    }
                };
                金手指.leftJustify = true;
                金手指.icon(Icons.get(系统挂来.使用(SPDSettings.系统挂来())>0 ? Icons.系统挂来开: Icons.系统挂来关));
                金手指.setRect(0,简单.bottom()+1,120,16);
                add(金手指);



                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0,金手指.bottom()+1,60,16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61,金手指.bottom()+1,60,16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd困难复杂 extends Window {

            public Wnd困难复杂(){
                super();


                StyledButton challengeButton = new CheckBox(Messages.get(WndChallenges.class, "title")){
                    @Override
                    protected void onClick() {
                        if (false) {
                            ShatteredPixelDungeon.scene().addToFront(new WndTitledMessage(
                                    Icons.get(Icons.CHALLENGE_GREY),
                                    Messages.get(WndChallenges.class, "title"),
                                    Messages.get(HeroSelectScene.class, "challenges_nowin")
                            ));
                            return;
                        }

                        ShatteredPixelDungeon.scene().addToFront(new WndChallenges(SPDSettings.challenges(), true) {
                            public void onBackPressed() {
                                super.onBackPressed();
                                icon(Icons.get(Challenges.activeChallenges(SPDSettings.challenges()) > 0 ? Icons.CHALLENGE_COLOR : Icons.CHALLENGE_GREY));
                                updateOptionsColor();
                            }
                        });
                    }
                };
                challengeButton.leftJustify = true;
                challengeButton.icon(Icons.get(Challenges.activeChallenges(SPDSettings.challenges()) > 0 ? Icons.CHALLENGE_COLOR : Icons.CHALLENGE_GREY));
                challengeButton.setRect(0, 0, 120, 16);
                add(challengeButton);

                ;
                StyledButton 炼狱按钮 = new CheckBox(Messages.get(Wnd高玩禁止.class,"title")) {
                    @Override
                    protected void onClick() {
                        if (false) {
                            ShatteredPixelDungeon.scene().addToFront(new WndTitledMessage(
                                    Icons.get(Icons.高玩禁止关),
                                    Messages.get(Wnd高玩禁止.class,"title"),
                                    Messages.get(HeroSelectScene.class, "高玩禁用_nowin")
                            ));
                            return;
                        }

                        ShatteredPixelDungeon.scene().addToFront(new Wnd高玩禁止(SPDSettings.高玩禁止(),true) {
                            public void onBackPressed() {
                                super.onBackPressed();
                                icon(Icons.get(高玩禁止.使用(SPDSettings.高玩禁止())>0 ? Icons.高玩禁止开: Icons.高玩禁止关));
                                updateOptionsColor();
                            }
                        });
                    }
                };
                炼狱按钮.leftJustify = true;
                炼狱按钮.icon(Icons.get(高玩禁止.使用(SPDSettings.高玩禁止())>0 ? Icons.高玩禁止开: Icons.高玩禁止关));
                炼狱按钮.setRect(0, challengeButton.bottom()+1, 120, 16);
                add(炼狱按钮);

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0,炼狱按钮.bottom()+1,60,16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61,炼狱按钮.bottom()+1,60,16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd英雄设置 extends Window {

            public Wnd英雄设置(){
                super();

                RedButton 英雄开关 = new RedButton("英雄开关"){
                    @Override
                    protected void onClick() {
                        super.onClick();

                        ShatteredPixelDungeon.scene().addToFront(new Wnd英雄开关());
                    }
                };
                英雄开关.setRect(0, 0, 120, 16);
                add(英雄开关);

                RedButton 英雄托条 = new RedButton("英雄托条"){
                    @Override
                    protected void onClick() {
                        super.onClick();

                        ShatteredPixelDungeon.scene().addToFront(new Wnd英雄托条());
                    }
                };
                英雄托条.setRect(0, 英雄开关.bottom()+1, 120, 16);
                add(英雄托条);

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0, 英雄托条.bottom()+1, 60, 16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61, 英雄托条.bottom()+1, 60, 16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd怪物设置 extends Window {

            public Wnd怪物设置(){
                super();

                RedButton 怪物开关 = new RedButton("怪物开关"){
                    @Override
                    protected void onClick() {
                        super.onClick();

                        ShatteredPixelDungeon.scene().addToFront(new Wnd怪物开关());
                    }
                };
                怪物开关.setRect(0, 0, 120, 16);
                add(怪物开关);

                RedButton 怪物托条 = new RedButton("怪物托条"){
                    @Override
                    protected void onClick() {
                        super.onClick();

                        ShatteredPixelDungeon.scene().addToFront(new Wnd怪物托条());
                    }
                };
                怪物托条.setRect(0, 怪物开关.bottom()+1, 120, 16);
                add(怪物托条);

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0, 怪物托条.bottom()+1, 60, 16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61, 怪物托条.bottom()+1, 60, 16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd地牢设置 extends Window {

            public Wnd地牢设置(){
                super();

                RedButton 地牢开关 = new RedButton("地牢开关"){
                    @Override
                    protected void onClick() {
                        super.onClick();

                        ShatteredPixelDungeon.scene().addToFront(new Wnd地牢开关());
                    }
                };
                地牢开关.setRect(0, 0, 120, 16);
                add(地牢开关);

                RedButton 地牢托条 = new RedButton("地牢托条"){
                    @Override
                    protected void onClick() {
                        super.onClick();

                        ShatteredPixelDungeon.scene().addToFront(new Wnd地牢托条());
                    }
                };
                地牢托条.setRect(0, 地牢开关.bottom()+1, 120, 16);
                add(地牢托条);

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0, 地牢托条.bottom()+1, 60, 16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61, 地牢托条.bottom()+1, 60, 16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }
        private class Wnd英雄开关 extends Window {

            public Wnd英雄开关(){
                super();

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0, 0, 60, 16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61, 0, 60, 16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd英雄托条 extends Window {

            OptionSlider optChals;

            public Wnd英雄托条(){
                super();
                int 英雄强度=Dungeon.英雄强度;

                IconTitle titlebar = new IconTitle();
                titlebar.icon(Icons.TALENT.get());
                titlebar.label(Dungeon.英雄强度名称());
                titlebar.color(Window.TITLE_COLOR);
                titlebar.setRect( 0, 0, 120, 8 );
                add(titlebar);

                RenderedTextBlock desc = PixelScene.renderTextBlock("最大生命/护甲："+kw2(Dungeon.难度生命护甲()),6);
                desc.setRect( 0, titlebar.bottom(), 120, 12 );
                add(desc);

                optChals= new OptionSlider("英雄强度","1","9",1,9) {
                    @Override
                    protected void onChange() {
                        Dungeon.英雄强度(optChals.getSelectedValue());
                        titlebar.label(Dungeon.英雄强度名称());
                        desc.text("最大生命/护甲："+kw2(Dungeon.难度生命护甲()));
                    }
                };
                optChals.setSelectedValue(英雄强度);
                optChals.setRect(0,desc.bottom()+1,120,22);
                add(optChals);

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0,optChals.bottom()+1,60,16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61,optChals.bottom()+1,60,16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd怪物开关 extends Window {

            CheckBox 跟随强度;
            RenderedTextBlock 跟随强度str;
            CheckBox 成长属性;
            RenderedTextBlock 成长属性str;

            public Wnd怪物开关(){
                super();
                跟随强度 = new CheckBox("跟随/限制强度"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        Dungeon.跟随强度(checked());
                    }
                };
                跟随强度.checked(Dungeon.跟随强度);
                跟随强度.setRect(0, 0, 120, 16);
                add(跟随强度);
                跟随强度str = PixelScene.renderTextBlock("英雄的攻速和移速最多3\n" +
                                                         "敌人的强度随英雄的强度而变化\n" +
                                                         "最大生命、攻击防御、命中闪避、攻速移速", 5);
                跟随强度str.hardlight(0x888888);
                跟随强度str.setPos(0, 跟随强度.bottom()+1);
                add(跟随强度str);

                成长属性 = new CheckBox("成长属性"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        Dungeon.成长属性(checked());
                    }
                };
                成长属性.checked(Dungeon.成长属性);
                成长属性.setRect(0, 跟随强度str.bottom()+1, 120, 16);
                add(成长属性);
                成长属性str = PixelScene.renderTextBlock("敌人的强度随地牢层数变化，每层+8%\n最大生命、攻击、防御、命中、闪避、攻速、移速", 5);
                成长属性str.hardlight(0x888888);
                成长属性str.setPos(0, 成长属性.bottom()+1);
                add(成长属性str);

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0, 成长属性str.bottom()+1, 60, 16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61, 成长属性str.bottom()+1, 60, 16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd怪物托条 extends Window {

            OptionSlider optChals2;
            OptionSlider 敌人生命;
            OptionSlider 怪物数量;
            OptionSlider 刷怪速度;
            OptionSlider 变异概率;

            public Wnd怪物托条(){
                super();
                int 怪物强度=Dungeon.怪物强度;

                IconTitle titlebar2 = new IconTitle();
                titlebar2.icon(Icons.STATS.get());
                titlebar2.label(Dungeon.怪物强度名称());
                titlebar2.color(Window.TITLE_COLOR);
                titlebar2.setRect( 0, 0, 120, 8 );
                add(titlebar2);

                RenderedTextBlock desc2 = PixelScene.renderTextBlock("最大生命："+kw2(Dungeon.难度生命(null))
                                                                    +"/攻击："+kw2(Dungeon.难度攻击(null))
                                                                    +"/防御："+kw2(Dungeon.难度防御(null))
                                                                    +"\n\n命中/闪避："+kw2(Dungeon.难度命中(null))+"/"+kw2(Dungeon.难度闪避(null))
                                                                    +"经验/掉率："+kw2(Dungeon.难度经验(null))+"/"+kw2(Dungeon.难度掉率(null))+"\n",6);
                desc2.setRect( 0, titlebar2.bottom(), 120, 12 );
                add(desc2);

                optChals2= new OptionSlider("怪物强度","1","16",1,16) {
                    @Override
                    protected void onChange() {
                        Dungeon.怪物强度(optChals2.getSelectedValue());
                        titlebar2.label(Dungeon.怪物强度名称());
                        desc2.text("最大生命："+kw2(Dungeon.难度生命(null))
                                  +"/攻击："+kw2(Dungeon.难度攻击(null))
                                  +"/防御："+kw2(Dungeon.难度防御(null))
                                  +"\n\n命中/闪避："+kw2(Dungeon.难度命中(null))+"/"+kw2(Dungeon.难度闪避(null))
                                  +"经验/掉率："+kw2(Dungeon.难度经验(null))+"/"+kw2(Dungeon.难度掉率(null))+"\n");
                    }
                };
                optChals2.setSelectedValue(怪物强度);
                optChals2.setRect(0,desc2.bottom()+1,120,22);
                add(optChals2);

                敌人生命 = new OptionSlider("敌人生命", "1", "10", 1, 10) {
                    @Override
                    protected void onChange() {
                        Dungeon.敌人生命(敌人生命.getSelectedValue());
                    }
                };
                敌人生命.setSelectedValue(Dungeon.敌人生命);
                敌人生命.setRect(0, optChals2.bottom()+1, 120, 22);
                add(敌人生命);

                怪物数量 = new OptionSlider("怪物数量", "1", "10", 1, 10) {
                    @Override
                    protected void onChange() {
                        Dungeon.怪物数量(怪物数量.getSelectedValue());
                    }
                };
                怪物数量.setSelectedValue(Dungeon.怪物数量);
                怪物数量.setRect(0, 敌人生命.bottom()+1, 120, 22);
                add(怪物数量);

                刷怪速度 = new OptionSlider("刷怪速度", "1", "10", 1, 10) {
                    @Override
                    protected void onChange() {
                        Dungeon.刷怪速度(刷怪速度.getSelectedValue());
                    }
                };
                刷怪速度.setSelectedValue(Dungeon.刷怪速度);
                刷怪速度.setRect(0, 怪物数量.bottom()+1, 120, 22);
                add(刷怪速度);

                变异概率 = new OptionSlider("变异概率", "1", "10", 1, 10) {
                    @Override
                    protected void onChange() {
                        Dungeon.变异概率(变异概率.getSelectedValue());
                    }
                };
                变异概率.setSelectedValue(Dungeon.变异概率);
                变异概率.setRect(0, 刷怪速度.bottom()+1, 120, 22);
                add(变异概率);

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0,变异概率.bottom()+1,60,16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61,变异概率.bottom()+1,60,16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd地牢开关 extends Window {

            public Wnd地牢开关(){
                super();

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0, 0, 60, 16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61, 0, 60, 16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }

        private class Wnd地牢托条 extends Window {

            OptionSlider 物品数量;
            OptionSlider 房间数量;

            public Wnd地牢托条(){
                super();

                物品数量 = new OptionSlider("物品数量", "1", "5", 1, 5) {
                    @Override
                    protected void onChange() {
                        Dungeon.物品数量(物品数量.getSelectedValue());
                    }
                };
                物品数量.setSelectedValue(Dungeon.物品数量);
                物品数量.setRect(0, 0, 120, 22);
                add(物品数量);

                房间数量 = new OptionSlider("房间数量", "1", "3", 1, 3) {
                    @Override
                    protected void onChange() {
                        Dungeon.房间数量(房间数量.getSelectedValue());
                    }
                };
                房间数量.setSelectedValue(Dungeon.房间数量);
                房间数量.setRect(0, 物品数量.bottom()+1, 120, 22);
                add(房间数量);

                RedButton btnConfirm = new RedButton("确认"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnConfirm.setRect(0, 房间数量.bottom()+1, 60, 16);
                add(btnConfirm);

                RedButton btnCancel = new RedButton("取消"){
                    @Override
                    protected void onClick() {
                        super.onClick();
                        hide();
                    }
                };
                btnCancel.setRect(61, 房间数量.bottom()+1, 60, 16);
                add(btnCancel);


                resize(120, (int)btnConfirm.bottom());

            }

        }
    }

}
