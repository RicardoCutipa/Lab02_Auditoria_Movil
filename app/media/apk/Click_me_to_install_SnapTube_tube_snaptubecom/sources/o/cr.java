package o;

import com.snaptube.taskManager.TaskMessageCenter;
/* loaded from: classes4.dex */
public final class cr implements a76 {
    public final vp a;

    public cr(vp vpVar) {
        this.a = vpVar;
    }

    public static cr a(vp vpVar) {
        return new cr(vpVar);
    }

    public static TaskMessageCenter c(vp vpVar) {
        return (TaskMessageCenter) d26.d(vpVar.G());
    }

    @Override // o.a76
    /* renamed from: b */
    public TaskMessageCenter get() {
        return c(this.a);
    }
}
