package o;

import android.net.Uri;
import java.util.List;
/* loaded from: classes3.dex */
public class zs7 {
    public static boolean a(String str) {
        if (!hb9.t(str) && !b(str)) {
            return false;
        }
        return true;
    }

    public static boolean b(String str) {
        Uri parse = Uri.parse(str);
        if (!hb9.l(parse.getHost(), "tiktok.com")) {
            return false;
        }
        List<String> pathSegments = parse.getPathSegments();
        if (pathSegments.size() < 2) {
            return false;
        }
        return "video".equals(pathSegments.get(1));
    }
}
