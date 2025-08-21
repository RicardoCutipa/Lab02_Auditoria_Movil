package o;
/* loaded from: classes2.dex */
public final class d21 extends f21 {
    public static d21 a;

    public static synchronized d21 e() {
        d21 d21Var;
        synchronized (d21.class) {
            try {
                if (a == null) {
                    a = new d21();
                }
                d21Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return d21Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.TraceEventCountForeground";
    }

    @Override // o.f21
    public String c() {
        return "fpr_rl_trace_event_count_fg";
    }

    public Long d() {
        return 300L;
    }
}
