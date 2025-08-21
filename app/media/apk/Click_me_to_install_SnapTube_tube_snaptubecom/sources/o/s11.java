package o;
/* loaded from: classes2.dex */
public final class s11 extends f21 {
    public static s11 a;

    public static synchronized s11 e() {
        s11 s11Var;
        synchronized (s11.class) {
            try {
                if (a == null) {
                    a = new s11();
                }
                s11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.NetworkRequestSamplingRate";
    }

    @Override // o.f21
    public String c() {
        return "fpr_vc_network_request_sampling_rate";
    }

    public Float d() {
        return Float.valueOf(1.0f);
    }
}
