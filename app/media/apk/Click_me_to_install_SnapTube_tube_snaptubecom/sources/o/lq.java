package o;
/* loaded from: classes4.dex */
public final class lq implements a76 {
    public final vp a;

    public lq(vp vpVar) {
        this.a = vpVar;
    }

    public static lq a(vp vpVar) {
        return new lq(vpVar);
    }

    public static u54 c(vp vpVar) {
        return (u54) d26.d(vpVar.p());
    }

    @Override // o.a76
    /* renamed from: b */
    public u54 get() {
        return c(this.a);
    }
}
