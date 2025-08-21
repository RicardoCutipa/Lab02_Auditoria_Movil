package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import o.cr3;
import o.fn1;
import o.it3;
import o.j24;
/* loaded from: classes.dex */
public final class e {
    public final Lifecycle a;
    public final Lifecycle.State b;
    public final fn1 c;
    public final g d;

    public e(Lifecycle lifecycle, Lifecycle.State state, fn1 fn1Var, final it3 it3Var) {
        cr3.f(lifecycle, "lifecycle");
        cr3.f(state, "minState");
        cr3.f(fn1Var, "dispatchQueue");
        cr3.f(it3Var, "parentJob");
        this.a = lifecycle;
        this.b = state;
        this.c = fn1Var;
        g gVar = new g() { // from class: o.d24
            @Override // androidx.lifecycle.g
            public final void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                androidx.lifecycle.e.c(androidx.lifecycle.e.this, it3Var, j24Var, event);
            }
        };
        this.d = gVar;
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            it3.a.a(it3Var, null, 1, null);
            b();
            return;
        }
        lifecycle.a(gVar);
    }

    public static final void c(e eVar, it3 it3Var, j24 j24Var, Lifecycle.Event event) {
        cr3.f(eVar, "this$0");
        cr3.f(it3Var, "$parentJob");
        cr3.f(j24Var, "source");
        cr3.f(event, "<anonymous parameter 1>");
        if (j24Var.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            it3.a.a(it3Var, null, 1, null);
            eVar.b();
        } else if (j24Var.getLifecycle().b().compareTo(eVar.b) < 0) {
            eVar.c.h();
        } else {
            eVar.c.i();
        }
    }

    public final void b() {
        this.a.d(this.d);
        this.c.g();
    }
}
