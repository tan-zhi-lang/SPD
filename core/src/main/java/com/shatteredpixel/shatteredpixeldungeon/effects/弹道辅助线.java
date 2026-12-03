package com.shatteredpixel.shatteredpixeldungeon.effects;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Invisibility;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制.被发现;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;
import com.shatteredpixel.shatteredpixeldungeon.mechanics.Ballistica;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.gltextures.TextureCache;
import com.watabou.noosa.Group;
import com.watabou.noosa.Image;
import com.watabou.utils.PointF;

import java.util.ArrayList;

//参考BlobBorder的图片池方式：英雄到每个视野内敌人之间画一条静止的实线
//定位旋转采用Beam的画线方式（与MissileSprite.setup同为起止点定位思路），用带alpha的纯色纹理拉伸
public class 弹道辅助线 extends Group {

	//createSolid按ARGB->RGBA轮转，必须自带alpha通道，否则纹理全透明
	private static final int COLOR = 0xFFFF5544;

	private int lastHeroPos = -1;
	private final ArrayList<Integer> lastTargets = new ArrayList<>();
	private final ArrayList<Integer> targets = new ArrayList<>();
	private final ArrayList<Image> lines = new ArrayList<>();
	private int used = 0;

	public 弹道辅助线() {
		super();
	}

	@Override
	public void update() {
		super.update();
		if (!SPDSettings.弹道辅助()||Dungeon.hero==null||Dungeon.level==null) {
			return;
		}
		//收集当前视野内的敌人位置
		//本方法跑在渲染线程，Actor线程会并发增删mobs与buffs（LinkedHashSet），
		//直接遍历会ConcurrentModificationException：mobs用快照遍历，buff读加Char锁（add/remove是synchronized实例方法）
		targets.clear();
		try {
			Mob[] snapshot = Dungeon.level.mobs.toArray( new Mob[0] );
			for (Mob mob : snapshot) {
				if (mob == null || mob.alignment != Char.Alignment.ENEMY
					|| mob.hasbuff(Invisibility.class)
					|| mob.NEIGHBOURS8( Dungeon.hero )
//					|| Dungeon.hero.攻击范围( mob )
				) {
					continue;
				}
				boolean seen;
				synchronized (mob) {
					seen = Dungeon.level.heroFOV[mob.pos] ||
						   mob.hasbuff( 被发现.class );
				}
				if (seen) {
					targets.add( mob.pos );
				}
			}
		} catch (Exception e) {
			//与Actor线程竞态：丢弃本帧，下一帧重算
			return;
		}
		//英雄移动或敌人进出视野/移动时才重建
		if (Dungeon.hero.pos != lastHeroPos ||
			!targets.equals( lastTargets )) {
			lastHeroPos = Dungeon.hero.pos;
			lastTargets.clear();
			lastTargets.addAll( targets );
			rebuild();
		}
	}

	private Image line( int used ) {
		while (lines.size() <= used) {
			Image img = new Image( TextureCache.createSolid( COLOR ) );
			add( img );
			lines.add( img );
		}
		return lines.get( used );
	}

	private void rebuild() {
		used = 0;
		PointF from = DungeonTilemap.tileCenterToWorld( Dungeon.hero.pos );

		for (int pos : targets) {
			//与弹道一样被阻挡：用PROJECTILE弹道计算，被墙/角色挡住时只画到阻挡点
			Ballistica bolt = new Ballistica( Dungeon.hero.pos, pos, Ballistica.PROJECTILE );
			PointF to = DungeonTilemap.tileCenterToWorld( bolt.collisionPos );

			if(Actor.findChar(bolt.collisionPos)==null)continue;
//			if(Dungeon.hero.水平移动(bolt.collisionPos))continue;
//			if(Dungeon.hero.垂直移动(bolt.collisionPos))continue;

			float dx = to.x - from.x;
			float dy = to.y - from.y;
			if (dx * dx + dy * dy < 1) {
				continue;
			}

			Image l = line( used++ );
			l.visible = true;
			//起点为旋转原点，旋转指向目标，x方向缩放为距离
			l.origin.set( 0, 0.5f );
			l.x = from.x;
			l.y = from.y - 0.5f;
			l.angle = (float)(Math.atan2( dy, dx ) * 180 / Math.PI);
			l.scale.set( (float)Math.sqrt( dx * dx + dy * dy ), 1 );
		}

		for (int k = used; k < lines.size(); k++) {
			lines.get( k ).visible = false;
		}
	}
}
