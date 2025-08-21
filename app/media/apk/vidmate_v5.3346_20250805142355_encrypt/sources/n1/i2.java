package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class i2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Class<?> f2871a;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f2872b;

    static {
        Class<?> cls;
        boolean z5;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f2871a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        if (cls2 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        f2872b = z5;
    }

    public static boolean a() {
        if (f2871a != null && !f2872b) {
            return true;
        }
        return false;
    }

    public static Class<?> b() {
        return f2871a;
    }
}
