package o;
/* loaded from: classes5.dex */
public abstract class v41 {
    public static final ex3 a(j37 j37Var) {
        cr3.f(j37Var, "<this>");
        if (j37Var instanceof x41) {
            return ((x41) j37Var).b;
        }
        if (j37Var instanceof k37) {
            return a(((k37) j37Var).k());
        }
        return null;
    }

    public static final j37 b(e47 e47Var, j37 j37Var) {
        ux3 c;
        cr3.f(e47Var, "<this>");
        cr3.f(j37Var, "descriptor");
        ex3 a = a(j37Var);
        if (a == null || (c = e47.c(e47Var, a, null, 2, null)) == null) {
            return null;
        }
        return c.getDescriptor();
    }

    public static final j37 c(j37 j37Var, ex3 ex3Var) {
        cr3.f(j37Var, "<this>");
        cr3.f(ex3Var, "context");
        return new x41(j37Var, ex3Var);
    }
}
