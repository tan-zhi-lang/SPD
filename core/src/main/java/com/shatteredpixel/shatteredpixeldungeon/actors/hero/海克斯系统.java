package com.shatteredpixel.shatteredpixeldungeon.actors.hero;

import com.shatteredpixel.shatteredpixeldungeon.Assets;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.Potion;
import com.shatteredpixel.shatteredpixeldungeon.items.scrolls.Scroll;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.海克斯秘卷;
import com.shatteredpixel.shatteredpixeldungeon.journal.Notes;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;
import com.watabou.noosa.audio.Sample;
import com.watabou.utils.Random;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 海克斯系统。
 * <p>负责海克斯池的写入、权重调整、随机抽取与触发结算。
 * <p>数据(海克斯表)仍由 {@link Hero} 持有,本类只承载逻辑,
 * 保证存档格式与既有调用点不变。
 * <p>框架阶段说明:分配海克斯/海克斯触发 中依赖未移植魔改内容(枪械、专属武器、
 * 算法概率学、调试海克斯等)的分支已剥离,待对应系统移植后回补。
 */
public class 海克斯系统 {

    /** 所属英雄,所有状态读写均经由它 */
    private final Hero 英雄;

    public 海克斯系统(Hero 英雄) {
        this.英雄 = 英雄;
    }

    public void 写1级(String s,int 权重,int 获得){
        英雄.海克斯表.put(s,100+权重*10+获得);
    }
    public void 写1级(String s,int 权重){
        英雄.海克斯表.put(s,100+权重*10+0);
    }
    public void 写2级(String s,int 权重,int 获得){
        英雄.海克斯表.put(s,200+权重*10+获得);
    }
    public void 写2级(String s,int 权重){
        英雄.海克斯表.put(s,200+权重*10+0);
    }
    public void 写3级(String s,int 权重,int 获得){
        英雄.海克斯表.put(s,300+权重*10+获得);
    }
    public void 写3级(String s,int 权重){
        英雄.海克斯表.put(s,300+权重*10+0);
    }
    public void 海克斯重置(){
        for(海克斯 h : 海克斯.表){
            if(h.等级 == 1){
                写1级(h.名字, h.权重);
            }else if(h.等级 == 2){
                写2级(h.名字, h.权重);
            }else if(h.等级 == 3){
                写3级(h.名字, h.权重);
            }
        }
    }
    /** 框架阶段:分配权重依赖的魔改物品/职业/挑战尚未移植,暂空实现 */
    public void 分配海克斯(){
    }
    public String 海克斯描述(String 选择){
        海克斯 h = 海克斯.查(选择);
        return h == null ? "" : h.描述;
    }
    public void 海克斯触发(String 选择){
        羁绊海克斯();
        switch(选择){
            default:

                return;
        }
    }
    public void 权重4海克斯(String 名字){//必刷
        if (英雄.海克斯表.containsKey(名字)&&!符文(名字)&&!删除(名字)){//没海克斯
            英雄.海克斯表.put(名字,百(英雄.海克斯表.get(名字))*100+
                            40+0);
        }
    }
    public void 权重3海克斯(String 名字){//好刷
        if (英雄.海克斯表.containsKey(名字)&&!符文(名字)&&!删除(名字)){//没海克斯
            英雄.海克斯表.put(名字,百(英雄.海克斯表.get(名字))*100+
                            30+0);
        }
    }
    public void 权重2海克斯(String 名字){//普通
        if (英雄.海克斯表.containsKey(名字)&&!符文(名字)&&!删除(名字)){//没海克斯
            英雄.海克斯表.put(名字,百(英雄.海克斯表.get(名字))*100+
                            20+0);
        }
    }
    public void 权重1海克斯(String 名字){//伪删除
        if (英雄.海克斯表.containsKey(名字)&&!符文(名字)&&!删除(名字)){//没海克斯
            英雄.海克斯表.put(名字,百(英雄.海克斯表.get(名字))*100+
                            10+0);
        }
    }
    public void 删除海克斯(String 名字){//不能刷到
        if (英雄.海克斯表.containsKey(名字)){
            Notes.remove(Notes.findCustomRecord(海克斯级(名字)+"级:"+名字));
            英雄.海克斯表.put(名字,百(英雄.海克斯表.get(名字))*100+00+0);
        }
    }
    public void 选择海克斯(String 名字){
        if(拥有海克斯()>=120){//最多120
            //海克斯限制
            GLog.红("地牢承受不住这么庞大的海克斯数量！" +
                     "\n会崩溃的！所以获得的海克斯未获得。");
            return;
        }
        if (英雄.海克斯表.containsKey(名字)&&!符文(名字)){//没海克斯
            英雄.海克斯表.put(名字,百(英雄.海克斯表.get(名字))*100+00+1);
        }
        if(符文(名字))
        海克斯触发(名字);
        Sample.INSTANCE.play(Assets.Sounds.海克斯);
        if(符文("好记性如烂笔头")||符文("超级海克斯秘卷")){
        }
        else {
            if(符文(名字)){
                Notes.备注(海克斯级(名字)+"级:"+名字,海克斯描述(名字));
                GLog.橙("你已备注了选择的海克斯(右上角自己找)。");
            }
        }
    }
    public List<String> 随机海克斯(int 数量){
        List<String> 已选表 = new ArrayList<>();
        while (已选表.size() < 数量) {
            String 选中=随机海克斯(false,-1);
            if(选中.equals("")){
                GLog.橙("已没有可获取的海克斯！");//池子空了，只弹提示不再刷
                break;//无可获取的海克斯，避免死循环
            }
            if (!已选表.contains(选中)){//不相同
                已选表.add(选中);
            }
        }
        return 已选表;
    }
    public String 随机海克斯(){
        return 随机海克斯(false,-1);
    }
    public String 选择随机海克斯(){
        String s=随机海克斯(false, -1);
        选择海克斯(s);
        return s;
    }
    public String 选择随机海克斯1(){
        String s=随机海克斯(false, 1);
        选择海克斯(s);
        return s;
    }
    public String 选择随机海克斯2(){
        String s=随机海克斯(false, 2);
        选择海克斯(s);
        return s;
    }
    public String 选择随机海克斯3(){
        String s=随机海克斯(false, 3);
        选择海克斯(s);
        return s;
    }
    public String 随机海克斯(boolean 完全随机,int 随机等级){
            //region 海克斯等级随机
            int 等级=1;
            int 概率=Random.Int(100);
            if(概率<=60){
                等级=1;
            }else if(概率>=70){
                等级=2;
            }else{
                等级=3;
            }
            if(随机等级!=-1)等级=随机等级;
            //endregion
         ArrayList<String> 随机表 = new ArrayList<>();

         {
                for(String s: 英雄.海克斯表.keySet()){
                    if(海克斯权重(s)>=3)
                        随机表.add(s);
                    else {
                        if(等级==1&&海克斯级(s)==1){
                            随机表.add(s);
                        }
                        if(等级==2&&海克斯级(s)==2){
                            随机表.add(s);
                        }
                        if(等级==3&&海克斯级(s)==3){
                            随机表.add(s);
                        }
                    }
                }
            }
            String 选中="";
            if(完全随机){
                for(int 尝试=0;尝试<30&&选中.equals("");尝试++){
                    String k=随机表.isEmpty()?"":Random.element(随机表);
                    if(!k.equals("")&&!符文(k)&&!不能海克斯(k))选中=k;
                }
            }else {
                float[] 权重表=new float[随机表.size()];
                int 权重位=0;
                for(String s: 随机表){
                    权重表[权重位]=0;
                    if(海克斯权重(s)==0)//完全删除
                        权重表[权重位]=0;
                    if(海克斯权重(s)==1)//伪删除可以分配
                        权重表[权重位]=0;
                    if(海克斯权重(s)==2)
                        权重表[权重位]=0.01f;
                    if(海克斯权重(s)==3)//权重3
                        权重表[权重位]=随机表.size()/12f;
                    if(海克斯权重(s)==4)//权重4
                        权重表[权重位]=随机表.size();
                    权重位++;
                }
                for(int 尝试=0;尝试<30&&选中.equals("");尝试++){
                    权重位=Random.chances(权重表);
                    if(权重位==-1)break;//权重全0/候选空
                    String k=随机表.get(权重位);
                    if(!符文(k)&&!不能海克斯(k))选中=k;
                }
            }
        return 选中;
    }
    public void 羁绊海克斯(){
    }
    // 1. 定义两两配对的符文集合（每一组是互斥配对）
    private static final List<Set<String>> 不能海克斯= List.of(
//            Set.of("亮出你的枪", "亮出你的剑"),
                                                              );
    public boolean 不能海克斯(String 随到){

        for (Set<String> 配对 : 不能海克斯) {
            List<String> 配对表 = new ArrayList<>(配对);
            String a = 配对表.get(0);
            String b = 配对表.get(1);
            if ((符文(a) && 随到.equals(b)) || (符文(b) && 随到.equals(a))) {
                return true;
            }
        }
        //内部任意两个不同符文都互斥
        Set<String> 不能广告= new HashSet<>() {{
//            add("广告复活");
//            add("广告双倍");
//            add("荣耀升级");
        }};
        for (String 广告 : 不能广告) {
            //我有这个海克斯 随机到了冲突的 随到了不冲突的
            if (符文(广告) && 不能广告.contains(随到) && !广告.equals(随到)) {
                return true;
            }
        }
        return false;
    }
    public boolean 是海克斯(String s){
        if(s.equals(""))return false;
        return 海克斯级(s)!=0;
    }
    public int 海克斯级(String 名字){
        if(名字.equals(""))return 0;
        if(英雄.海克斯表.containsKey(名字))return 百(英雄.海克斯表.get(名字));
        return 0;
    }
    public static int 百(int x){
        return x / 100;
    }
    public static int 十(int x){
        return x / 10 % 10;
    }
    public static int 个(int x){
        return x % 10;
    }
    public int 海克斯权重(String 名字){
        if(名字.equals(""))return 0;
        if(英雄.海克斯表.containsKey(名字)){
            return 十(英雄.海克斯表.get(名字));
        }
        return 0;
    }
    public int 拥有海克斯(){
        int 海克斯数量=0;
        for(String s:英雄.海克斯表.keySet()){
            if(符文(s))海克斯数量++;
        }
        return 海克斯数量;
    }
    public boolean 符文(String 名字){
        if(名字.equals(""))return false;
        if(英雄.海克斯表.containsKey(名字))
        return 个(英雄.海克斯表.get(名字))==1;
        return false;
    }
    public boolean 删除(String 名字){
        if(名字.equals(""))return false;
        if(英雄.海克斯表.containsKey(名字))
        return 十(英雄.海克斯表.get(名字))==0;
        return false;
    }
    public boolean 伪删除(String 名字){
        if(名字.equals(""))return false;
        if(英雄.海克斯表.containsKey(名字))
        return 十(英雄.海克斯表.get(名字))==1;
        return false;
    }
    public boolean 权重2(String 名字){
        if(名字.equals(""))return false;
        if(英雄.海克斯表.containsKey(名字))
        return 十(英雄.海克斯表.get(名字))==2;
        return false;
    }
    public boolean 权重3(String 名字){
        if(名字.equals(""))return false;
        if(英雄.海克斯表.containsKey(名字))
        return 十(英雄.海克斯表.get(名字))==3;
        return false;
    }
    public boolean 权重4(String 名字){
        if(名字.equals(""))return false;
        if(英雄.海克斯表.containsKey(名字))
        return 十(英雄.海克斯表.get(名字))==4;
        return false;
    }
}
