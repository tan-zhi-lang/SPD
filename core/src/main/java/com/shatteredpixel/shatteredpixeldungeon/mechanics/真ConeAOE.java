

package com.shatteredpixel.shatteredpixeldungeon.mechanics;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.watabou.utils.GameMath;
import com.watabou.utils.Point;
import com.watabou.utils.PointF;
import com.watabou.utils.Random;

import java.util.ArrayList;

//真ConeAOE:按发数在扇形内均匀生成射线,目标点允许完全重复。
//父类ConeAOE用LinkedHashSet去重目标格,近距离锥形内唯一格少,散射发数会缩水;
//本类先细扫描扇形外弧收集全部不同格(保持角向顺序),再按发数在扇形角度上均匀取目标角,
//映射到角度最近的弧格:弧上格子够多时每发不同格(弹道不重叠),格子不够时才重复落格(霰弹枪近距离弹丸密集)
//可选落点散布(单位:格):落点任意向随机,让同格多发也能散到相邻格,弹道不再整齐重叠
public class 真ConeAOE extends ConeAOE {

	public 真ConeAOE( Ballistica core, float degrees, int 发数 ){
		//散布随发数和角度自动调整:发数越多弹丸越密、角度越大覆盖越广,
		//随机偏移越大才能散开不重叠(90°时每发约0.2格,45°减半,135°加倍)
		this( core, degrees, 发数, 0.2f * 发数 * degrees / 90f );
	}

	public 真ConeAOE( Ballistica core, float degrees, int 发数, float 落点散布 ){
		//degrees传0让父类构造几乎空转(只扫1条),射线全部由本类按发数重新生成
		super( core, 0 );

		rays.clear();
		outerRays.clear();
		cells.clear();

		PointF fromP = 格中心(core.sourcePos);
		PointF toP = 格中心(core.collisionPos);

		float 中心角 = PointF.angle(fromP, toP)/PointF.G2R;
		float 半径 = PointF.distance(fromP, toP) + 0.5f;

		//每0.5°细扫描扇形外弧,收集有序的不同目标格及其首次出现角度
		ArrayList<Integer> 弧格 = new ArrayList<>();
		ArrayList<Float> 弧角 = new ArrayList<>();
		PointF scan = new PointF();
		Point scanInt = new Point();
		for (float a = 中心角 + degrees/2f; a >= 中心角 - degrees/2f; a -= 0.5f){
			scan.polar(a * PointF.G2R, 半径);
			scan.offset(fromP);
			scanInt.set(
					(int)GameMath.gate(0,(int)Math.floor(scan.x),Dungeon.level.width()-1),
					(int)GameMath.gate(0,(int)Math.floor(scan.y),Dungeon.level.height()-1));
			int cell = Dungeon.level.pointToCell(scanInt);
			if (!弧格.contains(cell)){
				弧格.add(cell);
				弧角.add(a);
			}
		}

		//按发数在扇形角度上均匀取目标角,再映射到角度最近(且不超出该角±扫步)的弧格
		int 格数 = 弧格.size();
		for (int i = 0; i < 发数; i++){
			float 目标角 = 发数 > 1
					? 中心角 - degrees/2f + degrees * i / (float)(发数 - 1)
					: 中心角;
			int idx = 0;
			float 最小差 = Float.MAX_VALUE;
			for (int j = 0; j < 格数; j++){
				float 差 = Math.abs(弧角.get(j) - 目标角);
				if (差 < 最小差){
					最小差 = 差;
					idx = j;
				}
			}
			int c = 弧格.get(idx);

			//落点 = 弧格中心 + 任意向×落点散布随机
			PointF 落点 = 格中心(c);
			落点.x += Random.Float( -落点散布, 落点散布 );
			落点.y += Random.Float( -落点散布, 落点散布 );

			//像素级散布反算回落格:同格多发可散到相邻格
			int 落格 = Dungeon.level.pointToCell(new Point(
					(int)GameMath.gate(0,(int)Math.floor(落点.x),Dungeon.level.width()-1),
					(int)GameMath.gate(0,(int)Math.floor(落点.y),Dungeon.level.height()-1)));

			//射线强制停在落格:core可能带WONT_STOP(路径穿到地图边缘),不加STOP_TARGET落点会飞过头
			Ballistica ray = new Ballistica(core.sourcePos, 落格, core.collisionProperties | Ballistica.STOP_TARGET);
			cells.addAll(ray.subPath(1, ray.dist));
			rays.add(ray);
			outerRays.add(ray);
		}
	}

	private PointF 格中心( int cell ){
		PointF p = new PointF(Dungeon.level.cellToPoint(cell));
		p.x += 0.5f;
		p.y += 0.5f;
		return p;
	}

}
