package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.coroutines.Continuation;
import o.d61;
import o.dd8;
import o.dr3;
import o.j24;
import o.jv2;
/* loaded from: classes.dex */
public abstract class RepeatOnLifecycleKt {
    public static final Object a(Lifecycle lifecycle, Lifecycle.State state, jv2 jv2Var, Continuation continuation) {
        if (state != Lifecycle.State.INITIALIZED) {
            if (lifecycle.b() == Lifecycle.State.DESTROYED) {
                return dd8.a;
            }
            Object e = d61.e(new RepeatOnLifecycleKt$repeatOnLifecycle$3(lifecycle, state, jv2Var, null), continuation);
            if (e == dr3.f()) {
                return e;
            }
            return dd8.a;
        }
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
    }

    public static final Object b(j24 j24Var, Lifecycle.State state, jv2 jv2Var, Continuation continuation) {
        Object a = a(j24Var.getLifecycle(), state, jv2Var, continuation);
        if (a == dr3.f()) {
            return a;
        }
        return dd8.a;
    }
}
