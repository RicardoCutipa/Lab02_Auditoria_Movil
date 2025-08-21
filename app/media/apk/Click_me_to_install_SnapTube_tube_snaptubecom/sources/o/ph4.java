package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.jh4;
/* loaded from: classes4.dex */
public final class ph4 implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        oh4 oh4Var = oh4.a;
        oh4Var.a(new pz3());
        oh4Var.a(new je());
        oh4Var.a(new mk7());
        oh4Var.a(new ob4());
    }

    @Override // o.vg3
    public String tag() {
        return "ManagerTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
