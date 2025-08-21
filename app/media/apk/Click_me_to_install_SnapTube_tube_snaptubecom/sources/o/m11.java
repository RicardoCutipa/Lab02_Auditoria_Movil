package o;
/* loaded from: classes2.dex */
public final class m11 extends f21 {
    public static m11 a;

    public static synchronized m11 e() {
        m11 m11Var;
        synchronized (m11.class) {
            try {
                if (a == null) {
                    a = new m11();
                }
                m11Var = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m11Var;
    }

    @Override // o.f21
    public String b() {
        return "firebase_performance_collection_deactivated";
    }

    public Boolean d() {
        return Boolean.FALSE;
    }
}
