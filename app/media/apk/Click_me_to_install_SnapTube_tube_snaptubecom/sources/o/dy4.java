package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class dy4 {
    public static final Pattern a = Pattern.compile("(?:.*#!)?/stories/([^/]+)/(\\d+)(?:[?/][^/]*)?$");
    public static final Pattern b = Pattern.compile("(?:.*#!)?/stories/(\\d+)/[^/]+(?:/.*)?");
    public static final Pattern c = Pattern.compile("(?:.*#!)?/reels?/([^/]+)(?:[?/][^/]*)?$");

    public static boolean a(List list) {
        if (list == null) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (((Format) it2.next()).isImage()) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str) {
        if (!TextUtils.isEmpty(str) && c(str)) {
            String i = zb8.i(str);
            if (!TextUtils.isEmpty(i)) {
                return b.matcher(i).matches();
            }
        }
        return false;
    }

    public static boolean c(String str) {
        return yb8.d(str, "facebook.com", "fb.watch");
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str) || !e(str)) {
            return false;
        }
        String i = zb8.i(str);
        if (TextUtils.isEmpty(i) || !a.matcher(i).matches()) {
            return false;
        }
        return true;
    }

    public static boolean e(String str) {
        return yb8.d(str, "instagram.com", "ig.me");
    }

    public static boolean f(String str) {
        if ((e(str) && !d(str)) || (c(str) && (!GlobalConfig.isSTStoryApiExtractEnabled() || !b(str)))) {
            return true;
        }
        return false;
    }

    public static boolean g(String str) {
        return yb8.d(str, "pinterest.com", "pin.it");
    }

    public static boolean h(String str) {
        return yb8.d(str, "tiktok.com");
    }

    public static boolean i(String str) {
        return yb8.d(str, "twitter.com", "x.com");
    }

    public static boolean j(VideoInfo videoInfo) {
        if (videoInfo == null) {
            return false;
        }
        List<Format> formats = videoInfo.getFormats();
        if (a(formats)) {
            return true;
        }
        if (formats != null && formats.size() == 1) {
            return false;
        }
        if (videoInfo.isMultiMedia()) {
            return true;
        }
        if (k(videoInfo.getSource()) && formats != null) {
            int i = 0;
            for (Format format : formats) {
                if (MediaUtil.l(format.getTag())) {
                    i++;
                }
            }
            if (formats.size() - i > 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(String str) {
        if (!g(str) && !d(str)) {
            return false;
        }
        return true;
    }
}
