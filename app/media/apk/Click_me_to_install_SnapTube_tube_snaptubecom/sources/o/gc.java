package o;

import android.view.View;
/* loaded from: classes2.dex */
public abstract class gc {
    public static gc a(ic icVar, kc kcVar) {
        bi9.a();
        bi9.c(icVar, "AdSessionConfiguration is null");
        bi9.c(kcVar, "AdSessionContext is null");
        return new se9(icVar, kcVar);
    }

    public abstract void b();

    public abstract void c(View view);

    public abstract void d();
}
