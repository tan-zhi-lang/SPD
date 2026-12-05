package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Bleeding;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.重生怪物之躯;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.watabou.utils.Random;

/**
 * 金手指「重生怪物」：开局随机变成另一种生物，并获得该生物的特性。
 * <p>变成哪种存在 {@link 重生怪物之躯} 这个常驻 buff 上，随存档保存；
 * 各条特性的数值集中在本类，Hero 的计算点只调用这里的取值方法。
 */
public final class 重生怪物 {

	//六种生物
	public static final String 白化老鼠		= "白化老鼠";
	public static final String 下水道巨蛇	= "下水道巨蛇";
	public static final String 下水道螃蟹	= "下水道螃蟹";
	public static final String 史莱姆		= "史莱姆";
	public static final String 吸血蝙蝠		= "吸血蝙蝠";
	public static final String 矮人武僧		= "矮人武僧";

	public static final String[] 全部 = {
			白化老鼠,
			下水道巨蛇,
			下水道螃蟹,
			史莱姆,
			吸血蝙蝠,
			矮人武僧,
	};

	/** 白化老鼠：攻击 1/3 几率施加流血 */
	private static final int 老鼠流血分之一 = 3;

	/** 下水道巨蛇：闪避 x5 */
	private static final float 巨蛇闪避 = 5f;

	/** 下水道螃蟹：非水平移动 1 倍 */
	private static final float 螃蟹普通移速 = 1f;

	/** 下水道螃蟹：水平移动 x3 */
	private static final float 螃蟹水平移速 = 3f;

	/** 史莱姆：减伤公式的门槛，伤害越高减得越多 */
	private static final float 史莱姆减伤门槛 = 5f;

	/** 吸血蝙蝠：+40% 吸血 */
	private static final float 蝙蝠吸血 = 0.4f;

	/** 矮人武僧：+75% 攻速 */
	private static final float 武僧攻速 = 0.75f;

	/** 开局随机变成一种生物；已经变过就不动 */
	public static void 随机( Hero 英雄 ) {
		if (种类( 英雄 ) != null) return;
		Buff.affect( 英雄, 重生怪物之躯.class ).变( 全部[Random.Int( 全部.length )] );
	}

	/** 当前变成的生物；没开这条金手指时为 null */
	public static String 种类( Hero 英雄 ) {
		重生怪物之躯 躯 = 英雄.buff( 重生怪物之躯.class );
		if (躯 == null || 躯.种类.isEmpty()) return null;
		return 躯.种类;
	}

	/** 当前是不是指定生物 */
	public static boolean 是( Hero 英雄, String 生物 ) {
		return 生物.equals( 种类( 英雄 ) );
	}

	/** 攻击延迟倍率：矮人武僧 +75% 攻速 */
	public static float 攻击延迟倍率( Hero 英雄 ) {
		return 是( 英雄, 矮人武僧 ) ? 1f / (1f + 武僧攻速) : 1f;
	}

	/** 闪避倍率：下水道巨蛇 x5 */
	public static float 闪避倍率( Hero 英雄 ) {
		return 是( 英雄, 下水道巨蛇 ) ? 巨蛇闪避 : 1f;
	}

	/** 减伤：史莱姆的减伤机制 */
	public static int 减伤( Hero 英雄, Char 敌人, int 伤害 ) {
		if (敌人 == null || 伤害 <= 0 || !是( 英雄, 史莱姆 )) return 伤害;
		return Math.max( 1, Math.round( 固定衰减( 伤害, 史莱姆减伤门槛 ) ) );
	}

	/** 命中后的追加效果：白化老鼠流血、吸血蝙蝠吸血；伤害本身不变 */
	public static int 命中后( Hero 英雄, Char 敌人, int 伤害 ) {
		if (伤害 <= 0) return 伤害;

		String 生物 = 种类( 英雄 );
		if (生物 == null) return 伤害;

		if (白化老鼠.equals( 生物 ) && 敌人 != null && 敌人.isAlive()
				&& Random.Int( 老鼠流血分之一 ) == 0) {
			Buff.affect( 敌人, Bleeding.class ).set( 伤害 );
		}

		if (吸血蝙蝠.equals( 生物 )) {
			int 回血 = Math.round( 伤害 * 蝙蝠吸血 );
			if (回血 > 0) 英雄.HP = Math.min( 英雄.HT, 英雄.HP + 回血 );
		}

		return 伤害;
	}

	/** 记录这一步是不是水平移动，螃蟹的移速要用 */
	public static void 记录移动( Hero 英雄, int 目标格 ) {
		重生怪物之躯 躯 = 英雄.buff( 重生怪物之躯.class );
		if (躯 == null) return;
		躯.水平移动 = Math.abs( 目标格 - 英雄.pos ) == 1;
	}

	/** 移速倍率：下水道螃蟹水平移动 x3，其余情况 1 倍 */
	public static float 移速倍率( Hero 英雄 ) {
		重生怪物之躯 躯 = 英雄.buff( 重生怪物之躯.class );
		if (躯 == null || !下水道螃蟹.equals( 躯.种类 ) || !躯.水平移动) return 螃蟹普通移速;
		return 螃蟹水平移速;
	}

	/** 固定衰减：y=(门槛-1)+(sqrt(8(x-门槛+1)+1)-1)/2，未到门槛时不衰减 */
	private static float 固定衰减( float 值, float 门槛 ) {
		if (值 < 门槛) return 值;
		return (门槛 - 1f) + (float)((Math.sqrt( 8f * (值 - (门槛 - 1f)) + 1f ) - 1f) / 2f);
	}

	private 重生怪物() {
	}
}
