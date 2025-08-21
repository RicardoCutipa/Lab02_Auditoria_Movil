package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import o.a62;
import o.bn6;
import o.co1;
import o.l31;
import o.pd5;
import o.x3;
import o.yv2;
/* loaded from: classes5.dex */
public final class LambdaObserver<T> extends AtomicReference<co1> implements pd5, co1 {
    private static final long serialVersionUID = -7251123623727029452L;
    final x3 onComplete;
    final l31 onError;
    final l31 onNext;
    final l31 onSubscribe;

    public LambdaObserver(l31 l31Var, l31 l31Var2, x3 x3Var, l31 l31Var3) {
        this.onNext = l31Var;
        this.onError = l31Var2;
        this.onComplete = x3Var;
        this.onSubscribe = l31Var3;
    }

    @Override // o.co1
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        if (this.onError != yv2.f) {
            return true;
        }
        return false;
    }

    @Override // o.co1
    public boolean isDisposed() {
        if (get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // o.pd5
    public void onComplete() {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                a62.b(th);
                bn6.p(th);
            }
        }
    }

    @Override // o.pd5
    public void onError(Throwable th) {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(th);
                return;
            } catch (Throwable th2) {
                a62.b(th2);
                bn6.p(new CompositeException(th, th2));
                return;
            }
        }
        bn6.p(th);
    }

    @Override // o.pd5
    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                a62.b(th);
                get().dispose();
                onError(th);
            }
        }
    }

    @Override // o.pd5
    public void onSubscribe(co1 co1Var) {
        if (DisposableHelper.setOnce(this, co1Var)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                a62.b(th);
                co1Var.dispose();
                onError(th);
            }
        }
    }
}
