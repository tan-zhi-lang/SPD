package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.utils.Callback;
import com.watabou.utils.PointF;
import com.watabou.utils.RectF;

//垂直天降特效：从某格所在列的地牢最顶部（第0行再抬高两格，画面外入场）
//垂直落到目标格。底层复用 飞行物，纯渲染、不进Actor、不碰回合。
//默认起点=英雄所在列顶部；也可指定任意起点格。
public class 天降 {

	//从英雄头顶垂直落到目标格（物品贴图）
	public static 飞行物 落( int to, Item item ){
		return 落( to, item, null );
	}

	public static 飞行物 落( int to, Item item, Callback c ){
		return 落( Dungeon.hero.pos, to, item, c );
	}

	//从任意格所在列的顶部垂直落到目标格（物品贴图）
	public static 飞行物 落( int fromCell, int to, Item item, Callback c ){
		return 飞行物.发( 顶部( fromCell ), to, item, c );
	}

	//自定义图集+frame版（frame用 物品表.film.get(物品id) 或其他图集的frame）
	public static 飞行物 落( int to, String tex, RectF frame){
		return 落( to, tex, frame, null );
	}

	public static 飞行物 落( int to, String tex, RectF frame, Callback c ){
		return 落( Dungeon.hero.pos, to, tex, frame, c );
	}

	public static 飞行物 落( int fromCell, int to, String tex, RectF frame, Callback c ){
		return 飞行物.发( 顶部( fromCell ), to, tex, frame, c );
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
