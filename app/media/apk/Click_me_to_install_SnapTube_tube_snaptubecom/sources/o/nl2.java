package o;
/* loaded from: classes2.dex */
public final class nl2 implements a76 {
    public final ml2 a;

    public nl2(ml2 ml2Var) {
        this.a = ml2Var;
    }

    public static nl2 a(ml2 ml2Var) {
        return new nl2(ml2Var);
    }

    public static h11 c(ml2 ml2Var) {
        return (h11) d26.c(ml2Var.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public h11 get() {
        return c(this.a);
    }
}
