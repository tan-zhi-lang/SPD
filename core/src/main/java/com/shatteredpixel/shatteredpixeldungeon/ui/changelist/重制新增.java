

package com.shatteredpixel.shatteredpixeldungeon.ui.changelist;

import static com.shatteredpixel.shatteredpixeldungeon.actors.hero.Hero.tier;
import static com.shatteredpixel.shatteredpixeldungeon.sprites.HeroSprite.avatar;

import com.shatteredpixel.shatteredpixeldungeon.actors.hero.HeroClass;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.九龙拉管;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.叛忍护额;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.四叶草法典;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.心之钢;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.灵魂焰灯;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.生命蜡烛;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.虫箭;
import com.shatteredpixel.shatteredpixeldungeon.items.artifacts.鬼帝钟;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.宝物袋;
import com.shatteredpixel.shatteredpixeldungeon.items.bombs.财富炸弹;
import com.shatteredpixel.shatteredpixeldungeon.items.food.大便;
import com.shatteredpixel.shatteredpixeldungeon.items.food.红蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.绿蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.蓝蘑菇;
import com.shatteredpixel.shatteredpixeldungeon.items.food.蜂蜜;
import com.shatteredpixel.shatteredpixeldungeon.items.food.金苹果;
import com.shatteredpixel.shatteredpixeldungeon.items.food.金萝卜;
import com.shatteredpixel.shatteredpixeldungeon.items.food.面包;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.圣魄秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.巨物秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.暴刹秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.永生秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.玄武秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.potions.elixirs.血怒秘药;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.丛林之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.仓鼠之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.六神之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.利害之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.府备之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.强健之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.恢复之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.杀戮之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.极肚之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.果刚之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.法爆之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.破防之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.神知之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.装甲之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.身法之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.钢壁之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.镜钓之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.门神之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.rings.魔攻之戒;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.分解菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.清洁菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.箱引菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.结能菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.spells.结金菱晶;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.Tmod;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界光源;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界时表;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.世界标尺;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.丛林玫瑰;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.丢失纹理;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.中国国旗;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.优惠卡;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.动力之靴;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.圣金之沙;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.妖精粉尘;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.宝石肛塞;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.巨大蟹钳;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.幸运硬币;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.心源芯片;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.投机之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.断骨法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.断魂佛珠;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.暗影飞刀;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.本命玉佩;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.桃木剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.水晶碎块;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.火毒箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.狂妄皇冠;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.男人国徽章;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.皇室佩剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.真正护符;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.破损短剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.磨刀石;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.神圣之剑;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.精神支柱;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.紫色心情;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.红色高跟;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.绿箭口香糖;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.耐力叶子;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.虚无透纱;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.血腥生肉;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.角斗链枷;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.遗失符石;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.重力场球;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.锁精环;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.闪亮石;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.阴阳丝袜;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.阴阳猫袜;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.骸骨左轮;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.魔法飞刀;
import com.shatteredpixel.shatteredpixeldungeon.items.trinkets.黑桃印记;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.冰海法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.影织法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.棱镜法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.浓毒法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.潮霆法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.灵月法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.烈焰法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.wands.落石法杖;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.*;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.冰霜箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.暗金弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.毒素箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.燃烧箭矢;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.弹药.秘银弹;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.冰结短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.圣银十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.弹弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.暗裔短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.炼金动力十字弩;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.短弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.种子吹管;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.自然之力;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.金币枪;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.高级弹弓;
import com.shatteredpixel.shatteredpixeldungeon.items.weapon.枪械.魔法弹弓;
import com.shatteredpixel.shatteredpixeldungeon.items.商人信标;
import com.shatteredpixel.shatteredpixeldungeon.items.器灵;
import com.shatteredpixel.shatteredpixeldungeon.items.激泥酞酶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.圣诞礼物;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.坠牢之星;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.奥术水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.封禁卷轴;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.干枯花瓣;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.护甲修理工具包;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.星之果实;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.活力水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.火把神的恩宠;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.生命果;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.生命水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.神盾果;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.红包;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.自残绳;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.血药;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.进力药剂;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.进级卷轴;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.进阶宝典;
import com.shatteredpixel.shatteredpixeldungeon.items.用品.魔力水晶;
import com.shatteredpixel.shatteredpixeldungeon.items.秘银;
import com.shatteredpixel.shatteredpixeldungeon.items.精纯药液;
import com.shatteredpixel.shatteredpixeldungeon.sprites.DM0Sprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.MimicSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.SheepSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.UndeadSprite;
import com.shatteredpixel.shatteredpixeldungeon.sprites.传送阵眼动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.刷怪笼动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.地狱猎犬动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.水蛭动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.泰拉马桶动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSpriteSheet;
import com.shatteredpixel.shatteredpixeldungeon.sprites.石虱动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.绿尸寒动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.蟑螂动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.蠕虫动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.附魔日晷动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.骷髅战士动画;
import com.shatteredpixel.shatteredpixeldungeon.sprites.魅魔帝女动画;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import com.watabou.noosa.Image;

import java.util.ArrayList;

public class 重制新增{

	public static void addAllChanges( ArrayList<ChangeInfo> changeInfos ){
		新机制(changeInfos);
		新英雄(changeInfos);
		新武器(changeInfos);
		新禁忌物(changeInfos);
		新物品(changeInfos);
		新装备(changeInfos);
		新房间(changeInfos);
		新法杖(changeInfos);
		新选项(changeInfos);
		新怪物(changeInfos);
		新表情(changeInfos);
		新杂项(changeInfos);
	}
	/**
	轻便刻印+闪避-防御
	 头骨棒5，击杀敌人+1最大攻击
	*/

	private static void 新机制(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("新机制", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);


		changes.addButton( new ChangeButton("主属性","主属性",

		"每个英雄有自己的主属性，最大攻击+主属性-10。\n"+
			"力量\n" +
			"每点力量：1%治疗护盾，0.4%暴击率，+2最大生命(但会从最基础的-1)，影响力量的空手伤害和满适配武器的额外伤害。",

			"敏捷\n"+
			"初始是10+0.2x升级等级(满级额外+0.2)，每点敏捷+1命中和0.5闪避，+1最大护甲(但会从最基础的-1)，影响命中、攻速、闪避、移速\n"+
				"武器满适配：命中(力量-武器力量)×0.1%x敏捷，攻速(力量-武器力量)×0.1%x敏捷\n"+
				"防具满适配：闪避(力量-防具力量)×0.05%x敏捷，移速(力量-防具力量)×0.05x敏捷\n"+
				"裸衣状态：闪避(力量-10)×0.05%x敏捷，移速50%+(力量-10)×0.05%x敏捷\n"+
				"空手加成：命中(力量-10)×0.1%x敏捷，攻速(力量-10)×0.1%x敏捷",

				"魔力\n" +
				"初始是10，法杖、法、巫、道、忍术的收益，武器、法杖、神器充能速度+7.5%，最大魔抗+魔力-10。"
											));
		changes.addButton( new ChangeButton(new Image(avatar(HeroClass.WARRIOR,tier(HeroClass.WARRIOR))),"杂项机制",

											"新增吸血作用于攻击的伤害百分比恢复生命值，全能吸血作用于大部分的伤害百分比恢复生命值。\n"+//(不过对非Boss仅60%效果)
											"新增穿甲(固定值无视防御)，护甲穿透(百分比无视防御)，先x/后+-。",

											"蛇皮走位，正常行动会叠加2层，攻击叠加6层，最多100层。满层时的攻击恢复移速的生命，并清空。\n"+


																						"新增幸运值机制，初始为0。\n"+
											"新增护甲，1+0.5x等级(满级额外+1)，相当于不会随时间损失的物理护盾(前提不在战斗状态)\n" +
											"并且拥有6%伤害减免，包含爆炸、骷髅死亡爆炸和跳楼受伤(不含流血)。非战斗状态的每30回合修理1护甲。\n" +
											"击杀敌人施加连杀状态10回合，敌人被发现会施加被发现回合。\n" +
											"现在英雄会自言自语，说自己的台词"
											//											"点击目的地会提示框，有敌人和陷阱则是红色，普遍绿色。\n"+

											));


		changes.addButton( new ChangeButton(Icons.get(Icons.PREFS), "新增杂项",
											"设置可调整各种设定。"));
		changes.addButton( new ChangeButton(Icons.get(Icons.存档), "存档功能",
											"可以回档(每150回合保存)。\n" +
											"可以导出和导入存档"));
	}

	private static void 新英雄(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("新英雄", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton(HeroClass.来世));
		changes.addButton( new ChangeButton(HeroClass.血鬼));
		changes.addButton( new ChangeButton(HeroClass.凌云));
		changes.addButton( new ChangeButton(HeroClass.鼠弟));
		changes.addButton( new ChangeButton(HeroClass.灵猫));
		changes.addButton( new ChangeButton(HeroClass.学士));
		changes.addButton( new ChangeButton(HeroClass.狼卜));
		changes.addButton( new ChangeButton(HeroClass.逐姝));
		changes.addButton( new ChangeButton(HeroClass.戒老));
		changes.addButton( new ChangeButton(HeroClass.女忍));
		changes.addButton( new ChangeButton(HeroClass.机器));
		changes.addButton( new ChangeButton(HeroClass.兽灵));
		changes.addButton( new ChangeButton(HeroClass.近卫));
		changes.addButton( new ChangeButton(HeroClass.行僧));
		changes.addButton( new ChangeButton(HeroClass.道士));
		changes.addButton( new ChangeButton(HeroClass.镜魔));
		changes.addButton( new ChangeButton(HeroClass.重武));
		changes.addButton( new ChangeButton(HeroClass.巫女));
	}

	private static void 新武器(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("新武器", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("特殊", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(new 毒素箭矢(),"箭矢x5+毒气药剂+1能量=x5"));
		changes.addButton(new ChangeButton(new 燃烧箭矢(),"箭矢x5+液火药剂+1能量=x5"));
		changes.addButton(new ChangeButton(new 冰霜箭矢(),"箭矢x5+冰霜药剂+1能量=x5"));
		changes.addButton(new ChangeButton(new 暗金弹(),"暗金+1能量=x5"));
		changes.addButton(new ChangeButton(new 秘银弹(),"秘银+1能量=x5"));
		changes.addButton(new ChangeButton(new 弹弓(),"额外战士的初始武器"));
		changes.addButton(new ChangeButton(new 高级弹弓(),"自然生成、弹弓+金液+秘银+9能量=高级弹弓"));
		changes.addButton(new ChangeButton(new 魔法弹弓(),"自然生成、高级弹弓+秘银+器灵+15能量=魔法弹弓"));
		changes.addButton(new ChangeButton(new 短弓(),"替换女猎的初始武器"));
		changes.addButton(new ChangeButton(new 炼金动力十字弩(),"十字弩+毒气药剂+秘银+9能量=炼金动力十字弩"));

		changes.addButton(new ChangeButton(new 圣银十字弩(),"自然生成、炼金十字弩+秘银+器灵+15能量=圣银十字弩"));
		changes.addButton(new ChangeButton(new 冰结短弓(),"自然生成、灵能短弓+冰霜药剂+器灵+15能量=冰结短弓"));
		changes.addButton(new ChangeButton(new 暗裔短弓(),"自然生成、灵能短弓+血怒秘药+器灵+15能量=暗裔短弓"));
		changes.addButton(new ChangeButton(new 自然之力(),"自然生成、灵能短弓+玄武秘药+器灵+15能量=自然之力"));
		changes.addButton(new ChangeButton(new 金币枪(),"自然生成"));
		changes.addButton(new ChangeButton(new 种子吹管(),"自然生成"));
		changes = new ChangeInfo("5阶", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
		changes.addButton(new ChangeButton(new 挑战奖杯()));
		changes.addButton(new ChangeButton(new 神之放大镜()));
		changes.addButton(new ChangeButton(new 雷霆大戟把()));
		changes.addButton(new ChangeButton(new 隐名刀()));
		changes.addButton(new ChangeButton(new 附魔之剑()));
		changes.addButton(new ChangeButton(new 星怒()));
		changes.addButton(new ChangeButton(new 种子弯刀()));
		changes.addButton(new ChangeButton(new 糖棒剑()));
		changes.addButton(new ChangeButton(new 无头骑士剑()));
		changes.addButton(new ChangeButton(new 钻石剑()));
		changes.addButton(new ChangeButton(new 昼光()));
		changes.addButton(new ChangeButton(new 末地烛剑()));
		changes.addButton(new ChangeButton(new 晶裂()));
		changes.addButton(new ChangeButton(new Evan破碎之刃()));
		changes.addButton(new ChangeButton(new Joker大王()));
		changes.addButton(new ChangeButton(new 黑暗剑()));
		changes.addButton(new ChangeButton(new 圣剑()));
		changes.addButton(new ChangeButton(new 龙牙锤()));
		changes.addButton(new ChangeButton(new 燧石()));
		changes.addButton(new ChangeButton(new 蘑菇长矛()));
		changes.addButton(new ChangeButton(new 投掷手套()));
		changes.addButton(new ChangeButton(new 彩虹猫之刃()));
		changes.addButton(new ChangeButton(new 金铲铲()));
		changes.addButton(new ChangeButton(new 玉龙()));
		changes.addButton(new ChangeButton(new 腐化灾兵()));
		changes.addButton(new ChangeButton(new 菱形刀()));
		changes.addButton(new ChangeButton(new 魔刀千刃()));
		changes.addButton(new ChangeButton(new 猪鲨链球()));
		changes.addButton(new ChangeButton(new 致胜拳炮()));
		changes.addButton(new ChangeButton(new 钻石镐()));
		changes.addButton(new ChangeButton(new 海神三叉戟()));
		changes.addButton(new ChangeButton(new 臭虎爪()));
		changes.addButton(new ChangeButton(new 未知武器()));
		changes.addButton(new ChangeButton(new 蝙蝠棒()));
		changes.addButton(new ChangeButton(new 变态刀()));
		changes.addButton(new ChangeButton(new 无影剑()));
		changes.addButton(new ChangeButton(new 锯齿剑()));
		changes.addButton(new ChangeButton(new 炼狱铲()));
		changes.addButton(new ChangeButton(new 联合盾()));
		changes.addButton(new ChangeButton(new 雷神锤()));
		changes.addButton(new ChangeButton(new 骨刀()));
		changes.addButton(new ChangeButton(new 奇袭终刃()));
		changes.addButton(new ChangeButton(new 岩祖大哥大()));
		changes.addButton(new ChangeButton(new 阴阳棋子()));
		changes.addButton(new ChangeButton(new 暗夜之剑()));
		changes.addButton(new ChangeButton(new 黑8球()));
		changes.addButton(new ChangeButton(new 明星篮球()));
		changes.addButton(new ChangeButton(new 无限宝石拳套()));
		changes.addButton(new ChangeButton(new 命运骰子()));
		changes.addButton(new ChangeButton(new 星云拳套()));
		changes.addButton(new ChangeButton(new 疯狂斧()));
		changes.addButton(new ChangeButton(new 血荆棘()));
		changes.addButton(new ChangeButton(new 裂天剑()));
		changes.addButton(new ChangeButton(new 虚哭神去()));
		changes.addButton(new ChangeButton(new 回旋之刃()));
		changes.addButton(new ChangeButton(new 重锤()));
		changes.addButton(new ChangeButton(new 猩红散华()));
		changes.addButton(new ChangeButton(new 真铜短剑()));
		changes.addButton(new ChangeButton(new 流火()));

		changes.addButton(new ChangeButton(new 火焰剑()));
		changes.addButton(new ChangeButton(new 地裂镰()));
		changes.addButton(new ChangeButton(new 寒冰镖()));
		changes.addButton(new ChangeButton(new 闪电双截棍()));

		changes.addButton(new ChangeButton(new 蜜剑()));
		changes.addButton(new ChangeButton(new 日炎链刃()));
		changes.addButton(new ChangeButton(new 神农锄()));
		changes.addButton(new ChangeButton(new 死神镰刀()));
		changes.addButton(new ChangeButton(new 无限之剑()));
		changes.addButton(new ChangeButton(new 诅咒之刃()));
		changes.addButton(new ChangeButton(new 封印之杖()));
		changes.addButton(new ChangeButton(new 妖刀村正()));
		changes.addButton(new ChangeButton(new 破败王剑()));
		changes.addButton(new ChangeButton(new 饮血之剑()));
		changes.addButton(new ChangeButton(new 下界合金剑()));
		changes.addButton(new ChangeButton(new 无尽之刃()));
		changes.addButton(new ChangeButton(new 锈右斧()));
		changes.addButton(new ChangeButton(new 碎缘剑()));
		changes.addButton(new ChangeButton(new 草剃()));
		changes.addButton(new ChangeButton(new 金纹拐()));

		changes.addButton(new ChangeButton(new 言刃()));
		changes.addButton(new ChangeButton(new 覀虎()));
		changes.addButton(new ChangeButton(new 早锥()));
		changes.addButton(new ChangeButton(new 寒冰鱼剑()));

		changes = new ChangeInfo("4阶以下", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
		changes = new ChangeInfo("4阶", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
		//4
		changes.addButton(new ChangeButton(new 斩马刀()));

		changes = new ChangeInfo("3阶", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
		//3
		changes.addButton(new ChangeButton(new 鹿角刀()));
		changes.addButton(new ChangeButton(new 半月刃()));
		changes.addButton(new ChangeButton(new 链刃()));
		changes.addButton(new ChangeButton(new 破甲锥()));
		changes.addButton(new ChangeButton(new 三节棍()));

		changes = new ChangeInfo("2阶", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
		//2
		changes.addButton(new ChangeButton(new 小锥()));
		changes.addButton(new ChangeButton(new 爪()));
		changes.addButton(new ChangeButton(new 狼筅()));
		changes.addButton(new ChangeButton(new 锏()));
		//1
		changes = new ChangeInfo("1阶", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
		changes.addButton(new ChangeButton(new 指虎()));
		changes.addButton(new ChangeButton(new 木棍()));
		changes.addButton(new ChangeButton(new 尼泊尔弯刀()));

	}

	private static void 新禁忌物(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("新禁忌物", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(new 真正护符(),"26层获得"));
		changes.addButton(new ChangeButton(new 丛林玫瑰(),"踩踏草丛1/(24x60)概率掉落"));
		changes.addButton(new ChangeButton(new 优惠卡(),"双十一开局获得"));
		changes.addButton(new ChangeButton(new 中国国旗(),"国庆节开局获得"));

		changes.addButton(new ChangeButton(new 心源芯片(),"机器开局获得"));
		changes.addButton(new ChangeButton(new 本命玉佩(),"道士开局获得"));
		changes.addButton(new ChangeButton(new 世界时表(),"行僧开局获得"));
		changes.addButton(new ChangeButton(new 断魂佛珠(),"兽灵开局获得"));
		changes.addButton(new ChangeButton(new 皇室佩剑(),"近卫开局获得"));
		changes.addButton(new ChangeButton(new 桃木剑()));
		changes.addButton(new ChangeButton(new 锁精环()));
		changes.addButton(new ChangeButton(new 耐力叶子()));
		changes.addButton(new ChangeButton(new 闪亮石()));
		changes.addButton(new ChangeButton(new 男人国徽章()));
		changes.addButton(new ChangeButton(new 神圣之剑()));
		changes.addButton(new ChangeButton(new 投机之剑()));
		changes.addButton(new ChangeButton(new 血腥生肉()));
		changes.addButton(new ChangeButton(new 狂妄皇冠(),"击杀矮人国王掉落"));

		changes.addButton(new ChangeButton(new 火毒箭矢(),"击杀豺狼诡术师掉落"));
		changes.addButton(new ChangeButton(new 巨大蟹钳(),"击杀巨钳螃蟹掉落"));

		changes.addButton(new ChangeButton(new 骸骨左轮()));
		changes.addButton(new ChangeButton(new 断骨法杖()));
		changes.addButton(new ChangeButton(new 遗失符石()));
		changes.addButton(new ChangeButton(new 破损短剑()));
		changes.addButton(new ChangeButton(new 角斗链枷()));
		changes.addButton(new ChangeButton(new 磨刀石()));
		changes.addButton(new ChangeButton(new 幸运硬币()));
		changes.addButton(new ChangeButton(new 绿箭口香糖()));
		changes.addButton(new ChangeButton(new 虚无透纱()));
		changes.addButton(new ChangeButton(new 精神支柱()));
		changes.addButton(new ChangeButton(new 圣金之沙()));
		changes.addButton(new ChangeButton(new 阴阳丝袜()));
		changes.addButton(new ChangeButton(new 阴阳猫袜()));
		changes.addButton(new ChangeButton(new 妖精粉尘()));
		changes.addButton(new ChangeButton(new 动力之靴()));
		changes.addButton(new ChangeButton(new 魔法飞刀()));
		changes.addButton(new ChangeButton(new 暗影飞刀()));
		changes.addButton(new ChangeButton(new 重力场球()));
		changes.addButton(new ChangeButton(new 水晶碎块()));
		changes.addButton(new ChangeButton(new 世界标尺()));
		changes.addButton(new ChangeButton(new 丢失纹理()));
		changes.addButton(new ChangeButton(new Tmod()));
		changes.addButton(new ChangeButton(new 世界光源()));

		changes.addButton(new ChangeButton(new 宝石肛塞()));
		changes.addButton(new ChangeButton(new 紫色心情()));
		changes.addButton(new ChangeButton(new 黑桃印记()));
		changes.addButton(new ChangeButton(new 红色高跟()));

	}

	public static void 新物品( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("新物品", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
//		changes.addButton(new ChangeButton(new 黑苹(),"。"));
		changes.addButton(new ChangeButton(new 大便(),"泰拉马桶交互获得。"));
		changes.addButton(new ChangeButton(new 金苹果(),"替换恶魔血巢的治疗药剂掉落。"));
		changes.addButton(new ChangeButton(new 金萝卜(),"简单模式转换。"));
		changes.addButton(new ChangeButton(new 岩砾(),"三区每层必定生成1个，50%概率额外一个"));
		changes.addButton(new ChangeButton(new 财富炸弹()));
		changes.addButton(new ChangeButton(new 面包(),"替换商店的口粮为此"));
		changes.addButton(new ChangeButton(new 封禁卷轴(),"升级卷轴+10能量=封禁卷轴"));
		changes.addButton(new ChangeButton(new 进级卷轴(),"升级卷轴+激泥酞酶+8能量=进级卷轴"));
		changes.addButton(new ChangeButton(new 血药(),
										   "商店必定出售3个。\n" +
										   "治疗药剂+1能量=血药x3"
		));
		changes.addButton(new ChangeButton(new 进力药剂(),"潜力药剂+精纯药液+8能量=进力药剂"));

		changes.addButton(new ChangeButton(new 结金菱晶(),"念力结晶+激泥酞酶+6能量=结金菱晶3"));
		changes.addButton(new ChangeButton(new 结能菱晶(),"念力结晶+激泥酞酶+6能量=结能菱晶x3"));
		changes.addButton(new ChangeButton(new 清洁菱晶(),"祛邪卷轴+鉴定卷轴+4能量=清洁菱晶2"));
		changes.addButton(new ChangeButton(new 箱引菱晶(),"传送卷轴+嬗变卷轴+15能量=箱引菱晶x2"));
		changes.addButton(new ChangeButton(new 分解菱晶(),"升级卷轴+潜力药剂+20能量=分解菱晶"));

		changes.addButton(new ChangeButton(new 巨物秘药(),"永生秘药+潜力药剂+10能量=巨物秘药"));
		changes.addButton(new ChangeButton(new 永生秘药(),"治疗药剂+血药+10能量=永生秘药"));
		changes.addButton(new ChangeButton(new 玄武秘药(),"毒气药剂+麻痹药剂+15能量=玄武秘药"));
		changes.addButton(new ChangeButton(new 血怒秘药(),"潜力药剂+治疗药剂+15能量=血怒秘药"));
		changes.addButton(new ChangeButton(new 圣魄秘药(),"净化药剂+经验药剂+15能量=圣魄秘药"));
		changes.addButton(new ChangeButton(new 暴刹秘药(),"潜力药剂+毒气药剂+15能量=暴刹秘药"));

		changes.addButton(new ChangeButton(new 精纯药液(),"药剂+种子+1能量=精纯药液"));
		changes.addButton(new ChangeButton(new 激泥酞酶(),"卷轴+符石+1能量=激泥酞酶"));
		changes.addButton(new ChangeButton(new 秘银(),"金液x3+6能量=秘银"));
		changes.addButton(new ChangeButton(new 器灵(),"5阶武器+10能量=器灵"));

		changes.addButton(new ChangeButton(new 护甲修理工具包(),
				//									   "护盾机制，改成免疫一次伤害，并且可以叠加，也不会随时间流逝。\n\n" +
										   "巨魔铁匠可以花费人情修复你的护甲。\n" +
										   "巨魔铁匠可以花费人情升级装备的阶，不超过5。\n" +
										   "商店会出售1+区域层数量。\n" +
										   "护甲改成防具，防具可以放入炼金锅转换护甲修理工具包，同酶优树酯。"));
		changes.addButton(new ChangeButton(new 进阶宝典(),
										   "3区域第3层必定生成一个。"));
		changes.addButton(new ChangeButton(new 自残绳(),"开局获得"
		));
		changes.addButton(new ChangeButton(new 火把神的恩宠(),
										   "3火把+5能量=火把神的恩宠。"
		));
		changes.addButton(new ChangeButton(new 圣诞礼物(),
										   "圣诞节开局获得一个。"));
		changes.addButton(new ChangeButton(new 商人信标(),
										   "可以从商人偷取或出售超过6个物品获得。\n" +
										   "可以无限使用炼金菱晶的商店系统。"));
		changes.addButton(new ChangeButton(new 锻造锤(),
										   "巨魔铁匠不要人情获得。"));
		changes.addButton(new ChangeButton(new 蜂蜜(),
										   "金色蜜蜂死亡必定掉落一个蜂蜜。\n" +
										   "蜂蜜罐击碎必定掉落一个蜂蜜。"));
		changes.addButton(new ChangeButton(new 红蘑菇(),
										   "女猎特性6-18点可以在高草找到"));
		changes.addButton(new ChangeButton(new 绿蘑菇(),
										   "女猎特性18-24点可以在高草找到"));
		changes.addButton(new ChangeButton(new 蓝蘑菇(),
										   "女猎特性0-6点可以在高草找到"));
		changes.addButton(new ChangeButton(new 红包(),
										   "春节开局获得"));
		changes.addButton(new ChangeButton(new 生命果(),
										   "踩踏草丛1/450概率获得，上限1个。"));
		changes.addButton(new ChangeButton(new 生命水晶(),
										   "洞穴层第三层生成一个。"));
		changes.addButton(new ChangeButton(new 坠牢之星(),
										   "19:30~4:30，1/450概率在玩家8格内随机掉落，最多掉落45个。"
		));
		changes.addButton(new ChangeButton(new 魔力水晶(),
										   "5x坠牢之星+5能量=魔力水晶。"
		));
		changes.addButton(new ChangeButton(new 奥术水晶(),
										   "五区第三层生成一个。"));
		changes.addButton(new ChangeButton(new 活力水晶(),
						  "五区第三层生成一个。"));
		changes.addButton(new ChangeButton(new 神盾果(),"矮人城第三层生成一个。"));
		changes.addButton(new ChangeButton(new 宝物袋(),"商店第一区域必定出售。"));
		changes.addButton(new ChangeButton(new 干枯花瓣(),"装备干枯玫瑰击杀敌人，按敌人强度概率掉落。"));

	}

	public static void 新装备( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("新装备", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
		
		changes.addButton(new ChangeButton("六神","六神之戒",new 六神之戒().statsInfo()));
		changes.addButton(new ChangeButton("装甲","装甲之戒",new 装甲之戒().statsInfo()));
		changes.addButton(new ChangeButton("恢复","恢复之戒",new 恢复之戒().statsInfo()));
		changes.addButton(new ChangeButton("极肚","极肚之戒",new 极肚之戒().statsInfo()));
		changes.addButton(new ChangeButton("魔攻","魔攻之戒",new 魔攻之戒().statsInfo()));
		changes.addButton(new ChangeButton("强健","强健之戒",new 强健之戒().statsInfo()));
		changes.addButton(new ChangeButton("钢壁","钢壁之戒",new 钢壁之戒().statsInfo()));
		changes.addButton(new ChangeButton("府备","府备之戒",new 府备之戒().statsInfo()));
		changes.addButton(new ChangeButton("果刚","果刚之戒",new 果刚之戒().statsInfo()));
		changes.addButton(new ChangeButton("身法","身法之戒",new 身法之戒().statsInfo()));
		changes.addButton(new ChangeButton("神知","神知之戒",new 神知之戒().statsInfo()));
		changes.addButton(new ChangeButton("仓鼠","仓鼠之戒",new 仓鼠之戒().statsInfo()));
		changes.addButton(new ChangeButton("镜钓","镜钓之戒",new 镜钓之戒().statsInfo()));
		changes.addButton(new ChangeButton("丛林","丛林之戒",new 丛林之戒().statsInfo()));
		changes.addButton(new ChangeButton("门神","门神之戒",new 门神之戒().statsInfo()));
		changes.addButton(new ChangeButton("利害","利害之戒",new 利害之戒().statsInfo()));
		changes.addButton(new ChangeButton("破防","破防之戒",new 破防之戒().statsInfo()));
		changes.addButton(new ChangeButton("法爆","法爆之戒",new 法爆之戒().statsInfo()));
		changes.addButton(new ChangeButton("杀戮","杀戮之戒",new 杀戮之戒().statsInfo()));

		changes.addButton(new ChangeButton(new 四叶草法典(),"法师开局获得"));
		changes.addButton(new ChangeButton(new 鬼帝钟(),"道士开局获得"));
		changes.addButton(new ChangeButton(new 叛忍护额(),"女忍开局获得"));

		changes.addButton(new ChangeButton(new 灵魂焰灯()));
		changes.addButton(new ChangeButton(new 生命蜡烛()));
		changes.addButton(new ChangeButton(new 九龙拉管()));
		changes.addButton(new ChangeButton(new 虫箭(),"替身受到的伤害为90%-4%x等级"));
		changes.addButton(new ChangeButton(new 心之钢()));

	}
	
	public static void 新房间( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("新房间", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton(new 刷怪笼动画(),"刷怪笼房",
											"1/25概率生成，刷怪，镐子可以攻击破坏。"));
		changes.addButton( new ChangeButton(new 泰拉马桶动画(),"泰拉马桶房",
											"交互-50饱食生成大便"));
		changes.addButton( new ChangeButton(new 附魔日晷动画(),"附魔日晷房",
											"交互跳过一天，一天冷却。"));

		changes.addButton(new ChangeButton(new 英雄断剑(),"23层，异世界传送门"));
		changes.addButton(new ChangeButton(new 星之果实(),"13层，周围4个活动雕像(不掉落装备)"));
		changes.addButton( new ChangeButton(new ItemSprite(ItemSpriteSheet.SEED_ICECAP),"魔法冰霜房间",
											"必定生成液火药剂和烈焰花种子。\n" +
											"奖励同魔法火焰房间。"));
		changes.addButton( new ChangeButton(new DM0Sprite(),"DM0房",
											"必定生成麻痹药剂、冰冠花种子。\n" +
											"DM0遇到麻痹、眩晕、魅惑、恐惧、魂飞魄散、冻僵、冻结会死亡，死亡随机掉落卷轴药剂。"));
		changes.addButton( new ChangeButton(new SheepSprite(),"超级魔法绵羊房",
											"必定生成灵视药剂。\n" +
											"超级魔法绵羊是隐形的，只能被灵视药剂发现，可以被击杀，但是每次受伤会随机传送。死亡随机掉落神器、法杖、戒指"));
		changes.addButton( new ChangeButton(new MimicSprite.毒气(),"毒气宝箱怪房",
											"必定生成毒气药剂。\n" +
											"宝箱毒气怪遇到毒气会死亡，死亡随机掉率武器护甲。"));
		changes.addButton( new ChangeButton(Icons.玄武之泉.get(),"玄武之泉",
											"英雄站上面永久，最大防御+5，武器或护甲在上面永久+1倍防御收益。"));
		changes.addButton( new ChangeButton(Icons.大力之泉.get(),"大力之泉",
											"英雄站上面永久+1力量，武器或护甲在上面永久减少3力量需求。"));
		changes.addButton( new ChangeButton(Icons.跃动之泉.get(),"跃动之泉",
											"英雄站上面永久+1敏捷，武器或护甲在上面永久+0.5倍命中和闪避、攻速和移速收益。"));
		changes.addButton( new ChangeButton(Icons.智慧之泉.get(),"智慧之泉",
											"英雄站上面永久+1魔力，神器或法杖在上面永久+1倍魔力收益"));
		changes.addButton( new ChangeButton(Icons.天赋之泉.get(), "天赋之泉",
											"英雄站上面永久+1天赋点，物品在上面升级一次。"));
changes.addButton( new ChangeButton(Icons.幸运之泉.get(), "幸运之泉",
											"英雄站上面永久+1幸运值，物品在上面随机变成更好的物品，即等级+1~3。"));

		changes.addButton(new ChangeButton(Icons.get(Icons.下楼), "地牢",
		"1区装饰墙1/31概率在相邻刷怪并掉落露珠。\n" +
		"1区的出口显示光。\n" +
		"1区5层的水会1/16概率给英雄施加淤泥。\n" +
		"2区的装饰墙会在英雄能发射时提供相邻视野。\n" +
		"3区的装饰墙改成秘银，且从1/4->1/4x1/12概率，并且中心点周围最少8空地板时，中间为木障碍。\n" +
		"4区的装饰桶会在英雄能发射时提供相邻视野。\n" +
		"5区的水会1/16概率给英雄施加燥热。",

		"3区3层添加废弃矿车(1~2秘银)。\n" +
		"1区3层排水室(5~10露珠)，2区3层添加死刑室(随机一把2~4阶武器)。\n" +
		"每个区域3层添加一个符号区域的特别装饰房间，随机2个物品。",

		"三区新增铁轨桥、铁轨平台、铁轨走廊、深渊铁轨、铁轨线房、铁轨管道",
		"雕像通道，平分2、4、5区的通道。\n" +
		"铁轨通道，平分多一半3区的通道。\n" +
		"漏水通道，平分1区的通道。",
		"养鱼房，特别房间，5~10只巨型食人鱼。\n" +
		"养植室，特别房间，随机2种子。\n" +
		"损坏房，特别房间，随机1~2炸弹。\n" +
		"杂乱支柱，特别房间，1个石头或岩砾。\n" +
		"障碍书房，特别房间，随机2张卷轴，以及液火药剂和烈焰花种子。\n" +
		"炼金师卧室，秘密房间，随机5~10炼金能量。\n" +
		"粮仓，特别房间，随机1食物+小包口粮。"));
		changes.addButton( new ChangeButton(Icons.DISTANT_WELL.get(),"干涸大井",
											"特别房间，大井外围每格20%概率生成随机药剂，中间必定一瓶永生秘药。"));
		changes.addButton( new ChangeButton(new 传送阵眼动画(),"传送阵眼",
											"13、18层生成矮人传送魔法阵房，18层3~5个传送水晶。"));

	}
	
	public static void 新法杖( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("新法杖", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
		changes.addButton(new ChangeButton(new 灵月法杖(),"巫女开局获得"));

		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.浓毒法杖), "浓毒法杖",
										   "毒气版酸蚀法杖。\n"+new 浓毒法杖().statsDesc()
		));
		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.潮霆法杖), "潮霆法杖",
										   "连锁距离更远，伤害更高也更危险的加强版雷霆法杖。\n"+new 潮霆法杖().statsDesc()
		));
		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.落石法杖), "落石法杖",
										   "新增法杖。\n"+new 落石法杖().statsDesc()
		));
		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.棱镜法杖), "棱镜法杖",
										   "加强版散射棱光法杖。\n"+new 棱镜法杖().statsDesc()
		));
		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.影织法杖), "影织法杖",
										   "加强版散射解离法杖。\n"+new 影织法杖().statsDesc()
		));
		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.冰海法杖), "冰海法杖",
										   "大范围施法版冰霜法杖。\n"+new 冰海法杖().statsDesc()
		));
		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.烈焰法杖), "烈焰法杖",
										   "单体迷你版焰浪法杖。"+new 烈焰法杖().statsDesc()
		));
	}

	public static void 新选项( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("新选项", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton(Icons.简易轻松开.get(),"简易轻",
											"减少游戏难度。"));
		changes.addButton( new ChangeButton(Icons.系统挂来开.get(),"系统挂来",
											"获得系统和挂的效果。"));
		changes.addButton( new ChangeButton(Icons.高玩禁止开.get(),"高玩禁止",
											"大幅度增加游戏难度。"));
		changes.addButton( new ChangeButton(Icons.更改玩法开.get(),"更改玩法",
											"改变游戏的玩法。"));
		changes.addButton( new ChangeButton(Icons.STATS.get(), "杂项设置",
											"调整游戏一些设定。"));
		
	}
	
	public static void 新怪物( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("新怪物", true, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton(new UndeadSprite(),"矮人官臣",
											"四区怪物，替换五层的一个魔像、矮人术士，替换四层的一个矮人术士。"));

		changes.addButton( new ChangeButton(new 地狱猎犬动画(),"地狱猎犬",
											"五区怪物，替换三四五层的恶魔撕裂者和1个邪眼。"));
		changes.addButton( new ChangeButton(new 绿尸寒动画(),"绿尸寒",
											"新增矮人尸群的变异体。"));
		changes.addButton( new ChangeButton(new 魅魔帝女动画(),"魅魔帝女",
											"新增魅魔帝女的变异体。"));
		changes.addButton( new ChangeButton(new 石虱动画(),"石虱",
											"三区怪物，替换二层的吸血蝙蝠。"));
		changes.addButton( new ChangeButton(new 蠕虫动画(),"蠕虫",
											"三区怪物，替换一和二层的吸血蝙蝠。\n" +
											"受到伤害后会在敌人6格范围内随机传送"));
		changes.addButton( new ChangeButton(new 水蛭动画(),"水蛭",
											"一区怪物，替换二和三层的啮齿老鼠。\n" +
											"在水中每回合恢复20%最大生命。\n" +
											"80%吸血"));
		changes.addButton( new ChangeButton(new 蟑螂动画(),"蟑螂",
											"一区怪物，替换1、2层的1只下水道巨蛇。\n" +
											"没攻击前移速仅60%，与敌人距离小于等于2时最大闪避为0。\n" +
											"受到物理攻击伤害超过1，像史莱姆那样衰减。"));
		changes.addButton( new ChangeButton(new 骷髅战士动画(),"骷髅战士",
											"新增骷髅的变异体。\n" +
											"死亡掉落单手剑、长剑、巨剑任意一个。"));
		
	}

	public static void 新表情( ArrayList<ChangeInfo> changeInfos ) {

		ChangeInfo changes = new ChangeInfo("新表情", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton(Icons.get(Icons.睡眠), "睡眠",
											"将原版改成此"));
		changes.addButton( new ChangeButton(Icons.get(Icons.感叹), "感叹",
											"将原版改成此"));
		changes.addButton( new ChangeButton(Icons.get(Icons.问号), "问号",
											"将原版改成此"));
		changes.addButton( new ChangeButton(Icons.get(Icons.调查), "调查",
											"将原版改成此"));

		changes.addButton( new ChangeButton(Icons.get(Icons.无语), "无语",
											"2次未命中"));
		changes.addButton( new ChangeButton(Icons.get(Icons.扣6), "扣6",
											"受到大于1/2生命的伤害"));
		changes.addButton( new ChangeButton(Icons.get(Icons.愤怒), "愤怒",
											"逃跑失败、被伏击、50%视野外受伤"));
		changes.addButton( new ChangeButton(Icons.get(Icons.爱心), "爱心",
											"魅惑"));
		changes.addButton( new ChangeButton(Icons.get(Icons.礼物), "礼物",
											"嬗变物品、拾取可升级物品"));
		changes.addButton( new ChangeButton(Icons.get(Icons.微笑), "微笑",
											"鉴定没诅咒的物品，且带等级"));
		changes.addButton( new ChangeButton(Icons.get(Icons.滑稽), "滑稽",
											"施法"));
		changes.addButton( new ChangeButton(Icons.get(Icons.歪嘴), "歪嘴",
											"暴击、蛇皮走位"));
		changes.addButton( new ChangeButton(Icons.get(Icons.吃瓜), "吃瓜",
											"找敌人过不去"));
		changes.addButton( new ChangeButton(Icons.get(Icons.哭泣), "哭泣",
											"受到大于1/3生命的伤害、诅咒物品、被偷东西、打不死蟑螂、被监狱守卫拉"));

	}
	public static void 新杂项(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("新杂项", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton( new ChangeButton(Icons.get(Icons.DISPLAY), "新手引导",
											"让玩家知道该知道的功能。"));
		changes.addButton( new ChangeButton(Icons.get(Icons.下载), "查看/下载",
											"查看/下载的功能"));
		changes.addButton( new ChangeButton(Icons.get(Icons.QQ), "加群按钮",
											"加群按钮"));
		changes.addButton( new ChangeButton(Icons.get(Icons.邮件), "邮件反馈",
											"发邮件按钮"));
		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.WEAPON_HOLDER,new ItemSprite.Glowing( 0xFFFFFF )), "诅咒附魔",
		"重创\n" +
		"对康血敌人的攻击伤害+20%",

		"诡秘\n" +
		"伏击伤害+20%",

		"除魔\n" +
		"对恶魔亡灵的攻击伤害+20%",

		"破甲\n" +
		"攻击伤害+敌人最大防御",

		"精准\n" +
		"总命中+30%"));
		changes.addButton(new ChangeButton(new ItemSprite(ItemSpriteSheet.ARMOR_HOLDER,new ItemSprite.Glowing( 0xFFFFFF )), "刻印",
		"守护\n" +
		"物理抗性+2。",

		"轻便\n" +
		"闪避+20%。",

		"虐待\n" +
		"恢复8%受到物理伤害的生命。",

	   "冰心\n" +
		"2格范围的敌人攻速和移速-20%。"
		));

		changes.addButton( new ChangeButton(Icons.ALCHEMY.get(),"炼金",
											"配方\n" +
											"小包口粮消耗3能量=口粮。\n" +
											"口粮+护甲修理工具包+2能量=布甲。\n" +
											"布甲+护甲修理工具包+4能量=皮甲。\n" +
											"皮甲+护甲修理工具包+6能量=链甲。\n" +
											"链甲+护甲修理工具包+8能量=鳞甲。\n" +
											"鳞甲+护甲修理工具包+10能量=板甲。" ,

											"匕首+金液+6能量=锯齿匕首。\n" +
											"短剑+金液+6能量=单手剑。\n",

											"短弓+金液+秘银+9能量=灵能短弓。\n" +
											"长匕首+秘银+9能量=细剑。\n" +
											"单手+秘银剑+9能量=长剑。\n" +
											"手斧+秘银剑+9能量=战斧。" ,

											"短柄镰+秘银+12能量=战镰。\n" +
											"长剑+秘银+12能量=巨剑。\n"+
											"石头+炸弹+12能量=震爆方石。\n"+
											"长矛+秘银+12能量=关刀。\n"+
											"镶钉手套+秘银+12能量魔岩拳套。",

											"魔岩拳套+浮空药剂+器灵+15能量=星云拳套。\n" +
											"链枷+水灵秘药+器灵+15能量=猪鲨链球。\n" +
											"狼筅+武士刀+器灵+15能量=虚哭神去。\n" +
											"链刃+炸弹+器灵+15能量=日炎链刃。\n" +
											"长匕首+隐形药剂+器灵+15能量=暗杀之刃。\n" +
											"战锤+浮空药剂+器灵+15能量=重锤。\n" +
											"长剑+龙血秘药+器灵+15能量=下界合金剑。\n" +
											"巨剑+治疗药剂+器灵+15能量=饮血之剑。\n" +
											"战镰+复仇卷轴+器灵+15能量=死神镰刀。\n" +
											"镐子+木棍+器灵+15能量=钻石镐。\n" +
											"三叉戟+水灵秘药+器灵+15能量=海神三叉戟。\n" +
											"弯刀+液火药剂+器灵+15能量=火焰剑。\n" +
											"手里剑+冰霜药剂+器灵+15能量=寒冰镖。\n" +
											"战镰+大地护甲合剂+器灵+15能量=地裂镰。\n" +
											"长匕首+冰霜药剂+器灵+15能量=臻冰刃。",

											"紊乱魔药+5能量=净化药剂，无序结晶+5能量=祛邪卷轴。\n" +
											"生肉+隐形药剂+4能量=幻影鱼肉。"
		));
		changes.addButton( new ChangeButton(Icons.CALENDAR.get(), "日历",
				"地牢探索指南新增日历节日。\n" +
				"新增妇女节、植树节、清明节、游戏周年、520、端午节、618、七夕(奇袭)节、中元节、中秋节、国庆节、程序员(1024)节、双十一。"));

	}
}
