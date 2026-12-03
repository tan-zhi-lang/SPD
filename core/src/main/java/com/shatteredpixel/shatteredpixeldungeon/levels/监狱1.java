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

public class 监狱1 extends Level {

	
	{
		color1 = 0x615f56;
		color2 = 0xc9b675;
	}

	@Override
	public String tilesTex() {
		return Assets.Environment.TILES_PRISON;
	}

	@Override
	public String waterTex() {
		return Assets.Environment.WATER_PRISON;
	}

	public static final String[] PRISON_TRACK_LIST
			= new String[]{Assets.Music.PRISON_1, Assets.Music.PRISON_2, Assets.Music.PRISON_2,
						   Assets.Music.PRISON_1, Assets.Music.PRISON_3, Assets.Music.PRISON_3};
	public static final float[] PRISON_TRACK_CHANCES = new float[]{1f, 1f, 0.5f, 0.25f, 1f, 0.5f};

	public void playLevelMusic(){
		if (Ghost.Quest.active()||Statistics.amuletObtained){
			if (Statistics.amuletObtained && Dungeon.depth == 1){
				Music.INSTANCE.play(Assets.Music.THEME_FINALE,true);
			} else {
				Music.INSTANCE.play(Assets.Music.PRISON_TENSE, true);
			}
		} else {
			Music.INSTANCE.playTracks(PRISON_TRACK_LIST, PRISON_TRACK_CHANCES, false);
		}
	}
	//形状A直道 19×7（width=19, height=7）路宽3+水坑
	private static short[] 塔防图 = {
			4,4,12,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,12,4,4,4,4,
			4,20,20,20,20,1,1,1,9,9,9,9,1,1,1,1,1,1,1,1,1,1,1,33,33,33,33,33,33,4,
			4,20,7,20,20,20,20,20,1,9,1,20,20,20,20,20,20,20,20,20,20,20,20,11,11,11,11,11,33,4,
			4,20,20,20,20,20,20,20,20,1,20,20,20,20,20,20,20,20,20,20,20,20,20,11,11,11,11,11,33,4,
			4,20,20,20,20,20,20,20,20,1,20,20,20,20,20,20,20,20,20,20,20,20,20,11,11,8,11,11,33,12,
			4,1,1,1,14,14,20,20,20,1,20,20,20,14,14,14,1,9,9,1,1,14,14,11,11,11,11,11,33,4,
			4,33,1,1,14,14,20,20,20,1,20,20,20,14,14,14,1,1,9,9,9,14,14,11,11,11,11,11,33,4,
			4,33,1,1,20,20,20,20,20,1,20,20,20,14,14,14,1,1,1,1,1,14,14,1,1,1,1,1,1,4,
			4,33,1,20,20,20,20,20,20,1,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,1,1,4,
			4,33,20,20,20,20,20,20,20,1,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,1,4,
			4,1,20,20,20,20,20,20,9,9,1,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,1,4,
			4,1,20,20,20,1,1,9,14,14,1,1,1,14,14,14,14,1,9,9,9,1,1,14,14,20,20,20,33,4,
			4,1,20,20,20,1,9,9,14,14,9,1,1,14,14,14,14,1,1,1,9,9,9,14,14,20,20,20,33,4,
			4,1,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,33,4,
			4,1,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,1,4,
			4,1,1,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,1,1,4,
			4,25,1,1,1,1,1,9,9,9,1,1,1,33,33,33,33,1,1,1,1,1,1,1,1,1,1,1,25,4,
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