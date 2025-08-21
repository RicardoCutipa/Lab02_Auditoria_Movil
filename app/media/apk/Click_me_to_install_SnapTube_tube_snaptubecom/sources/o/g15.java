package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.sz;
/* loaded from: classes4.dex */
public final class g15 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        k96.a();
    }

    @Override // o.vg3
    public String tag() {
        return "NativeHookTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
