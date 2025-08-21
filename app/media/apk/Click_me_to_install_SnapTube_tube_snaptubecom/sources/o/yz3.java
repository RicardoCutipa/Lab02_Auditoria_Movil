package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.media.model.DefaultPlaylist;
import com.snaptube.media.model.IPlaylist;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.io.IOException;
import java.util.List;
/* loaded from: classes4.dex */
public class yz3 {
    public static String a = "com.dywx.larkplayer";

    public static File a(boolean z) {
        DefaultPlaylist defaultPlaylist;
        GlobalConfig.ContentDir contentDir;
        String playlistFileFullPath = GlobalConfig.getPlaylistFileFullPath(z);
        if (!TextUtils.isEmpty(playlistFileFullPath)) {
            File file = new File(playlistFileFullPath);
            if (file.isFile() && file.exists()) {
                return file;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SnapTube ");
        if (z) {
            defaultPlaylist = DefaultPlaylist.ALL_VIDEOS;
        } else {
            defaultPlaylist = DefaultPlaylist.ALL_AUDIOS;
        }
        sb.append(defaultPlaylist.getName());
        sb.append(".pls");
        String sb2 = sb.toString();
        if (z) {
            contentDir = GlobalConfig.ContentDir.VIDEO;
        } else {
            contentDir = GlobalConfig.ContentDir.AUDIO;
        }
        File file2 = new File(new File(q99.w(contentDir)), sb2);
        try {
            file2.createNewFile();
        } catch (IOException e) {
            ProductionEnv.errorLog("playListFile", e);
        }
        GlobalConfig.setPlaylistFileFullPath(file2.getAbsolutePath(), z);
        return file2;
    }

    public static lc3 b() {
        return ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).j();
    }

    public static String c(boolean z) {
        String playlistFileFullPath = GlobalConfig.getPlaylistFileFullPath(z);
        if (TextUtils.isEmpty(playlistFileFullPath) || !new File(playlistFileFullPath).exists()) {
            return null;
        }
        return playlistFileFullPath;
    }

    public static String d() {
        return m03.D("larkplayer");
    }

    public static boolean e() {
        return m03.W(a);
    }

    public static File f(Context context, IPlaylist iPlaylist, boolean z, List list) {
        boolean z2;
        boolean z3;
        rw5 rw5Var = new rw5();
        List b = gw5.b(context, gw5.c(iPlaylist));
        if (!z) {
            b = iPlaylist.f();
        }
        boolean z4 = false;
        if (m03.A() != null) {
            String a2 = m03.A().a();
            if (iPlaylist.getType() == 3) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (TextUtils.equals(a2, GlobalConfig.getPlaylistFileFullPath(z3))) {
                File file = new File(m03.A().a());
                if (file.isFile() && file.exists()) {
                    rw5Var.c(context, b, list, file);
                    return file;
                }
            }
        }
        if (iPlaylist.getType() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        File a3 = a(z2);
        String absolutePath = a3.getAbsolutePath();
        if (iPlaylist.getType() == 3) {
            z4 = true;
        }
        GlobalConfig.setPlaylistFileFullPath(absolutePath, z4);
        rw5Var.e(context, b, a3, list);
        return a3;
    }

    public static File g(Context context, String str, List list) {
        try {
            IPlaylist iPlaylist = (IPlaylist) gn6.e(b().R(Long.valueOf(str).longValue()));
            if (iPlaylist == null) {
                return null;
            }
            return f(context, iPlaylist, true, list);
        } catch (IOException | NumberFormatException unused) {
            return null;
        }
    }
}
