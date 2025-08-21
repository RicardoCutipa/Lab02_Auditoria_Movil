package o;
/* loaded from: classes4.dex */
public final class tq implements a76 {
    public final vp a;

    public tq(vp vpVar) {
        this.a = vpVar;
    }

    public static tq a(vp vpVar) {
        return new tq(vpVar);
    }

    public static uu5 c(vp vpVar) {
        return (uu5) d26.d(vpVar.x());
    }

    @Override // o.a76
    /* renamed from: b */
    public uu5 get() {
        return c(this.a);
    }
}
