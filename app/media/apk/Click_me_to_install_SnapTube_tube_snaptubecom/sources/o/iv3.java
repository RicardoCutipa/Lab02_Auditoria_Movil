package o;
/* loaded from: classes5.dex */
public abstract class iv3 {
    public static final nu3 a(nu3 nu3Var, vu2 vu2Var) {
        cr3.f(nu3Var, "from");
        cr3.f(vu2Var, "builderAction");
        qu3 qu3Var = new qu3(nu3Var);
        vu2Var.invoke(qu3Var);
        return new gv3(qu3Var.a(), qu3Var.b());
    }

    public static /* synthetic */ nu3 b(nu3 nu3Var, vu2 vu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            nu3Var = nu3.d;
        }
        return a(nu3Var, vu2Var);
    }
}
