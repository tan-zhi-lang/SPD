package com.shatteredpixel.shatteredpixeldungeon.actors.hero;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 海克斯注册表：名字、等级(1/2/3)、初始权重、描述在此一处定义。
 * 等级=0 的条目为历史遗留描述（从未进随机池），不参与 海克斯重置。
 * <p>当前为框架接入阶段：只登记等级 0 条目，1-3 级玩法条目暂不移植。
 */
public class 海克斯 {

	public final String 名字;
	public final int 等级;
	public final int 权重;
	public final String 描述;

	public 海克斯(String 名字, int 等级, String 描述){
		this.名字 = 名字;
		this.等级 = 等级;
		this.权重 = 2;
		this.描述 = 描述;
	}

	public 海克斯(String 名字, int 等级, int 权重, String 描述){
		this.名字 = 名字;
		this.等级 = 等级;
		this.权重 = 权重;
		this.描述 = 描述;
	}

	public static final List<海克斯> 表 = new ArrayList<>();

	private static final Map<String, 海克斯> 索引 = new HashMap<>();

	static {
		//接入阶段：注册表只登记「海克斯触发」里有实际实现的条目，避免出现选了没效果的条目。
		//目前 海克斯触发 只有 海克斯获取:xxx 内部条目（不进池），因此表为空。
		//后续回补某条海克斯时，先在 海克斯系统.海克斯触发 补 case，再在此登记。

		for (海克斯 h : 表) {
			索引.put(h.名字, h);
		}
	}

	/** 按名字查海克斯，查不到返回 null */
	public static 海克斯 查(String 名字) {
		return 索引.get(名字);
	}
}
