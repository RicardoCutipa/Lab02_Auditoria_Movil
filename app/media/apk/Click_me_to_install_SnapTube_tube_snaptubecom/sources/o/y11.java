package o;
/* loaded from: classes2.dex */
public final class y11 extends f21 {
    public static y11 a;

    public static synchronized y11 e() {
        y11 y11Var;
        synchronized (y11.class) {
            try {
                if (a == null) {
                    a = new y11();
                }
                y11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.SessionsMaxDurationMinutes";
    }

    @Override // o.f21
    public String b() {
        return "sessions_max_length_minutes";
    }

    @Override // o.f21
    public String c() {
        return "fpr_session_max_duration_min";
    }

    public Long d() {
        return 240L;
    }
}
