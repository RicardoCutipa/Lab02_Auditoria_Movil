package o;
/* loaded from: classes2.dex */
public final class o11 extends f21 {
    public static o11 a;

    public static synchronized o11 e() {
        o11 o11Var;
        synchronized (o11.class) {
            try {
                if (a == null) {
                    a = new o11();
                }
                o11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    @Override // o.f21
    public String b() {
        return "experiment_app_start_ttid";
    }

    @Override // o.f21
    public String c() {
        return "fpr_experiment_app_start_ttid";
    }

    public Boolean d() {
        return Boolean.FALSE;
    }
}
