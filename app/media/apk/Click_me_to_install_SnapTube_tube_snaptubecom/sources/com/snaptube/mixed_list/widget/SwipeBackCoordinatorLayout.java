package com.snaptube.mixed_list.widget;

import android.content.Context;
import android.support.design.widget.FixAppBarBehavior;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
import me.imid.swipebacklayout.lib.app.SwipeBackActivity;
/* loaded from: classes3.dex */
public class SwipeBackCoordinatorLayout extends CoordinatorLayout {
    public boolean A;
    public final int B;
    public SwipeBackLayout C;
    public AppBarLayout D;
    public final AppBarLayout.Behavior.a E;
    public float z;

    /* loaded from: classes3.dex */
    public class a extends AppBarLayout.Behavior.a {
        public a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.d
        public boolean a(AppBarLayout appBarLayout) {
            return SwipeBackCoordinatorLayout.this.A;
        }
    }

    public SwipeBackCoordinatorLayout(Context context) {
        this(context, null);
    }

    public final void d0() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof AppBarLayout) {
                this.D = (AppBarLayout) childAt;
                return;
            }
        }
    }

    public final boolean e0(MotionEvent motionEvent) {
        AppBarLayout appBarLayout;
        AppBarLayout.Behavior behavior;
        if (motionEvent.getAction() != 2 || this.C == null || (appBarLayout = this.D) == null || !this.A || (behavior = (AppBarLayout.Behavior) ((CoordinatorLayout.e) appBarLayout.getLayoutParams()).f()) == null) {
            return false;
        }
        float y = motionEvent.getY() - this.z;
        if (h0(motionEvent, behavior) && y > this.B && y > 0.0f) {
            this.C.setDragging(motionEvent, 4);
            return true;
        }
        return false;
    }

    public final boolean f0(MotionEvent motionEvent, View view) {
        return g0(view, (int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    public final boolean g0(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int width = view.getWidth();
        int height = view.getHeight();
        if (i < i3 || i > i3 + width || i2 < i4 || i2 > i4 + height) {
            return false;
        }
        return true;
    }

    public final boolean h0(MotionEvent motionEvent, AppBarLayout.Behavior behavior) {
        return f0(motionEvent, this.D);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        d0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.z = motionEvent.getY();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (!e0(motionEvent) && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        } else {
            return true;
        }
    }

    public void setSwipeBackEnable(boolean z) {
        this.A = z;
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) this.D.getLayoutParams();
        AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.Behavior) eVar.f();
        if (baseBehavior == null) {
            baseBehavior = new FixAppBarBehavior();
        }
        baseBehavior.o0(this.E);
        eVar.o(baseBehavior);
    }

    public SwipeBackCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeBackCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A = true;
        this.E = new a();
        this.B = ViewConfiguration.getTouchSlop();
        if (context instanceof SwipeBackActivity) {
            this.C = ((SwipeBackActivity) context).y0();
        }
    }
}
