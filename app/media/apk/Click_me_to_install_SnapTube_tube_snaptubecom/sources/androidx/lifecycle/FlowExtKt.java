package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import o.cr3;
import o.io2;
import o.mo2;
/* loaded from: classes.dex */
public abstract class FlowExtKt {
    public static final io2 a(io2 io2Var, Lifecycle lifecycle, Lifecycle.State state) {
        cr3.f(io2Var, "<this>");
        cr3.f(lifecycle, "lifecycle");
        cr3.f(state, "minActiveState");
        return mo2.e(new FlowExtKt$flowWithLifecycle$1(lifecycle, state, io2Var, null));
    }

    public static /* synthetic */ io2 b(io2 io2Var, Lifecycle lifecycle, Lifecycle.State state, int i, Object obj) {
        if ((i & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return a(io2Var, lifecycle, state);
    }
}
