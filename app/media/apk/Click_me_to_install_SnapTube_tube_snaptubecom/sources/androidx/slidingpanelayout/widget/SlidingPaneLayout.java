package androidx.slidingpanelayout.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import androidx.slidingpanelayout.widget.FoldingFeatureObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import o.e3;
import o.fn5;
import o.j58;
import o.os8;
import o.q29;
import o.qn3;
import o.wo2;
/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {
    public static boolean y;
    public int a;
    public int b;
    public Drawable c;
    public Drawable d;
    public boolean e;
    public View f;
    public float g;
    public float h;
    public int i;
    public boolean j;
    public int k;
    public float l;
    public float m;
    public final List n;

    /* renamed from: o  reason: collision with root package name */
    public e f63o;
    public final os8 p;
    public boolean q;
    public boolean r;
    public final Rect s;
    public final ArrayList t;
    public int u;
    public wo2 v;
    public FoldingFeatureObserver.a w;
    public FoldingFeatureObserver x;

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public boolean c;
        public int d;

        /* loaded from: classes.dex */
        public class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c ? 1 : 0);
            parcel.writeInt(this.d);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readInt() != 0;
            this.d = parcel.readInt();
        }
    }

    /* loaded from: classes.dex */
    public static class TouchBlocker extends FrameLayout {
        public TouchBlocker(View view) {
            super(view.getContext());
            addView(view);
        }

        @Override // android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class a implements FoldingFeatureObserver.a {
        public a() {
        }

        @Override // androidx.slidingpanelayout.widget.FoldingFeatureObserver.a
        public void a(wo2 wo2Var) {
            SlidingPaneLayout.this.v = wo2Var;
            androidx.transition.a aVar = new androidx.transition.a();
            aVar.U(300L);
            aVar.W(fn5.a(0.2f, 0.0f, 0.0f, 1.0f));
            androidx.transition.e.a(SlidingPaneLayout.this, aVar);
            SlidingPaneLayout.this.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    public class b extends androidx.core.view.a {
        public final Rect d = new Rect();

        public b() {
        }

        private void n(e3 e3Var, e3 e3Var2) {
            Rect rect = this.d;
            e3Var2.n(rect);
            e3Var.a0(rect);
            e3Var.I0(e3Var2.P());
            e3Var.t0(e3Var2.w());
            e3Var.e0(e3Var2.p());
            e3Var.i0(e3Var2.s());
            e3Var.k0(e3Var2.H());
            e3Var.f0(e3Var2.G());
            e3Var.m0(e3Var2.I());
            e3Var.n0(e3Var2.J());
            e3Var.X(e3Var2.D());
            e3Var.B0(e3Var2.N());
            e3Var.q0(e3Var2.K());
            e3Var.a(e3Var2.k());
            e3Var.s0(e3Var2.u());
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        }

        @Override // androidx.core.view.a
        public void g(View view, e3 e3Var) {
            e3 S = e3.S(e3Var);
            super.g(view, S);
            n(e3Var, S);
            S.U();
            e3Var.e0("androidx.slidingpanelayout.widget.SlidingPaneLayout");
            e3Var.D0(view);
            ViewParent parentForAccessibility = ViewCompat.getParentForAccessibility(view);
            if (parentForAccessibility instanceof View) {
                e3Var.v0((View) parentForAccessibility);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!o(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.setImportantForAccessibility(childAt, 1);
                    e3Var.c(childAt);
                }
            }
        }

        @Override // androidx.core.view.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!o(view)) {
                return super.i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        public boolean o(View view) {
            return SlidingPaneLayout.this.j(view);
        }
    }

    /* loaded from: classes.dex */
    public class c extends os8.c {
        public c() {
        }

        @Override // o.os8.c
        public int a(View view, int i, int i2) {
            d dVar = (d) SlidingPaneLayout.this.f.getLayoutParams();
            if (SlidingPaneLayout.this.k()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin) + SlidingPaneLayout.this.f.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.i);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.i + paddingLeft);
        }

        @Override // o.os8.c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // o.os8.c
        public int d(View view) {
            return SlidingPaneLayout.this.i;
        }

        @Override // o.os8.c
        public void f(int i, int i2) {
            if (!n()) {
                return;
            }
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.p.c(slidingPaneLayout.f, i2);
        }

        @Override // o.os8.c
        public void h(int i, int i2) {
            if (!n()) {
                return;
            }
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.p.c(slidingPaneLayout.f, i2);
        }

        @Override // o.os8.c
        public void i(View view, int i) {
            SlidingPaneLayout.this.t();
        }

        @Override // o.os8.c
        public void j(int i) {
            if (SlidingPaneLayout.this.p.B() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.g == 1.0f) {
                    slidingPaneLayout.w(slidingPaneLayout.f);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.d(slidingPaneLayout2.f);
                    SlidingPaneLayout.this.q = false;
                    return;
                }
                slidingPaneLayout.e(slidingPaneLayout.f);
                SlidingPaneLayout.this.q = true;
            }
        }

        @Override // o.os8.c
        public void k(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.o(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // o.os8.c
        public void l(View view, float f, float f2) {
            int paddingLeft;
            d dVar = (d) view.getLayoutParams();
            if (SlidingPaneLayout.this.k()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.g > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.i;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) dVar).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i > 0 || (i == 0 && SlidingPaneLayout.this.g > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.i;
                }
            }
            SlidingPaneLayout.this.p.R(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // o.os8.c
        public boolean m(View view, int i) {
            if (!n()) {
                return false;
            }
            return ((d) view.getLayoutParams()).b;
        }

        public final boolean n() {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.j || slidingPaneLayout.getLockMode() == 3) {
                return false;
            }
            if (SlidingPaneLayout.this.l() && SlidingPaneLayout.this.getLockMode() == 1) {
                return false;
            }
            if (!SlidingPaneLayout.this.l() && SlidingPaneLayout.this.getLockMode() == 2) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(View view);

        void b(View view);

        void c(View view, float f);
    }

    static {
        boolean z;
        if (Build.VERSION.SDK_INT >= 29) {
            z = true;
        } else {
            z = false;
        }
        y = z;
    }

    public SlidingPaneLayout(@NonNull Context context) {
        this(context, null);
    }

    public static Activity g(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private qn3 getSystemGestureInsets() {
        WindowInsetsCompat rootWindowInsets;
        if (y && (rootWindowInsets = ViewCompat.getRootWindowInsets(this)) != null) {
            return rootWindowInsets.i();
        }
        return null;
    }

    public static Rect h(wo2 wo2Var, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        Rect rect = new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getWidth());
        Rect rect2 = new Rect(wo2Var.a());
        boolean intersect = rect2.intersect(rect);
        if ((rect2.width() == 0 && rect2.height() == 0) || !intersect) {
            return null;
        }
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    public static int i(View view) {
        if (view instanceof TouchBlocker) {
            return ViewCompat.getMinimumWidth(((TouchBlocker) view).getChildAt(0));
        }
        return ViewCompat.getMinimumWidth(view);
    }

    public static int n(View view, int i, int i2) {
        d dVar = (d) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) dVar).width == 0 && dVar.a > 0.0f) {
            return ViewGroup.getChildMeasureSpec(i, i2, ((ViewGroup.MarginLayoutParams) dVar).height);
        }
        return View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824);
    }

    private void setFoldingFeatureObserver(FoldingFeatureObserver foldingFeatureObserver) {
        this.x = foldingFeatureObserver;
        foldingFeatureObserver.f(this.w);
    }

    public static boolean x(View view) {
        if (view.isOpaque()) {
            return true;
        }
        return false;
    }

    public void a(e eVar) {
        this.n.add(eVar);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new TouchBlocker(view), i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    public boolean b() {
        return c(0);
    }

    public final boolean c(int i) {
        if (!this.e) {
            this.q = false;
        }
        if (!this.r && !u(1.0f, i)) {
            return false;
        }
        this.q = false;
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof d) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.p.n(true)) {
            if (!this.e) {
                this.p.a();
            } else {
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }
    }

    public void d(View view) {
        for (e eVar : this.n) {
            eVar.b(view);
        }
        sendAccessibilityEvent(32);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        View view;
        int i;
        int i2;
        super.draw(canvas);
        if (k()) {
            drawable = this.d;
        } else {
            drawable = this.c;
        }
        if (getChildCount() > 1) {
            view = getChildAt(1);
        } else {
            view = null;
        }
        if (view != null && drawable != null) {
            int top = view.getTop();
            int bottom = view.getBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (k()) {
                i2 = view.getRight();
                i = intrinsicWidth + i2;
            } else {
                int left = view.getLeft();
                int i3 = left - intrinsicWidth;
                i = left;
                i2 = i3;
            }
            drawable.setBounds(i2, top, i, bottom);
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (k() ^ l()) {
            this.p.P(1);
            qn3 systemGestureInsets = getSystemGestureInsets();
            if (systemGestureInsets != null) {
                os8 os8Var = this.p;
                os8Var.O(Math.max(os8Var.x(), systemGestureInsets.a));
            }
        } else {
            this.p.P(2);
            qn3 systemGestureInsets2 = getSystemGestureInsets();
            if (systemGestureInsets2 != null) {
                os8 os8Var2 = this.p;
                os8Var2.O(Math.max(os8Var2.x(), systemGestureInsets2.c));
            }
        }
        d dVar = (d) view.getLayoutParams();
        int save = canvas.save();
        if (this.e && !dVar.b && this.f != null) {
            canvas.getClipBounds(this.s);
            if (k()) {
                Rect rect = this.s;
                rect.left = Math.max(rect.left, this.f.getRight());
            } else {
                Rect rect2 = this.s;
                rect2.right = Math.min(rect2.right, this.f.getLeft());
            }
            canvas.clipRect(this.s);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public void e(View view) {
        for (e eVar : this.n) {
            eVar.a(view);
        }
        sendAccessibilityEvent(32);
    }

    public void f(View view) {
        for (e eVar : this.n) {
            eVar.c(view, this.g);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new d();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new d((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new d(layoutParams);
    }

    @ColorInt
    @Deprecated
    public int getCoveredFadeColor() {
        return this.b;
    }

    public final int getLockMode() {
        return this.u;
    }

    @Px
    public int getParallaxDistance() {
        return this.k;
    }

    @ColorInt
    @Deprecated
    public int getSliderFadeColor() {
        return this.a;
    }

    public boolean j(View view) {
        if (view == null) {
            return false;
        }
        d dVar = (d) view.getLayoutParams();
        if (!this.e || !dVar.c || this.g <= 0.0f) {
            return false;
        }
        return true;
    }

    public boolean k() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.e && this.g != 0.0f) {
            return false;
        }
        return true;
    }

    public boolean m() {
        return this.e;
    }

    public void o(int i) {
        int paddingLeft;
        int i2;
        if (this.f == null) {
            this.g = 0.0f;
            return;
        }
        boolean k = k();
        d dVar = (d) this.f.getLayoutParams();
        int width = this.f.getWidth();
        if (k) {
            i = (getWidth() - i) - width;
        }
        if (k) {
            paddingLeft = getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        if (k) {
            i2 = ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
        } else {
            i2 = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
        }
        float f = (i - (paddingLeft + i2)) / this.i;
        this.g = f;
        if (this.k != 0) {
            r(f);
        }
        f(this.f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Activity g;
        super.onAttachedToWindow();
        this.r = true;
        if (this.x != null && (g = g(getContext())) != null) {
            this.x.e(g);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r = true;
        FoldingFeatureObserver foldingFeatureObserver = this.x;
        if (foldingFeatureObserver != null) {
            foldingFeatureObserver.g();
        }
        if (this.t.size() <= 0) {
            this.t.clear();
        } else {
            j58.a(this.t.get(0));
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.e && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.q = this.p.H(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (this.e && (!this.j || actionMasked == 0)) {
            if (actionMasked != 3 && actionMasked != 1) {
                if (actionMasked != 0) {
                    if (actionMasked == 2) {
                        float x = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        float abs = Math.abs(x - this.l);
                        float abs2 = Math.abs(y2 - this.m);
                        if (abs > this.p.A() && abs2 > abs) {
                            this.p.b();
                            this.j = true;
                            return false;
                        }
                    }
                } else {
                    this.j = false;
                    float x2 = motionEvent.getX();
                    float y3 = motionEvent.getY();
                    this.l = x2;
                    this.m = y3;
                    if (this.p.H(this.f, (int) x2, (int) y3) && j(this.f)) {
                        z = true;
                        if (this.p.S(motionEvent) && !z) {
                            return false;
                        }
                    }
                }
                z = false;
                return this.p.S(motionEvent) ? true : true;
            }
            this.p.b();
            return false;
        }
        this.p.b();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int paddingRight;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        float f;
        boolean k = k();
        int i12 = i3 - i;
        if (k) {
            paddingLeft = getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        if (k) {
            paddingRight = getPaddingLeft();
        } else {
            paddingRight = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.r) {
            if (this.e && this.q) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.g = f;
        }
        int i13 = paddingLeft;
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                i5 = i13;
            } else {
                d dVar = (d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (dVar.b) {
                    int i15 = i12 - paddingRight;
                    int min = (Math.min(paddingLeft, i15) - i13) - (((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    this.i = min;
                    if (k) {
                        i11 = ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                    } else {
                        i11 = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
                    }
                    if (i13 + i11 + min + (measuredWidth / 2) > i15) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dVar.c = z2;
                    int i16 = (int) (min * this.g);
                    this.g = i16 / min;
                    i5 = i13 + i11 + i16;
                    i6 = 0;
                } else if (this.e && (i7 = this.k) != 0) {
                    i6 = (int) ((1.0f - this.g) * i7);
                    i5 = paddingLeft;
                } else {
                    i5 = paddingLeft;
                    i6 = 0;
                }
                if (k) {
                    i9 = (i12 - i5) + i6;
                    i8 = i9 - measuredWidth;
                } else {
                    i8 = i5 - i6;
                    i9 = i8 + measuredWidth;
                }
                childAt.layout(i8, paddingTop, i9, childAt.getMeasuredHeight() + paddingTop);
                wo2 wo2Var = this.v;
                if (wo2Var != null && wo2Var.c() == wo2.a.c && this.v.b()) {
                    i10 = this.v.a().width();
                } else {
                    i10 = 0;
                }
                paddingLeft += childAt.getWidth() + Math.abs(i10);
            }
            i14++;
            i13 = i5;
        }
        if (this.r) {
            if (this.e && this.k != 0) {
                r(this.g);
            }
            w(this.f);
        }
        this.r = false;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int paddingTop;
        int i3;
        int i4;
        int measuredWidth;
        int i5;
        int i6;
        int makeMeasureSpec;
        boolean z;
        int i7;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        ?? r8 = 0;
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 1073741824) {
                i3 = 0;
                paddingTop = 0;
            } else {
                i3 = (size2 - getPaddingTop()) - getPaddingBottom();
                paddingTop = i3;
            }
        } else {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            i3 = 0;
        }
        int max = Math.max((size - getPaddingLeft()) - getPaddingRight(), 0);
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.f = null;
        int i8 = max;
        int i9 = 0;
        boolean z2 = false;
        float f = 0.0f;
        while (true) {
            i4 = 8;
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            d dVar = (d) childAt.getLayoutParams();
            int i10 = size;
            if (childAt.getVisibility() == 8) {
                dVar.c = r8;
            } else {
                float f2 = dVar.a;
                if (f2 > 0.0f) {
                    f += f2;
                    if (((ViewGroup.MarginLayoutParams) dVar).width == 0) {
                    }
                }
                int max2 = Math.max(max - (((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin), (int) r8);
                int i11 = ((ViewGroup.MarginLayoutParams) dVar).width;
                if (i11 == -2) {
                    if (mode == 0) {
                        i7 = mode;
                    } else {
                        i7 = Integer.MIN_VALUE;
                    }
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max2, i7);
                } else if (i11 == -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max2, mode);
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                }
                childAt.measure(makeMeasureSpec, ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) dVar).height));
                int measuredWidth2 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i3) {
                    if (mode2 == Integer.MIN_VALUE) {
                        i3 = Math.min(measuredHeight, paddingTop);
                    } else if (mode2 == 0) {
                        i3 = measuredHeight;
                    }
                }
                i8 -= measuredWidth2;
                if (i9 != 0) {
                    if (i8 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dVar.b = z;
                    z2 |= z;
                    if (z) {
                        this.f = childAt;
                    }
                }
            }
            i9++;
            size = i10;
            r8 = 0;
        }
        int i12 = size;
        int i13 = i8;
        if (z2 || f > 0.0f) {
            int i14 = 0;
            while (i14 < childCount) {
                View childAt2 = getChildAt(i14);
                if (childAt2.getVisibility() != i4) {
                    d dVar2 = (d) childAt2.getLayoutParams();
                    if (((ViewGroup.MarginLayoutParams) dVar2).width == 0 && dVar2.a > 0.0f) {
                        measuredWidth = 0;
                    } else {
                        measuredWidth = childAt2.getMeasuredWidth();
                    }
                    if (z2) {
                        i5 = max - (((ViewGroup.MarginLayoutParams) dVar2).leftMargin + ((ViewGroup.MarginLayoutParams) dVar2).rightMargin);
                        i6 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                    } else if (dVar2.a > 0.0f) {
                        i5 = measuredWidth + ((int) ((dVar2.a * Math.max(0, i13)) / f));
                        i6 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
                    } else {
                        i5 = measuredWidth;
                        i6 = 0;
                    }
                    int n = n(childAt2, i2, getPaddingTop() + getPaddingBottom());
                    if (measuredWidth != i5) {
                        childAt2.measure(i6, n);
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        if (measuredHeight2 > i3) {
                            if (mode2 == Integer.MIN_VALUE) {
                                measuredHeight2 = Math.min(measuredHeight2, paddingTop);
                            } else if (mode2 != 0) {
                            }
                            i3 = measuredHeight2;
                        }
                    }
                }
                i14++;
                i4 = 8;
            }
        }
        ArrayList v = v();
        if (v != null && !z2) {
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt3 = getChildAt(i15);
                if (childAt3.getVisibility() != 8) {
                    Rect rect = (Rect) v.get(i15);
                    d dVar3 = (d) childAt3.getLayoutParams();
                    int i16 = ((ViewGroup.MarginLayoutParams) dVar3).leftMargin + ((ViewGroup.MarginLayoutParams) dVar3).rightMargin;
                    int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredHeight(), 1073741824);
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), Integer.MIN_VALUE), makeMeasureSpec2);
                    if ((childAt3.getMeasuredWidthAndState() & 16777216) != 1 && (i(childAt3) == 0 || rect.width() >= i(childAt3))) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), makeMeasureSpec2);
                    } else {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(max - i16, 1073741824), makeMeasureSpec2);
                        if (i15 != 0) {
                            dVar3.b = true;
                            this.f = childAt3;
                            z2 = true;
                        }
                    }
                }
            }
        }
        setMeasuredDimension(i12, i3 + getPaddingTop() + getPaddingBottom());
        this.e = z2;
        if (this.p.B() != 0 && !z2) {
            this.p.a();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        if (savedState.c) {
            p();
        } else {
            b();
        }
        this.q = savedState.c;
        setLockMode(savedState.d);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m()) {
            z = l();
        } else {
            z = this.q;
        }
        savedState.c = z;
        savedState.d = this.u;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.r = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e) {
            return super.onTouchEvent(motionEvent);
        }
        this.p.I(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 && j(this.f)) {
                float x = motionEvent.getX();
                float y2 = motionEvent.getY();
                float f = x - this.l;
                float f2 = y2 - this.m;
                int A = this.p.A();
                if ((f * f) + (f2 * f2) < A * A && this.p.H(this.f, (int) x, (int) y2)) {
                    c(0);
                }
            }
        } else {
            float x2 = motionEvent.getX();
            float y3 = motionEvent.getY();
            this.l = x2;
            this.m = y3;
        }
        return true;
    }

    public boolean p() {
        return q(0);
    }

    public final boolean q(int i) {
        if (!this.e) {
            this.q = true;
        }
        if (!this.r && !u(0.0f, i)) {
            return false;
        }
        this.q = true;
        return true;
    }

    public final void r(float f) {
        boolean k = k();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != this.f) {
                int i2 = this.k;
                this.h = f;
                int i3 = ((int) ((1.0f - this.h) * i2)) - ((int) ((1.0f - f) * i2));
                if (k) {
                    i3 = -i3;
                }
                childAt.offsetLeftAndRight(i3);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view.getParent() instanceof TouchBlocker) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        boolean z;
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.e) {
            if (view == this.f) {
                z = true;
            } else {
                z = false;
            }
            this.q = z;
        }
    }

    public void s(e eVar) {
        this.n.remove(eVar);
    }

    @Deprecated
    public void setCoveredFadeColor(@ColorInt int i) {
        this.b = i;
    }

    public final void setLockMode(int i) {
        this.u = i;
    }

    @Deprecated
    public void setPanelSlideListener(@Nullable e eVar) {
        e eVar2 = this.f63o;
        if (eVar2 != null) {
            s(eVar2);
        }
        if (eVar != null) {
            a(eVar);
        }
        this.f63o = eVar;
    }

    public void setParallaxDistance(@Px int i) {
        this.k = i;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.c = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.d = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i) {
        setShadowDrawableLeft(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(ContextCompat.getDrawable(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(ContextCompat.getDrawable(getContext(), i));
    }

    @Deprecated
    public void setSliderFadeColor(@ColorInt int i) {
        this.a = i;
    }

    public void t() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    public boolean u(float f, int i) {
        int paddingLeft;
        if (!this.e) {
            return false;
        }
        boolean k = k();
        d dVar = (d) this.f.getLayoutParams();
        if (k) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin) + (f * this.i)) + this.f.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + (f * this.i));
        }
        os8 os8Var = this.p;
        View view = this.f;
        if (!os8Var.T(view, paddingLeft, view.getTop())) {
            return false;
        }
        t();
        ViewCompat.postInvalidateOnAnimation(this);
        return true;
    }

    public final ArrayList v() {
        Rect h;
        wo2 wo2Var = this.v;
        if (wo2Var == null || !wo2Var.b() || this.v.a().left == 0 || this.v.a().top != 0 || (h = h(this.v, this)) == null) {
            return null;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), h.left), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        return new ArrayList(Arrays.asList(rect, new Rect(Math.min(width, h.right), getPaddingTop(), width, getHeight() - getPaddingBottom())));
    }

    public void w(View view) {
        int paddingLeft;
        int width;
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        int i5;
        boolean z;
        int i6;
        int i7;
        View view2 = view;
        boolean k = k();
        if (k) {
            paddingLeft = getWidth() - getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        if (k) {
            width = getPaddingLeft();
        } else {
            width = getWidth() - getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 != null && x(view)) {
            i = view.getLeft();
            i2 = view.getRight();
            i3 = view.getTop();
            i4 = view.getBottom();
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        int childCount = getChildCount();
        int i8 = 0;
        while (i8 < childCount && (childAt = getChildAt(i8)) != view2) {
            if (childAt.getVisibility() == 8) {
                z = k;
            } else {
                if (k) {
                    i5 = width;
                } else {
                    i5 = paddingLeft;
                }
                int max = Math.max(i5, childAt.getLeft());
                int max2 = Math.max(paddingTop, childAt.getTop());
                z = k;
                if (k) {
                    i6 = paddingLeft;
                } else {
                    i6 = width;
                }
                int min = Math.min(i6, childAt.getRight());
                int min2 = Math.min(height, childAt.getBottom());
                if (max >= i && max2 >= i3 && min <= i2 && min2 <= i4) {
                    i7 = 4;
                } else {
                    i7 = 0;
                }
                childAt.setVisibility(i7);
            }
            i8++;
            view2 = view;
            k = z;
        }
    }

    /* loaded from: classes.dex */
    public static class d extends ViewGroup.MarginLayoutParams {
        public static final int[] d = {16843137};
        public float a;
        public boolean b;
        public boolean c;

        public d() {
            super(-1, -1);
            this.a = 0.0f;
        }

        public d(int i, int i2) {
            super(i, i2);
            this.a = 0.0f;
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0.0f;
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 0.0f;
        }

        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d);
            this.a = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.g = 1.0f;
        this.n = new CopyOnWriteArrayList();
        this.r = true;
        this.s = new Rect();
        this.t = new ArrayList();
        this.w = new a();
        float f = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        ViewCompat.setAccessibilityDelegate(this, new b());
        ViewCompat.setImportantForAccessibility(this, 1);
        os8 o2 = os8.o(this, 0.5f, new c());
        this.p = o2;
        o2.Q(f * 400.0f);
        setFoldingFeatureObserver(new FoldingFeatureObserver(q29.a(context), ContextCompat.getMainExecutor(context)));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }
}
