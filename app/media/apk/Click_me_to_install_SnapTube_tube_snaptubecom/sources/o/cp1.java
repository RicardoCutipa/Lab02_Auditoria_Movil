package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.sz;
/* loaded from: classes4.dex */
public final class cp1 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        bp1.e();
    }

    @Override // o.vg3
    public String tag() {
        return "DomainConfigLoadTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
