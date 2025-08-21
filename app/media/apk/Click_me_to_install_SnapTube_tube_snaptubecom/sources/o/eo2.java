package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.sz;
/* loaded from: classes4.dex */
public final class eo2 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        wg0.i().l();
    }

    @Override // o.vg3
    public String tag() {
        return "FloatingInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
