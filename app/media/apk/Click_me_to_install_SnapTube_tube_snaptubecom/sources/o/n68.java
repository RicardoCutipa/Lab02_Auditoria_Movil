package o;

import android.os.Trace;
/* loaded from: classes2.dex */
public abstract class n68 {
    public static void a(String str) {
        if (ni8.a >= 18) {
            b(str);
        }
    }

    public static void b(String str) {
        Trace.beginSection(str);
    }

    public static void c() {
        if (ni8.a >= 18) {
            d();
        }
    }

    public static void d() {
        Trace.endSection();
    }
}
