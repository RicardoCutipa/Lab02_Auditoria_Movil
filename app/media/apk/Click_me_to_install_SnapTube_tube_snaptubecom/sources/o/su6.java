package o;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
/* loaded from: classes2.dex */
public final class su6 implements gd2 {
    public final a76 a;

    public su6(a76 a76Var) {
        this.a = a76Var;
    }

    public static SchedulerConfig a(xt0 xt0Var) {
        return (SchedulerConfig) x16.c(ru6.a(xt0Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static su6 b(a76 a76Var) {
        return new su6(a76Var);
    }

    @Override // o.a76
    /* renamed from: c */
    public SchedulerConfig get() {
        return a((xt0) this.a.get());
    }
}
