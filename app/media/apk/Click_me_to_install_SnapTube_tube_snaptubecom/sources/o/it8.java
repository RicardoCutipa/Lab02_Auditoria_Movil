package o;
/* loaded from: classes.dex */
public abstract class it8 {
    public static final c61 a(gt8 gt8Var) {
        cr3.f(gt8Var, "<this>");
        c61 c61Var = (c61) gt8Var.getTag("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY");
        if (c61Var != null) {
            return c61Var;
        }
        Object tagIfAbsent = gt8Var.setTagIfAbsent("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY", new au0(ys7.b(null, 1, null).plus(nn1.c().q0())));
        cr3.e(tagIfAbsent, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (c61) tagIfAbsent;
    }
}
