package o;

import android.util.Log;
/* loaded from: classes4.dex */
public class cf7 {
    public static boolean a = true;

    public static void a(String str, String str2) {
        if (a) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    public static void c(String str, String str2) {
        if (a) {
            Log.v(str, str2);
        }
    }
}
