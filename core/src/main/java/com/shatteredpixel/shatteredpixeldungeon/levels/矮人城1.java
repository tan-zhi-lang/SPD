package com.shatteredpixel.shatteredpixeldungeon.levels;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs.Ghost;
import com.shatteredpixel.shatteredpixeldungeon.levels.features.LevelTransition;
import com.watabou.noosa.audio.Music;

public class 矮人城1 extends Level {

	
	{
		color1 = 0x4f4e40;
		color2 = 0xd9c66c;
	}

	@Override
	public String tilesTex() {
		return Assets.Environment.TILES_CITY;
	}

	@Override
	public String waterTex() {
		return Assets.Environment.WATER_CITY;
	}

	public static final String[] CITY_TRACK_LIST
			= new String[]{Assets.Music.CITY_1, Assets.Music.CITY_2, Assets.Music.CITY_2,
						   Assets.Music.CITY_1, Assets.Music.CITY_3, Assets.Music.CITY_3};
	public static final float[] CITY_TRACK_CHANCES = new float[]{1f, 1f, 0.5f, 0.25f, 1f, 0.5f};

	public void playLevelMusic(){
		if (Ghost.Quest.active()||Statistics.amuletObtained){
			if (Statistics.amuletObtained && Dungeon.depth == 1){
				Music.INSTANCE.play(Assets.Music.THEME_FINALE,true);
			} else {
				Music.INSTANCE.play(Assets.Music.CITY_TENSE, true);
			}
		} else {
			Music.INSTANCE.playTracks(CITY_TRACK_LIST, CITY_TRACK_CHANCES, false);
		}
	}
	//形状A直道 23×7（width=23, height=7）路宽3+多装饰
	private static short[] 塔防图 = {
			4,4,4,4,12,4,4,4,4,4,4,12,4,4,4,4,4,4,4,4,4,4,4,4,4,12,4,4,4,4,
			4,4,4,4,4,4,4,33,33,33,33,33,33,33,33,33,33,33,33,33,33,33,33,4,4,4,4,4,4,4,
			4,26,14,14,14,14,14,1,11,11,11,11,11,11,11,11,11,11,11,11,11,11,1,14,14,14,14,14,26,4,
			4,26,14,14,14,14,14,1,11,11,11,11,11,11,11,11,11,11,11,11,11,11,1,14,14,14,14,14,26,4,
			4,26,14,14,7,14,14,1,11,11,11,11,11,11,11,11,11,11,11,11,11,11,1,14,14,8,14,14,26,4,
			4,26,14,14,14,14,14,1,11,11,11,11,11,11,11,11,11,11,11,11,11,11,1,14,14,14,14,14,26,4,
			4,26,14,14,14,14,1,1,11,11,11,11,11,11,11,11,11,11,11,11,11,11,1,1,14,14,14,14,26,4,
			4,4,14,14,14,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,14,14,14,4,4,
			4,4,14,14,14,1,1,1,1,14,14,14,14,14,14,14,14,14,14,14,14,1,1,1,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,14,14,14,14,14,14,14,14,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,14,14,14,14,14,14,14,14,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,11,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,11,1,14,14,14,4,4,
			4,4,14,14,14,1,1,1,14,14,14,1,1,11,11,11,11,1,1,14,14,14,1,1,1,14,14,14,4,4,
			4,4,14,14,14,14,14,14,14,14,14,1,1,11,11,11,11,1,1,14,14,14,14,14,14,14,14,14,4,4,
			4,4,14,14,14,14,14,14,14,14,14,1,1,11,11,11,11,1,1,14,14,14,14,14,14,14,14,14,4,4,
			4,4,4,14,14,14,14,14,14,14,1,1,1,11,11,11,11,1,1,1,14,14,14,14,14,14,14,4,4,4,
			4,4,4,4,34,34,34,34,34,4,4,33,33,11,11,11,11,33,33,4,4,34,34,34,34,34,4,4,4,4,
			4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4



	};
	@Override
	protected boolean build() {

		setSize(30, 30);

		for (int i = 0; i < 塔防图.length; i++){
			map[i] = 塔防图[i];
		}

		for (int i=0; i < 30; i++) {
			for (int j=0; j < 30; j++) {
				if(map[i * width() + j]==7){
					this.entrance=i * width() + j;
				}
				if(map[i * width() + j]==8){
					this.exit=i * width() + j;
				}
			}
		}

		if (Dungeon.branch==0) {
			transitions.add(new LevelTransition(this,entrance,LevelTransition.Type.REGULAR_ENTRANCE));
			transitions.add(new LevelTransition(this,exit,LevelTransition.Type.REGULAR_EXIT));
		}

		return true;
	}


	@Override
	public Mob createMob() {
		return null;
	}

	@Override
	protected void createMobs() {
	}

	public Actor addRespawner() {
		return null;
	}

	@Override
	protected void createItems() {
	}

	@Override
	public int randomRespawnCell( Char ch ) {
		return exit;
	}

}