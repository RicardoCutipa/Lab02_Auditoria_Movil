package o;

import com.snaptube.premium.configs.Config;
import com.snaptube.premium.lyric.SongEntity;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class wh7 {
    public static final wh7 a = new wh7();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String K = Config.K();
        b = K;
        String str = GlobalConfig.CONTENT_DIRS[GlobalConfig.ContentDir.SONG_IMAGE.ordinal()];
        c = str;
        d = K + "/" + str;
    }

    public static final void a(String str) {
        cr3.f(str, "filePath");
        File l = di2.l(str);
        File parentFile = l.getParentFile();
        cr3.e(l, "file");
        String h = ui2.h(l);
        File file = new File(parentFile, h + ".lrc");
        if (!file.exists()) {
            File parentFile2 = l.getParentFile();
            String h2 = ui2.h(l);
            file = new File(parentFile2, h2 + "_private.lrc");
        }
        if (file.exists()) {
            file.delete();
        }
    }

    public static final String b(SongEntity songEntity, TaskInfo.ContentType contentType, String str) {
        cr3.f(songEntity, "songEntity");
        cr3.f(contentType, "contentType");
        if (cr3.a(songEntity.getLyricsDistributionScope(), SongEntity.SCOPE_PRIVATE)) {
            return a.c(contentType, str);
        }
        return a.d(contentType, str);
    }

    public static final String e(TaskInfo.ContentType contentType, String str) {
        cr3.f(contentType, "contentType");
        wh7 wh7Var = a;
        String d2 = wh7Var.d(contentType, str);
        if (!di2.v(d2)) {
            d2 = wh7Var.c(contentType, str);
        }
        if (!di2.v(d2)) {
            d2 = null;
        }
        ProductionEnv.d("SongUtils", "getLyricFilePath filePath = " + d2);
        return d2;
    }

    public static final String f() {
        String str = b;
        return str + "/temp";
    }

    public static final String g(String str) {
        cr3.f(str, "vId");
        String f = f();
        return f + "/" + str + ".lrc";
    }

    public static final boolean h(TaskInfo taskInfo) {
        cr3.f(taskInfo, "taskInfo");
        TaskInfo.ContentType contentType = taskInfo.B;
        cr3.e(contentType, "taskInfo.contentType2");
        if (e(contentType, taskInfo.i()) != null) {
            return true;
        }
        return false;
    }

    public static final boolean j(String str) {
        cr3.f(str, "vId");
        return di2.v(g(str));
    }

    public static final void k(String str, String str2) {
        cr3.f(str, "oldFilePath");
        cr3.f(str2, "newFilePath");
        File file = new File(str);
        String h = ui2.h(file);
        String h2 = ui2.h(new File(str2));
        File parentFile = file.getParentFile();
        File file2 = new File(parentFile, h + ".lrc");
        if (!file2.exists()) {
            File parentFile2 = file.getParentFile();
            file2 = new File(parentFile2, h + "_private.lrc");
        }
        if (file2.exists()) {
            String absolutePath = file2.getAbsolutePath();
            cr3.e(absolutePath, "oldLyricFilePath");
            di2.W(absolutePath, wq7.G(absolutePath, h, h2, false, 4, null));
        }
    }

    public final String c(TaskInfo.ContentType contentType, String str) {
        String str2 = null;
        if (str != null) {
            str2 = StringsKt__StringsKt.Y0(str, ".", null, 2, null);
        }
        String str3 = str2 + "_private.lrc";
        ProductionEnv.d("SongUtils", "generateLyricFilePathPrivate path = " + str3);
        return str3;
    }

    public final String d(TaskInfo.ContentType contentType, String str) {
        String str2 = null;
        if (str != null) {
            str2 = StringsKt__StringsKt.Y0(str, ".", null, 2, null);
        }
        String str3 = str2 + ".lrc";
        ProductionEnv.d("SongUtils", "generateLyricFilePathPublic = " + str3);
        return str3;
    }

    public final boolean i(String str) {
        if (str == null || !wq7.w(str, "_private.lrc", false, 2, null)) {
            return false;
        }
        return true;
    }
}
