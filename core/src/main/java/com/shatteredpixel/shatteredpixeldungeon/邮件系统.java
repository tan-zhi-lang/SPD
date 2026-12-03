package com.shatteredpixel.shatteredpixeldungeon;

import com.badlogic.gdx.Application.ApplicationType;
import com.badlogic.gdx.Gdx;
import com.shatteredpixel.shatteredpixeldungeon.utils.GLog;

import java.net.URI;
import java.net.URLEncoder;

/**
 * 邮件发送工具类
 */
public class 邮件系统{

	public static boolean 发送邮件() {
		return 发送邮件("");
	}
	public static boolean 发送邮件(String body) {
		try {
			// 直接使用字符串"UTF-8"替代StandardCharsets.UTF_8（适配API 16）
			String encodedSubject = URLEncoder.encode("[问题反馈]来自玩家的问题/建议", "UTF-8");
			String encodedBody = URLEncoder.encode("请在这里描述你的问题或建议："+body, "UTF-8");

			URI mailtoUri = new URI("mailto:" + "tzj944313630@163.com" +
					"?subject=" + encodedSubject +
					"&body=" + encodedBody);

			if (Gdx.app.getType() == ApplicationType.Android) {
				// Android端：ACTION_VIEW拉起系统邮件App
				if (Gdx.net.openURI(mailtoUri.toString())) {
					return true;
				}
			} else {
			}
		} catch (Exception e) {
			//编码异常等情况，走下方提示
		}
		GLog.w("未检测到邮件客户端，请手动发送邮件至 tzj944313630@163.com");
		return false;
	}
}
