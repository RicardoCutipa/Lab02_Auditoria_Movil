package o;
/* loaded from: classes3.dex */
public final class fh8 implements a76 {
    public final bh8 a;

    public fh8(bh8 bh8Var) {
        this.a = bh8Var;
    }

    public static fh8 a(bh8 bh8Var) {
        return new fh8(bh8Var);
    }

    public static bj2 b(bh8 bh8Var) {
        return (bj2) d26.d(bh8Var.e());
    }

    @Override // o.a76
    /* renamed from: c */
    public bj2 get() {
        return b(this.a);
    }
}
