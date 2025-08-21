package o;
/* loaded from: classes4.dex */
public final class wq implements a76 {
    public final vp a;

    public wq(vp vpVar) {
        this.a = vpVar;
    }

    public static wq a(vp vpVar) {
        return new wq(vpVar);
    }

    public static ff3 c(vp vpVar) {
        return (ff3) d26.d(vpVar.A());
    }

    @Override // o.a76
    /* renamed from: b */
    public ff3 get() {
        return c(this.a);
    }
}
