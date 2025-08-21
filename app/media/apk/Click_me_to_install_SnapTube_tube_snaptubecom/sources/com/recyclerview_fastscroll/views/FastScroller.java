package com.recyclerview_fastscroll.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.Keep;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.wandoujia.base.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.b34;
import o.hj8;
import o.if5;
import o.sd2;
/* loaded from: classes3.dex */
public class FastScroller {
    public int A;
    public FastScrollRecyclerView a;
    public FastScrollPopup b;
    public int c;
    public int d;
    public Paint e;
    public Paint f;
    public int g;
    public int k;
    public int l;

    /* renamed from: o  reason: collision with root package name */
    public boolean f359o;
    public boolean p;
    public boolean q;
    public Animator r;
    public boolean s;
    public int t;
    public boolean u;
    public final Runnable v;
    public int w;
    public int x;
    public boolean y;
    public int z;
    public Rect h = new Rect();
    public Rect i = new Rect();
    public Rect j = new Rect();
    public Point m = new Point(-1, -1);
    public Point n = new Point(0, 0);
    public RectF B = new RectF();

    /* loaded from: classes3.dex */
    public @interface PopupPosition {
        public static final int ADJACENT = 0;
        public static final int CENTER = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes3.dex */
    public @interface PopupTextVerticalAlignmentMode {
        public static final int FONT_METRICS = 1;
        public static final int TEXT_BOUNDS = 0;
    }

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            if (!FastScroller.this.f359o) {
                if (FastScroller.this.r != null) {
                    FastScroller.this.r.cancel();
                }
                FastScroller fastScroller = FastScroller.this;
                if (hj8.a(fastScroller.a.getResources())) {
                    i = -1;
                } else {
                    i = 1;
                }
                fastScroller.r = ObjectAnimator.ofInt(fastScroller, "offsetX", i * FastScroller.this.j());
                FastScroller.this.r.setInterpolator(new sd2());
                FastScroller.this.r.setDuration(200L);
                FastScroller.this.r.start();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b extends RecyclerView.q {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (!FastScroller.this.a.isInEditMode()) {
                FastScroller.this.B();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            FastScroller.this.s = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            FastScroller.this.s = false;
        }
    }

    public FastScroller(Context context, FastScrollRecyclerView fastScrollRecyclerView, AttributeSet attributeSet) {
        int i;
        this.t = 1500;
        this.u = true;
        this.x = 2030043136;
        Resources resources = context.getResources();
        this.a = fastScrollRecyclerView;
        this.b = new FastScrollPopup(resources, fastScrollRecyclerView);
        this.c = hj8.b(resources, 52.0f);
        this.d = hj8.b(resources, 4.0f);
        this.g = hj8.b(resources, 6.0f);
        this.k = hj8.b(resources, -24.0f);
        this.e = new Paint(1);
        this.f = new Paint(1);
        this.z = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.FastScrollRecyclerView, 0, 0);
        try {
            this.u = obtainStyledAttributes.getBoolean(R$styleable.FastScrollRecyclerView_fastScrollAutoHide, true);
            this.t = obtainStyledAttributes.getInteger(R$styleable.FastScrollRecyclerView_fastScrollAutoHideDelay, 1500);
            this.y = obtainStyledAttributes.getBoolean(R$styleable.FastScrollRecyclerView_fastScrollEnableThumbInactiveColor, true);
            this.w = obtainStyledAttributes.getColor(R$styleable.FastScrollRecyclerView_fastScrollThumbColor, 2030043136);
            this.x = obtainStyledAttributes.getColor(R$styleable.FastScrollRecyclerView_fastScrollThumbInactiveColor, 2030043136);
            this.p = obtainStyledAttributes.getBoolean(R$styleable.FastScrollRecyclerView_fastScrollDrawBackground, true);
            this.q = obtainStyledAttributes.getBoolean(R$styleable.FastScrollRecyclerView_fastScrollDrawPopup, true);
            int color = obtainStyledAttributes.getColor(R$styleable.FastScrollRecyclerView_fastScrollTrackColor, 671088640);
            int color2 = obtainStyledAttributes.getColor(R$styleable.FastScrollRecyclerView_fastScrollPopupBgColor, ViewCompat.MEASURED_STATE_MASK);
            int color3 = obtainStyledAttributes.getColor(R$styleable.FastScrollRecyclerView_fastScrollPopupTextColor, -1);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FastScrollRecyclerView_fastScrollPopupTextSize, hj8.c(resources, 32.0f));
            int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FastScrollRecyclerView_fastScrollPopupBackgroundSize, hj8.b(resources, 62.0f));
            int integer = obtainStyledAttributes.getInteger(R$styleable.FastScrollRecyclerView_fastScrollPopupTextVerticalAlignmentMode, 0);
            int integer2 = obtainStyledAttributes.getInteger(R$styleable.FastScrollRecyclerView_fastScrollPopupPosition, 0);
            this.f.setColor(color);
            Paint paint = this.e;
            if (this.y) {
                i = this.x;
            } else {
                i = this.w;
            }
            paint.setColor(i);
            this.b.f(color2);
            this.b.j(color3);
            this.b.k(dimensionPixelSize);
            this.b.e(dimensionPixelSize2);
            this.b.h(integer);
            this.b.g(integer2);
            obtainStyledAttributes.recycle();
            this.v = new a();
            this.a.addOnScrollListener(new b());
            if (this.u) {
                n();
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void A(int i) {
        this.f.setColor(i);
        this.a.invalidate(this.i);
    }

    public void B() {
        if (!this.s) {
            Animator animator = this.r;
            if (animator != null) {
                animator.cancel();
            }
            ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "offsetX", 0);
            this.r = ofInt;
            ofInt.setInterpolator(new b34());
            this.r.setDuration(150L);
            this.r.addListener(new c());
            this.s = true;
            this.r.start();
        }
        if (this.u) {
            n();
        } else {
            f();
        }
    }

    public void f() {
        FastScrollRecyclerView fastScrollRecyclerView = this.a;
        if (fastScrollRecyclerView != null) {
            fastScrollRecyclerView.removeCallbacks(this.v);
        }
    }

    public void g(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        Point point = this.m;
        if (point.x >= 0 && point.y >= 0) {
            if (this.p) {
                RectF rectF = this.B;
                Point point2 = this.n;
                int i5 = this.m.x + this.n.x;
                int i6 = this.g;
                rectF.set(i + point2.x + (this.d - this.g), point2.y + this.a.getPaddingTop(), i5 + i6 + (this.d - i6), (this.a.getHeight() + this.n.y) - this.a.getPaddingBottom());
                RectF rectF2 = this.B;
                int i7 = this.g;
                canvas.drawRoundRect(rectF2, i7, i7, this.f);
            }
            RectF rectF3 = this.B;
            Point point3 = this.m;
            int i8 = point3.x;
            Point point4 = this.n;
            int i9 = point4.x;
            int i10 = i8 + i9;
            boolean z = this.p;
            int i11 = 0;
            if (z) {
                i2 = (this.d - this.g) / 2;
            } else {
                i2 = 0;
            }
            float f = i10 + i2;
            float f2 = point3.y + point4.y;
            int i12 = i8 + i9;
            int i13 = this.d;
            int i14 = i12 + i13;
            if (z) {
                i11 = (i13 - this.g) / 2;
            }
            rectF3.set(f, f2, i14 + i11, i3 + i4 + this.c);
            canvas.drawRect(this.B, this.e);
            if (this.q) {
                this.b.c(canvas);
            }
        }
    }

    @Keep
    public int getOffsetX() {
        return this.n.x;
    }

    public void h(boolean z) {
        int i;
        this.y = z;
        Paint paint = this.e;
        if (z) {
            i = this.x;
        } else {
            i = this.w;
        }
        paint.setColor(i);
    }

    public int i() {
        return this.c;
    }

    public int j() {
        return Math.max(this.g, this.d);
    }

    public void k(MotionEvent motionEvent, int i, int i2, int i3, if5 if5Var) {
        int height;
        String m;
        int action = motionEvent.getAction();
        int y = (int) motionEvent.getY();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return;
                    }
                } else {
                    if (!this.f359o && m(i, i2) && Math.abs(y - i2) > this.z) {
                        this.a.getParent().requestDisallowInterceptTouchEvent(true);
                        w();
                        this.f359o = true;
                        this.l += i3 - i2;
                        this.b.a(true);
                        if (if5Var != null) {
                            if5Var.b();
                        }
                        if (this.y) {
                            this.e.setColor(this.w);
                        }
                    }
                    if (this.f359o) {
                        int i4 = this.A;
                        if (i4 == 0 || Math.abs(i4 - y) >= this.z) {
                            this.A = y;
                            boolean k = this.a.k();
                            float max = Math.max(0, Math.min(height, y - this.l)) / (this.a.getHeight() - this.c);
                            if (k) {
                                max = 1.0f - max;
                            }
                            this.b.i(this.a.m(max));
                            this.b.a(!m.isEmpty());
                            FastScrollRecyclerView fastScrollRecyclerView = this.a;
                            fastScrollRecyclerView.invalidate(this.b.m(fastScrollRecyclerView, this.m.y));
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            this.l = 0;
            this.A = 0;
            if (this.f359o) {
                this.f359o = false;
                this.b.a(false);
                if (if5Var != null) {
                    if5Var.a();
                }
            }
            if (this.y) {
                this.e.setColor(this.x);
            }
        } else if (m(i, i2)) {
            this.l = i2 - this.m.y;
        }
    }

    public boolean l() {
        return this.f359o;
    }

    public final boolean m(int i, int i2) {
        Rect rect = this.h;
        Point point = this.m;
        int i3 = point.x;
        int i4 = point.y;
        rect.set(i3, i4, this.g + i3, this.c + i4);
        Rect rect2 = this.h;
        int i5 = this.k;
        rect2.inset(i5, i5);
        return this.h.contains(i, i2);
    }

    public void n() {
        if (this.a != null) {
            f();
            this.a.postDelayed(this.v, this.t);
        }
    }

    public void o(int i) {
        this.t = i;
        if (this.u) {
            n();
        }
    }

    public void p(boolean z) {
        this.u = z;
        if (z) {
            n();
        } else {
            f();
        }
    }

    public void q(int i, int i2) {
        Point point = this.n;
        int i3 = point.x;
        if (i3 == i && point.y == i2) {
            return;
        }
        Rect rect = this.i;
        int i4 = this.m.x;
        rect.set(i4 + i3, point.y, i4 + i3 + this.g, this.a.getHeight() + this.n.y);
        this.n.set(i, i2);
        Rect rect2 = this.j;
        int i5 = this.m.x;
        Point point2 = this.n;
        int i6 = point2.x;
        rect2.set(i5 + i6, point2.y, i5 + i6 + this.g, this.a.getHeight() + this.n.y);
        this.i.union(this.j);
        this.a.invalidate(this.i);
    }

    public void r(int i) {
        this.b.f(i);
    }

    public void s(int i) {
        this.b.g(i);
    }

    @Keep
    public void setOffsetX(int i) {
        q(i, this.n.y);
    }

    public void t(int i) {
        this.b.j(i);
    }

    public void u(int i) {
        this.b.k(i);
    }

    public void v(Typeface typeface) {
        this.b.l(typeface);
    }

    public final void w() {
        ViewParent parent = this.a.getParent();
        View view = this.a;
        while (parent != null && !(parent instanceof SwipeRefreshLayout)) {
            view = parent;
            parent = parent.getParent();
        }
        if (parent != null && (view instanceof View)) {
            ViewCompat.setNestedScrollingEnabled(view, true);
        }
    }

    public void x(int i) {
        this.w = i;
        this.e.setColor(i);
        this.a.invalidate(this.i);
    }

    public void y(int i) {
        this.x = i;
        h(true);
    }

    public void z(int i, int i2) {
        Point point = this.m;
        int i3 = point.x;
        if (i3 == i && point.y == i2) {
            return;
        }
        Rect rect = this.i;
        Point point2 = this.n;
        int i4 = point2.x;
        rect.set(i3 + i4, point2.y, i3 + i4 + this.g, this.a.getHeight() + this.n.y);
        this.m.set(i, i2);
        Rect rect2 = this.j;
        int i5 = this.m.x;
        Point point3 = this.n;
        int i6 = point3.x;
        rect2.set(i5 + i6, point3.y, i5 + i6 + this.g, this.a.getHeight() + this.n.y);
        this.i.union(this.j);
        this.a.invalidate(this.i);
    }
}
