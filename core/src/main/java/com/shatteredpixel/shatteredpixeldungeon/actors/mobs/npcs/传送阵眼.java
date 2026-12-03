

package com.shatteredpixel.shatteredpixeldungeon.actors.mobs.npcs;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.actors.Char;
import com.shatteredpixel.shatteredpixeldungeon.actors.buffs.Buff;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.传送水晶;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.传送阵眼动画;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.shatteredpixel.shatteredpixeldungeon.windows.WndOptions;
import com.shatteredpixel.shatteredpixeldungeon.算法;
import com.watabou.noosa.Game;
import com.watabou.utils.Callback;

public class 传送阵眼 extends NPC {


	{
		spriteClass = 传送阵眼动画.class;
		properties.add(Property.IMMOVABLE);
	}


	@Override
	public int defenseSkill(Char enemy) {
		return Char.INFINITE;
	}

	@Override
	public void damage(float dmg, Object 来源) {
		//do nothing
	}

	@Override
	public boolean add( Buff buff ) {
		return false;
	}

	@Override
	public boolean reset() {
		return true;
	}
	@Override
	public boolean interact(Char c) {

		Game.runOnRenderThread(new Callback() {
			@Override
			public void call() {
				GameScene.show(new WndOptions(sprite(),
											  "要使用传送吗？",
											  "消耗1个传送水晶。",
											  "是",
											  "否"){
					@Override
					protected void onSelect(int index) {
						if (index == 0){

							boolean k=false;
							if(c instanceof Hero hero){

								if(算法.isDebug()){
									k=true;
								}

								Item i=hero.belongings.getItem(传送水晶.class);
								if(i==null){
									GLog.w("你没有使用传送阵的物品！");
								}else {
									if(i.quantity()==1){
										i.detachAll(hero.belongings.backpack);
										k=true;
									}else if(i.quantity()>1){
										i.split(1).detach(hero.belongings.backpack);
										k=true;
									}
								}

								if(k){
									if(i==null){
										GLog.n("你使用了矮人魔法传送阵！传送水晶使用完了！");
									}else{

										GLog.黄("你使用了矮人魔法传送阵！还剩"+i.quantity()+"个传送水晶。");
									}
									Level.beforeTransition();
									if(Dungeon.相对层数()==13){
										InterlevelScene.mode=InterlevelScene.Mode.GOTO;
										InterlevelScene.returnDepth=Dungeon.depth+5;
										InterlevelScene.returnBranch=0;
										InterlevelScene.returnPos=0;
									}else if(Dungeon.相对层数()==18){
										InterlevelScene.mode = InterlevelScene.Mode.RETURN;
										InterlevelScene.returnDepth = Dungeon.depth - 5;
										InterlevelScene.returnBranch = 0;
										InterlevelScene.returnPos = 0;
									}
									Game.switchScene(InterlevelScene.class);
								}

							}
						}
					}
				});
			}
		});
		return true;
	}
}