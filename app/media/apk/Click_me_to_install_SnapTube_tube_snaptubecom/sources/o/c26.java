package o;

import java.util.IllegalFormatException;
/* loaded from: classes3.dex */
public abstract class c26 {
    public static void a(Object obj) {
        c(obj, true, "Object can not be null.", "");
    }

    public static void b(Object obj, String str) {
        c(obj, true, str, "");
    }

    public static boolean c(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String d = d(str, objArr);
        if (!z) {
            return false;
        }
        throw new NullPointerException(d);
    }

    public static String d(String str, Object... objArr) {
        String valueOf = String.valueOf(str);
        try {
            return String.format(valueOf, objArr);
        } catch (IllegalFormatException unused) {
            return valueOf;
        }
    }
}
