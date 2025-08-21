package o;

import rx.exceptions.OnErrorNotImplementedException;
/* loaded from: classes5.dex */
public abstract class vd5 {
    public static final qd5 a = new a();

    public static qd5 a() {
        return a;
    }

    /* loaded from: classes5.dex */
    public static class a implements qd5 {
        @Override // o.qd5
        public final void onError(Throwable th) {
            throw new OnErrorNotImplementedException(th);
        }

        @Override // o.qd5
        public final void onCompleted() {
        }

        @Override // o.qd5
        public final void onNext(Object obj) {
        }
    }
}
