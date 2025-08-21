package o;
/* loaded from: classes2.dex */
public final class n11 extends f21 {
    public static n11 a;

    public static synchronized n11 d() {
        n11 n11Var;
        synchronized (n11.class) {
            try {
                if (a == null) {
                    a = new n11();
                }
                n11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n11Var;
    }

    @Override // o.f21
    public String a() {
        return "isEnabled";
    }

    @Override // o.f21
    public String b() {
        return "firebase_performance_collection_enabled";
    }
}
