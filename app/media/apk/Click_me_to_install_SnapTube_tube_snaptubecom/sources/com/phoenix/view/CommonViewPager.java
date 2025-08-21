package com.phoenix.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.ViewPager;
import com.duolingo.open.rtlviewpager.RtlViewPager;
import com.snaptube.util.ProductionEnv;
import o.d1;
/* loaded from: classes3.dex */
public class CommonViewPager extends RtlViewPager {
    public Context c;
    public boolean d;
    public float e;
    public float f;
    public float g;
    public float h;
    public final float i;
    public int j;

    /* loaded from: classes3.dex */
    public interface a {
    }

    public CommonViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = true;
        this.e = 0.0f;
        this.g = 0.0f;
        this.i = 10.0f;
        this.j = 0;
        d(context);
    }

    private a getInnerViewPager() {
        int currentItem = getCurrentItem();
        if (getAdapter() instanceof d1) {
            ((d1) getAdapter()).d(currentItem);
            return null;
        }
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        c();
        float f = this.g;
        if (f >= 0.0f && f > this.h) {
            getInnerViewPager();
            return false;
        } else if (view != this && (view instanceof ViewPager)) {
            return true;
        } else {
            return super.canScroll(view, z, i, i2, i3);
        }
    }

    public final void d(Context context) {
        this.c = context;
        ViewCompat.setOnApplyWindowInsetsListener(this, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        int childCount = getChildCount();
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
        int systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            WindowInsets dispatchApplyWindowInsets = getChildAt(i).dispatchApplyWindowInsets(windowInsets);
            if (!z && !WindowInsetsCompat.x(dispatchApplyWindowInsets).q()) {
                z = false;
            } else {
                z = true;
            }
            systemWindowInsetTop = Math.min(dispatchApplyWindowInsets.getSystemWindowInsetTop(), systemWindowInsetTop);
            systemWindowInsetBottom = Math.min(dispatchApplyWindowInsets.getSystemWindowInsetBottom(), systemWindowInsetBottom);
            systemWindowInsetLeft = Math.min(dispatchApplyWindowInsets.getSystemWindowInsetLeft(), systemWindowInsetLeft);
            systemWindowInsetRight = Math.min(dispatchApplyWindowInsets.getSystemWindowInsetRight(), systemWindowInsetRight);
        }
        try {
            WindowInsets replaceSystemWindowInsets = windowInsets.replaceSystemWindowInsets(systemWindowInsetLeft, systemWindowInsetTop, systemWindowInsetRight, systemWindowInsetBottom);
            if (z) {
                return replaceSystemWindowInsets.consumeSystemWindowInsets();
            }
            return windowInsets;
        } catch (Exception unused) {
            return windowInsets;
        }
    }

    public boolean e() {
        return this.d;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(!this.d);
        if (!this.d) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.g += Math.abs(x - this.e);
                    this.h += Math.abs(y - this.f);
                    scrollTo(this.j, getScrollY());
                    this.e = x;
                    this.f = y;
                    c();
                    float f = this.g;
                    if (f >= 10.0f && f > this.h) {
                        getInnerViewPager();
                    }
                }
            } else {
                requestDisallowInterceptTouchEvent(false);
            }
        } else {
            this.e = motionEvent.getX();
            this.f = motionEvent.getY();
            this.h = 0.0f;
            this.g = 0.0f;
            this.j = getScrollX();
        }
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            if (!ProductionEnv.isLoggable()) {
                return false;
            }
            throw e;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d) {
            return false;
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            if (!ProductionEnv.isLoggable()) {
                return false;
            }
            throw e;
        }
    }

    public void setScrollEnabled(boolean z) {
        this.d = z;
    }

    public CommonViewPager(Context context) {
        super(context);
        this.d = true;
        this.e = 0.0f;
        this.g = 0.0f;
        this.i = 10.0f;
        this.j = 0;
        d(context);
    }
}
