package o;

import android.content.Context;
import android.os.SystemClock;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import o.lp2;
/* loaded from: classes4.dex */
public final class fs implements lp2.b {
    public static final fs a = new fs();
    public static long b = -1;
    public static boolean c = true;

    public static final void d() {
        lp2.a aVar = lp2.f;
        Context y = PhoenixApplication.y();
        cr3.e(y, "getAppContext()");
        aVar.a(y).d(a);
    }

    @Override // o.lp2.b
    public void a() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = b;
        long j2 = -1;
        if (j != -1 && !c) {
            j2 = elapsedRealtime - j;
            es.a.b(j2);
        }
        b = elapsedRealtime;
        c = true;
        ProductionEnv.debugLog("AppUseTracker", "onAppForeground -> background consume time: " + j2);
    }

    @Override // o.lp2.b
    public void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = b;
        long j2 = -1;
        if (j != -1 && c) {
            j2 = elapsedRealtime - j;
            es.a.c(j2);
        }
        b = elapsedRealtime;
        c = false;
        ProductionEnv.debugLog("AppUseTracker", "onAppBackground -> foreground consume time: " + j2);
    }

    public final boolean c() {
        return c;
    }
}
