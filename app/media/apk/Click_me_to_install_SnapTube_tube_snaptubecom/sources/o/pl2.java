package o;
/* loaded from: classes2.dex */
public final class pl2 implements a76 {
    public final ml2 a;

    public pl2(ml2 ml2Var) {
        this.a = ml2Var;
    }

    public static pl2 a(ml2 ml2Var) {
        return new pl2(ml2Var);
    }

    public static lk2 c(ml2 ml2Var) {
        return (lk2) d26.c(ml2Var.c(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public lk2 get() {
        return c(this.a);
    }
}
