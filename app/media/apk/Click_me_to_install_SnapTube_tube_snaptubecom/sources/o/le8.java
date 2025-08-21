package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.sz;
/* loaded from: classes4.dex */
public final class le8 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        eg2.a.b(new fg2());
    }

    @Override // o.vg3
    public String tag() {
        return "UpgradeFeedbackInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
