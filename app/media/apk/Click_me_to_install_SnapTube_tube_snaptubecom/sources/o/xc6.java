package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.sz;
/* loaded from: classes4.dex */
public final class xc6 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        go6.h();
    }

    @Override // o.vg3
    public String tag() {
        return "RealTimeReportInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
