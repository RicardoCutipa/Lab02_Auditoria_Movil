package o;
/* loaded from: classes2.dex */
public final class ol2 implements a76 {
    public final ml2 a;

    public ol2(ml2 ml2Var) {
        this.a = ml2Var;
    }

    public static ol2 a(ml2 ml2Var) {
        return new ol2(ml2Var);
    }

    public static rj2 c(ml2 ml2Var) {
        return (rj2) d26.c(ml2Var.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public rj2 get() {
        return c(this.a);
    }
}
