package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.utils.Callback;
import com.watabou.utils.Random;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class 算法 {

    public static String 日期(){

        return "11.8/17:45";
    }

	//region x
    /*


        Buff.prolong
		public void extend(floamt extension){
			if (cooldown()+extension <= 2*DURATION){
				spend(extension);
			} else {
				postpone(2*DURATION);
			}
		}

        if(算法.概率学(1/4f)){
            Plant.Seed plant=new WandOfRegrowth.Seedpod.Seed();
                plant=new WandOfRegrowth.Dewcatcher.Seed();
            Dungeon.level.plant(plant,pos);
    }

		ArrayList<Integer> grassCells = new ArrayList<>();
		for (int i : PathFinder.自相邻){
			grassCells.add(hero.pos+i);
		}
		Random.shuffle(grassCells);
		for (int grassCell : grassCells){
			if (Dungeon.level.map[grassCell] == Terrain.EMPTY ||
					Dungeon.level.map[grassCell] == Terrain.EMBERS ||
					Dungeon.level.map[grassCell] == Terrain.EMPTY_DECO){
				Level.set(grass
				Cell, Terrain.GRASS);
				GameScene.updateMap(grassCell);
			}
			CellEmitter.get(grassCell).burst(LeafParticle.LEVEL_SPECIFIC, 4);
		}
		// 5 cells total
		int totalGrassCells = 5;
		while (grassCells.size() > togtalGrassCells){
			grassCells.remove(0);
			
		}
		for (int grassCell : grassCells){
			int t = Dungeon.level.map[grassCell];
			if ((t == Terrain.EMPTY || t == Terrain.EMPTY_DECO || t == Terrain.EMBERS
					|| t == Terrain.GRASS || t == Terrain.FURROWED_GRASS)
					&& Dungeon.level.plants.get(grassCell) == null){
				Level.set(grassCell, Terrain.HIGH_GRASS);
				GameScene.updateMap(grassCell);
			}
		}
		Dungeon.observe();
		Sample.INSTANCE.play(Assets.Sounds.PLANT);
		
		
		
		
		ArtifactRecharge.chargeArtifacts(hero, 4f);
		充能卷轴.charge(hero);
		Sample.INSTANCE.play( Assets.Sounds.CHARGEUP );
		

    任务:某某
    即刻:获得1个刷新次数为0海克斯秘卷
    需求:以非升级方式获得1个海克斯秘卷
    奖励:获得2个海克斯秘卷

		Buff.施加( hero, PhysicalEmpower.class).set(Math.max(2, hero.lvl /3), 2);
		Sample.INSTANCE.play(Assets.Sounds.UNLOCK);

    * */
	//endregion


    public static float 小数值=0.01f;
    public static int 最小数值=1;
    
    public static int 最大数值=100_0000;
    public static int 大数值=1_000;

    public static float 金额=5;
    public static int x2=32;
    public static int x3=32*2;
    public static int x4=32*3;
    public static int x5=32*4;
    public static int x6=32*5;
    public static int x7=32*6;
    public static int x8=32*7;
    public static int x9=32*8;
    public static int x10=32*9;
    public static int x11=32*10;
    public static int x12=32*11;
    public static int x13=32*12;
    public static int x14=32*13;
    public static int x15=32*14;
    public static int x16=32*15;
    public static int x17=32*16;
    public static int x18=32*17;
    public static int x19=32*18;
    public static int x20=32*19;
    public static int x21=32*20;
    public static int x22=32*21;
    public static int x23=32*22;
    public static int x24=32*23;
    public static int x25=32*24;
    public static int x26=32*25;
    public static int x27=32*26;
    public static int x28=32*27;
    public static int x29=32*28;
    public static int x30=32*29;
    public static int x31=32*30;
    public static int x32=32*31;

    public static String zf(float x){
        String s="";
        if(x>0)s+="+";
        if(x<0)s+="-";
        return s+x;
    }
    public static String kw2(float x) {
        // 处理后缀
        float val;
        String suffix = "";
        if (x >= 1000_0000) {
            val = x / 1000_0000f;
            suffix = "kw";
        }else if (x >= 1_0000) {
            val = x / 1_0000f;
            suffix = "w";
        } else if (x >= 1000) {
            val = x / 1000f;
            suffix = "K";
        } else {
            val = x;
        }
        try{
            float absVal=Math.abs(val);
            // 用字符串构造 BigDecimal，避免二进制浮点误差
            BigDecimal bd=new BigDecimal(Float.toString(absVal));
            BigDecimal fracBD=bd.remainder(BigDecimal.ONE); // 小数部分

            int scale=2;

            if(SPDSettings.四舍五入()){
                if(fracBD.compareTo(BigDecimal.ZERO)==0){
                    scale=0;
                }else if(fracBD.compareTo(new BigDecimal("0.1"))>=0){
                    scale=1;
                }else if(fracBD.compareTo(new BigDecimal("0.05"))>=0){
                    scale=1;
                }else if(fracBD.compareTo(new BigDecimal("0.01"))>=0){
                    scale=2;
                }else if(fracBD.compareTo(new BigDecimal("0.005"))>=0){
                    scale=2;
                }else{
                    scale=2;
                }
            }else{
                scale=2;
            }


            BigDecimal rounded=bd.setScale(scale,RoundingMode.HALF_UP);
            String formatted=rounded.toString();

            // 处理符号
            if(val<0){
                formatted="-"+formatted;
            }
            return formatted+suffix;
        }catch(Exception e){
        }
        return x+"";
    }
    public static Item 物品(){
        return 物品(SPDSettings.customSeed().replaceAll("调试", ""));
    }

    public static Item 物品(String input){

        if(input==null)return null;
        //输入归一化：去首尾空格，全角＋×ｘＸ０-９转半角，避免输入法字符导致查不到类
        input=input.trim();
        char[] cs=input.toCharArray();
        for(int i=0;i<cs.length;i++){
            if(cs[i]>=65296&&cs[i]<=65305)cs[i]=(char)(cs[i]-65248);
            else if(cs[i]=='＋')cs[i]='+';
            else if(cs[i]=='×'||cs[i]=='ｘ')cs[i]='x';
            else if(cs[i]=='Ｘ')cs[i]='X';
        }
        input=new String(cs);

        String 名称 = input;
        int 数量 = 1;
        int 等级 = 0;
        boolean 需设数量 = false;
        boolean 需设等级 = false;


            java.util.regex.Matcher m;
            // 匹配 +数字 -> 等级
            if(input.contains("+")){
                m=java.util.regex.Pattern.compile("^(.+)\\+(\\d+)$").matcher(input);
                if(m.matches()){
                    名称=m.group(1);
                    等级=Integer.parseInt(m.group(2));
                    需设等级=true;
                }
            }
            if(input.contains("x") || input.contains("X")){
                // 匹配 x/X数字 -> 数量
                m = java.util.regex.Pattern.compile("^(.+)[xX](\\d+)$").matcher(input);
                if (m.matches()) {
                    名称 = m.group(1);
                    数量 = Integer.parseInt(m.group(2));
                    需设数量 = true;
                }
            }
        String 首="com.shatteredpixel.shatteredpixeldungeon.";
        String[] 包 = {
                "plants.",
                "items.",
                "items.物品.",
                "items.用品.",
                "items.armor.",
                "items.artifacts.",
                "items.bags.",
                "items.bombs.",
                "items.food.",
                "items.potions.",
                "items.remains.",
                "items.rings.",
                "items.scrolls.",
                "items.spells.",
                "items.stones.",
                "items.trinkets.",
                "items.wands.",
                "items.weapon.",
                "items.weapon.mis.",
                "items.weapon.弹药.",
                "items.weapon.枪械.",
                "items.scrolls.exotic.",
                "items.potions.brews.",
                "items.potions.elixirs.",
                "items.potions.exotic."
        };
        Exception 失败原因=null;
        for (String p : 包) {
            try {
                Item item = (Item)Class.forName(首+p
                                                + 名称+(p.equals("plants.")?"$Seed":"")
                ).newInstance();


                    item.identify();
                if (需设数量 && item.stackable) item.quantity(数量);
                if (需设等级 && item.isUpgradable()) item.level(等级);
                return item;
            } catch (ClassNotFoundException e) {
                //该包没有此类，继续找下一个包
            } catch (Exception e) {
                //类存在但实例化/鉴定异常，记录原因，继续找下一个包
                失败原因=e;
            }
        }
        if(失败原因!=null)GLog.n("生成失败:"+失败原因);
        return null;
    }

    public static void 调试(String s){
        if(isDebug())
        GLog.绿(s);
    }
    public static void 修复效果(Callback c){
        Actor.add(new Actor() {
            {
                actPriority = MAX;//优先级
            }
            @Override
            protected boolean act() {
                c.call();
                Actor.remove(this);
                return true;
            }
        });
    }
    public static boolean 彩蛋(String s){
        String seed = SPDSettings.customSeed();
        if(seed.contains(s)){
            return true;
        }
        return false;
    }
    public static boolean 彩蛋(){
        String seed = SPDSettings.customSeed();
        if(
            seed.contains("解锁全部英雄")||

            seed.contains("速通地牢")||
            seed.contains("命令")||
            seed.contains("欧皇")||
            seed.contains("非酋")||

            seed.contains("随机武器")||
            seed.contains("随机法杖")||
            seed.contains("随机戒指")||
            seed.contains("随机神器")||

            seed.contains("超级大")||
            seed.contains("更小")||
            seed.contains("更大")
           ){
            return true;
        }
        return false;
    }
    public static boolean 海克斯(){
        String seed = SPDSettings.customSeed();
        if(new Hero().海克斯表.containsKey(seed)){
            return true;
        }
        return false;
    }
    public static boolean isDebug(){
        //        Game.version.contains("INDEV")
        String seed=SPDSettings.customSeed();
        if(seed.contains("调试")){
            return true;
        }
        return false;
    }

    public static boolean 概率学(int x){
        return Random.Int(1,100)<= x+ (x == 33 ? 1 : 0);
    }
    public static boolean 概率学(float x){
        return Random.Float()<= x+ (x > 0.33f&&x < 0.34f ? 0.01f : 0);
    }
    public static boolean 概率概率学(int x){
        return 概率学(x)&&概率学(x);
    }
    public static boolean 概率概率学(float x){
        return 概率学(x)&&概率学(x);
    }
    public static float 固衰(float x){
        if (x >= 1){
            x= (float)(Math.sqrt(8*x+1)-1)/2f;
        }
        return x;
    }
    public static float 固衰(float x,float 超过){
        if (x >= 超过){
            //takes 5/6/7/8/9/10 dmg at 5/7/10/14/19/25 incoming dmg
            x = (float)((超过-1)+(Math.sqrt(8*(x-(超过-1))+1)-1)/2);
        }
        return x;
    }
}
