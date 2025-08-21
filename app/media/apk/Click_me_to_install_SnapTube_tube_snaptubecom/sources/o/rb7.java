package o;

import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public abstract class rb7 extends nr7 {
    public abstract void c(Object obj);

    @Override // o.qd5
    public void onError(Throwable th) {
        ProductionEnv.toastExceptionForDebugging(th);
    }

    @Override // o.qd5
    public void onNext(Object obj) {
        c(obj);
    }

    @Override // o.qd5
    public void onCompleted() {
    }
}
