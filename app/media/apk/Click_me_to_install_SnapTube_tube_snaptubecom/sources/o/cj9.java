package o;
/* loaded from: classes4.dex */
public final class cj9 {
    public static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    public static void c(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void d(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    public static void e(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }

    public static String b(String str) {
        return str;
    }
}
