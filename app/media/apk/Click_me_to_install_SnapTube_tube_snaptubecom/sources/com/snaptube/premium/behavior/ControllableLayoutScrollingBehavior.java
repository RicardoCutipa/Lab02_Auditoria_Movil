package com.snaptube.premium.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.snaptube.util.ProductionEnv;
import java.util.List;
/* loaded from: classes4.dex */
public class ControllableLayoutScrollingBehavior extends AppBarLayout.ScrollingViewBehavior {
    public boolean h;
    public boolean i;
    public int j;

    public ControllableLayoutScrollingBehavior() {
        this.h = true;
        this.i = false;
        this.j = 0;
    }

    public int L(View view) {
        if (view instanceof AppBarLayout) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }
        return view.getMeasuredHeight();
    }

    public AppBarLayout Q(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = (View) list.get(i);
            if (view instanceof AppBarLayout) {
                return (AppBarLayout) view;
            }
        }
        return null;
    }

    public void U(View view) {
        V(true);
        this.j = 0;
        View rootView = view.getRootView();
        if (rootView != null) {
            rootView.requestLayout();
        }
    }

    public void V(boolean z) {
        this.h = z;
        this.i = false;
    }

    public void W(int i) {
        this.j = i;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, o.tt8, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        boolean z;
        boolean z2 = this.h;
        if (!z2) {
            z = !this.i;
        } else {
            z = true;
        }
        if (z) {
            if (!z2) {
                this.i = true;
            }
            try {
                return super.l(coordinatorLayout, view, i);
            } catch (Exception e) {
                ProductionEnv.logException("UnExpectedException", e);
            }
        }
        return true;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, com.google.android.material.appbar.a, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        AppBarLayout Q;
        boolean z;
        int i5;
        int i6 = view.getLayoutParams().height;
        if ((i6 == -1 || i6 == -2) && (Q = Q(coordinatorLayout.v(view))) != null) {
            if (!this.h) {
                z = !this.i;
            } else {
                z = true;
            }
            if (z) {
                int size = View.MeasureSpec.getSize(i3) + L(Q);
                int measuredHeight = Q.getMeasuredHeight();
                if (P()) {
                    view.setTranslationY(-measuredHeight);
                } else {
                    size -= measuredHeight;
                }
                if (!this.h) {
                    size += this.j;
                }
                if (i6 == -1) {
                    i5 = 1073741824;
                } else {
                    i5 = Integer.MIN_VALUE;
                }
                coordinatorLayout.N(view, i, i2, View.MeasureSpec.makeMeasureSpec(size, i5), i4);
            }
            return true;
        }
        return false;
    }

    public ControllableLayoutScrollingBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = true;
        this.i = false;
        this.j = 0;
    }
}
