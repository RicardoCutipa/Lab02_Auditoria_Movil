package androidx.lifecycle;

import o.c61;
import o.cr3;
import o.it3;
import o.jv2;
import o.nn1;
import o.tu2;
import o.zd0;
/* loaded from: classes.dex */
public final class BlockRunner {
    public final CoroutineLiveData a;
    public final jv2 b;
    public final long c;
    public final c61 d;
    public final tu2 e;
    public it3 f;
    public it3 g;

    public BlockRunner(CoroutineLiveData coroutineLiveData, jv2 jv2Var, long j, c61 c61Var, tu2 tu2Var) {
        cr3.f(coroutineLiveData, "liveData");
        cr3.f(jv2Var, "block");
        cr3.f(c61Var, "scope");
        cr3.f(tu2Var, "onDone");
        this.a = coroutineLiveData;
        this.b = jv2Var;
        this.c = j;
        this.d = c61Var;
        this.e = tu2Var;
    }

    public final void g() {
        it3 d;
        if (this.g == null) {
            d = zd0.d(this.d, nn1.c().q0(), null, new BlockRunner$cancel$1(this, null), 2, null);
            this.g = d;
            return;
        }
        throw new IllegalStateException("Cancel call cannot happen without a maybeRun".toString());
    }

    public final void h() {
        it3 d;
        it3 it3Var = this.g;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
        this.g = null;
        if (this.f == null) {
            d = zd0.d(this.d, null, null, new BlockRunner$maybeRun$1(this, null), 3, null);
            this.f = d;
        }
    }
}
