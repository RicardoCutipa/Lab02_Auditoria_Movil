package o;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.Recreator;
/* loaded from: classes.dex */
public final class fr6 {
    public static final a d = new a(null);
    public final gr6 a;
    public final androidx.savedstate.a b;
    public boolean c;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final fr6 a(gr6 gr6Var) {
            cr3.f(gr6Var, "owner");
            return new fr6(gr6Var, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ fr6(gr6 gr6Var, nf1 nf1Var) {
        this(gr6Var);
    }

    public static final fr6 a(gr6 gr6Var) {
        return d.a(gr6Var);
    }

    public final androidx.savedstate.a b() {
        return this.b;
    }

    public final void c() {
        Lifecycle lifecycle = this.a.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.INITIALIZED) {
            lifecycle.a(new Recreator(this.a));
            this.b.e(lifecycle);
            this.c = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
    }

    public final void d(Bundle bundle) {
        if (!this.c) {
            c();
        }
        Lifecycle lifecycle = this.a.getLifecycle();
        if (!lifecycle.b().isAtLeast(Lifecycle.State.STARTED)) {
            this.b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle bundle) {
        cr3.f(bundle, "outBundle");
        this.b.g(bundle);
    }

    public fr6(gr6 gr6Var) {
        this.a = gr6Var;
        this.b = new androidx.savedstate.a();
    }
}
