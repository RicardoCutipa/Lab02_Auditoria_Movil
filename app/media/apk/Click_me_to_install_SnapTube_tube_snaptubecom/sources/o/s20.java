package o;

import android.content.Context;
/* loaded from: classes5.dex */
public final class s20 {
    public static final s20 a = new s20();
    public static Context b;

    public final Context a() {
        Context context = b;
        if (context == null) {
            cr3.w("appContext");
            return null;
        }
        return context;
    }

    public final void b(Context context) {
        cr3.f(context, "context");
        b = context;
    }
}
