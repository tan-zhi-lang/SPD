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

public class 地狱1 extends Level {

	
	{
		color1 = 0x4d2e1f;
		color2 = 0xc66034;
	}

	@Override
	public String tilesTex() {
		return Assets.Environment.TILES_HALLS;
	}

	@Override
	public String waterTex() {
		return Assets.Environment.WATER_HALLS;
	}

	public static final String[] HALLS_TRACK_LIST
			= new String[]{Assets.Music.HALLS_1, Assets.Music.HALLS_2, Assets.Music.HALLS_2,
						   Assets.Music.HALLS_1, Assets.Music.HALLS_3, Assets.Music.HALLS_3};
	public static final float[] HALLS_TRACK_CHANCES = new float[]{1f, 1f, 0.5f, 0.25f, 1f, 0.5f};

	public void playLevelMusic(){
		if (Ghost.Quest.active()||Statistics.amuletObtained){
			if (Statistics.amuletObtained && Dungeon.depth == 1){
				Music.INSTANCE.play(Assets.Music.THEME_FINALE,true);
			} else {
				Music.INSTANCE.play(Assets.Music.HALLS_TENSE, true);
			}
		} else {
			Music.INSTANCE.playTracks(HALLS_TRACK_LIST, HALLS_TRACK_CHANCES, false);
		}
	}
	//形状A直道 25×7（width=25, height=7）极限直道+路宽3
	private static short[] 塔防图 = {
			4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,12,12,12,12,4,4,
			4,15,15,2,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,29,29,29,29,29,29,4,
			4,15,15,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,8,29,29,4,
			4,15,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,4,
			4,2,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,4,
			4,2,29,29,29,1,1,9,9,9,9,9,9,9,1,1,1,1,1,1,1,1,1,1,1,1,20,29,29,4,
			4,15,29,29,29,1,9,9,9,9,9,9,9,1,1,20,20,20,20,20,20,20,20,1,1,1,20,1,29,4,
			4,15,29,29,29,1,1,1,1,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,1,1,20,1,1,4,
			4,15,29,29,29,1,1,20,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,4,
			4,1,29,29,29,1,1,20,14,14,1,1,1,1,1,1,1,1,1,1,1,1,1,1,14,1,20,20,1,4,
			4,1,29,29,29,1,20,20,1,1,1,29,29,29,29,29,29,29,29,29,29,29,29,1,14,1,20,20,1,4,
			4,1,29,29,29,1,20,20,20,1,29,29,29,29,29,29,29,29,29,29,29,29,29,29,14,1,1,20,1,4,
			4,1,29,29,29,1,20,20,20,1,29,29,29,29,29,29,29,29,29,29,29,29,29,29,14,1,1,20,1,4,
			4,1,29,29,29,1,20,20,20,1,29,29,29,1,1,1,1,1,1,1,1,29,29,29,14,1,1,20,1,4,
			4,1,29,29,29,1,20,20,20,1,29,29,29,1,1,1,29,29,29,29,1,29,29,29,14,2,1,20,1,4,
			4,1,29,29,29,1,20,20,1,1,29,29,29,1,7,1,29,29,29,29,1,29,29,29,14,2,1,20,1,4,
			4,1,29,29,29,1,20,1,1,1,29,29,29,1,1,1,29,29,29,29,1,29,29,29,14,2,1,20,1,4,
			4,1,29,29,29,1,1,1,1,1,29,29,29,29,29,29,29,29,29,29,1,29,29,29,14,2,2,2,1,4,
			4,1,29,29,29,1,1,1,1,1,29,29,29,29,29,29,29,29,29,29,1,29,29,29,14,2,2,2,1,4,
			4,9,29,29,29,29,29,1,1,1,1,29,29,29,29,29,29,29,29,1,1,29,29,29,14,2,2,2,1,4,
			4,9,29,29,29,29,29,29,1,1,1,1,1,1,1,1,1,1,1,1,1,29,29,29,14,2,2,2,1,4,
			4,9,1,29,29,29,29,29,29,1,1,1,1,20,20,20,20,20,1,1,1,29,29,29,14,2,2,1,1,4,
			4,33,1,1,1,1,29,29,29,29,1,1,1,20,20,20,20,20,20,20,1,29,29,29,14,2,1,9,25,4,
			4,33,9,9,1,1,1,29,29,29,29,1,1,1,1,1,20,20,20,20,1,29,29,29,14,9,1,1,25,4,
			4,33,33,33,1,9,9,1,29,29,29,29,1,1,1,1,1,1,1,1,1,29,29,29,14,1,1,25,25,4,
			4,33,33,33,33,33,1,1,1,29,29,29,29,29,29,29,29,29,29,29,29,29,29,29,14,1,25,25,25,4,
			4,33,33,33,33,33,1,1,1,1,29,29,29,29,29,29,29,29,29,29,29,29,29,29,14,1,25,25,25,4,
			4,33,33,33,33,33,33,1,1,1,1,29,29,29,29,29,29,29,29,29,29,29,29,14,14,25,25,25,25,4,
			4,33,33,33,33,33,33,33,33,9,1,1,1,1,1,1,1,1,9,9,1,9,9,14,25,25,25,25,25,4,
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