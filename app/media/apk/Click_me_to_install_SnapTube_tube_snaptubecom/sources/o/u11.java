package o;
/* loaded from: classes2.dex */
public final class u11 extends f21 {
    public static u11 a;

    public static synchronized u11 e() {
        u11 u11Var;
        synchronized (u11.class) {
            try {
                if (a == null) {
                    a = new u11();
                }
                u11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return u11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.SdkDisabledVersions";
    }

    @Override // o.f21
    public String c() {
        return "fpr_disabled_android_versions";
    }

    public String d() {
        return "";
    }
}
