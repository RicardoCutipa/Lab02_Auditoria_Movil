package io.reactivex.disposables;

import io.reactivex.internal.disposables.EmptyDisposable;
import o.co1;
import o.sc5;
import o.x3;
import o.yv2;
/* loaded from: classes5.dex */
public abstract class a {
    public static co1 a() {
        return EmptyDisposable.INSTANCE;
    }

    public static co1 b() {
        return d(yv2.b);
    }

    public static co1 c(x3 x3Var) {
        sc5.d(x3Var, "run is null");
        return new ActionDisposable(x3Var);
    }

    public static co1 d(Runnable runnable) {
        sc5.d(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }
}
