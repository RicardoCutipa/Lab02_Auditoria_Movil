package o;

import dagger.Lazy;
/* loaded from: classes4.dex */
public final class df implements a76 {
    public final te a;
    public final a76 b;

    public df(te teVar, a76 a76Var) {
        this.a = teVar;
        this.b = a76Var;
    }

    public static df a(te teVar, a76 a76Var) {
        return new df(teVar, a76Var);
    }

    public static o96 c(te teVar, Lazy lazy) {
        return (o96) d26.d(teVar.k(lazy));
    }

    @Override // o.a76
    /* renamed from: b */
    public o96 get() {
        return c(this.a, jp1.a(this.b));
    }
}
