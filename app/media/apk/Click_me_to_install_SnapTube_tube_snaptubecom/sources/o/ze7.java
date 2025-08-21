package o;

import android.content.Context;
import snap.clean.boost.fast.security.master.util.WhatsAppStatusScanUtil;
/* loaded from: classes5.dex */
public final class ze7 {
    public static final ze7 a = new ze7();
    public static boolean b;

    public final boolean a() {
        return b;
    }

    public final void b(Context context) {
        cr3.f(context, "context");
        s20.a.b(context);
    }

    public final void c(dw0 dw0Var, boolean z) {
        cr3.f(dw0Var, "commonConfig");
        b = z;
        zo.a().b(dw0Var.a(), dw0Var.e(), dw0Var.c(), Boolean.valueOf(dw0Var.g()));
        au6.a.f(dw0Var.d());
        WhatsAppStatusScanUtil.a.d(dw0Var.f());
        zo.a().c = dw0Var.b();
    }
}
