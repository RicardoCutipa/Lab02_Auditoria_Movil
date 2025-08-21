package o;
/* loaded from: classes4.dex */
public final class vq implements a76 {
    public final vp a;

    public vq(vp vpVar) {
        this.a = vpVar;
    }

    public static vq a(vp vpVar) {
        return new vq(vpVar);
    }

    public static we3 c(vp vpVar) {
        return (we3) d26.d(vpVar.z());
    }

    @Override // o.a76
    /* renamed from: b */
    public we3 get() {
        return c(this.a);
    }
}
