package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.ChampionEnemy;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.watabou.utils.Random;

/**
 * 金手指「英精英雄」：开局随机获得一种原版精英属性，长在英雄身上。
 * <p>六种都是原版 {@link ChampionEnemy} 的子类，伤害、闪避精准、减伤、近战距离、
 * 免疫等系数早已在 {@code Char} 里按 buff 统一结算，英雄身上同样生效；
 * 这里只负责挑一种挂上去，名字与说明见 actors.properties 里的 champions 条目。
 */
public final class 英精英雄 {

	/** 六种精英，和原版精英怪用的是同一套 buff */
	@SuppressWarnings("unchecked")
	private static final Class<? extends ChampionEnemy>[] 全部 = new Class[]{
			ChampionEnemy.Blazing.class,     //烈焰精英
			ChampionEnemy.Projecting.class,  //索敌精英
			ChampionEnemy.AntiMagic.class,   //敌法精英
			ChampionEnemy.Giant.class,       //巨型精英
			ChampionEnemy.Blessed.class,     //天佑精英
			ChampionEnemy.Growing.class,     //成长精英
	};

	/** 开局随机变成一种精英；已经有精英属性就不动 */
	public static void 随机( Hero 英雄 ) {
		if (英雄.buff( ChampionEnemy.class ) != null) return;
		Buff.affect( 英雄, 全部[Random.Int( 全部.length )] );
	}

	/** 当前是哪种精英；没有时为 null */
	public static ChampionEnemy 当前( Hero 英雄 ) {
		return 英雄.buff( ChampionEnemy.class );
	}

	private 英精英雄() {
	}
}
