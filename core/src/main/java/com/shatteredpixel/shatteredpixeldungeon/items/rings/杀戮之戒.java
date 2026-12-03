

package com.shatteredpixel.shatteredpixeldungeon.items.rings;

import static com.shatteredpixel.shatteredpixeldungeon.算法.kw2;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;

public class 杀戮之戒 extends Ring {

	{
		icon = ItemSpriteSheet.Icons.杀戮之戒;
		buffClass = 杀戮属性.class;
	}
	
	public String statsInfo() {
		if (isIdentified()){
			String info = Messages.get(this, "stats",
									   kw2(0.0002f*100*soloBuffedBonus()));
			if (isEquipped(Dungeon.hero) && soloBuffedBonus() != combinedBuffedBonus(Dungeon.hero)){
				info += "\n\n" + Messages.get(this, "combined_stats",
							  kw2(0.0002f*100*combinedBuffedBonus(Dungeon.hero)));
			}
			return info;
		} else {
			return Messages.get(this, "stats", kw2(0.0002f*100));
		}
	}

	public String upgradeStat1(int level){
		if (cursed && cursedKnown) level = Math.min(-1, level-6);
		return kw2(0.0002f*100*(level))+"%";
	}


	public static float 属性倍(Char target){
		return 0.0002f*getBuffedBonus( target, 杀戮属性.class);
	}

	@Override
	protected RingBuff buff( ) {
		return new 杀戮属性();
	}

	public class 杀戮属性 extends RingBuff {
	}

}
