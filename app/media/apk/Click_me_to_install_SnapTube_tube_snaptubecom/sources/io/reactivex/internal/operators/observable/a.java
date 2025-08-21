package io.reactivex.internal.operators.observable;

import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import o.ir6;
import o.pd5;
import o.vc5;
/* loaded from: classes5.dex */
public final class a extends vc5 implements ir6 {
    public final Object a;

    public a(Object obj) {
        this.a = obj;
    }

    @Override // o.vc5
    public void A(pd5 pd5Var) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(pd5Var, this.a);
        pd5Var.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    @Override // o.ir6, java.util.concurrent.Callable
    public Object call() {
        return this.a;
    }
}
