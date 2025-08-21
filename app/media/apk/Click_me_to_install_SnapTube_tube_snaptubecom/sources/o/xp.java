package o;
/* loaded from: classes4.dex */
public final class xp implements a76 {
    public final vp a;

    public xp(vp vpVar) {
        this.a = vpVar;
    }

    public static o83 a(vp vpVar) {
        return (o83) d26.d(vpVar.b());
    }

    public static xp b(vp vpVar) {
        return new xp(vpVar);
    }

    @Override // o.a76
    /* renamed from: c */
    public o83 get() {
        return a(this.a);
    }
}
