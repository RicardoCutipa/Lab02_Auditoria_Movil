package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import o.sz;
/* loaded from: classes4.dex */
public final class ux7 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        TaskInfoDBUtils.N();
    }

    @Override // o.vg3
    public String tag() {
        return "TaskInfoDBTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
