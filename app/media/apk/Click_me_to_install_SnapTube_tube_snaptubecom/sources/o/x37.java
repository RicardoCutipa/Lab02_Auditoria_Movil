package o;
/* loaded from: classes5.dex */
public class x37 extends nr7 {
    public final qd5 a;

    public x37(nr7 nr7Var) {
        this(nr7Var, true);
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

    public x37(nr7 nr7Var, boolean z) {
        super(nr7Var, z);
        this.a = new v37(nr7Var);
    }
}
