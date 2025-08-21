package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import java.util.List;
import o.v82;
@Deprecated
/* loaded from: classes2.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.c {
    public int a;

    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ int b;
        public final /* synthetic */ v82 c;

        public a(View view, int i, v82 v82Var) {
            this.a = view;
            this.b = i;
            this.c = v82Var;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.a == this.b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                v82 v82Var = this.c;
                expandableBehavior.H((View) v82Var, this.a, v82Var.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.a = 0;
    }

    public final boolean F(boolean z) {
        if (z) {
            int i = this.a;
            if (i != 0 && i != 2) {
                return false;
            }
            return true;
        } else if (this.a != 1) {
            return false;
        } else {
            return true;
        }
    }

    public v82 G(CoordinatorLayout coordinatorLayout, View view) {
        List v = coordinatorLayout.v(view);
        int size = v.size();
        for (int i = 0; i < size; i++) {
            View view2 = (View) v.get(i);
            if (e(coordinatorLayout, view, view2)) {
                return (v82) view2;
            }
        }
        return null;
    }

    public abstract boolean H(View view, View view2, boolean z, boolean z2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean e(CoordinatorLayout coordinatorLayout, View view, View view2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int i;
        v82 v82Var = (v82) view2;
        if (F(v82Var.a())) {
            if (v82Var.a()) {
                i = 1;
            } else {
                i = 2;
            }
            this.a = i;
            return H((View) v82Var, view, v82Var.a(), true);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        v82 G;
        int i2;
        if (!ViewCompat.isLaidOut(view) && (G = G(coordinatorLayout, view)) != null && F(G.a())) {
            if (G.a()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            this.a = i2;
            view.getViewTreeObserver().addOnPreDrawListener(new a(view, i2, G));
            return false;
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
    }
}
