package o;
/* loaded from: classes2.dex */
public final class ql2 implements a76 {
    public final ml2 a;

    public ql2(ml2 ml2Var) {
        this.a = ml2Var;
    }

    public static ql2 a(ml2 ml2Var) {
        return new ql2(ml2Var);
    }

    public static b76 c(ml2 ml2Var) {
        return (b76) d26.c(ml2Var.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public b76 get() {
        return c(this.a);
    }
}
