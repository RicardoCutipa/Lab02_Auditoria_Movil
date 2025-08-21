package o;

import rx.c;
/* loaded from: classes5.dex */
public final class bg5 implements c.a {
    public final c.a a;
    public final c.b b;

    public bg5(c.a aVar, c.b bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        try {
            nr7 nr7Var2 = (nr7) xm6.m(this.b).call(nr7Var);
            nr7Var2.onStart();
            this.a.call(nr7Var2);
        } catch (Throwable th) {
            b62.e(th);
            nr7Var.onError(th);
        }
    }
}
