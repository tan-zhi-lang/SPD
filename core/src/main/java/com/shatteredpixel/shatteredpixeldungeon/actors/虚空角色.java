package com.shatteredpixel.shatteredpixeldungeon.actors;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.ShadowCaster;
import com.shatteredpixel.shatteredpixeldungeon.sprites.虚空角色Sprite;
import com.watabou.utils.BArray;

import java.util.ArrayList;

//虚空角色：继承Actor的可渲染贴图占位实体
//拥有同Mob的视野（ShadowCaster投射），Dungeon.observe会把其视野并入英雄视野
public class 虚空角色 extends Actor {

	//所有已放置的虚空角色，供Dungeon.observe合并视野
	private static final ArrayList<虚空角色> 所有实例 = new ArrayList<>();

	public static ArrayList<虚空角色> 实例列表(){
		return 所有实例;
	}

	//所在格（贴图定位与视野原点），-1表示未放置
	public int pos = -1;

	//对应贴图（由GameScene.add创建；渲染贴图=false时不创建）
	public 虚空角色Sprite sprite;

	//是否渲染贴图：true=带贴图显示，false=纯占位（只有视野与行动，不渲染）
	public boolean 渲染贴图 = true;

	//视野半径，同Mob默认（Char.viewDistance默认8）
	public int 视野范围 = 8;

	//自身视野结果
	public boolean[] fieldOfView;

	{
		//在特效之后、英雄之前行动
		actPriority = VFX_PRIO;
	}

	public 虚空角色(){
		super();
		所有实例.add( this );
	}

	//无贴图模式（可链式调用）：new 虚空角色().无贴图()
	public 虚空角色 无贴图(){
		渲染贴图 = false;
		return this;
	}

	//寻找可用位置：该格无其他虚空角色占据，且不在其他虚空角色的视野内
	//采样随机可通行无角色格（且不在英雄视野内），最多尝试100次，失败返回-1
	public int 寻找位置(){
		if (Dungeon.level == null) return -1;
		for (int tries = 0; tries < 100; tries++){
			int cell = Dungeon.level.randomRespawnCell( null );
			if (cell == -1) return -1;
			if (可用位置(cell)) return cell;
		}
		return -1;
	}

	//判断某格是否可用：无其他虚空角色占据、且不在其他虚空角色的视野内
	public static boolean 可用位置(int cell){
		if (cell == -1 || Dungeon.level == null || cell >= Dungeon.level.length()) return false;
		for (虚空角色 v : 所有实例){
			if (v.pos == cell) return false;
			//换层后长度不符需要重算（fieldOfView可能是旧楼层的数组）
			if (v.fieldOfView == null || v.fieldOfView.length != Dungeon.level.length()) v.更新视野();
			if (v.fieldOfView != null && cell < v.fieldOfView.length && v.fieldOfView[cell]) return false;
		}
		return true;
	}

	//移除此虚空角色（从行动序列、视野合并列表与场景中去除）
	public void 移除(){
		所有实例.remove( this );
		if (sprite != null && sprite.parent != null){
			sprite.parent.erase( sprite );
			sprite = null;
		}
		Actor.remove( this );
	}

	@Override
	protected boolean act() {
		//英雄行动前刷新自身视野
		更新视野();
		spendConstant(TICK);
		return true;
	}

	//以losBlocking为遮挡投射视野
	public void 更新视野() {
		if (pos == -1 || Dungeon.level == null) return;

		if (fieldOfView == null || fieldOfView.length != Dungeon.level.length()){
			fieldOfView = new boolean[ Dungeon.level.length() ];
		} else {
			BArray.setFalse( fieldOfView );
		}

		int w = Dungeon.level.width();
		ShadowCaster.castShadow( pos % w, pos / w, w, fieldOfView, Dungeon.level.losBlocking, 视野范围 );

		fieldOfView[pos] = true;
	}
}
