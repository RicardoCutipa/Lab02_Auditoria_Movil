package o;

import android.os.Looper;
import java.util.IllegalFormatException;
/* loaded from: classes3.dex */
public abstract class b26 {

    /* loaded from: classes3.dex */
    public static final class a {
        public static volatile boolean a = false;

        public static boolean a(Object obj) {
            return b26.d(obj, a, "Object can not be null.", "");
        }
    }

    public static void b(Object obj) {
        d(obj, true, "Object can not be null.", "");
    }

    public static void c(Object obj, String str) {
        d(obj, true, str, "");
    }

    public static boolean d(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String g = g(str, objArr);
        if (!z) {
            zu4.c(g);
            return false;
        }
        throw new NullPointerException(g);
    }

    public static void e(String str) {
        f(true, str, "");
    }

    public static boolean f(boolean z, String str, Object... objArr) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return true;
        }
        String g = g(str, objArr);
        if (!z) {
            zu4.c(g);
            return false;
        }
        throw new IllegalStateException(g);
    }

    public static String g(String str, Object... objArr) {
        String valueOf = String.valueOf(str);
        try {
            return String.format(valueOf, objArr);
        } catch (IllegalFormatException e) {
            zu4.c("MoPub preconditions had a format exception: " + e.getMessage());
            return valueOf;
        }
    }
}
