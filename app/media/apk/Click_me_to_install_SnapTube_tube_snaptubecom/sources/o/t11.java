package o;
/* loaded from: classes2.dex */
public final class t11 extends f21 {
    public static t11 a;

    public static synchronized t11 e() {
        t11 t11Var;
        synchronized (t11.class) {
            try {
                if (a == null) {
                    a = new t11();
                }
                t11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.TimeLimitSec";
    }

    @Override // o.f21
    public String c() {
        return "fpr_rl_time_limit_sec";
    }

    public Long d() {
        return 600L;
    }
}
