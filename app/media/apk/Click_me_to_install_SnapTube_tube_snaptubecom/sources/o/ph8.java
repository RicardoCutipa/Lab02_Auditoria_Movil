package o;
/* loaded from: classes3.dex */
public final class ph8 implements a76 {
    public final bh8 a;

    public ph8(bh8 bh8Var) {
        this.a = bh8Var;
    }

    public static ph8 a(bh8 bh8Var) {
        return new ph8(bh8Var);
    }

    public static w79 c(bh8 bh8Var) {
        return (w79) d26.d(bh8Var.y());
    }

    @Override // o.a76
    /* renamed from: b */
    public w79 get() {
        return c(this.a);
    }
}
