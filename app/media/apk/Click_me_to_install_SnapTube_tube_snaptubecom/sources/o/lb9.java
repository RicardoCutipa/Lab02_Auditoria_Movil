package o;

import android.util.LruCache;
import com.snaptube.extractor.pluginlib.models.VideoMeta;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class lb9 {
    public static final LruCache a = new LruCache(3);

    public static String a(String str) {
        return "https://www.youtube.com/oembed?url=" + zb8.o("https://www.youtube.com/watch?v=" + str) + "&format=json";
    }

    public static VideoMeta b(String str) {
        try {
            VideoMeta a2 = VideoMeta.a(new JSONObject(c(str)));
            if (a2 != null) {
                a.put(str, a2);
            }
            return a2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String c(String str) {
        return gz8.A(a(str));
    }

    public static String d(String str) {
        try {
            VideoMeta videoMeta = (VideoMeta) a.get(str);
            if (videoMeta != null) {
                return videoMeta.b;
            }
            VideoMeta b = b(str);
            if (b != null) {
                return b.b;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String e(String str) {
        try {
            VideoMeta videoMeta = (VideoMeta) a.get(str);
            if (videoMeta != null) {
                return videoMeta.a;
            }
            VideoMeta b = b(str);
            if (b != null) {
                return b.a;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void f(String str, String str2, String str3) {
        if (!h08.b(str) && !h08.b(str2) && !h08.b(str3)) {
            a.put(str, new VideoMeta(str2, str3));
        }
    }
}
