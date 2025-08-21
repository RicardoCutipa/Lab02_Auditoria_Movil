package o;
/* loaded from: classes3.dex */
public final class p10 implements a76 {
    public final k10 a;

    public p10(k10 k10Var) {
        this.a = k10Var;
    }

    public static p10 a(k10 k10Var) {
        return new p10(k10Var);
    }

    public static k35 c(k10 k10Var) {
        return (k35) d26.d(k10Var.g());
    }

    @Override // o.a76
    /* renamed from: b */
    public k35 get() {
        return c(this.a);
    }
}
