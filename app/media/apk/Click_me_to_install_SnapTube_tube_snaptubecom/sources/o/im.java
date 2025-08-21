package o;
/* loaded from: classes3.dex */
public final class im implements a76 {
    public final hm a;

    public im(hm hmVar) {
        this.a = hmVar;
    }

    public static im a(hm hmVar) {
        return new im(hmVar);
    }

    public static ih3 c(hm hmVar) {
        return (ih3) d26.d(hmVar.a());
    }

    @Override // o.a76
    /* renamed from: b */
    public ih3 get() {
        return c(this.a);
    }
}
