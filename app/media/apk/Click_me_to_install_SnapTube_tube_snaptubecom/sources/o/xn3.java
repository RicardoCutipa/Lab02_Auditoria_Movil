package o;

import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public abstract class xn3 {
    public static final Pattern a = Pattern.compile("ins_\\{thumbnail:([^\\}]*?)\\}");

    public static void a(List list) {
        DownloadInfo downloadInfo;
        DownloadInfo b;
        if (kn8.j().d().f() && list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (InstagramCodec.isAudioMp3(((DownloadInfo) it2.next()).getMime())) {
                    return;
                }
            }
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    downloadInfo = (DownloadInfo) it3.next();
                    if (InstagramCodec.isVideoExt(downloadInfo.getFormatExt())) {
                        break;
                    }
                } else {
                    downloadInfo = null;
                    break;
                }
            }
            if (downloadInfo != null && (b = tq1.b(downloadInfo.getDownloadUrl(), downloadInfo.getReferer(), "mp3", InstagramCodec.VIDEO_TO_MP3)) != null) {
                list.add(b);
            }
        }
    }

    public static String b(String str) {
        return "ins_{thumbnail:url}".replace("url", str);
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = a.matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(1);
    }

    public static boolean d(String str) {
        if (str != null && str.startsWith("ins_")) {
            return true;
        }
        return false;
    }

    public static boolean e(String str) {
        return zb8.l(str, "/accounts/login");
    }
}
