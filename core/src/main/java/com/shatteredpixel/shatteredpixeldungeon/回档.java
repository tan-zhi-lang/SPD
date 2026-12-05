package com.shatteredpixel.shatteredpixeldungeon;

import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.watabou.utils.Bundle;
import com.watabou.utils.FileUtils;

import java.io.IOException;

/**
 * 无限回档：每 {@link #回合间隔} 回合把整个存档目录快照一份到目录下的「回档」子目录，
 * 完全死亡后可以把它覆盖回去，回到快照那一刻。
 * <p>路径走 {@code GamesInProgress.gameFolder} + {@code FileUtils}，桌面端与安卓端通用。
 */
public final class 回档 {

	/** 两次快照之间的回合数 */
	public static final int 回合间隔 = 150;

	private static final String 快照目录名		= "回档";
	private static final String 元数据文件名	= "meta.dat";
	private static final String 存档主文件名	= "game.dat";
	private static final String 层数键		= "depth";
	private static final String 回合键		= "turn";

	/** 把当前存档目录整体快照一份；回合数只用于在死亡界面显示快照时间 */
	public static void 备份( int 回合 ) {

		int 槽位 = GamesInProgress.curSlot;
		if (槽位 < 0 || Dungeon.hero == null || !Dungeon.hero.isAlive()) return;

		String 存档目录 = GamesInProgress.gameFolder( 槽位 );
		String 快照目录 = 存档目录 + "/" + 快照目录名;

		try {
			//先清掉旧快照，避免残留过期层文件
			FileUtils.deleteDir( 快照目录 );

			for (String 文件 : FileUtils.filesInDir( 存档目录 )) {
				if (快照目录名.equals( 文件 )) continue;
				byte[] 数据 = FileUtils.getFileHandle( 存档目录 + "/" + 文件 ).readBytes();
				FileUtils.getFileHandle( 快照目录 + "/" + 文件 ).writeBytes( 数据, false );
			}

			//缺 game.dat 说明快照不完整，不留脏快照
			if (!FileUtils.fileExists( 快照目录 + "/" + 存档主文件名 )) {
				FileUtils.deleteDir( 快照目录 );
				return;
			}

			Bundle 信息 = new Bundle();
			信息.put( 层数键, Dungeon.depth );
			信息.put( 回合键, 回合 );
			FileUtils.bundleToFile( 快照目录 + "/" + 元数据文件名, 信息 );

		} catch (Exception e) {
			ShatteredPixelDungeon.reportException( e );
		}
	}

	/** 快照元数据；没有有效快照时返回 null，并把残缺快照清掉 */
	public static Bundle 元数据() {

		String 快照目录 = GamesInProgress.gameFolder( GamesInProgress.curSlot ) + "/" + 快照目录名;

		if (!FileUtils.dirExists( 快照目录 )) return null;
		if (!FileUtils.fileExists( 快照目录 + "/" + 存档主文件名 )) {
			FileUtils.deleteDir( 快照目录 );
			return null;
		}

		try {
			return FileUtils.bundleFromFile( 快照目录 + "/" + 元数据文件名 );
		} catch (IOException e) {
			return null;
		}
	}

	public static boolean 有快照() {
		return 元数据() != null;
	}

	/** 死亡界面用的描述，例如「第3层 · 第450回合的存档」 */
	public static String 快照描述() {
		Bundle 信息 = 元数据();
		if (信息 == null) return "最近一次快照";
		int 层 = 信息.getInt( 层数键 );
		int 回合 = 信息.getInt( 回合键 );
		if (回合 <= 0) return "第" + 层 + "层的开局存档";
		return "第" + 层 + "层 · 第" + 回合 + "回合的存档";
	}

	/** 把快照覆盖回存档目录，成功返回 true */
	public static boolean 恢复() {

		int 槽位 = GamesInProgress.curSlot;
		String 存档目录 = GamesInProgress.gameFolder( 槽位 );
		String 快照目录 = 存档目录 + "/" + 快照目录名;

		if (!FileUtils.dirExists( 快照目录 )) return false;
		if (!FileUtils.fileExists( 快照目录 + "/" + 存档主文件名 )) return false;

		try {
			//清空死亡后残缺的存档目录（保留快照目录本身）
			for (String 文件 : FileUtils.filesInDir( 存档目录 )) {
				if (快照目录名.equals( 文件 )) continue;
				FileUtils.deleteFile( 存档目录 + "/" + 文件 );
			}
			//快照内容拷回存档目录，元数据本身不拷
			for (String 文件 : FileUtils.filesInDir( 快照目录 )) {
				if (元数据文件名.equals( 文件 )) continue;
				byte[] 数据 = FileUtils.getFileHandle( 快照目录 + "/" + 文件 ).readBytes();
				FileUtils.getFileHandle( 存档目录 + "/" + 文件 ).writeBytes( 数据, false );
			}
			return FileUtils.fileExists( GamesInProgress.gameFile( 槽位 ) );

		} catch (Exception e) {
			ShatteredPixelDungeon.reportException( e );
			return false;
		}
	}

	/** 回档并重新进入游戏 */
	public static void 执行() {

		if (!恢复()) return;

		//死亡时槽位被标记为空，要先清缓存再 check，否则读到 null
		GamesInProgress.setUnknown( GamesInProgress.curSlot );
		if (GamesInProgress.check( GamesInProgress.curSlot ) == null) return;

		Dungeon.hero = null;
		Dungeon.level = null;
		Dungeon.daily = Dungeon.dailyReplay = false;
		InterlevelScene.mode = InterlevelScene.Mode.CONTINUE;
		ShatteredPixelDungeon.switchScene( InterlevelScene.class );
	}

	private 回档() {
	}
}
