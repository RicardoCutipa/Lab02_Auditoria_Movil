package io.reactivex.internal.observers;

import io.reactivex.annotations.Nullable;
import o.bn6;
import o.pd5;
/* loaded from: classes5.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final pd5 downstream;
    protected T value;

    public DeferredScalarDisposable(pd5 pd5Var) {
        this.downstream = pd5Var;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.ob7
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public final void complete(T t) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        pd5 pd5Var = this.downstream;
        if (i == 8) {
            this.value = t;
            lazySet(16);
            pd5Var.onNext(null);
        } else {
            lazySet(2);
            pd5Var.onNext(t);
        }
        if (get() != 4) {
            pd5Var.onComplete();
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.co1
    public void dispose() {
        set(4);
        this.value = null;
    }

    public final void error(Throwable th) {
        if ((get() & 54) != 0) {
            bn6.p(th);
            return;
        }
        lazySet(2);
        this.downstream.onError(th);
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.co1
    public final boolean isDisposed() {
        if (get() == 4) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.ob7
    public final boolean isEmpty() {
        if (get() != 16) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.ob7
    @Nullable
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t = this.value;
        this.value = null;
        lazySet(32);
        return t;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, o.bb6
    public final int requestFusion(int i) {
        if ((i & 2) != 0) {
            lazySet(8);
            return 2;
        }
        return 0;
    }

    public final boolean tryDispose() {
        if (getAndSet(4) != 4) {
            return true;
        }
        return false;
    }

    public final void complete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.downstream.onComplete();
    }
}
