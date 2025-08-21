package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import o.sz;
/* loaded from: classes4.dex */
public final class ly1 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (ProductionEnv.isLoggable()) {
                ProductionEnv.d("DyApmManager", "DyApm init begin " + currentTimeMillis);
            }
            PhoenixApplication B = PhoenixApplication.B();
            cr3.e(B, "getInstance()");
            my1.a(B);
            if (ProductionEnv.isLoggable()) {
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                ProductionEnv.d("DyApmManager", "DyApm init end " + currentTimeMillis2);
            }
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("ApmException", th);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "DyApmInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
