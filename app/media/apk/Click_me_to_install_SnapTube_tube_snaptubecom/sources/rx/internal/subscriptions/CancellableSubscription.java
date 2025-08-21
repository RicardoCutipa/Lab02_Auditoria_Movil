package rx.internal.subscriptions;

import java.util.concurrent.atomic.AtomicReference;
import o.hh0;
import o.j58;
import o.qr7;
/* loaded from: classes5.dex */
public final class CancellableSubscription extends AtomicReference<hh0> implements qr7 {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableSubscription(hh0 hh0Var) {
        super(hh0Var);
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        if (get() == null) {
            return true;
        }
        return false;
    }

    @Override // o.qr7
    public void unsubscribe() {
        if (get() != null) {
            j58.a(getAndSet(null));
        }
    }
}
