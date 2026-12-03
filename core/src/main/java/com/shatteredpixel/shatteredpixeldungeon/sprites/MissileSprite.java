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

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.GnollGeomancer;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Evan破碎之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.小吞噬怪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.岩祖拳头;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.彩虹猫;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.拳击手套;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.杰克南瓜;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.真吸血刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.神圣长枪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.符箓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.Dart;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.mis.魔法箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Trident;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.下界合金剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Glaive;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.匕首;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Sword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.吸血刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.回旋之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.HeavyBoomerang;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.圣剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.大肉棒;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.奇袭终刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.妖刀村正;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.寒冰镖;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.寒冰鱼剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.小刺;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Greatsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.巨斧;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.子弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.枪支子弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.炮弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.彩虹猫之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.BattleAxe;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.WarHammer;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.手里剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.无头骑士剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.无尽之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.无影剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.无限之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.星怒;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.昼光;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.晶裂;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.暗夜之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.AssassinsBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.木棍;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.未知武器;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.末地烛剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Cudgel;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.枪械;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Katana;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.MagesStaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Bolas;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.流火;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.海神三叉戟;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.火焰剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.炼狱铲;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.玉龙;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.真铜短剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.短剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.破败王剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Mace;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.碎缘剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.碧蓝巨剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.RunicBlade;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.糖棒剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.细剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.臻冰刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Kunai;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.英雄断剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.草剃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.菱形刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.蘑菇长矛;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.虚哭神去;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.蜜剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.血荆棘;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.裂天剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.言刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.诅咒之刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.轮刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.重锤;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.金铲铲;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.钻石剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Quarterstaff;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.铜钱剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.锯齿剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.锯齿匕首;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.镜刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.Longsword;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.长矛;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.附魔之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.隐名刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.雷神锤;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.雷霆大戟把;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.饮血之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.骨刀;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.魄罗;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.魔刀千刃;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.黑暗剑;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.坠牢之星;
import com.shatteredpixel.shatteredpixeldungeon.tiles.DungeonTilemap;
import com.watabou.noosa.Image;
import com.watabou.noosa.Visual;
import com.watabou.noosa.tweeners.PosTweener;
import com.watabou.noosa.tweeners.Tweener;
import com.watabou.utils.Callback;
import com.watabou.utils.PointF;

import java.util.HashMap;


public class MissileSprite extends ItemSprite implements Tweener.Listener {

	private static final float SPEED	= 1;
	
	private Callback callback;

	//本次飞行使用的位移tweener。sprite中途被kill时tweener不会自己停（跑完才自杀），
	//残留的旧tweener会在recycle复用后继续拽位置、提前触发新回调（回合被瞬间结算）或把刚revive的sprite再kill（隐形弹）
	private PosTweener tweener;
	
	public void reset( int from, int to, Item item, Callback listener ) {
		reset(Dungeon.level.solid[from] ? DungeonTilemap.raisedTileCenterToWorld(from) : DungeonTilemap.tileCenterToWorld(from),
				Dungeon.level.solid[to] ? DungeonTilemap.raisedTileCenterToWorld(to) : DungeonTilemap.tileCenterToWorld(to),
				item, listener);
	}

	public void reset( Visual from, int to, Item item, Callback listener ) {
		reset(from.center(),
				Dungeon.level.solid[to] ? DungeonTilemap.raisedTileCenterToWorld(to) : DungeonTilemap.tileCenterToWorld(to),//raisedTileCenterToWorld
				item, listener );
	}//修复可能的弹道高度问题

	public void reset( int from, Visual to, Item item, Callback listener ) {
		reset(Dungeon.level.solid[from] ? DungeonTilemap.raisedTileCenterToWorld(from) : DungeonTilemap.tileCenterToWorld(from),//raisedTileCenterToWorld
				to.center(),
				item, listener );
	}

	public void reset( Visual from, Visual to, Item item, Callback listener ) {
		reset(from.center(), to.center(), item, listener );
	}

	public void reset( PointF from, PointF to, Item item, Callback listener) {
		revive();

		if (item == null)   view(0, null);
		else                view( item );

	setup( from,
			to,
			item,
			listener );

		//弹体带scale(缩小=1/2、1/4)时 width() 是缩放后的尺寸，真中心在 x+origin.x/y+origin.y
		//（origin=未缩放帧中心，旋转/缩放都绕它转，中心不变）
		//pos(Visual,x,y,w,h)：emit点=target.x+偏移 且 Emitter 每次发射都实时读 target，全程跟随弹体
		if (emitter != null) {
			emitter.pos( this, origin.x, origin.y, 0, 0 );
		}
	}
	
	private static final int DEFAULT_ANGULAR_SPEED = 720;
	
	//public：飞行物等其它渲染类共用这张表（按物品类型取自转速度）
	public static final HashMap<Class<?extends Item>, Integer> ANGULAR_SPEEDS = new HashMap<>();
	static {

		ANGULAR_SPEEDS.put(小刺.class,0);
		ANGULAR_SPEEDS.put(Kunai.class,0);
		ANGULAR_SPEEDS.put(Trident.class,0);
		ANGULAR_SPEEDS.put(吸血刀.class,0);
		
		ANGULAR_SPEEDS.put(短剑.class,0);
		ANGULAR_SPEEDS.put(MagesStaff.class,0);
		ANGULAR_SPEEDS.put(镜刃.class,0);
		ANGULAR_SPEEDS.put(铜钱剑.class,0);
		ANGULAR_SPEEDS.put(匕首.class,0);
		ANGULAR_SPEEDS.put(锯齿匕首.class,0);
		ANGULAR_SPEEDS.put(碧蓝巨剑.class,0);
		ANGULAR_SPEEDS.put(海神三叉戟.class,0);
		ANGULAR_SPEEDS.put(妖刀村正.class,0);
		ANGULAR_SPEEDS.put(大肉棒.class,0);
		ANGULAR_SPEEDS.put(重锤.class,0);
		ANGULAR_SPEEDS.put(炼狱铲.class,0);
		ANGULAR_SPEEDS.put(雷神锤.class,0);
		ANGULAR_SPEEDS.put(骨刀.class,0);
		ANGULAR_SPEEDS.put(菱形刀.class,0);
		ANGULAR_SPEEDS.put(魔刀千刃.class,0);
		ANGULAR_SPEEDS.put(Evan破碎之刃.class,0);
		ANGULAR_SPEEDS.put(裂天剑.class,0);
		ANGULAR_SPEEDS.put(虚哭神去.class,0);
		ANGULAR_SPEEDS.put(回旋之刃.class,0);
		ANGULAR_SPEEDS.put(未知武器.class,0);
		ANGULAR_SPEEDS.put(无影剑.class,0);
		ANGULAR_SPEEDS.put(锯齿剑.class,0);
		ANGULAR_SPEEDS.put(英雄断剑.class,0);
		ANGULAR_SPEEDS.put(Sword.class,0);
		ANGULAR_SPEEDS.put(Longsword.class,0);
		ANGULAR_SPEEDS.put(细剑.class,0);
		ANGULAR_SPEEDS.put(Greatsword.class,0);
		ANGULAR_SPEEDS.put(蘑菇长矛.class,0);
		ANGULAR_SPEEDS.put(木棍.class,0);
		ANGULAR_SPEEDS.put(Quarterstaff.class,0);
		ANGULAR_SPEEDS.put(无限之剑.class,0);
		ANGULAR_SPEEDS.put(昼光.class,0);
		ANGULAR_SPEEDS.put(末地烛剑.class,0);
		ANGULAR_SPEEDS.put(晶裂.class,0);
		ANGULAR_SPEEDS.put(附魔之剑.class,0);
		ANGULAR_SPEEDS.put(钻石剑.class,0);
		ANGULAR_SPEEDS.put(诅咒之刃.class,0);
		ANGULAR_SPEEDS.put(雷霆大戟把.class,0);
		ANGULAR_SPEEDS.put(隐名刀.class,0);
		ANGULAR_SPEEDS.put(暗夜之剑.class,0);
		ANGULAR_SPEEDS.put(长矛.class,0);
		ANGULAR_SPEEDS.put(Glaive.class,0);
		ANGULAR_SPEEDS.put(BattleAxe.class,0);
		ANGULAR_SPEEDS.put(金铲铲.class,0);
		ANGULAR_SPEEDS.put(寒冰鱼剑.class,0);
		ANGULAR_SPEEDS.put(玉龙.class,0);
		ANGULAR_SPEEDS.put(草剃.class,0);
		ANGULAR_SPEEDS.put(碎缘剑.class,0);
		ANGULAR_SPEEDS.put(臻冰刃.class,0);
		ANGULAR_SPEEDS.put(彩虹猫之刃.class,0);
		ANGULAR_SPEEDS.put(言刃.class,0);
		ANGULAR_SPEEDS.put(无尽之刃.class,0);
		ANGULAR_SPEEDS.put(蜜剑.class,0);
		ANGULAR_SPEEDS.put(火焰剑.class,0);
		ANGULAR_SPEEDS.put(真铜短剑.class,0);
		ANGULAR_SPEEDS.put(流火.class,0);
		ANGULAR_SPEEDS.put(下界合金剑.class,0);
		ANGULAR_SPEEDS.put(星怒.class,0);
		ANGULAR_SPEEDS.put(糖棒剑.class,0);
		ANGULAR_SPEEDS.put(无头骑士剑.class,0);
		ANGULAR_SPEEDS.put(饮血之剑.class,0);
		ANGULAR_SPEEDS.put(圣剑.class,0);
		ANGULAR_SPEEDS.put(黑暗剑.class,0);
		ANGULAR_SPEEDS.put(破败王剑.class,0);
		ANGULAR_SPEEDS.put(Mace.class,0);
		ANGULAR_SPEEDS.put(Cudgel.class,0);
		ANGULAR_SPEEDS.put(WarHammer.class,0);
		ANGULAR_SPEEDS.put(奇袭终刃.class,0);

		ANGULAR_SPEEDS.put(巨斧.class,0);
		ANGULAR_SPEEDS.put(Katana.class,0);
		ANGULAR_SPEEDS.put(RunicBlade.class,0);
		ANGULAR_SPEEDS.put(AssassinsBlade.class,0);
		ANGULAR_SPEEDS.put(血荆棘.class,0);

		ANGULAR_SPEEDS.put(ScorpioSprite.ScorpioShot.class,   0);

		ANGULAR_SPEEDS.put(枪械.发射物.class,0);

		ANGULAR_SPEEDS.put(炮弹.class,0);
		ANGULAR_SPEEDS.put(箭矢.class,0);
		ANGULAR_SPEEDS.put(枪支子弹.class,0);

		ANGULAR_SPEEDS.put(符箓.class,0);
		ANGULAR_SPEEDS.put(神圣长枪.class,0);
		ANGULAR_SPEEDS.put(魔法箭矢.class,0);
		ANGULAR_SPEEDS.put(拳击手套.class,0);
		ANGULAR_SPEEDS.put(杰克南瓜.class,0);
		ANGULAR_SPEEDS.put(岩祖拳头.class,0);
		ANGULAR_SPEEDS.put(彩虹猫.class,0);
		ANGULAR_SPEEDS.put(小吞噬怪.class,0);
		ANGULAR_SPEEDS.put(真吸血刀.class,0);
		ANGULAR_SPEEDS.put(Dart.class,0);

		//720 is default

		ANGULAR_SPEEDS.put(GnollGeomancer.Boulder.class,   90);
		
		ANGULAR_SPEEDS.put(HeavyBoomerang.class,1440);
		ANGULAR_SPEEDS.put(轮刃.class,1440);
		ANGULAR_SPEEDS.put(Bolas.class,1440);
		
		ANGULAR_SPEEDS.put(手里剑.class,2160);
		ANGULAR_SPEEDS.put(寒冰镖.class,2160);
		ANGULAR_SPEEDS.put(TenguSprite.TenguShuriken.class, 2160);
	}

	//TODO it might be nice to have a source and destination angle, to improve thrown weapon visuals
	private void setup( PointF from, PointF to, Item item, Callback listener ){

		originToCenter();

		//adjust points so they work with the center of the missile sprite, not the corner
		from.x -= width()/2;
		to.x -= width()/2;
		from.y -= height()/2;
		to.y -= height()/2;

		this.callback = listener;

		point( from );

		PointF d = PointF.diff( to, from );
		speed.set(d).normalize().scale(SPEED);

		//朝向/自转/缩放/速度全部走与飞行物共用的静态方法
		float speed = 弹道姿态( this, d, item, DEFAULT_ANGULAR_SPEED, SPEED );

		//必须存进字段（此前局部变量遮蔽字段，kill()永远停不掉旧tweener）
		tweener = new PosTweener( this, to, d.length() / speed );
		tweener.listener = this;
		parent.add( tweener );
	}

	//弹道姿态+速度共用方法（MissileSprite与飞行物共用，勿在两边重复写）：
	//按物品规则设置自转速度、贴图朝向（正上/正右/正左上/默认正右上）、左右翻转、枪弹半尺寸缩放
	//img:要设置的图片；d:飞行方向向量；item:可为null（走默认分支）
	//默认自转/基础速度由调用方传入；返回最终飞行速度（已乘弹道速度调整与双倍弹药）
	public static float 弹道姿态( Image img, PointF d, Item item, float 默认自转, float 基础速度 ){

		float angularSpeed = 默认自转;
		if (item != null) {
			for (Class<?extends Item> cls : ANGULAR_SPEEDS.keySet()){
				if (cls.isAssignableFrom(item.getClass())){
					angularSpeed = ANGULAR_SPEEDS.get(cls);
					break;
				}
			}
		}

		boolean 正上=false;
		boolean 正右=false;
		boolean 正左上=false;

		if (item instanceof 魄罗
				 ||item instanceof 拳击手套
				 ||item instanceof 杰克南瓜
				 ||item instanceof 彩虹猫
				 ||item instanceof 小吞噬怪
				 ||item instanceof 枪支子弹
				||item instanceof 枪械.发射物 子弹&&(
				子弹.子弹 instanceof 枪支子弹)
		)正右=true;
		else if (item instanceof 符箓
				 ||item instanceof GnollGeomancer.Boulder
				 ||item instanceof 骨刀
				 ||item instanceof 言刃
				 ||item instanceof 末地烛剑
				 ||item instanceof 血荆棘
				 ||item instanceof 真吸血刀
				 ||item instanceof 岩祖拳头
			)正上=true;
		else if (item instanceof 无尽之刃)正左上=true;

		if(正上){
			img.angle = 180 - (float)(Math.atan2( d.x, d.y ) / 3.1415926 * 180);
		}else if(正右){
			img.angle = 90 - (float)(Math.atan2( d.x, d.y ) / 3.1415926 * 180);
		}else if(正左上){
			img.angle = -135 - (float)(Math.atan2( d.x, d.y ) / 3.1415926 * 180);
		}else img.angle = 135 - (float)(Math.atan2( d.x, d.y ) / 3.1415926 * 180);
		//默认正右上角+135即正左

		if (d.x >= 0){
			img.flipHorizontal = false;
			img.updateFrame();
		} else {
			angularSpeed = -angularSpeed;
			if(正上) img.angle += 0;
			else if(正右) img.angle += 180;
			else if(正左上) img.angle -= 90;
			else img.angle += 90;
			//默认正右上角+90即正右
			img.flipHorizontal = true;
			img.updateFrame();
		}
		float 缩小=1;
		if(
			item.maximage!=-1||
			item instanceof 枪支子弹||
		   item instanceof 枪械.发射物 发射贴图&&
		   发射贴图.子弹 instanceof 枪支子弹)
			缩小/=1.5f;

		if(item instanceof 子弹||item instanceof 枪械.发射物 发射贴图&&
		   发射贴图.子弹 instanceof 子弹)
			缩小/=1.5f;

			img.scale.set(缩小);



		float speed = 基础速度;
		speed*=SPDSettings.弹道速度调整();
		if (item instanceof 枪械.发射物 发射贴图&&
			发射贴图.子弹 instanceof 箭矢
				|| item instanceof ScorpioSprite.ScorpioShot
				|| item instanceof TenguSprite.TenguShuriken
		){
			speed *= 2;
		}
		if(item instanceof 枪械.发射物 发射贴图&&
		   发射贴图.子弹 instanceof 子弹
		||item instanceof 坠牢之星
		) speed*=4;

		img.angularSpeed = angularSpeed;
		return speed;
	}

	@Override
	public void onComplete( Tweener tweener ) {
		//先取出并置空回调再kill，避免kill()里的补发逻辑重复执行
		Callback c = callback;
		callback = null;
		kill();
		if (c != null) {
			c.call();
		}
	}

	//卡回合保护：英雄投掷后处于busy状态，飞行结束的回调负责spendAndNext结束回合。
	//若sprite在飞行途中被kill/killAndErase（场景组清理等），回调将永远不会触发，英雄永久卡回合。
	//kill时补发未触发的回调；正常完成后callback已置空，不会重复执行
	@Override
	public void kill() {
		if (callback != null) {
			Callback c = callback;
			callback = null;
			c.call();
		}
		//停掉还在飞的tweener，防止recycle复用后被旧tweener拽位置/提前触发新回调
		if (tweener != null) {
			tweener.kill();
			tweener = null;
		}
		super.kill();
	}

	//场景销毁走的是destroy()而非kill()（Gizmo.destroy只清parent），
	//换层时飞行中的投掷回调会静默丢失→spendAndNext永不执行→卡回合。经kill()走同一补发逻辑
	@Override
	public void destroy() {
		kill();
		super.destroy();
	}
}
