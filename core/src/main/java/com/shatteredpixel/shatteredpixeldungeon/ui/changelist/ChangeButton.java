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

package com.shatteredpixel.shatteredpixeldungeon.ui.changelist;

import static com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero.tier;
import static com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite.avatar;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.Ring;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.ChangesScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MobSprite;
import com.watabou.noosa.Game;
import com.watabou.noosa.Image;
import com.watabou.noosa.RenderedText;
import com.watabou.noosa.ui.Component;
import com.watabou.utils.ColorMath;

//not actually a button, but functions as one.
public class ChangeButton extends Component {
	
	protected Image icon;
	protected CharSprite charsprite;
	protected MobSprite mobsprite;
	protected String title;
	protected String[] messages;
	//物品光效果：记录物品，update() 中逐帧套用 彩光/单色流光
	private Item glowItem;

	public ChangeButton( Item item){
		super();

		item.identify();

		this.icon = new ItemSprite(item);
		add(this.icon);
		glowItem = item;

		this.title = Messages.titleCase(item.name());
		this.messages =new String[]{item.info()};

		layout();
	}
	@Override
	public void update() {
		super.update();

		//物品光效果：图标逐帧流光，与背包/窗口表现一致
		if (glowItem != null && icon instanceof ItemSprite) {
			ItemSprite s = (ItemSprite) icon;
			if (glowItem.彩光()) {
				int c = ColorMath.rainbow( Game.timeTotal / 2f );
				s.rm = s.gm = s.bm = 1f;
				s.ra = ((c >> 16) & 0xFF) / 255f * 0.6f;
				s.ga = ((c >> 8) & 0xFF) / 255f * 0.6f;
				s.ba = (c & 0xFF) / 255f * 0.6f;
			} else {
				ItemSprite.单色流光( s, glowItem );
			}
		}
	}

	public ChangeButton( Item item, String messages){
		super();

		item.identify();

		this.icon = new ItemSprite(item);
		add(this.icon);
		glowItem = item;

		this.title = Messages.titleCase(item.name());

		if(item instanceof Ring r)
			this.messages =new String[]{messages,r.statsInfo()};
		else
			this.messages =new String[]{messages,item.info()};

		layout();
	}
	public ChangeButton(HeroClass heroClass){
		super();
		this.icon = new Image(avatar(heroClass,tier(heroClass)));
		add(this.icon);

		this.title = Messages.titleCase(heroClass.name());
		this.messages =new String[]{heroClass.unlockMsg(),heroClass.desc()};

		layout();
	}
	public ChangeButton(Mob mob, String... messages){
		super();
		
		this.icon = mob.sprite();
		add(this.icon);
		
		this.title = Messages.titleCase(mob.name());
		this.messages = messages;
		
		layout();
	}
	public ChangeButton(ChangeIcons icon, String title, String... message){
		this( icon.get(), title, message );
	}

	public ChangeButton( Image icon, String title, String... messages){
		super();
		
		this.icon = icon;
		add(this.icon);
		
		this.title = Messages.titleCase(title);
		this.messages = messages;
		
		layout();
	}
	public ChangeButton( int icon, String title, String... messages){
		super();

		this.icon = new ItemSprite(icon);
		add(this.icon);

		this.title = Messages.titleCase(title);
		this.messages = messages;

		layout();
	}

	public ChangeButton( String it, String title, String... messages){
		super();
		this.icon = new RenderedText(it,32).scale(1f/(it.length()+2));

		add(this.icon);

		this.title = Messages.titleCase(title);
		this.messages = messages;

		layout();
	}

	public ChangeButton(MobSprite mobsprite, String title, String... messages){
		super();

		this.mobsprite = mobsprite;
		add(this.mobsprite);

		this.title = Messages.titleCase(title);
		this.messages = messages;

		layout();
	}

	
	protected void onClick() {
		if(icon!=null) {
			//Image.copy 不复制 origin/angle，手动补齐，预览与按钮内同姿态（右上角/maxitem 缩放旋转围绕中心）
			Image 复制 = new Image(icon);
			复制.origin.set(icon.origin);
			复制.angle = icon.angle;
			ChangesScene.showChangeInfo(复制,title,messages);
		}

		if(charsprite!=null) {
			ChangesScene.showChangeInfo(new Image(charsprite), title, messages);
		}

		if(mobsprite!=null) {
			ChangesScene.showChangeInfo(new Image(mobsprite), title, messages);
		}
	}
	
	@Override
	protected void layout() {
		super.layout();
		if(icon!=null) {
			//以视觉中心对齐按钮：中心偏移 = origin + (帧中心-origin)*scale（右上角/maximage 缩放均围绕中心，同 IconTitle.layout）
			float cx = icon.origin.x + (icon.width / 2f - icon.origin.x) * icon.scale.x;
			float cy = icon.origin.y + (icon.height / 2f - icon.origin.y) * icon.scale.y;
			icon.x = x + width / 2f - cx;
			icon.y = y + height / 2f - cy;
			PixelScene.align(icon);
		}

		if(charsprite!=null) {
			charsprite.x = x + (width - charsprite.width()) / 2f;
			charsprite.y = y + (height - charsprite.height()) / 2f;
			PixelScene.align(charsprite);
		}

		if(mobsprite!=null) {
			mobsprite.x = x + (width - mobsprite.width()) / 2f;
			mobsprite.y = y + (height - mobsprite.height()) / 2f;
			PixelScene.align(mobsprite);
		}
	}
}
