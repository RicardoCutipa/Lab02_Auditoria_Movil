package o;
/* loaded from: classes5.dex */
public final class z08 {
    public static final z08 a = new z08();
    public static final ThreadLocal b = new ThreadLocal();

    public final c52 a() {
        return (c52) b.get();
    }

    public final c52 b() {
        ThreadLocal threadLocal = b;
        c52 c52Var = (c52) threadLocal.get();
        if (c52Var == null) {
            c52 a2 = e52.a();
            threadLocal.set(a2);
            return a2;
        }
        return c52Var;
    }

    public final void c() {
        b.set(null);
    }

    public final void d(c52 c52Var) {
        b.set(c52Var);
    }
}
