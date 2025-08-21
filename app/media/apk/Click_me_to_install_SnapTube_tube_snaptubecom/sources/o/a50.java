package o;

import o.s35;
/* loaded from: classes4.dex */
public abstract class a50 extends gt8 {
    public final cz4 a;
    public final cz4 b;
    public com.snaptube.premium.movie.ui.base.a c;

    public a50() {
        cz4 cz4Var = new cz4();
        s35.a aVar = s35.c;
        cz4Var.p(aVar.a());
        this.a = cz4Var;
        cz4 cz4Var2 = new cz4();
        cz4Var2.p(aVar.a());
        this.b = cz4Var2;
    }

    public final cz4 s() {
        return this.b;
    }

    public final cz4 t() {
        return this.a;
    }

    public final void y(com.snaptube.premium.movie.ui.base.a aVar) {
        cr3.f(aVar, "<set-?>");
        this.c = aVar;
    }
}
