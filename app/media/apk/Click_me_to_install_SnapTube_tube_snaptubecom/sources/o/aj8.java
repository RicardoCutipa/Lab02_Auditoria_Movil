package o;

import java.net.URI;
import java.util.Locale;
/* loaded from: classes4.dex */
public class aj8 {
    public static final Locale a = Locale.ENGLISH;

    public static String a(String str) {
        String lowerCase = str.toLowerCase(a);
        int indexOf = lowerCase.indexOf(47, 8);
        if (indexOf != -1) {
            lowerCase = lowerCase.substring(0, indexOf);
        }
        String host = new URI(lowerCase).getHost();
        if (host == null) {
            return lowerCase;
        }
        if (host.startsWith("www.")) {
            return host.substring(4);
        }
        return host;
    }

    public static boolean b(String str) {
        if (l7.a() && (s01.k().a(str) || pu.e().a(str))) {
            return true;
        }
        return false;
    }
}
