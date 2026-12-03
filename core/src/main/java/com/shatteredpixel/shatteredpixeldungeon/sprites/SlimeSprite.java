/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.sprites;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.watabou.noosa.Game;
import com.watabou.noosa.TextureFilm;

import java.util.HashMap;


public class SlimeSprite extends MobSprite {

	//层级配色表(hardlight乘法染色)：0绿/1红/2蓝/3黄/4粉/5黑/6白/7紫/8深灰/9灰色/10彩虹/11陶瓷
	//null=本色(1,1,1)
	private static final float[][] 颜色表={
			null,
			{1,0,0},
			{0,0,1},
			{1,1,0},
			{1,0.5f,1},
			{0,0,0},
			{1,1,1},
			{1,0,1},
			{0.25f,0.25f,0.25f},
			{0.5f,0.5f,0.5f},
			null,
			{0.85f,0.42f,0.15f}
	};
	private static final HashMap<Class,Integer> 层级表=new HashMap<>();
	static{
		层级表.put(SlimeSprite.class,0);
		层级表.put(红.class,1);
		层级表.put(蓝.class,2);
		层级表.put(黄.class,3);
		层级表.put(粉.class,4);
		层级表.put(黑.class,5);
		层级表.put(白.class,6);
		层级表.put(紫.class,7);
		层级表.put(深灰.class,8);
		层级表.put(灰色.class,9);
		层级表.put(彩虹.class,10);
		层级表.put(陶瓷.class,11);
	}

	//当前层级配色，update()逐帧用hardlight重加，不会被受击flash的resetColor洗掉
	protected int tier=0;
	private float hue=0f;

	public SlimeSprite() {
		super();
		
		texture( Assets.Sprites.SLIME );
		
		TextureFilm frames = new TextureFilm( texture, 14, 12 );
		
		idle = new Animation( 3, true );
		idle.frames( frames, 0, 1, 1, 0 );
		
		run = new Animation( 10, true );
		run.frames( frames, 0, 2, 3, 3, 2, 0 );
		
		attack = new Animation( 15, false );
		attack.frames( frames, 2, 3, 4, 6, 5 );
		
		die = new Animation( 10, false );
		die.frames( frames, 0, 5, 6, 7 );
		
		play(idle);
	}

	//参考阵法动画updateTier：原地换层级配色，不重建sprite
	public void updateTier(int t){
		tier=t;
	}

	public static int tierOf(Class<?> c){
		Integer i=层级表.get(c);
		return i==null?-1:i;
	}

	@Override
	public void update() {
		float[] c;
		if(tier==10){
			hue +=Game.elapsed*0.5f; // 旋转速度
			if (hue > 1f) hue -= 1f;
			int i = (int)(hue * 6) % 6;
			float f = hue * 6 - (int)(hue * 6);
			switch (i){
				case 0: c=new float[]{1,f,0}; break;
				case 1: c=new float[]{1-f,1,0}; break;
				case 2: c=new float[]{0,1,f}; break;
				case 3: c=new float[]{0,1-f,1}; break;
				case 4: c=new float[]{f,0,1}; break;
				default: c=new float[]{1,0,1-f}; break;
			}
		}else{
			c=颜色表[tier];
		}
		//加色通道逐帧重加：被受击flash的resetColor洗掉后下一帧自动恢复
		if(c==null)hardlight(1,1,1);
		else color(c[0],c[1],c[2]);
		super.update();
	}

	@Override
	public int blood() {
		return 0xFF88CC44;
	}

	public static class 红 extends SlimeSprite {
		{
			tier=1;
		}
	}
	public static class 蓝 extends SlimeSprite {
		{
			tier=2;
		}
	}
	public static class 黄 extends SlimeSprite {
		{
			tier=3;
		}
	}
	public static class 粉 extends SlimeSprite {
		{
			tier=4;
		}
	}
	public static class 黑 extends SlimeSprite {
		{
			tier=5;
		}
	}
	public static class 白 extends SlimeSprite {
		{
			tier=6;
		}
	}
	public static class 紫 extends SlimeSprite {
		{
			tier=7;
		}
	}
	public static class 深灰 extends SlimeSprite {
		{
			tier=8;
		}
	}

	public static class 灰色 extends SlimeSprite {
		{
			tier=9;
		}
	}
	public static class 彩虹 extends SlimeSprite {
		{
			tier=10;
		}
	}
	public static class 陶瓷 extends SlimeSprite {
		{
			tier=11;
		}
	}
}
