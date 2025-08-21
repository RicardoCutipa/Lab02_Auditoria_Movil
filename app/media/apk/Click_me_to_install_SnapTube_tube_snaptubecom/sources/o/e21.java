package o;
/* loaded from: classes2.dex */
public final class e21 extends f21 {
    public static e21 a;

    public static synchronized e21 e() {
        e21 e21Var;
        synchronized (e21.class) {
            try {
                if (a == null) {
                    a = new e21();
                }
                e21Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return e21Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.TraceSamplingRate";
    }

    @Override // o.f21
    public String c() {
        return "fpr_vc_trace_sampling_rate";
    }

    public Float d() {
        return Float.valueOf(1.0f);
    }
}
