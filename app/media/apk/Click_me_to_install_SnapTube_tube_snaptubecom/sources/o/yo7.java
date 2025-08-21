package o;

import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
/* loaded from: classes.dex */
public class yo7 implements Runnable {
    public static final String d = gb4.f("StopWorkRunnable");
    public final c59 a;
    public final String b;
    public final boolean c;

    public yo7(c59 c59Var, String str, boolean z) {
        this.a = c59Var;
        this.b = str;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean o2;
        WorkDatabase u = this.a.u();
        s46 s = this.a.s();
        q59 r = u.r();
        u.beginTransaction();
        try {
            boolean h = s.h(this.b);
            if (this.c) {
                o2 = this.a.s().n(this.b);
            } else {
                if (!h && r.f(this.b) == WorkInfo.State.RUNNING) {
                    r.b(WorkInfo.State.ENQUEUED, this.b);
                }
                o2 = this.a.s().o(this.b);
            }
            gb4.c().a(d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.b, Boolean.valueOf(o2)), new Throwable[0]);
            u.setTransactionSuccessful();
            u.endTransaction();
        } catch (Throwable th) {
            u.endTransaction();
            throw th;
        }
    }
}
