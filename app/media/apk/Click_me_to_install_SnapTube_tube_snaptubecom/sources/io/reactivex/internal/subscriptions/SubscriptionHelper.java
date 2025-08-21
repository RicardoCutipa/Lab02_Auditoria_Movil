package io.reactivex.internal.subscriptions;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import o.bn6;
import o.f24;
import o.rr7;
import o.sc5;
import o.yz;
/* loaded from: classes5.dex */
public enum SubscriptionHelper implements rr7 {
    CANCELLED;

    public static void deferredRequest(AtomicReference<rr7> atomicReference, AtomicLong atomicLong, long j) {
        rr7 rr7Var = atomicReference.get();
        if (rr7Var != null) {
            rr7Var.request(j);
        } else if (validate(j)) {
            yz.a(atomicLong, j);
            rr7 rr7Var2 = atomicReference.get();
            if (rr7Var2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    rr7Var2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<rr7> atomicReference, AtomicLong atomicLong, rr7 rr7Var) {
        if (setOnce(atomicReference, rr7Var)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                rr7Var.request(andSet);
                return true;
            }
            return true;
        }
        return false;
    }

    public static boolean replace(AtomicReference<rr7> atomicReference, rr7 rr7Var) {
        rr7 rr7Var2;
        do {
            rr7Var2 = atomicReference.get();
            if (rr7Var2 == CANCELLED) {
                if (rr7Var != null) {
                    rr7Var.cancel();
                    return false;
                }
                return false;
            }
        } while (!f24.a(atomicReference, rr7Var2, rr7Var));
        return true;
    }

    public static void reportMoreProduced(long j) {
        bn6.p(new ProtocolViolationException("More produced than requested: " + j));
    }

    public static void reportSubscriptionSet() {
        bn6.p(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<rr7> atomicReference, rr7 rr7Var) {
        rr7 rr7Var2;
        do {
            rr7Var2 = atomicReference.get();
            if (rr7Var2 == CANCELLED) {
                if (rr7Var != null) {
                    rr7Var.cancel();
                    return false;
                }
                return false;
            }
        } while (!f24.a(atomicReference, rr7Var2, rr7Var));
        if (rr7Var2 != null) {
            rr7Var2.cancel();
            return true;
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<rr7> atomicReference, rr7 rr7Var) {
        sc5.d(rr7Var, "s is null");
        if (f24.a(atomicReference, null, rr7Var)) {
            return true;
        }
        rr7Var.cancel();
        if (atomicReference.get() != CANCELLED) {
            reportSubscriptionSet();
            return false;
        }
        return false;
    }

    public static boolean validate(rr7 rr7Var, rr7 rr7Var2) {
        if (rr7Var2 == null) {
            bn6.p(new NullPointerException("next is null"));
            return false;
        } else if (rr7Var != null) {
            rr7Var2.cancel();
            reportSubscriptionSet();
            return false;
        } else {
            return true;
        }
    }

    @Override // o.rr7
    public void cancel() {
    }

    @Override // o.rr7
    public void request(long j) {
    }

    public static boolean cancel(AtomicReference<rr7> atomicReference) {
        rr7 andSet;
        rr7 rr7Var = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (rr7Var == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet != null) {
            andSet.cancel();
            return true;
        }
        return true;
    }

    public static boolean validate(long j) {
        if (j <= 0) {
            bn6.p(new IllegalArgumentException("n > 0 required but it was " + j));
            return false;
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<rr7> atomicReference, rr7 rr7Var, long j) {
        if (setOnce(atomicReference, rr7Var)) {
            rr7Var.request(j);
            return true;
        }
        return false;
    }
}
