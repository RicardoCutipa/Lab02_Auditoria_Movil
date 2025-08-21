package o;

import android.content.Intent;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class lr {
    public static final lr a = new lr();
    public static boolean b;
    public static boolean c;
    public static boolean d;

    public static final void c(final Intent intent, final boolean z) {
        cr3.f(intent, "intent");
        b = true;
        boolean d2 = cp.a.d();
        d = d2;
        if (d2) {
            a.e();
            ProductionEnv.debugLog("AppStartCheckReporter", "Skip report as on back ground ");
            return;
        }
        q18.a.postDelayed(new Runnable() { // from class: o.kr
            @Override // java.lang.Runnable
            public final void run() {
                lr.d(intent, z);
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public static final void d(Intent intent, boolean z) {
        cr3.f(intent, "$intent");
        lr lrVar = a;
        if (lrVar.h()) {
            lrVar.b(intent, z);
        }
        ProductionEnv.debugLog("AppStartCheckReporter", "report Log If Need: ");
        lrVar.e();
    }

    public static final void f() {
        b = false;
    }

    public final void b(Intent intent, boolean z) {
        String uri = intent.toUri(1);
        boolean z2 = d;
        ProductionEnv.debugLog("AppStartCheckReporter", "log app Start error : " + uri + " isAutoLunch : " + z + " and " + z2);
        zf3 K = bo6.K();
        nf3 property = new ReportPropertyBuilder().setEventName("AppError").setAction("start_app").setProperty("error", uri);
        StringBuilder sb = new StringBuilder();
        sb.append("isAutoLunch: ");
        sb.append(z);
        K.g(property.setProperty("error_json", sb.toString()));
    }

    public final void e() {
        b = false;
        c = false;
    }

    public final void g() {
        boolean z = b;
        ProductionEnv.debugLog("AppStartCheckReporter", "set Activity Stop: " + z);
        if (b) {
            c = true;
        }
    }

    public final boolean h() {
        if (b && !c) {
            return true;
        }
        return false;
    }
}
