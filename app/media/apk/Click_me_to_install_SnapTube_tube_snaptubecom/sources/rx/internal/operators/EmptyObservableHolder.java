package rx.internal.operators;

import o.nr7;
import rx.c;
/* loaded from: classes5.dex */
public enum EmptyObservableHolder implements c.a {
    INSTANCE;
    
    static final c<Object> EMPTY = c.Q0(INSTANCE);

    public static <T> c<T> instance() {
        return (c<T>) EMPTY;
    }

    @Override // o.w3
    public void call(nr7 nr7Var) {
        nr7Var.onCompleted();
    }
}
