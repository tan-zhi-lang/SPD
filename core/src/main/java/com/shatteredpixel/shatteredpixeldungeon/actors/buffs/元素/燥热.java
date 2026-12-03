

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs.元素;

import com.shatteredpixel.shatteredpixeldungeon.Badges;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Chill;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FlavourBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.BuffIndicator;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Random;

public class 燥热 extends FlavourBuff implements Hero.Doom{

	public static final float DURATION = 10f;

	{
		type = buffType.NEGATIVE;
		announced = true;
	}

	@Override
	public boolean attachTo(Char target) {
		Buff.detach(target,Chill.class);

		//读档restore时Dungeon.level还没赋值，跳过附加伤害
		if(Dungeon.level!=null){
			float damage = Random.NormalFloat(4,12+Dungeon.真层数());

			target.damage(damage,this);
			target.damage(damage,this);
		}
		return super.attachTo(target);
	}

	//reduces speed by 10% for every turn remaining, capping at 50%
	public float speedFactor(){
		return Math.max(0.25f, 1 - cooldown()*0.05f);
	}

	@Override
	public int icon() {
		return BuffIndicator.燥热;
	}

	@Override
	public float iconFadePercent() {
		return Math.max(0, (DURATION - visualcooldown()) / DURATION);
	}

	@Override
	public void fx(boolean on) {
		if (on) target.sprite.add(CharSprite.State.燥热);
		else target.sprite.remove(CharSprite.State.燥热);
	}

	@Override
	public void onDeath() {

		Badges.validateDeathFromFire();

		Dungeon.fail( this );
		GLog.n(Messages.get(this,"ondeath"));
	}
	@Override
	public String desc() {
		return Messages.get(this, "desc", dispTurns(), Messages.decimalFormat("#.##", (1f-speedFactor())*100f));
	}
}
