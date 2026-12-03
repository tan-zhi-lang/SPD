package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.noosa.Game;
import com.watabou.noosa.Gizmo;
import com.watabou.noosa.Group;
import com.watabou.noosa.Image;
import com.watabou.utils.Callback;
import com.watabou.utils.PointF;

//天雷：从目标格所在列的地牢最顶部（第0行再抬高两格，画面外入场）
//劈向目标格，底层复用 Lightning 的 Arc 渲染。
public class 天雷 extends Lightning {

	//闪电粗细倍率
	private static final float THICKNESS = 3f;

	public 天雷( int to, Callback callback ){
		super( 顶部( to ), to, callback );
		//把每段弧的贴图横向拉粗；scale.x 每帧被 Arc.update 重算，只改 y 不受影响
		for (Gizmo g : members){
			if (g instanceof Arc){
				for (Gizmo img : ((Group) g).members){
					if (img instanceof Image){
						((Image) img).scale.y = THICKNESS;
					}
				}
			}
		}
		//自加入场景，否则不会渲染
		Game.scene().addToFront( this );
	}

	//fromCell 所在列的地牢最顶格中心，再抬高两格保证从画面外入场
	private static PointF 顶部( int fromCell ){
		int w = Dungeon.level.width();
		int topCell = fromCell % w;
		PointF p = Dungeon.level.solid[topCell]
				? DungeonTilemap.raisedTileCenterToWorld( topCell )
				: DungeonTilemap.tileCenterToWorld( topCell );
		p.y -= DungeonTilemap.SIZE * 2;
		return p;
	}
}
