package o;
/* loaded from: classes5.dex */
public abstract class er5 {
    public static final int a;
    public static final boolean b;

    static {
        boolean z;
        int c = c();
        a = c;
        if (c != 0) {
            z = true;
        } else {
            z = false;
        }
        b = z;
    }

    public static int a() {
        return a;
    }

    public static boolean b() {
        return b;
    }

    public static int c() {
        try {
            return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }
}
