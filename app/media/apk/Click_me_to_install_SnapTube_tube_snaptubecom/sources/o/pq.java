package o;
/* loaded from: classes4.dex */
public final class pq implements a76 {
    public final vp a;

    public pq(vp vpVar) {
        this.a = vpVar;
    }

    public static pq a(vp vpVar) {
        return new pq(vpVar);
    }

    public static od3 c(vp vpVar) {
        return (od3) d26.d(vpVar.t());
    }

    @Override // o.a76
    /* renamed from: b */
    public od3 get() {
        return c(this.a);
    }
}
