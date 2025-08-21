package o;

import android.os.Trace;
/* loaded from: classes.dex */
public abstract class g68 {
    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
