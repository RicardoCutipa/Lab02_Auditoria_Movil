package o;
/* loaded from: classes4.dex */
public final class ve implements a76 {
    public final te a;
    public final a76 b;

    public ve(te teVar, a76 a76Var) {
        this.a = teVar;
        this.b = a76Var;
    }

    public static i83 a(te teVar, zc3 zc3Var) {
        return (i83) d26.d(teVar.b(zc3Var));
    }

    public static ve b(te teVar, a76 a76Var) {
        return new ve(teVar, a76Var);
    }

    @Override // o.a76
    /* renamed from: c */
    public i83 get() {
        return a(this.a, (zc3) this.b.get());
    }
}
