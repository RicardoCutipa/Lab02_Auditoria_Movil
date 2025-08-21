package o;

import android.util.Log;
/* loaded from: classes5.dex */
public class ab4 {
    public static boolean a = true;

    public static void a(String str, String str2) {
        if (a) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, Throwable th, String str2) {
        if (a) {
            Log.e(str, str2, th);
        }
    }

    public static void c(String str, Throwable th, String str2, Object... objArr) {
        if (a) {
            Log.e(str, String.format(str2, objArr), th);
        }
    }
}
