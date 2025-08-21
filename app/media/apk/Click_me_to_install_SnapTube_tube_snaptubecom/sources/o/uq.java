package o;
/* loaded from: classes4.dex */
public final class uq implements a76 {
    public final vp a;

    public uq(vp vpVar) {
        this.a = vpVar;
    }

    public static uq a(vp vpVar) {
        return new uq(vpVar);
    }

    public static pe3 c(vp vpVar) {
        return (pe3) d26.d(vpVar.y());
    }

    @Override // o.a76
    /* renamed from: b */
    public pe3 get() {
        return c(this.a);
    }
}
