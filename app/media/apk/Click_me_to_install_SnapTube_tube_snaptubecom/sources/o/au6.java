package o;

import android.content.Context;
import androidx.work.ExistingWorkPolicy;
import androidx.work.c;
import o.h31;
import snap.clean.boost.fast.security.master.util.WhatsAppStatusScanUtil;
import snap.clean.boost.fast.security.master.work.AppCacheScanWorker;
import snap.clean.boost.fast.security.master.work.OverallScanWorker;
/* loaded from: classes5.dex */
public final class au6 {
    public static final au6 a = new au6();
    public static yh3 b;
    public static boolean c;

    public final void a(Context context, boolean z) {
        cr3.f(context, "context");
        e(context, z);
    }

    public final void b() {
        if (!c()) {
            yh3 yh3Var = b;
            if (yh3Var != null) {
                yh3Var.a();
            }
            WhatsAppStatusScanUtil.a.c();
        }
    }

    public final boolean c() {
        if (!AppCacheScanWorker.Companion.c() && !OverallScanWorker.Companion.c()) {
            return false;
        }
        return true;
    }

    public final void d() {
        yh3 yh3Var;
        if (!c && (yh3Var = b) != null) {
            yh3Var.b();
        }
        c = true;
    }

    public final void e(Context context, boolean z) {
        if (c()) {
            return;
        }
        c = false;
        h31 a2 = new h31.a().c(z).a();
        cr3.e(a2, "Builder()\n      .setRequ…dCharging)\n      .build()");
        a59 h = a59.h(context);
        ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.KEEP;
        androidx.work.e b2 = ((c.a) new c.a(AppCacheScanWorker.class).e(a2)).b();
        cr3.e(b2, "OneTimeWorkRequestBuilde…ints(constraints).build()");
        androidx.work.e b3 = ((c.a) new c.a(OverallScanWorker.class).e(a2)).b();
        cr3.e(b3, "OneTimeWorkRequestBuilde…ints(constraints).build()");
        h.b("scan_work", existingWorkPolicy, vu0.m((androidx.work.c) b2, (androidx.work.c) b3)).a();
    }

    public final void f(yh3 yh3Var) {
        b = yh3Var;
    }
}
