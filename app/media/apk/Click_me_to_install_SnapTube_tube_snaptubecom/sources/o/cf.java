package o;
/* loaded from: classes4.dex */
public final class cf implements a76 {
    public final te a;

    public cf(te teVar) {
        this.a = teVar;
    }

    public static cf a(te teVar) {
        return new cf(teVar);
    }

    public static zc3 c(te teVar) {
        return (zc3) d26.d(teVar.j());
    }

    @Override // o.a76
    /* renamed from: b */
    public zc3 get() {
        return c(this.a);
    }
}
