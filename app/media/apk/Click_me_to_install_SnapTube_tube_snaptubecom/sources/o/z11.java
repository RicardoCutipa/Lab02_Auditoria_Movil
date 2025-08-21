package o;
/* loaded from: classes2.dex */
public final class z11 extends f21 {
    public static z11 a;

    public static synchronized z11 e() {
        z11 z11Var;
        synchronized (z11.class) {
            try {
                if (a == null) {
                    a = new z11();
                }
                z11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
    }

    @Override // o.f21
    public String b() {
        return "sessions_memory_capture_frequency_bg_ms";
    }

    @Override // o.f21
    public String c() {
        return "fpr_session_gauge_memory_capture_frequency_bg_ms";
    }

    public Long d() {
        return 0L;
    }
}
