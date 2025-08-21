package o;
/* loaded from: classes4.dex */
public final class nh4 {
    public static final nh4 a = new nh4();
    public static final cz4 b = new cz4();

    public static final void a(j24 j24Var, rd5 rd5Var) {
        cr3.f(j24Var, "owner");
        cr3.f(rd5Var, "observer");
        b.i(j24Var, rd5Var);
    }

    public static final void b(boolean z) {
        cz4 cz4Var = b;
        Object f = cz4Var.f();
        Boolean bool = Boolean.TRUE;
        if (!cr3.a(f, bool) && z) {
            cz4Var.p(bool);
        }
    }
}
