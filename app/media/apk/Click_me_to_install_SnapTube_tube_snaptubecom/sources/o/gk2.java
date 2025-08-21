package o;

import com.google.firebase.perf.FirebasePerformance;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import o.sz;
/* loaded from: classes4.dex */
public final class gk2 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        try {
            if (fk2.a(PhoenixApplication.y())) {
                ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).G0().initialize(PhoenixApplication.y());
            }
            FirebasePerformance.c().f(di7.a().e());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // o.vg3
    public String tag() {
        return "FirebaseInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
