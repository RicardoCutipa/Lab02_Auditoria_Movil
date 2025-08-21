package o;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
/* loaded from: classes2.dex */
public abstract class ga4 {
    public static int a = 0;
    public static boolean b = true;

    public static String a(String str, Throwable th) {
        String e = e(th);
        if (!TextUtils.isEmpty(e)) {
            return str + "\n  " + e.replace("\n", "\n  ") + '\n';
        }
        return str;
    }

    public static void b(String str, String str2) {
        if (a == 0) {
            Log.d(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (a <= 3) {
            Log.e(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        c(str, a(str2, th));
    }

    public static String e(Throwable th) {
        if (th == null) {
            return null;
        }
        if (g(th)) {
            return "UnknownHostException (no network)";
        }
        if (!b) {
            return th.getMessage();
        }
        return Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    public static void f(String str, String str2) {
        if (a <= 1) {
            Log.i(str, str2);
        }
    }

    public static boolean g(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void h(int i) {
        a = i;
    }

    public static void i(String str, String str2) {
        if (a <= 2) {
            Log.w(str, str2);
        }
    }

    public static void j(String str, String str2, Throwable th) {
        i(str, a(str2, th));
    }
}
