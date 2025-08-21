package o;
/* loaded from: classes4.dex */
public final class zq implements a76 {
    public final vp a;

    public zq(vp vpVar) {
        this.a = vpVar;
    }

    public static zq a(vp vpVar) {
        return new zq(vpVar);
    }

    public static zf3 c(vp vpVar) {
        return (zf3) d26.d(vpVar.D());
    }

    @Override // o.a76
    /* renamed from: b */
    public zf3 get() {
        return c(this.a);
    }
}
