package o;
/* loaded from: classes4.dex */
public final class dr implements a76 {
    public final vp a;

    public dr(vp vpVar) {
        this.a = vpVar;
    }

    public static dr a(vp vpVar) {
        return new dr(vpVar);
    }

    public static ph3 c(vp vpVar) {
        return (ph3) d26.d(vpVar.H());
    }

    @Override // o.a76
    /* renamed from: b */
    public ph3 get() {
        return c(this.a);
    }
}
