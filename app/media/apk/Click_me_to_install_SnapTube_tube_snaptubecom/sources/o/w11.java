package o;
/* loaded from: classes2.dex */
public final class w11 extends f21 {
    public static w11 a;

    public static synchronized w11 e() {
        w11 w11Var;
        synchronized (w11.class) {
            try {
                if (a == null) {
                    a = new w11();
                }
                w11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return w11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
    }

    @Override // o.f21
    public String b() {
        return "sessions_cpu_capture_frequency_bg_ms";
    }

    @Override // o.f21
    public String c() {
        return "fpr_session_gauge_cpu_capture_frequency_bg_ms";
    }

    public Long d() {
        return 0L;
    }
}
