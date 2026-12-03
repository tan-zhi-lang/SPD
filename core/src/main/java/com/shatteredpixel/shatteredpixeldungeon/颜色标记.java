package com.shatteredpixel.shatteredpixeldungeon;

import java.util.ArrayList;

/**
 * 富文本颜色标记的唯一来源。
 * 负责：标记字符、对应的颜色值、以及把粘连在文本里的标记拆成独立 token。
 * 渲染层（RenderedTextBlock2）与日志层（GLog2）都从这里取标记，避免各写一份。
 */
public final class 颜色标记 {

	public static final String 红 = "**";
	public static final String 橙 = "==";
	public static final String 黄 = "__";
	public static final String 绿 = "＋＋";
	public static final String 青 = "!!";
	public static final String 蓝 = "@@";
	public static final String 靛 = "??";
	public static final String 紫 = "##";
	public static final String 粉 = "^^";
	public static final String 棕 = ";;";
	public static final String 米 = ";;";
	public static final String 灰 = "－－";
	public static final String 黑 = ",,";

	/** 高亮标记：颜色由渲染层决定（标题色），不在此表内 */
	public static final String 高亮 = "_";

	/** 未激活颜色 */
	public static final int 无色 = -1;

	private static final 颜色标记[] 全部 = {
			new 颜色标记(红, 0xFF4444),
			new 颜色标记(橙, 0xFF8800),
			new 颜色标记(黄, 0xFFD700),
			new 颜色标记(绿, 0x00FF00),
			new 颜色标记(青, 0xb2f2ff),
			new 颜色标记(蓝, 0x3399FF),
			new 颜色标记(靛, 0x2c0d49),
			new 颜色标记(紫, 0x8800FF),
			new 颜色标记(粉, 0xFF69B4),
			new 颜色标记(棕, 0x8F4E35),
			new 颜色标记(米, 0xF5F5DC),
			new 颜色标记(灰, 0x999999),
			new 颜色标记(黑, 0x000000)
	};

	private final String 标记;
	private final int 颜色;

	private 颜色标记(String 标记, int 颜色){
		this.标记 = 标记;
		this.颜色 = 颜色;
	}

	public String 标记(){
		return 标记;
	}

	public int 颜色(){
		return 颜色;
	}

	/** 精确匹配一个 token；不是颜色标记时返回 null */
	public static 颜色标记 解析(String token){
		if (token == null) return null;
		for (颜色标记 候选 : 全部){
			if (候选.标记.equals(token)) return 候选;
		}
		return null;
	}

	/**
	 * 把平台切分后的 token 再按标记拆开。
	 * 顺带合并被平台拆成单字符的标记（安卓会把“＋＋”拆成两个“＋”）。
	 */
	public static ArrayList<String> 拆分(String[] tokens){
		ArrayList<String> result = new ArrayList<>();
		for (String token : 合并拆散标记(tokens)){
			if (token == null){
				result.add(null);
				continue;
			}
			if (token.isEmpty()) continue;
			拆出标记(token, result);
		}
		return result;
	}

	private static void 拆出标记(String token, ArrayList<String> 输出){
		StringBuilder 普通文本 = new StringBuilder();
		int 位置 = 0;
		while (位置 < token.length()){
			颜色标记 命中 = 最长匹配(token, 位置);
			if (命中 != null){
				吐出(普通文本, 输出);
				输出.add(命中.标记());
				位置 += 命中.标记().length();
			} else if (token.charAt(位置) == '_'){
				吐出(普通文本, 输出);
				输出.add(高亮);
				位置++;
			} else {
				普通文本.append(token.charAt(位置));
				位置++;
			}
		}
		吐出(普通文本, 输出);
	}

	private static void 吐出(StringBuilder 缓冲, ArrayList<String> 输出){
		if (缓冲.length() > 0){
			输出.add(缓冲.toString());
			缓冲.setLength(0);
		}
	}

	/** 优先匹配长标记，避免“__”被拆成两个“_” */
	private static 颜色标记 最长匹配(String token, int 起点){
		for (颜色标记 候选 : 全部){
			if (token.startsWith(候选.标记, 起点)) return 候选;
		}
		return null;
	}

	private static ArrayList<String> 合并拆散标记(String[] tokens){
		ArrayList<String> merged = new ArrayList<>();
		for (String token : tokens){
			if (token == null){
				merged.add(null);
				continue;
			}
			if (token.isEmpty()) continue;
			int 末尾 = merged.size() - 1;
			if (末尾 >= 0 && 是可拆散字符(token) && token.equals(merged.get(末尾))){
				merged.set(末尾, token + token);
			} else {
				merged.add(token);
			}
		}
		return merged;
	}

	/** 单字符若正好是某个双字符同文标记的一半，则可能被平台拆散 */
	private static boolean 是可拆散字符(String token){
		if (token.length() != 1) return false;
		char 字符 = token.charAt(0);
		for (颜色标记 候选 : 全部){
			if (候选.标记.length() == 2
					&& 候选.标记.charAt(0) == 字符
					&& 候选.标记.charAt(1) == 字符){
				return true;
			}
		}
		return false;
	}
}
