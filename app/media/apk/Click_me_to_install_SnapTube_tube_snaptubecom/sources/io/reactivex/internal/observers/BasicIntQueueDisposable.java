package io.reactivex.internal.observers;

import io.reactivex.annotations.Nullable;
import java.util.concurrent.atomic.AtomicInteger;
import o.ya6;
/* loaded from: classes5.dex */
public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements ya6 {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // o.ob7
    public abstract /* synthetic */ void clear();

    @Override // o.co1
    public abstract /* synthetic */ void dispose();

    @Override // o.co1
    public abstract /* synthetic */ boolean isDisposed();

    @Override // o.ob7
    public abstract /* synthetic */ boolean isEmpty();

    @Override // o.ob7
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // o.ob7
    @Nullable
    public abstract /* synthetic */ Object poll() throws Exception;

    @Override // o.bb6
    public abstract /* synthetic */ int requestFusion(int i);

    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
