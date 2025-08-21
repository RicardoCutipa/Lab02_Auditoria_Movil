package o;
/* loaded from: classes2.dex */
public final class x11 extends f21 {
    public static x11 a;

    public static synchronized x11 e() {
        x11 x11Var;
        synchronized (x11.class) {
            try {
                if (a == null) {
                    a = new x11();
                }
                x11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return x11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs";
    }

    @Override // o.f21
    public String b() {
        return "sessions_cpu_capture_frequency_fg_ms";
    }

    @Override // o.f21
    public String c() {
        return "fpr_session_gauge_cpu_capture_frequency_fg_ms";
    }

    public Long d() {
        return 100L;
    }
}
