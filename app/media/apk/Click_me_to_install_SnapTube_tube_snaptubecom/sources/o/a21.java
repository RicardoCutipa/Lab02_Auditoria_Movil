package o;
/* loaded from: classes2.dex */
public final class a21 extends f21 {
    public static a21 a;

    public static synchronized a21 e() {
        a21 a21Var;
        synchronized (a21.class) {
            try {
                if (a == null) {
                    a = new a21();
                }
                a21Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a21Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs";
    }

    @Override // o.f21
    public String b() {
        return "sessions_memory_capture_frequency_fg_ms";
    }

    @Override // o.f21
    public String c() {
        return "fpr_session_gauge_memory_capture_frequency_fg_ms";
    }

    public Long d() {
        return 100L;
    }
}
