package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.util.ExceptionHelper;
import o.x3;
/* loaded from: classes5.dex */
final class ActionDisposable extends ReferenceDisposable<x3> {
    private static final long serialVersionUID = -8219729196779211169L;

    public ActionDisposable(x3 x3Var) {
        super(x3Var);
    }

    @Override // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(@NonNull x3 x3Var) {
        try {
            x3Var.run();
        } catch (Throwable th) {
            throw ExceptionHelper.c(th);
        }
    }
}
