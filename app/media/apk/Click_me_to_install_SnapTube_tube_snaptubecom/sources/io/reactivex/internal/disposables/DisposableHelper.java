package io.reactivex.internal.disposables;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;
import o.bn6;
import o.co1;
import o.f24;
import o.sc5;
/* loaded from: classes5.dex */
public enum DisposableHelper implements co1 {
    DISPOSED;

    public static boolean replace(AtomicReference<co1> atomicReference, co1 co1Var) {
        co1 co1Var2;
        do {
            co1Var2 = atomicReference.get();
            if (co1Var2 == DISPOSED) {
                if (co1Var != null) {
                    co1Var.dispose();
                    return false;
                }
                return false;
            }
        } while (!f24.a(atomicReference, co1Var2, co1Var));
        return true;
    }

    public static void reportDisposableSet() {
        bn6.p(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean set(AtomicReference<co1> atomicReference, co1 co1Var) {
        co1 co1Var2;
        do {
            co1Var2 = atomicReference.get();
            if (co1Var2 == DISPOSED) {
                if (co1Var != null) {
                    co1Var.dispose();
                    return false;
                }
                return false;
            }
        } while (!f24.a(atomicReference, co1Var2, co1Var));
        if (co1Var2 != null) {
            co1Var2.dispose();
            return true;
        }
        return true;
    }

    public static boolean setOnce(AtomicReference<co1> atomicReference, co1 co1Var) {
        sc5.d(co1Var, "d is null");
        if (!f24.a(atomicReference, null, co1Var)) {
            co1Var.dispose();
            if (atomicReference.get() != DISPOSED) {
                reportDisposableSet();
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean trySet(AtomicReference<co1> atomicReference, co1 co1Var) {
        if (!f24.a(atomicReference, null, co1Var)) {
            if (atomicReference.get() == DISPOSED) {
                co1Var.dispose();
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean validate(co1 co1Var, co1 co1Var2) {
        if (co1Var2 == null) {
            bn6.p(new NullPointerException("next is null"));
            return false;
        } else if (co1Var != null) {
            co1Var2.dispose();
            reportDisposableSet();
            return false;
        } else {
            return true;
        }
    }

    @Override // o.co1
    public void dispose() {
    }

    @Override // o.co1
    public boolean isDisposed() {
        return true;
    }

    public static boolean dispose(AtomicReference<co1> atomicReference) {
        co1 andSet;
        co1 co1Var = atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (co1Var == disposableHelper || (andSet = atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (andSet != null) {
            andSet.dispose();
            return true;
        }
        return true;
    }

    public static boolean isDisposed(co1 co1Var) {
        return co1Var == DISPOSED;
    }
}
