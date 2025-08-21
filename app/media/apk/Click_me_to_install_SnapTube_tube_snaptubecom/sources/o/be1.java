package o;

import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public abstract class be1 {
    public static final Continuation a(Continuation continuation) {
        cr3.f(continuation, "completion");
        return continuation;
    }

    public static final void b(Continuation continuation) {
        cr3.f(continuation, "frame");
    }

    public static final void c(Continuation continuation) {
        cr3.f(continuation, "frame");
    }
}
