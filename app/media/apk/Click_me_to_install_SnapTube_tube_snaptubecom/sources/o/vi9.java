package o;
/* loaded from: classes.dex */
public abstract class vi9 {
    public static boolean a = false;
    public static int b = 4;
    public static String c = "";

    public static void a() {
        a = true;
        b(3);
    }

    public static void b(int i) {
        b = i;
    }

    public static void c(String str) {
        c = str;
    }

    public static void d() {
        a = false;
        b(7);
    }

    public static boolean e() {
        return a;
    }
}
