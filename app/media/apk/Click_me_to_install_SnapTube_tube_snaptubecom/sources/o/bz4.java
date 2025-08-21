package o;

import o.x71;
/* loaded from: classes.dex */
public final class bz4 extends x71 {
    public bz4() {
        this(null, 1, null);
    }

    @Override // o.x71
    public Object a(x71.b bVar) {
        cr3.f(bVar, "key");
        return b().get(bVar);
    }

    public final void c(x71.b bVar, Object obj) {
        cr3.f(bVar, "key");
        b().put(bVar, obj);
    }

    public bz4(x71 x71Var) {
        cr3.f(x71Var, "initialExtras");
        b().putAll(x71Var.b());
    }

    public /* synthetic */ bz4(x71 x71Var, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? x71.a.b : x71Var);
    }
}
