

package com.shatteredpixel.shatteredpixeldungeon.items.rings;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 六神之戒 extends Ring {

	{
		icon = ItemSpriteSheet.Icons.六神之戒;
		buffClass = 六神.class;
		专属=true;
	}

	public String statsInfo() {
		if (isIdentified()){
			String info = Messages.get(this, "stats",
									   0.03f*soloBuffedBonus());
			if (isEquipped(Dungeon.hero) && soloBuffedBonus() != combinedBuffedBonus(Dungeon.hero)){
				info += "\n\n" + Messages.get(this, "combined_stats",
											  0.03f*combinedBuffedBonus(Dungeon.hero));
			}
			return info;
		} else {
			return Messages.get(this, "stats",.03f);
		}
	}

	public String upgradeStat1(int level){
		if (cursed && cursedKnown) level = Math.min(-1, level-6);
		return 0.03f*(level) + "倍";
	}
	
	@Override
	protected RingBuff buff( ) {
		return new 六神();
	}

	public static float 六神之力( Char target ){
		return 1+0.03f*getBuffedBonus(target, 六神.class);
	}
	
	public class 六神 extends RingBuff {
	}
}
