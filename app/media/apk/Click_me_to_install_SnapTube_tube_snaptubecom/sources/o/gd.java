package o;

import com.mobiuspace.framework.launchconductor.Policy;
import o.jh4;
/* loaded from: classes4.dex */
public final class gd implements jh4 {
    @Override // java.lang.Runnable
    public void run() {
        pm4.d();
    }

    @Override // o.vg3
    public String tag() {
        return "AddMediaFilesFromFinishedTasks";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
