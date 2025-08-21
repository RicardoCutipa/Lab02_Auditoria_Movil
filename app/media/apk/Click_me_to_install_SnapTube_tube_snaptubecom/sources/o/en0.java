package o;

import android.os.Bundle;
import android.view.View;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.app.PhoenixApplication;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
/* loaded from: classes4.dex */
public final class en0 {
    public static final en0 a = new en0();
    public static boolean b;
    public static Runnable c;

    public static final void d(Runnable runnable) {
        cr3.f(runnable, "$finish");
        b = true;
        runnable.run();
    }

    public final void b() {
        b = false;
        c = null;
    }

    public final void c(String str, Bundle bundle, View view, final Runnable runnable) {
        cr3.f(str, "url");
        cr3.f(view, "webView");
        cr3.f(runnable, OpsMetricTracker.FINISH);
        if (bundle == null || !hb9.p(view.getContext()) || b || !PhoenixApplication.N().e(str)) {
            return;
        }
        boolean z = bundle.getBoolean("auto_download", false);
        if (cr3.a(bundle.getString(IntentUtil.POS), "intent") || z) {
            if (c == null) {
                c = new Runnable() { // from class: o.dn0
                    @Override // java.lang.Runnable
                    public final void run() {
                        en0.d(runnable);
                    }
                };
            }
            view.removeCallbacks(c);
            view.postDelayed(c, 300L);
        }
    }
}
