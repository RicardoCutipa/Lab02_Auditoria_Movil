package rx.internal.subscriptions;

import java.util.concurrent.atomic.AtomicReference;
import o.ds7;
import o.qr7;
/* loaded from: classes5.dex */
public final class SequentialSubscription extends AtomicReference<qr7> implements qr7 {
    private static final long serialVersionUID = 995205034283130269L;

    public SequentialSubscription() {
    }

    public qr7 current() {
        qr7 qr7Var = (qr7) super.get();
        if (qr7Var == Unsubscribed.INSTANCE) {
            return ds7.c();
        }
        return qr7Var;
    }

    @Override // o.qr7
    public boolean isUnsubscribed() {
        if (get() == Unsubscribed.INSTANCE) {
            return true;
        }
        return false;
    }

    public boolean replace(qr7 qr7Var) {
        qr7 qr7Var2;
        do {
            qr7Var2 = get();
            if (qr7Var2 == Unsubscribed.INSTANCE) {
                if (qr7Var != null) {
                    qr7Var.unsubscribe();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(qr7Var2, qr7Var));
        return true;
    }

    public boolean replaceWeak(qr7 qr7Var) {
        qr7 qr7Var2 = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (qr7Var2 == unsubscribed) {
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
            return false;
        } else if (compareAndSet(qr7Var2, qr7Var) || get() != unsubscribed) {
            return true;
        } else {
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
            return false;
        }
    }

    @Override // o.qr7
    public void unsubscribe() {
        qr7 andSet;
        qr7 qr7Var = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (qr7Var != unsubscribed && (andSet = getAndSet(unsubscribed)) != null && andSet != unsubscribed) {
            andSet.unsubscribe();
        }
    }

    public boolean update(qr7 qr7Var) {
        qr7 qr7Var2;
        do {
            qr7Var2 = get();
            if (qr7Var2 == Unsubscribed.INSTANCE) {
                if (qr7Var != null) {
                    qr7Var.unsubscribe();
                    return false;
                }
                return false;
            }
        } while (!compareAndSet(qr7Var2, qr7Var));
        if (qr7Var2 != null) {
            qr7Var2.unsubscribe();
            return true;
        }
        return true;
    }

    public boolean updateWeak(qr7 qr7Var) {
        qr7 qr7Var2 = get();
        Unsubscribed unsubscribed = Unsubscribed.INSTANCE;
        if (qr7Var2 == unsubscribed) {
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
            return false;
        } else if (compareAndSet(qr7Var2, qr7Var)) {
            return true;
        } else {
            qr7 qr7Var3 = get();
            if (qr7Var != null) {
                qr7Var.unsubscribe();
            }
            if (qr7Var3 != unsubscribed) {
                return false;
            }
            return true;
        }
    }

    public SequentialSubscription(qr7 qr7Var) {
        lazySet(qr7Var);
    }
}
