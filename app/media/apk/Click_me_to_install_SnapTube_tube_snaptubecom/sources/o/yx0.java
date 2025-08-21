package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public final class yx0 implements Continuation {
    public static final yx0 a = new yx0();

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
