package o;

import android.net.Uri;
/* loaded from: classes3.dex */
public class el {
    public static String a(Uri uri) {
        if (uri == null) {
            return null;
        }
        String uri2 = uri.toString();
        return uri2.replace(uri.getScheme() + "://" + uri.getHost(), "");
    }
}
