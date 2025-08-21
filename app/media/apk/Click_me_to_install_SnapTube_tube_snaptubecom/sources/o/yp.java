package o;
/* loaded from: classes4.dex */
public final class yp implements a76 {
    public final vp a;
    public final a76 b;
    public final a76 c;
    public final a76 d;

    public yp(vp vpVar, a76 a76Var, a76 a76Var2, a76 a76Var3) {
        this.a = vpVar;
        this.b = a76Var;
        this.c = a76Var2;
        this.d = a76Var3;
    }

    public static com.snaptube.premium.ads.a a(vp vpVar, n83 n83Var, zc3 zc3Var, tb tbVar) {
        return (com.snaptube.premium.ads.a) d26.d(vpVar.c(n83Var, zc3Var, tbVar));
    }

    public static yp b(vp vpVar, a76 a76Var, a76 a76Var2, a76 a76Var3) {
        return new yp(vpVar, a76Var, a76Var2, a76Var3);
    }

    @Override // o.a76
    /* renamed from: c */
    public com.snaptube.premium.ads.a get() {
        return a(this.a, (n83) this.b.get(), (zc3) this.c.get(), (tb) this.d.get());
    }
}
