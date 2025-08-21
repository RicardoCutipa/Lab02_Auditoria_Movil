package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.util.ProductionEnv;
import o.sz;
/* loaded from: classes4.dex */
public final class h03 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        try {
            GuardianManager.Companion.getInstance().init();
        } catch (Throwable th) {
            ProductionEnv.logException(tag(), th);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "GuardianInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
