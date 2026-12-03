package com.shatteredpixel.shatteredpixeldungeon.actors.buffs.机制;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.FlavourBuff;
import com.watabou.utils.Bundle;

import java.io.IOException;

public class 每45回合备份 extends FlavourBuff{
    @Override
    public boolean act(){
        if(count%45==0)
        if(Dungeon.符文("Boss阴到没边但是我能回档"))
            try {
                Dungeon.saveAll();
                Dungeon.备份回溯存档();
            } catch (
                    IOException e) {
                ShatteredPixelDungeon.reportException(e);
            }

        count++;
        spend( 1 );
        return true;
    }

    public int count = 0;
    private static final String COUNT = "count";

    @Override
    public void storeInBundle(Bundle bundle) {
        super.storeInBundle(bundle);
        bundle.put(COUNT, count);
    }

    @Override
    public void restoreFromBundle(Bundle bundle) {
        super.restoreFromBundle(bundle);
        count = bundle.getInt(COUNT);
    }
}