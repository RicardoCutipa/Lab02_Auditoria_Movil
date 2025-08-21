package o;
/* loaded from: classes2.dex */
public final class c21 extends f21 {
    public static c21 a;

    public static synchronized c21 e() {
        c21 c21Var;
        synchronized (c21.class) {
            try {
                if (a == null) {
                    a = new c21();
                }
                c21Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c21Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.TraceEventCountBackground";
    }

    @Override // o.f21
    public String c() {
        return "fpr_rl_trace_event_count_bg";
    }

    public Long d() {
        return 30L;
    }
}
