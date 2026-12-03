



package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.CheckBox;
import com.shatteredpixel.shatteredpixeldungeon.ui.IconButton;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.RenderedTextBlock;
import com.shatteredpixel.shatteredpixeldungeon.ui.ScrollPane;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.shatteredpixel.shatteredpixeldungeon.更改玩法;
import com.watabou.noosa.ui.Component;

import java.util.ArrayList;


public class Wnd更改玩法 extends Window{

    private static final int WIDTH = 120;
    private static final int TTL_HEIGHT = 16;
    private static final int BTN_HEIGHT = 16;
    private static final int GAP = 1;
    //最多显示9行，超出部分滚动
    private static final int MAX_HEIGHT = 9 * BTN_HEIGHT + 8 * GAP;

    private boolean editable;
    private ArrayList<CheckBox> boxes;
    private int 禁用下标 = -1;

    public Wnd更改玩法(boolean[] checked,boolean editable) {

        super();

        this.editable = editable;

        RenderedTextBlock title = PixelScene.renderTextBlock(Messages.get(this,"title")
                                     +"\n只能开启一个",8);
        title.hardlight(TITLE_COLOR);
        title.setPos(
                (WIDTH - title.width()) / 2,
                (TTL_HEIGHT - title.height()) / 2
        );
        PixelScene.align(title);
        add(title);

        boxes = new ArrayList<>();

        Component content = new Component();

        float pos = 0;
        for (int i=0;i<更改玩法.NAME_IDS.length;i++) {

            final String
                    cex= 更改玩法.NAME_IDS[i];

            CheckBox cb = new CheckBox(Messages.titleCase(Messages.get(更改玩法.class,cex))) {
                @Override
                protected void onClick() {
                    super.onClick();
                    互斥刷新();
                }
            };
            cb.checked( checked[更改玩法.MASKS[i]] );

//            if(Messages.get(更改玩法.class,cex).equals("塔防地牢"))
//                禁用下标 = i;

            if (i > 0) {
                pos += GAP;
            }
            cb.setRect(0, pos, WIDTH - 16, BTN_HEIGHT);

            content.add(cb);
            boxes.add(cb);

            IconButton info = new IconButton(Icons.get(Icons.INFO)) {
                @Override
                protected void onClick() {
                    super.onClick();
                    ShatteredPixelDungeon.scene().add(
                            new WndMessage(Messages.get(更改玩法.class,cex)+":\n"+Messages.get(更改玩法.class,cex+"_desc"))
                                                     );
                }
            };
            info.setRect(cb.right(), pos, 16, BTN_HEIGHT);
            content.add(info);

            pos = cb.bottom();
        }

        互斥刷新();

        content.setRect(0, 0, WIDTH, pos);

        float listH = Math.min(pos, MAX_HEIGHT);
        resize(WIDTH, TTL_HEIGHT + (int)listH);
        //内容先建、滚动面板后建：控制器后注册优先收拖拽，neverBlockPointer 放行点击
        ScrollPane list = new ScrollPane( content );
        list.neverBlockPointer();
        add(list);
        list.setRect(0, TTL_HEIGHT, WIDTH, listH);

    }

    //勾选任意一项后其余禁用，取消勾选后全部恢复
    private void 互斥刷新() {
        CheckBox 已开 = null;
        for (CheckBox cb : boxes) {
            if (cb.checked()) {
                已开 = cb;
                break;
            }
        }
        for (int i = 0; i < boxes.size(); i++) {
            CheckBox cb = boxes.get(i);
            if (i == 禁用下标) {
                cb.enable(false);
            } else {
                cb.enable(editable && (cb == 已开 || 已开 == null));
            }
        }
    }

    @Override
    public void onBackPressed() {

        if (editable) {
            boolean[] value = new boolean[更改玩法.MAX_CHALS+1];
            for (int i=0; i < boxes.size(); i++) {
                if (boxes.get( i ).checked()) {
                    value[更改玩法.MASKS[i]] = true;
                }
            }
            SPDSettings.更改玩法( value );
            }

        super.onBackPressed();
    }
}
