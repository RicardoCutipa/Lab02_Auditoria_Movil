package o;
/* loaded from: classes2.dex */
public final class q11 extends f21 {
    public static q11 a;

    public static synchronized q11 e() {
        q11 q11Var;
        synchronized (q11.class) {
            try {
                if (a == null) {
                    a = new q11();
                }
                q11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.NetworkEventCountBackground";
    }

    @Override // o.f21
    public String c() {
        return "fpr_rl_network_event_count_bg";
    }

    public Long d() {
        return 70L;
    }
}
