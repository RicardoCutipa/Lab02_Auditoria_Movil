package o;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
/* loaded from: classes2.dex */
public final class uu6 implements gd2 {
    public final a76 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;

    public uu6(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
        this.d = a76Var4;
    }

    public static uu6 a(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4) {
        return new uu6(a76Var, a76Var2, a76Var3, a76Var4);
    }

    public static o59 c(Context context, n52 n52Var, SchedulerConfig schedulerConfig, xt0 xt0Var) {
        return (o59) x16.c(tu6.a(context, n52Var, schedulerConfig, xt0Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public o59 get() {
        return c((Context) this.a.get(), (n52) this.b.get(), (SchedulerConfig) this.c.get(), (xt0) this.d.get());
    }
}
