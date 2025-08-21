package o;
/* loaded from: classes2.dex */
public final class b21 extends f21 {
    public static b21 a;

    public static synchronized b21 e() {
        b21 b21Var;
        synchronized (b21.class) {
            try {
                if (a == null) {
                    a = new b21();
                }
                b21Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b21Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.SessionSamplingRate";
    }

    @Override // o.f21
    public String b() {
        return "sessions_sampling_percentage";
    }

    @Override // o.f21
    public String c() {
        return "fpr_vc_session_sampling_rate";
    }

    public Float d() {
        return Float.valueOf(0.01f);
    }
}
