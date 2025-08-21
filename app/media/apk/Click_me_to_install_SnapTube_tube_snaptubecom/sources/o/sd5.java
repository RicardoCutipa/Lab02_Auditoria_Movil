package o;
/* loaded from: classes5.dex */
public final class sd5 extends nr7 {
    public final qd5 a;

    public sd5(qd5 qd5Var) {
        this.a = qd5Var;
    }

    @Override // o.qd5
    public void onCompleted() {
        this.a.onCompleted();
    }

    @Override // o.qd5
    public void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // o.qd5
    public void onNext(Object obj) {
        this.a.onNext(obj);
    }
}
