package o;
/* loaded from: classes2.dex */
public final class r11 extends f21 {
    public static r11 a;

    public static synchronized r11 e() {
        r11 r11Var;
        synchronized (r11.class) {
            try {
                if (a == null) {
                    a = new r11();
                }
                r11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r11Var;
    }

    @Override // o.f21
    public String a() {
        return "com.google.firebase.perf.NetworkEventCountForeground";
    }

    @Override // o.f21
    public String c() {
        return "fpr_rl_network_event_count_fg";
    }

    public Long d() {
        return 700L;
    }
}
