package o;
/* loaded from: classes4.dex */
public final class dq implements a76 {
    public final vp a;

    public dq(vp vpVar) {
        this.a = vpVar;
    }

    public static a00 a(vp vpVar) {
        return (a00) d26.d(vpVar.h());
    }

    public static dq b(vp vpVar) {
        return new dq(vpVar);
    }

    @Override // o.a76
    /* renamed from: c */
    public a00 get() {
        return a(this.a);
    }
}
