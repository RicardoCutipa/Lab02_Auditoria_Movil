package o;

import androidx.lifecycle.Lifecycle;
/* loaded from: classes.dex */
public final class ly2 extends Lifecycle {
    public static final ly2 b = new ly2();
    public static final j24 c = new j24() { // from class: o.ky2
        @Override // o.j24
        public final Lifecycle getLifecycle() {
            Lifecycle f;
            f = ly2.f();
            return f;
        }
    };

    public static final Lifecycle f() {
        return b;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void a(i24 i24Var) {
        cr3.f(i24Var, "observer");
        if (i24Var instanceof jg1) {
            jg1 jg1Var = (jg1) i24Var;
            j24 j24Var = c;
            jg1Var.u(j24Var);
            jg1Var.onStart(j24Var);
            jg1Var.M(j24Var);
            return;
        }
        throw new IllegalArgumentException((i24Var + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State b() {
        return Lifecycle.State.RESUMED;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void d(i24 i24Var) {
        cr3.f(i24Var, "observer");
    }

    public String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
