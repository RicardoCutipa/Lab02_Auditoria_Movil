package o;

import o.x71;
/* loaded from: classes.dex */
public abstract class lt8 {
    public static final x71 a(nt8 nt8Var) {
        cr3.f(nt8Var, "owner");
        if (nt8Var instanceof androidx.lifecycle.d) {
            return ((androidx.lifecycle.d) nt8Var).getDefaultViewModelCreationExtras();
        }
        return x71.a.b;
    }
}
