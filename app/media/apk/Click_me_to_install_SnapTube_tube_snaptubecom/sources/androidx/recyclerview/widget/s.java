package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
public abstract class s extends RecyclerView.ItemAnimator {
    public boolean g = true;

    public abstract boolean B(RecyclerView.a0 a0Var);

    public abstract boolean C(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, int i, int i2, int i3, int i4);

    public abstract boolean D(RecyclerView.a0 a0Var, int i, int i2, int i3, int i4);

    public abstract boolean E(RecyclerView.a0 a0Var);

    public final void F(RecyclerView.a0 a0Var) {
        O(a0Var);
        h(a0Var);
    }

    public final void G(RecyclerView.a0 a0Var) {
        P(a0Var);
    }

    public final void H(RecyclerView.a0 a0Var, boolean z) {
        Q(a0Var, z);
        h(a0Var);
    }

    public final void I(RecyclerView.a0 a0Var, boolean z) {
        R(a0Var, z);
    }

    public final void J(RecyclerView.a0 a0Var) {
        S(a0Var);
        h(a0Var);
    }

    public final void K(RecyclerView.a0 a0Var) {
        T(a0Var);
    }

    public final void L(RecyclerView.a0 a0Var) {
        U(a0Var);
        h(a0Var);
    }

    public final void M(RecyclerView.a0 a0Var) {
        V(a0Var);
    }

    public boolean N() {
        return this.g;
    }

    public void O(RecyclerView.a0 a0Var) {
    }

    public void P(RecyclerView.a0 a0Var) {
    }

    public void Q(RecyclerView.a0 a0Var, boolean z) {
    }

    public void R(RecyclerView.a0 a0Var, boolean z) {
    }

    public void S(RecyclerView.a0 a0Var) {
    }

    public void T(RecyclerView.a0 a0Var) {
    }

    public void U(RecyclerView.a0 a0Var) {
    }

    public void V(RecyclerView.a0 a0Var) {
    }

    public void W(boolean z) {
        this.g = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean a(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2) {
        int i;
        int i2;
        if (cVar != null && ((i = cVar.a) != (i2 = cVar2.a) || cVar.b != cVar2.b)) {
            return D(a0Var, i, cVar.b, i2, cVar2.b);
        }
        return B(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean b(RecyclerView.a0 a0Var, RecyclerView.a0 a0Var2, RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.a;
        int i4 = cVar.b;
        if (a0Var2.shouldIgnore()) {
            int i5 = cVar.a;
            i2 = cVar.b;
            i = i5;
        } else {
            i = cVar2.a;
            i2 = cVar2.b;
        }
        return C(a0Var, a0Var2, i3, i4, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean c(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.a;
        int i4 = cVar.b;
        View view = a0Var.itemView;
        if (cVar2 == null) {
            i = view.getLeft();
        } else {
            i = cVar2.a;
        }
        int i5 = i;
        if (cVar2 == null) {
            i2 = view.getTop();
        } else {
            i2 = cVar2.b;
        }
        int i6 = i2;
        if (!a0Var.isRemoved() && (i3 != i5 || i4 != i6)) {
            view.layout(i5, i6, view.getWidth() + i5, view.getHeight() + i6);
            return D(a0Var, i3, i4, i5, i6);
        }
        return E(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean d(RecyclerView.a0 a0Var, RecyclerView.ItemAnimator.c cVar, RecyclerView.ItemAnimator.c cVar2) {
        int i = cVar.a;
        int i2 = cVar2.a;
        if (i == i2 && cVar.b == cVar2.b) {
            J(a0Var);
            return false;
        }
        return D(a0Var, i, cVar.b, i2, cVar2.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean f(RecyclerView.a0 a0Var) {
        if (this.g && !a0Var.isInvalid()) {
            return false;
        }
        return true;
    }
}
