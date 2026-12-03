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

public class 洞穴1 extends Level {

	
	{
		color1 = 0x4b4337;
		color2 = 0xb89e6d;
	}

	@Override
	public String tilesTex() {
		return Assets.Environment.TILES_CAVES;
	}

	@Override
	public String waterTex() {
		return Assets.Environment.WATER_CAVES;
	}

	public static final String[] CAVES_TRACK_LIST
			= new String[]{Assets.Music.CAVES_1, Assets.Music.CAVES_2, Assets.Music.CAVES_2,
						   Assets.Music.CAVES_1, Assets.Music.CAVES_3, Assets.Music.CAVES_3};
	public static final float[] CAVES_TRACK_CHANCES = new float[]{1f, 1f, 0.5f, 0.25f, 1f, 0.5f};

	public void playLevelMusic(){
		if (Ghost.Quest.active()||Statistics.amuletObtained){
			if (Statistics.amuletObtained && Dungeon.depth == 1){
				Music.INSTANCE.play(Assets.Music.THEME_FINALE,true);
			} else {
				Music.INSTANCE.play(Assets.Music.CAVES_TENSE, true);
			}
		} else {
			Music.INSTANCE.playTracks(CAVES_TRACK_LIST, CAVES_TRACK_CHANCES, false);
		}
	}
	//形状A直道 21×7（width=21, height=7）路宽3+水坑装饰
	private static short[] 塔防图 = {
			4,4,4,12,12,4,4,4,4,4,4,12,4,4,12,4,4,4,4,4,12,12,12,12,12,4,4,4,4,4,
			4,12,26,14,14,14,14,12,12,14,14,14,14,14,14,14,14,14,14,0,0,12,12,1,1,1,1,12,12,12,
			4,12,12,2,20,20,20,1,0,0,0,0,0,0,0,0,0,0,0,2,2,2,1,1,20,1,1,20,1,4,
			4,33,2,2,20,1,1,1,1,0,14,14,14,14,14,14,14,0,2,2,1,1,1,1,1,1,7,1,1,12,
			4,0,2,2,1,1,1,1,1,14,14,14,14,14,14,14,14,14,2,1,1,20,20,1,1,1,1,2,2,12,
			4,14,2,1,1,0,1,1,20,14,14,0,1,1,1,0,14,14,2,1,1,0,0,0,0,1,2,2,0,12,
			4,14,1,1,1,0,1,1,20,14,14,1,1,1,1,1,14,14,1,20,1,0,14,14,0,0,2,0,0,4,
			12,14,1,20,1,0,1,1,20,1,1,1,1,1,20,1,1,1,1,1,1,0,14,14,14,0,0,0,14,4,
			12,14,1,1,1,0,1,1,1,1,2,2,2,1,1,1,1,1,1,1,1,0,14,14,14,14,14,14,14,4,
			12,12,1,1,1,14,14,1,2,2,2,2,0,0,0,1,1,20,1,1,0,0,14,14,14,14,14,14,14,4,
			4,26,2,1,1,14,14,0,14,14,14,14,14,14,14,14,14,14,14,14,14,0,0,0,0,0,0,0,26,4,
			4,14,2,2,1,0,0,0,14,14,14,14,14,14,14,14,14,14,14,14,14,0,0,1,0,0,20,0,12,4,
			4,14,2,2,1,1,0,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,0,1,1,1,20,20,25,4,
			4,14,2,20,1,1,1,1,1,1,20,2,2,2,2,2,1,1,1,1,1,1,1,1,1,1,1,1,1,4,
			12,33,33,1,1,20,1,1,1,1,1,1,2,2,20,1,1,1,1,1,1,1,1,20,1,1,8,1,2,4,
			4,12,0,0,1,1,1,20,20,1,1,1,1,1,1,1,1,20,1,20,20,1,1,1,1,1,1,2,2,4,
			4,12,12,26,14,14,14,14,12,12,26,14,14,14,14,14,14,14,0,14,14,14,12,12,12,2,2,2,12,12,
			4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,



	};
	@Override
	protected boolean build() {

		setSize(30, 18);

		for (int i = 0; i < 塔防图.length; i++){
			 map[i] = 塔防图[i];
		}

		for (int i=0; i < 18; i++) {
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