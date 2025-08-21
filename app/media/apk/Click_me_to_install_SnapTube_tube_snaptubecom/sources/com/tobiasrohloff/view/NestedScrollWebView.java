package com.tobiasrohloff.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import com.snaptube.premium.web.NoCrashWebView;
import o.v25;
import o.w25;
/* loaded from: classes4.dex */
public class NestedScrollWebView extends NoCrashWebView implements v25 {
    public static final String f = "NestedScrollWebView";
    public int a;
    public final int[] b;
    public final int[] c;
    public int d;
    public w25 e;

    public NestedScrollWebView(Context context) {
        super(context);
        this.b = new int[2];
        this.c = new int[2];
        d();
    }

    private void d() {
        this.e = new w25(this);
        setNestedScrollingEnabled(true);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return this.e.a(f2, f3, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return this.e.b(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.e.c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.e.f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.e.k();
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.e.m();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 0) {
            this.d = 0;
        }
        int y = (int) motionEvent.getY();
        motionEvent.offsetLocation(0.0f, this.d);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3 && actionMasked != 5) {
                        return false;
                    }
                } else {
                    int i = this.a - y;
                    if (dispatchNestedPreScroll(0, i, this.c, this.b)) {
                        i -= this.c[1];
                        obtain.offsetLocation(0.0f, this.b[1]);
                        this.d += this.b[1];
                    }
                    this.a = y - this.b[1];
                    int scrollY = getScrollY();
                    int max = Math.max(0, scrollY + i) - scrollY;
                    if (dispatchNestedScroll(0, max, 0, i - max, this.b)) {
                        int i2 = this.a;
                        int i3 = this.b[1];
                        this.a = i2 - i3;
                        obtain.offsetLocation(0.0f, i3);
                        this.d += this.b[1];
                    }
                    boolean onTouchEvent = super.onTouchEvent(obtain);
                    obtain.recycle();
                    return onTouchEvent;
                }
            }
            stopNestedScroll();
            return super.onTouchEvent(motionEvent);
        }
        this.a = y;
        startNestedScroll(2);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.e.n(z);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.e.p(i);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.e.r();
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new int[2];
        this.c = new int[2];
        d();
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new int[2];
        this.c = new int[2];
        d();
    }
}
