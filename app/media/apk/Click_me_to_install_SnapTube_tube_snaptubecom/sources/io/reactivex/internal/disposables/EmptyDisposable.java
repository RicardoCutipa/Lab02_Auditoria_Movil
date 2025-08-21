package io.reactivex.internal.disposables;

import io.reactivex.annotations.Nullable;
import o.jc7;
import o.nj4;
import o.pd5;
import o.vx0;
import o.ya6;
/* loaded from: classes5.dex */
public enum EmptyDisposable implements ya6 {
    INSTANCE,
    NEVER;

    public static void complete(pd5 pd5Var) {
        pd5Var.onSubscribe(INSTANCE);
        pd5Var.onComplete();
    }

    public static void error(Throwable th, pd5 pd5Var) {
        pd5Var.onSubscribe(INSTANCE);
        pd5Var.onError(th);
    }

    @Override // o.ob7
    public void clear() {
    }

    @Override // o.co1
    public void dispose() {
    }

    @Override // o.co1
    public boolean isDisposed() {
        if (this == INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // o.ob7
    public boolean isEmpty() {
        return true;
    }

    @Override // o.ob7
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // o.ob7
    @Nullable
    public Object poll() throws Exception {
        return null;
    }

    @Override // o.bb6
    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(nj4 nj4Var) {
        nj4Var.onSubscribe(INSTANCE);
        nj4Var.onComplete();
    }

    public static void error(Throwable th, vx0 vx0Var) {
        vx0Var.onSubscribe(INSTANCE);
        vx0Var.onError(th);
    }

    public static void complete(vx0 vx0Var) {
        vx0Var.onSubscribe(INSTANCE);
        vx0Var.onComplete();
    }

    public static void error(Throwable th, jc7 jc7Var) {
        jc7Var.onSubscribe(INSTANCE);
        jc7Var.onError(th);
    }

    public static void error(Throwable th, nj4 nj4Var) {
        nj4Var.onSubscribe(INSTANCE);
        nj4Var.onError(th);
    }
}
