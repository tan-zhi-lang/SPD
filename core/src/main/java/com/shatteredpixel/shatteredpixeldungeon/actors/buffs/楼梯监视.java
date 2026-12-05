package com.shatteredpixel.shatteredpixeldungeon.actors.buffs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.ui.楼层标;
import com.watabou.utils.Bundle;

/**
 * 挂在英雄身上的常驻监视：每回合检查上一层入口与本层出口是否已探索且可通行，
 * 把结果同步到屏幕边缘的 {@link 楼层标}。
 */
public class 楼梯监视 extends Buff {

	private static final int 无楼梯 = 0;
	private static final int 按钮颜色 = 0x999999;
	private static final String 上楼名 = "上楼";
	private static final String 下楼名 = "下楼";

	private final 楼层标.Action 上楼动作 = new 楼层动作( 上楼名, 楼层标.方向.上 );
	private final 楼层标.Action 下楼动作 = new 楼层动作( 下楼名, 楼层标.方向.下 );

	@Override
	public boolean act() {

		if ( target instanceof Hero ) {
			同步( 楼层标.方向.上, 上楼动作, Dungeon.level.entrance() );
			同步( 楼层标.方向.下, 下楼动作, Dungeon.level.exit() );
		}

		spend( TICK );
		return true;
	}

	@Override
	public void detach() {
		super.detach();
		楼层标.清空动作( 楼层标.方向.上, 上楼动作 );
		楼层标.清空动作( 楼层标.方向.下, 下楼动作 );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		//存档恢复时界面可能还没创建，先登记动作，界面创建后会自己读取
		楼层标.设置动作( 楼层标.方向.上, 上楼动作 );
		楼层标.设置动作( 楼层标.方向.下, 下楼动作 );
	}

	private void 同步( 楼层标.方向 朝向, 楼层标.Action 动作, int 楼梯格 ) {
		if ( 可前往( 楼梯格 ) ) {
			楼层标.设置动作( 朝向, 动作 );
		} else {
			楼层标.清空动作( 朝向, 动作 );
		}
	}

	private boolean 可前往( int 楼梯格 ) {
		return 楼梯格 != 无楼梯
				&& Dungeon.level.visited[楼梯格]
				&& Dungeon.level.passable[楼梯格];
	}

	private void 走楼梯( 楼层标.方向 朝向 ) {
		Hero hero = Dungeon.hero;
		if ( hero == null ) {
			return;
		}

		int 楼梯格 = 朝向 == 楼层标.方向.上 ? Dungeon.level.entrance() : Dungeon.level.exit();
		if ( 楼梯格 == 无楼梯 ) {
			return;
		}

		hero.resting = false;
		if ( hero.handle( 楼梯格 ) ) {
			hero.next();
		}
	}

	private class 楼层动作 implements 楼层标.Action {

		private final String 名称;
		private final 楼层标.方向 朝向;

		楼层动作( String 名称, 楼层标.方向 朝向 ) {
			this.名称 = 名称;
			this.朝向 = 朝向;
		}

		@Override
		public String actionName() {
			return 名称;
		}

		@Override
		public int indicatorColor() {
			return 按钮颜色;
		}

		@Override
		public void doAction() {
			走楼梯( 朝向 );
		}
	}
}
