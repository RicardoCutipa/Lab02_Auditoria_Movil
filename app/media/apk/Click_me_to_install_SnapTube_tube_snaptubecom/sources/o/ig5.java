package o;

import rx.c;
/* loaded from: classes5.dex */
public final class ig5 implements c.a {
    public final Throwable a;

    public ig5(Throwable th) {
        this.a = th;
    }

    @Override // o.w3
    /* renamed from: a */
    public void call(nr7 nr7Var) {
        nr7Var.onError(this.a);
    }
}
