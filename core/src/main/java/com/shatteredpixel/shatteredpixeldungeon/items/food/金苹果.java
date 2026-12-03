

package com.shatteredpixel.shatteredpixeldungeon.items.food;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.AllyBuff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Healing;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Hunger;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.LostInventory;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.effects.CellEmitter;
import com.shatteredpixel.shatteredpixeldungeon.effects.Speck;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.永生秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.Waterskin;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite.Glowing;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Bundle;

import java.util.ArrayList;

public class 金苹果 extends Food{

	public static final String AC_BLESS = "BLESS";
	private boolean blessed = false;

	{
		image = ItemSpriteSheet.金苹果;
		energy =Hunger.STARVING;

		//You tell the ankh no, don't revive me, and then it comes back to revive you again in another run.
		//I'm not sure if that's enthusiasm or passive-aggression.

		物品 = true;
	}

	@Override
	public boolean 黄底色(){
		return blessed;
	}
	@Override
	public boolean 金光(){
		if(blessed)return false;
		return true;
	}

	@Override
	public boolean 彩光(){
		return blessed;
	}

	
	@Override
	public ArrayList<String> actions( Hero hero ) {
		ArrayList<String> actions = super.actions(hero);
		Waterskin Waterskin = hero.belongings.getItem(Waterskin.class);
		永生秘药 永生秘药 = hero.belongings.getItem(永生秘药.class);
		if (((Waterskin != null && Waterskin.isFull())||(永生秘药 != null)) && !blessed)
			actions.add( AC_BLESS );

		return actions;
	}

	@Override
	protected void satisfy(Hero hero) {
		for (Buff b : hero.buffs()){
			if(b.type==Buff.buffType.NEGATIVE&&!(b instanceof AllyBuff)&&!(b instanceof LostInventory)){
				b.detach();
			}
		}
		float 治疗=0.45f*2;
		if(isBlessed()){
			hero.belongings.uncurseEquipped();
			治疗*=2;
		}
		Healing healing = Buff.affect(hero,Healing.class);
		healing.setHeal(hero.HT(治疗), 0.45f/3f, 0);

		super.satisfy(hero);
		}
	@Override
	public void execute( final Hero hero, String action ) {

		super.execute( hero, action );

		if (action.equals( AC_BLESS )) {

			Waterskin Waterskin = hero.belongings.getItem(Waterskin.class);
			永生秘药 永生秘药 = hero.belongings.getItem(永生秘药.class);
			if (Waterskin != null&&Waterskin.isFull()||永生秘药!=null){
				blessed = true;
				if(Waterskin != null&&Waterskin.isFull())
					Waterskin.empty();
				else if(永生秘药!=null)
					永生秘药.detach(hero.belongings.backpack);

				GLog.绿(Messages.get(this,"bless"));
				hero.spend( 1f );
				hero.busy();


				Sample.INSTANCE.play( Assets.Sounds.DRINK );
				CellEmitter.get(hero.pos).start(Speck.factory(Speck.LIGHT), 0.2f, 3);
				hero.sprite.operate( hero.pos );
			}
		}
	}
	
	@Override
	public String name(){
		if (blessed)
			return "附魔"+super.name();
		else
			return super.name();
	}
	
	@Override
	public String desc() {
		if (blessed)
			return Messages.get(this, "desc_blessed");
		else
			return super.desc();
	}

	public boolean isBlessed(){
		return blessed;
	}

	public void bless(){
		blessed = true;
	}

	private static final Glowing WHITE = new Glowing( 0xFFFFCC );

	@Override
	public Glowing glowing() {
		return isBlessed() ? WHITE : null;
	}

	private static final String BLESSED = "blessed";

	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put( BLESSED, blessed );
	}

	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		blessed	= bundle.getBoolean( BLESSED );
	}
	
	@Override
	public int value() {
		return 50 * quantity;
	}
}
