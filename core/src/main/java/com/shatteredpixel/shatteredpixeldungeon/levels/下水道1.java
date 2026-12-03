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

public class 下水道1 extends Level {

	
	{
		color1 = 0x534f3e;
		color2 = 0xb9d661;
	}
	
	@Override
	public String tilesTex() {
		return Assets.Environment.TILES_SEWERS;
	}
	
	@Override
	public String waterTex() {
		return Assets.Environment.WATER_SEWERS;
	}
	
	public static final String[] SEWER_TRACK_LIST
			= new String[]{Assets.Music.SEWERS_1, Assets.Music.SEWERS_2, Assets.Music.SEWERS_2,
						   Assets.Music.SEWERS_1, Assets.Music.SEWERS_3, Assets.Music.SEWERS_3};
	public static final float[] SEWER_TRACK_CHANCES = new float[]{1f, 1f, 0.5f, 0.25f, 1f, 0.5f};
	
	public void playLevelMusic(){
		if (Ghost.Quest.active()||Statistics.amuletObtained){
			if (Statistics.amuletObtained && Dungeon.depth == 1){
				Music.INSTANCE.play(Assets.Music.THEME_FINALE,true);
			} else {
				Music.INSTANCE.play(Assets.Music.SEWERS_TENSE, true);
			}
		} else {
			Music.INSTANCE.playTracks(SEWER_TRACK_LIST, SEWER_TRACK_CHANCES, false);
		}
	}
	//形状A直道 19×7（width=19, height=7）
	//路宽3行(y=2,3,4=GRASS)，上下各1行 EMPTY_SP 摆位
	//出入口7在(3,1)，8在(3,17)，上下相邻3×3 全 EMPTY_SP
	private static short[] 塔防图 = {
			4,4,12,12,12,12,12,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,
			4,29,29,29,29,29,29,29,29,29,29,15,15,15,15,15,15,15,15,2,2,1,20,33,33,15,15,15,15,4,
			4,29,29,29,29,29,29,29,29,29,2,15,15,15,15,15,2,2,1,29,29,29,29,29,29,29,20,15,15,4,
			4,29,29,29,8,29,29,29,29,29,2,2,15,15,15,2,2,1,29,29,29,29,29,29,29,29,29,1,15,4,
			4,29,29,29,29,29,29,29,29,2,2,15,15,15,15,2,20,29,29,29,29,29,29,29,29,29,29,29,15,4,
			4,29,29,29,29,29,29,29,1,20,1,1,15,1,2,2,1,29,29,29,29,1,1,1,29,29,29,29,2,4,
			4,29,29,29,29,29,1,1,1,1,1,1,1,1,1,1,1,29,29,29,1,2,2,15,1,29,29,29,2,4,
			4,29,29,29,29,1,20,1,29,29,29,29,29,29,1,20,2,29,29,29,2,9,15,15,1,29,29,29,15,4,
			4,1,29,29,29,2,2,29,29,29,29,29,29,29,29,1,2,29,29,29,2,2,1,2,2,29,29,29,9,4,
			4,20,29,29,29,2,1,29,29,29,29,29,29,29,29,15,15,29,29,29,9,2,29,9,1,29,29,29,33,4,
			4,1,29,29,29,15,15,29,29,29,1,1,29,29,29,15,1,29,29,29,15,1,29,29,9,29,29,29,33,4,
			4,33,29,29,29,29,29,29,29,29,1,20,29,29,29,29,29,29,29,29,15,9,29,29,29,29,29,29,29,4,
			4,33,29,29,29,29,29,29,29,29,1,2,29,29,29,29,29,29,29,29,15,29,29,29,29,29,7,29,29,4,
			4,15,1,29,29,29,29,29,29,1,2,2,1,29,29,29,29,29,29,15,15,29,29,29,29,29,29,29,29,4,
			4,15,2,2,1,1,20,1,1,2,15,15,1,1,20,1,1,1,15,15,15,29,29,29,0,29,29,29,29,4,
			4,15,15,15,2,2,2,15,15,15,15,15,15,15,2,2,15,15,15,15,15,29,29,0,0,29,29,0,29,4,
			4,15,15,15,15,15,15,15,15,15,15,15,15,15,15,33,33,15,15,15,29,29,0,0,0,0,0,0,0,4,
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