package o;
/* loaded from: classes5.dex */
public final class m4 implements qd5 {
    public final w3 a;
    public final w3 b;
    public final v3 c;

    public m4(w3 w3Var, w3 w3Var2, v3 v3Var) {
        this.a = w3Var;
        this.b = w3Var2;
        this.c = v3Var;
    }

    @Override // o.qd5
    public void onCompleted() {
        this.c.call();
    }

    @Override // o.qd5
    public void onError(Throwable th) {
        this.b.call(th);
    }

    @Override // o.qd5
    public void onNext(Object obj) {
        this.a.call(obj);
    }
}
