package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import java.util.concurrent.atomic.AtomicReference;
import o.co1;
import o.sc5;
/* loaded from: classes5.dex */
abstract class ReferenceDisposable<T> extends AtomicReference<T> implements co1 {
    private static final long serialVersionUID = 6537757548749041217L;

    public ReferenceDisposable(T t) {
        super(sc5.d(t, "value is null"));
    }

    @Override // o.co1
    public final void dispose() {
        T andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            onDisposed(andSet);
        }
    }

    @Override // o.co1
    public final boolean isDisposed() {
        if (get() == null) {
            return true;
        }
        return false;
    }

    public abstract void onDisposed(@NonNull T t);
}
