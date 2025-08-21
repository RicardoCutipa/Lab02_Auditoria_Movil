package androidx.lifecycle;

import o.c61;
import o.cr3;
import o.it3;
import o.jv2;
import o.zd0;
/* loaded from: classes.dex */
public abstract class LifecycleCoroutineScope implements c61 {
    public abstract Lifecycle a();

    public final it3 d(jv2 jv2Var) {
        it3 d;
        cr3.f(jv2Var, "block");
        d = zd0.d(this, null, null, new LifecycleCoroutineScope$launchWhenCreated$1(this, jv2Var, null), 3, null);
        return d;
    }

    public final it3 e(jv2 jv2Var) {
        it3 d;
        cr3.f(jv2Var, "block");
        d = zd0.d(this, null, null, new LifecycleCoroutineScope$launchWhenResumed$1(this, jv2Var, null), 3, null);
        return d;
    }

    public final it3 f(jv2 jv2Var) {
        it3 d;
        cr3.f(jv2Var, "block");
        d = zd0.d(this, null, null, new LifecycleCoroutineScope$launchWhenStarted$1(this, jv2Var, null), 3, null);
        return d;
    }
}
