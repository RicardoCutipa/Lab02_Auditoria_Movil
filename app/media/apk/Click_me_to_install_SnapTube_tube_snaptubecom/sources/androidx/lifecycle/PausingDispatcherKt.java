package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.coroutines.Continuation;
import o.jv2;
import o.nn1;
import o.xd0;
/* loaded from: classes.dex */
public abstract class PausingDispatcherKt {
    public static final Object a(Lifecycle lifecycle, jv2 jv2Var, Continuation continuation) {
        return d(lifecycle, Lifecycle.State.CREATED, jv2Var, continuation);
    }

    public static final Object b(Lifecycle lifecycle, jv2 jv2Var, Continuation continuation) {
        return d(lifecycle, Lifecycle.State.RESUMED, jv2Var, continuation);
    }

    public static final Object c(Lifecycle lifecycle, jv2 jv2Var, Continuation continuation) {
        return d(lifecycle, Lifecycle.State.STARTED, jv2Var, continuation);
    }

    public static final Object d(Lifecycle lifecycle, Lifecycle.State state, jv2 jv2Var, Continuation continuation) {
        return xd0.g(nn1.c().q0(), new PausingDispatcherKt$whenStateAtLeast$2(lifecycle, state, jv2Var, null), continuation);
    }
}
