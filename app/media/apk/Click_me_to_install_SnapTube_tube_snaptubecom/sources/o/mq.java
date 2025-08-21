package o;
/* loaded from: classes4.dex */
public final class mq implements a76 {
    public final vp a;

    public mq(vp vpVar) {
        this.a = vpVar;
    }

    public static mq a(vp vpVar) {
        return new mq(vpVar);
    }

    public static lc3 c(vp vpVar) {
        return (lc3) d26.d(vpVar.q());
    }

    @Override // o.a76
    /* renamed from: b */
    public lc3 get() {
        return c(this.a);
    }
}
