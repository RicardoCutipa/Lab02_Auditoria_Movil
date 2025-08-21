package o;

import android.util.Log;
/* loaded from: classes5.dex */
public abstract class b56 {
    public static final void a(String str, String str2) {
        cr3.c(str2);
        Log.d(str, str2);
    }

    public static final void b(String str, Throwable th) {
        cr3.f(th, "e");
        th.printStackTrace();
    }

    public static final void c(Throwable th) {
        cr3.f(th, "e");
        th.printStackTrace();
    }
}
