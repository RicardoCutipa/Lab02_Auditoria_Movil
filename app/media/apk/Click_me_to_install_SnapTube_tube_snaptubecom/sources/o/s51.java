package o;

import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.CookieHandler;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class s51 {
    public static String a(String str) {
        try {
            String b = b(CookieHandler.getDefault(), str);
            if (h08.b(b)) {
                return b(lb2.a(), str);
            }
            return b;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(CookieHandler cookieHandler, String str) {
        Map<String, List<String>> map = cookieHandler.get(URI.create(str), new HashMap());
        if (map != null && !map.isEmpty()) {
            return c(map.get(HttpHeader.KEY_COOKIE));
        }
        return null;
    }

    public static String c(List list) {
        if (su0.d(list)) {
            return null;
        }
        return a79.a("; ", list);
    }

    public static void d() {
        try {
            lb2.a().getCookieStore().removeAll();
        } catch (Exception unused) {
        }
    }
}
