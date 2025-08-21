package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import o.jh4;
/* loaded from: classes4.dex */
public final class ds implements jh4 {
    public static final a a = new a(null);
    public static Boolean b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Boolean a() {
            return ds.b;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public final void b(int i) {
        if (i <= uf7.d) {
            c85.a.b();
        }
    }

    public final void c() {
        boolean z;
        int P = vv7.P(PhoenixApplication.y());
        int q0 = Config.q0();
        if (q0 != -1) {
            z = true;
        } else {
            z = false;
        }
        b = Boolean.valueOf(z);
        if (P == q0) {
            return;
        }
        if (q0 > 0 || P != Config.h0()) {
            b(q0);
        }
        Config.H5(System.currentTimeMillis() / 1000);
        Config.I5(P);
    }

    @Override // java.lang.Runnable
    public void run() {
        c();
    }

    @Override // o.vg3
    public String tag() {
        return "AppStateMonitorInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
