

package com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制;

import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.watabou.utils.Bundle;

public class 每回合受伤 extends Buff{

	{
		type = buffType.NEGATIVE;
		announced = true;
	}
	
	protected float dmg;
	protected float count;

	//used in specific cases where the source of the bleed is important for death logic
	private Class source;

	public float level(){
		return dmg;
	}
	
	private static final String DMG= "dmg";
	private static final String COUNT= "count";
	private static final String SOURCE	= "source";
	
	@Override
	public void storeInBundle( Bundle bundle ) {
		super.storeInBundle( bundle );
		bundle.put(DMG,dmg);
		bundle.put(COUNT,count);
		bundle.put( SOURCE, source );
	}
	
	@Override
	public void restoreFromBundle( Bundle bundle ) {
		super.restoreFromBundle( bundle );
		dmg= bundle.getFloat(DMG);
		count= bundle.getFloat(COUNT);
		source = bundle.getClass( SOURCE );
	}
	
	public void set( float dmg ,float count ) {
		set( dmg,count, null );
	}

	public void set( float dmg,float count, Class source ){
		this.dmg+=dmg;
		this.count+=count;
		this.source = source;
	}

	public void extend( float amount ) {
		dmg+= amount;
	}

	@Override
	public String iconTextDisplay() {
		return Math.round(dmg)+"";
	}
	
	@Override
	public boolean act() {
		if (target.isAlive()) {

			float dmg =this.dmg;
			if (dmg > 0) {
				target.damage( dmg, this );
				if(dmg<=1){
					target.damage(this.dmg,this);//防止多余计算
					this.dmg=0;
					detach();
				}
				
				spend( TICK );
			} else {
				detach();
			}
			
		} else {
			
			detach();
			
		}
		
		return true;
	}
}
