package com.snaptube.premium.behavior;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.snaptube.premium.R;
import o.w92;
/* loaded from: classes4.dex */
public class ExternalScrollingBehavior extends AppBarLayout.ScrollingViewBehavior {
    public w92 h;

    public ExternalScrollingBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        w92 U = U(coordinatorLayout);
        if (U != null) {
            return U.a(coordinatorLayout, view, view2, view3, i, i2);
        }
        return super.A(coordinatorLayout, view, view2, view3, i, i2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        w92 U = U(coordinatorLayout);
        if (U != null) {
            U.c(coordinatorLayout, view, view2, i);
        } else {
            super.C(coordinatorLayout, view, view2, i);
        }
    }

    public w92 U(View view) {
        if (this.h == null) {
            Context context = view.getContext();
            if (context instanceof Activity) {
                View findViewById = ((Activity) context).findViewById(R.id.animate_wrapper);
                if (findViewById instanceof w92) {
                    return (w92) findViewById;
                }
            }
        }
        return this.h;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        w92 U = U(coordinatorLayout);
        if (U != null) {
            U.b(coordinatorLayout, view, view2, i, i2, iArr, i3);
        } else {
            super.q(coordinatorLayout, view, view2, i, i2, iArr, i3);
        }
    }

    public ExternalScrollingBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
