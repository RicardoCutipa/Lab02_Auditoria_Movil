package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.clean.CleanJunkStatusManager;
import o.sz;
/* loaded from: classes4.dex */
public final class uq0 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        CleanJunkStatusManager.a.p();
    }

    @Override // o.vg3
    public String tag() {
        return "CleanJunkStatusInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
