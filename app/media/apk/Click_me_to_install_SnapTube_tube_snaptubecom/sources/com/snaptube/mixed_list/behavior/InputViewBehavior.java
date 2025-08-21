package com.snaptube.mixed_list.behavior;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import o.xm3;
/* loaded from: classes3.dex */
public class InputViewBehavior extends CoordinatorLayout.c implements AppBarLayout.d {
    public int a;
    public int b;
    public ViewGroup c;
    public AppBarLayout d;
    public CoordinatorLayout e;
    public ViewGroup f;

    public InputViewBehavior() {
        this.a = Integer.MIN_VALUE;
        this.b = 0;
    }

    public final void E(CoordinatorLayout coordinatorLayout) {
        CoordinatorLayout.c f;
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            CoordinatorLayout.e eVar = (CoordinatorLayout.e) childAt.getLayoutParams();
            if (eVar != null && (f = eVar.f()) != null && (f instanceof AppBarLayout.ScrollingViewBehavior)) {
                this.f = (ViewGroup) childAt;
                return;
            }
        }
    }

    public final boolean F(int i) {
        int measuredHeight = this.d.getMeasuredHeight();
        int measuredHeight2 = this.c.getMeasuredHeight();
        if (measuredHeight != 0 && measuredHeight2 != 0 && (i != this.a || measuredHeight != this.b)) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: G */
    public boolean e(CoordinatorLayout coordinatorLayout, ViewGroup viewGroup, View view) {
        if (view instanceof AppBarLayout) {
            this.e = coordinatorLayout;
            this.c = viewGroup;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            this.d = appBarLayout;
            appBarLayout.b(this);
            E(coordinatorLayout);
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: H */
    public void i(CoordinatorLayout coordinatorLayout, ViewGroup viewGroup, View view) {
        this.d.p(this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: I */
    public boolean k(CoordinatorLayout coordinatorLayout, ViewGroup viewGroup, MotionEvent motionEvent) {
        boolean k = super.k(coordinatorLayout, viewGroup, motionEvent);
        if (motionEvent.getAction() != 0) {
            return k;
        }
        Context context = coordinatorLayout.getContext();
        if (!(context instanceof Activity)) {
            return k;
        }
        View currentFocus = ((Activity) context).getCurrentFocus();
        if ((currentFocus instanceof EditText) && this.c != null) {
            Rect rect = new Rect();
            this.c.getHitRect(rect);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                xm3.c(currentFocus);
            }
        }
        return k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /* renamed from: J */
    public boolean m(CoordinatorLayout coordinatorLayout, ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        ViewGroup viewGroup2 = this.f;
        if (viewGroup2 == null) {
            return false;
        }
        int paddingLeft = viewGroup2.getPaddingLeft();
        int paddingRight = this.f.getPaddingRight();
        this.f.setPadding(paddingLeft, this.f.getPaddingTop(), paddingRight, viewGroup.getMeasuredHeight());
        return false;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.d, com.google.android.material.appbar.AppBarLayout.c
    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        if (!F(i)) {
            return;
        }
        this.b = appBarLayout.getMeasuredHeight();
        this.a = i;
        int bottom = appBarLayout.getBottom();
        int measuredHeight = this.e.getMeasuredHeight();
        int measuredHeight2 = this.c.getMeasuredHeight();
        int i2 = measuredHeight - bottom;
        if (i2 >= measuredHeight2) {
            if (this.c.getTranslationY() != 0.0f) {
                this.c.setTranslationY(0.0f);
                return;
            }
            return;
        }
        this.c.setTranslationY(measuredHeight2 - i2);
    }

    public InputViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = Integer.MIN_VALUE;
        this.b = 0;
    }
}
