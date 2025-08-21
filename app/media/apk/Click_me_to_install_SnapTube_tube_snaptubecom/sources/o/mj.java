package o;

import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes3.dex */
public final class mj extends androidx.recyclerview.widget.f {
    public boolean t;
    public boolean u;
    public boolean v;

    public mj() {
        this(false, false, false, 7, null);
    }

    private final void c0() {
        if (!p()) {
            i();
        }
    }

    @Override // androidx.recyclerview.widget.f, androidx.recyclerview.widget.s
    public boolean B(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        if (this.t) {
            return super.B(a0Var);
        }
        G(a0Var);
        F(a0Var);
        if (!p()) {
            i();
        }
        c0();
        return true;
    }

    @Override // androidx.recyclerview.widget.f, androidx.recyclerview.widget.s
    public boolean C(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i, int i2, int i3, int i4) {
        cr3.f(a0Var, "oldHolder");
        cr3.f(a0Var2, "newHolder");
        if (N()) {
            return super.C(a0Var, a0Var2, i, i2, i3, i4);
        }
        if (cr3.a(a0Var, a0Var2)) {
            I(a0Var, true);
            H(a0Var, true);
        } else {
            I(a0Var, true);
            H(a0Var, true);
            I(a0Var2, false);
            H(a0Var2, false);
        }
        c0();
        return false;
    }

    @Override // androidx.recyclerview.widget.f, androidx.recyclerview.widget.s
    public boolean D(RecyclerView.a0 a0Var, int i, int i2, int i3, int i4) {
        cr3.f(a0Var, "holder");
        if (this.v) {
            return super.E(a0Var);
        }
        K(a0Var);
        J(a0Var);
        c0();
        return true;
    }

    @Override // androidx.recyclerview.widget.f, androidx.recyclerview.widget.s
    public boolean E(RecyclerView.a0 a0Var) {
        cr3.f(a0Var, "holder");
        if (this.u) {
            return super.E(a0Var);
        }
        M(a0Var);
        L(a0Var);
        if (!p()) {
            i();
        }
        c0();
        return true;
    }

    public /* synthetic */ mj(boolean z, boolean z2, boolean z3, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3);
    }

    public mj(boolean z, boolean z2, boolean z3) {
        this.t = z;
        this.u = z2;
        this.v = z3;
    }
}
