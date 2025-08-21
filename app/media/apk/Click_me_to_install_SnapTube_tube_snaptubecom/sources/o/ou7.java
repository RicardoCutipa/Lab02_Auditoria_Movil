package o;

import android.content.Context;
/* loaded from: classes.dex */
public class ou7 implements ju6 {
    public static final String b = gb4.f("SystemAlarmScheduler");
    public final Context a;

    public ou7(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // o.ju6
    public void a(p59... p59VarArr) {
        for (p59 p59Var : p59VarArr) {
            b(p59Var);
        }
    }

    public final void b(p59 p59Var) {
        gb4.c().a(b, String.format("Scheduling work with workSpecId %s", p59Var.a), new Throwable[0]);
        this.a.startService(androidx.work.impl.background.systemalarm.a.f(this.a, p59Var.a));
    }

    @Override // o.ju6
    public void c(String str) {
        this.a.startService(androidx.work.impl.background.systemalarm.a.g(this.a, str));
    }

    @Override // o.ju6
    public boolean d() {
        return true;
    }
}
