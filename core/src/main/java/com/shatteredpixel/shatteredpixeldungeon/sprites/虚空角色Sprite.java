package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.noosa.Image;
import com.watabou.noosa.TextureFilm;

//虚空角色贴图：单帧静态贴图，按格子尺寸缩放（Actor本身不带动画面板）
public class 虚空角色Sprite extends Image {

	public 虚空角色Sprite() {
		super();

		texture( Assets.Sprites.WRAITH );

		TextureFilm frames = new TextureFilm( texture, 14, 15 );
		frame( frames.get( 0 ) );

		//把14x15的帧缩放到一个格子大小
		float size = DungeonTilemap.SIZE;
		scale.set( size / 14f, size / 15f );
	}
}
