package o;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public abstract class tc8 {
    public static final byte[] a = {120, 0};

    public static String a(String str) {
        return og8.o(str, "pot");
    }

    public static String b(String str) {
        return og8.i(str, "pot");
    }

    public static byte[] c() {
        return a;
    }

    public static boolean d(String str) {
        return TextUtils.equals(og8.i(str, "sabr"), "1");
    }

    public static boolean e(String str) {
        return TextUtils.equals(str, "application/vnd.yt-ump");
    }

    public static boolean f(Uri uri) {
        return TextUtils.equals(uri.getQueryParameter("ump"), "1");
    }

    public static boolean g(String str) {
        return TextUtils.equals(Uri.parse(str).getQueryParameter("ump"), "1");
    }

    public static void h(String str) {
        ProductionEnv.d("ump-download", str);
    }
}
