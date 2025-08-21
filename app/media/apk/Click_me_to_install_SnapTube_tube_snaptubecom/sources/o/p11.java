package o;
/* loaded from: classes2.dex */
public final class p11 extends f21 {
    public static p11 a;

    public static synchronized p11 e() {
        p11 p11Var;
        synchronized (p11.class) {
            try {
                if (a == null) {
                    a = new p11();
                }
                p11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.FragmentSamplingRate";
    }

    @Override // o.f21
    public String b() {
        return "fragment_sampling_percentage";
    }

    @Override // o.f21
    public String c() {
        return "fpr_vc_fragment_sampling_rate";
    }

    public Float d() {
        return Float.valueOf(0.0f);
    }
}
