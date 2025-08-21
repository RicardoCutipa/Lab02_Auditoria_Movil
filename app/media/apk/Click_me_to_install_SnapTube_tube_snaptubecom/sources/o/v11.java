package o;
/* loaded from: classes2.dex */
public final class v11 extends f21 {
    public static v11 a;

    public static synchronized v11 e() {
        v11 v11Var;
        synchronized (v11.class) {
            try {
                if (a == null) {
                    a = new v11();
                }
                v11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.SdkEnabled";
    }

    @Override // o.f21
    public String c() {
        return "fpr_enabled";
    }

    public Boolean d() {
        return Boolean.TRUE;
    }
}
