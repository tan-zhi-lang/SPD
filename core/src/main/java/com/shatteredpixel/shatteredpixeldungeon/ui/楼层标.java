package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDAction;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.watabou.input.GameAction;
import com.watabou.noosa.Visual;

import java.util.EnumMap;
import java.util.Map;

/**
 * 屏幕边缘的上下楼快捷按钮。
 * 自身不判断楼层，动作由 {@link com.shatteredpixel.shatteredpixeldungeon.actors.buffs.楼梯监视}
 * 每回合通过 {@link #设置动作} / {@link #清空动作} 写入。
 */
public class 楼层标 extends Tag {

	public enum 方向 {
		上,
		下
	}

	/** 按钮要执行的楼层动作。 */
	public interface Action {

		String actionName();

		int indicatorColor();

		void doAction();
	}

	private static final Map<方向, Action> 动作表 = new EnumMap<>(方向.class);
	private static final Map<方向, 楼层标> 实例表 = new EnumMap<>(方向.class);

	private static final float 图标微调 = 1f;
	private static final float 未就绪透明度 = 0.5f;
	private static final float 就绪透明度 = 1f;

	private final 方向 楼层方向;

	private Visual 主图标;
	private Action 当前动作;
	private boolean 需刷新;

	public 楼层标( 方向 楼层方向 ) {
		super( 0 );
		this.楼层方向 = 楼层方向;
		实例表.put( 楼层方向, this );
		setSize( SIZE, SIZE );
		visible = false;
	}

	@Override
	public GameAction keyAction() {
		return SPDAction.NONE;
	}

	@Override
	public void destroy() {
		super.destroy();
		if ( 实例表.get( 楼层方向 ) == this ) {
			实例表.remove( 楼层方向 );
		}
	}

	@Override
	protected void layout() {
		super.layout();

		if ( 主图标 == null ) {
			return;
		}

		if ( !flipped ) {
			主图标.x = x + ( SIZE - 主图标.width() ) / 2f + 图标微调;
		} else {
			主图标.x = x + width - ( SIZE + 主图标.width() ) / 2f - 图标微调;
		}
		主图标.y = y + ( height - 主图标.height() ) / 2f;
		PixelScene.align( 主图标 );
	}

	@Override
	public void update() {
		super.update();

		synchronized ( 动作表 ) {
			Action 最新动作 = 动作表.get( 楼层方向 );
			if ( 最新动作 != 当前动作 ) {
				当前动作 = 最新动作;
				需刷新 = true;
			}

			if ( 需刷新 ) {
				重建图标();
			}

			visible = 当前动作 != null;

			if ( 主图标 != null ) {
				主图标.alpha( Dungeon.hero.ready ? 就绪透明度 : 未就绪透明度 );
			}
		}
	}

	private void 重建图标() {
		if ( 主图标 != null ) {
			主图标.destroy();
			主图标.killAndErase();
			主图标 = null;
		}

		if ( 当前动作 != null ) {
			主图标 = Icons.get( 楼层方向 == 方向.上 ? Icons.上楼 : Icons.下楼 );
			add( 主图标 );
			setColor( 当前动作.indicatorColor() );
			flash();
		}

		layout();
		需刷新 = false;
	}

	@Override
	protected void onClick() {
		super.onClick();
		Action 动作 = 当前动作;
		if ( 动作 != null && Dungeon.hero.ready ) {
			动作.doAction();
		}
	}

	@Override
	protected String hoverText() {
		Action 动作 = 当前动作;
		return 动作 == null ? null : Messages.titleCase( 动作.actionName() );
	}

	public static void 设置动作( 方向 朝向, Action 动作 ) {
		synchronized ( 动作表 ) {
			if ( 动作表.get( 朝向 ) == 动作 ) {
				return;
			}
			动作表.put( 朝向, 动作 );
			刷新( 朝向 );
		}
	}

	public static void 清空动作( 方向 朝向, Action 动作 ) {
		synchronized ( 动作表 ) {
			if ( 动作 != null && 动作表.get( 朝向 ) != 动作 ) {
				return;
			}
			动作表.remove( 朝向 );
			刷新( 朝向 );
		}
	}

	private static void 刷新( 方向 朝向 ) {
		楼层标 标 = 实例表.get( 朝向 );
		if ( 标 != null ) {
			标.需刷新 = true;
		}
	}
}
