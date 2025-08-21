package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;
import o.co1;
import o.gh0;
import o.j58;
/* loaded from: classes5.dex */
public final class CancellableDisposable extends AtomicReference<gh0> implements co1 {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(gh0 gh0Var) {
        super(gh0Var);
    }

    @Override // o.co1
    public void dispose() {
        if (get() != null) {
            j58.a(getAndSet(null));
        }
    }

    @Override // o.co1
    public boolean isDisposed() {
        if (get() == null) {
            return true;
        }
        return false;
    }
}
