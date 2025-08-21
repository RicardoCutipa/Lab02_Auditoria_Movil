package o;

import java.util.Arrays;
import rx.exceptions.CompositeException;
import rx.exceptions.OnCompletedFailedException;
import rx.exceptions.OnErrorFailedException;
import rx.exceptions.OnErrorNotImplementedException;
import rx.exceptions.UnsubscribeFailedException;
/* loaded from: classes5.dex */
public class yq6 extends nr7 {
    public final nr7 a;
    public boolean b;

    public yq6(nr7 nr7Var) {
        super(nr7Var);
        this.a = nr7Var;
    }

    public void c(Throwable th) {
        an6.c().b().a(th);
        try {
            this.a.onError(th);
            try {
                unsubscribe();
            } catch (Throwable th2) {
                xm6.j(th2);
                throw new OnErrorFailedException(th2);
            }
        } catch (OnErrorNotImplementedException e) {
            try {
                unsubscribe();
                throw e;
            } catch (Throwable th3) {
                xm6.j(th3);
                throw new OnErrorNotImplementedException("Observer.onError not implemented and error while unsubscribing.", new CompositeException(Arrays.asList(th, th3)));
            }
        } catch (Throwable th4) {
            xm6.j(th4);
            try {
                unsubscribe();
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError", new CompositeException(Arrays.asList(th, th4)));
            } catch (Throwable th5) {
                xm6.j(th5);
                throw new OnErrorFailedException("Error occurred when trying to propagate error to Observer.onError and during unsubscription.", new CompositeException(Arrays.asList(th, th4, th5)));
            }
        }
    }

    @Override // o.qd5
    public void onCompleted() {
        UnsubscribeFailedException unsubscribeFailedException;
        if (!this.b) {
            this.b = true;
            try {
                this.a.onCompleted();
                try {
                    unsubscribe();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    b62.e(th);
                    xm6.j(th);
                    throw new OnCompletedFailedException(th.getMessage(), th);
                } catch (Throwable th2) {
                    try {
                        unsubscribe();
                        throw th2;
                    } finally {
                    }
                }
            }
        }
    }

    @Override // o.qd5
    public void onError(Throwable th) {
        b62.e(th);
        if (!this.b) {
            this.b = true;
            c(th);
        }
    }

    @Override // o.qd5
    public void onNext(Object obj) {
        try {
            if (!this.b) {
                this.a.onNext(obj);
            }
        } catch (Throwable th) {
            b62.f(th, this);
        }
    }
}
