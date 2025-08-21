package o;

import com.snaptube.video.videoextractor.net.HttpHeader;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class be2 {
    public static List a(List list) {
        if (list == null) {
            list = new ArrayList();
        }
        if (!gz8.s(list, "User-Agent")) {
            list.add(new HttpHeader("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36"));
        }
        list.add(new HttpHeader(HttpHeader.KEY_SEC_FETCH_MODE, "navigate"));
        return list;
    }

    public static List b(String str, List list) {
        if (!d(str)) {
            return a(list);
        }
        return list;
    }

    public static String c(String str) {
        if (d(URI.create(str).getHost())) {
            return "Mozilla/5.0 (Linux; Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/66.0.3359.181 Mobile Safari/537.36";
        }
        if (kn8.j().d().h()) {
            return "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36";
        }
        return "Mozilla/5.0 (iPad; CPU OS 16_7_10 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1,gzip(gfe)";
    }

    public static boolean d(String str) {
        if (!h08.b(str) && str.startsWith("m")) {
            return true;
        }
        return false;
    }

    public static String e(String str) {
        if (d(zb8.g(str))) {
            return str.replace("m.facebook.com", "www.facebook.com");
        }
        return str;
    }

    public static String f(String str) {
        String g = zb8.g(str);
        if (d(g)) {
            return str.replace("m.facebook.com", "www.facebook.com");
        }
        if (h08.a(g, "www.facebook.com")) {
            return str.replace(g, "m.facebook.com");
        }
        return str;
    }
}
