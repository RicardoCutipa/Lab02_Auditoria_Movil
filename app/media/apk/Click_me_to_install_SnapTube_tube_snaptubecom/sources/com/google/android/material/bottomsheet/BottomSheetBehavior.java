package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import o.cv8;
import o.dj4;
import o.e3;
import o.h3;
import o.os8;
import o.xi4;
/* loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c {
    public static final int Y = R$style.Widget_Design_BottomSheet_Modal;
    public float A;
    public int B;
    public float C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public os8 H;
    public boolean I;
    public int J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public WeakReference O;
    public WeakReference P;
    public final ArrayList Q;
    public VelocityTracker R;
    public int S;
    public int T;
    public boolean U;
    public Map V;
    public int W;
    public final os8.c X;
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public MaterialShapeDrawable j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f238o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public com.google.android.material.shape.a t;
    public boolean u;
    public h v;
    public ValueAnimator w;
    public int x;
    public int y;
    public int z;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface SaveFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface State {
    }

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewGroup.LayoutParams b;

        public a(View view, ViewGroup.LayoutParams layoutParams) {
            this.a = view;
            this.b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setLayoutParams(this.b);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ int b;

        public b(View view, int i) {
            this.a = view;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.D0(this.a, this.b);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.j != null) {
                BottomSheetBehavior.this.j.b0(floatValue);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements cv8.e {
        public final /* synthetic */ boolean a;

        public d(boolean z) {
            this.a = z;
        }

        @Override // o.cv8.e
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, cv8.f fVar) {
            int i;
            int i2;
            BottomSheetBehavior.this.s = windowInsetsCompat.m();
            boolean h = cv8.h(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.n) {
                BottomSheetBehavior.this.r = windowInsetsCompat.j();
                paddingBottom = fVar.d + BottomSheetBehavior.this.r;
            }
            if (BottomSheetBehavior.this.f238o) {
                if (h) {
                    i2 = fVar.c;
                } else {
                    i2 = fVar.a;
                }
                paddingLeft = i2 + windowInsetsCompat.k();
            }
            if (BottomSheetBehavior.this.p) {
                if (h) {
                    i = fVar.a;
                } else {
                    i = fVar.c;
                }
                paddingRight = i + windowInsetsCompat.l();
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.a) {
                BottomSheetBehavior.this.l = windowInsetsCompat.g().d;
            }
            if (BottomSheetBehavior.this.n || this.a) {
                BottomSheetBehavior.this.K0(false);
            }
            return windowInsetsCompat;
        }
    }

    /* loaded from: classes2.dex */
    public class e extends os8.c {
        public e() {
        }

        @Override // o.os8.c
        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // o.os8.c
        public int b(View view, int i, int i2) {
            int i3;
            int d0 = BottomSheetBehavior.this.d0();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (bottomSheetBehavior.D) {
                i3 = bottomSheetBehavior.N;
            } else {
                i3 = bottomSheetBehavior.B;
            }
            return dj4.b(i, d0, i3);
        }

        @Override // o.os8.c
        public int e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (bottomSheetBehavior.D) {
                return bottomSheetBehavior.N;
            }
            return bottomSheetBehavior.B;
        }

        @Override // o.os8.c
        public void j(int i) {
            if (i == 1 && BottomSheetBehavior.this.F) {
                BottomSheetBehavior.this.B0(1);
            }
        }

        @Override // o.os8.c
        public void k(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.a0(i2);
        }

        @Override // o.os8.c
        public void l(View view, float f, float f2) {
            int i;
            int i2 = 6;
            if (f2 < 0.0f) {
                if (BottomSheetBehavior.this.b) {
                    i = BottomSheetBehavior.this.y;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    int i3 = bottomSheetBehavior.z;
                    if (top > i3) {
                        i = i3;
                    } else {
                        i = bottomSheetBehavior.d0();
                    }
                }
                i2 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (bottomSheetBehavior2.D && bottomSheetBehavior2.F0(view, f2)) {
                    if ((Math.abs(f) < Math.abs(f2) && f2 > 500.0f) || n(view)) {
                        i = BottomSheetBehavior.this.N;
                        i2 = 5;
                    } else {
                        if (BottomSheetBehavior.this.b) {
                            i = BottomSheetBehavior.this.y;
                        } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.d0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.z)) {
                            i = BottomSheetBehavior.this.d0();
                        } else {
                            i = BottomSheetBehavior.this.z;
                        }
                        i2 = 3;
                    }
                } else if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                    if (BottomSheetBehavior.this.b) {
                        i = BottomSheetBehavior.this.B;
                    } else {
                        int top2 = view.getTop();
                        if (Math.abs(top2 - BottomSheetBehavior.this.z) < Math.abs(top2 - BottomSheetBehavior.this.B)) {
                            i = BottomSheetBehavior.this.z;
                        } else {
                            i = BottomSheetBehavior.this.B;
                        }
                    }
                    i2 = 4;
                } else {
                    int top3 = view.getTop();
                    if (BottomSheetBehavior.this.b) {
                        if (Math.abs(top3 - BottomSheetBehavior.this.y) < Math.abs(top3 - BottomSheetBehavior.this.B)) {
                            i = BottomSheetBehavior.this.y;
                            i2 = 3;
                        } else {
                            i = BottomSheetBehavior.this.B;
                            i2 = 4;
                        }
                    } else {
                        BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                        int i4 = bottomSheetBehavior3.z;
                        if (top3 < i4) {
                            if (top3 < Math.abs(top3 - bottomSheetBehavior3.B)) {
                                i = BottomSheetBehavior.this.d0();
                                i2 = 3;
                            } else {
                                i = BottomSheetBehavior.this.z;
                            }
                        } else if (Math.abs(top3 - i4) < Math.abs(top3 - BottomSheetBehavior.this.B)) {
                            i = BottomSheetBehavior.this.z;
                        } else {
                            i = BottomSheetBehavior.this.B;
                            i2 = 4;
                        }
                    }
                }
            }
            BottomSheetBehavior.this.G0(view, i2, i, true);
        }

        @Override // o.os8.c
        public boolean m(View view, int i) {
            View view2;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.G;
            if (i2 == 1 || bottomSheetBehavior.U) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.S == i) {
                WeakReference weakReference = bottomSheetBehavior.P;
                if (weakReference != null) {
                    view2 = (View) weakReference.get();
                } else {
                    view2 = null;
                }
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference weakReference2 = BottomSheetBehavior.this.O;
            if (weakReference2 == null || weakReference2.get() != view) {
                return false;
            }
            return true;
        }

        public final boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (top > (bottomSheetBehavior.N + bottomSheetBehavior.d0()) / 2) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public class f implements h3 {
        public final /* synthetic */ int a;

        public f(int i) {
            this.a = i;
        }

        @Override // o.h3
        public boolean a(View view, h3.a aVar) {
            BottomSheetBehavior.this.A0(this.a);
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class g {
        public abstract void a(View view, float f);

        public abstract void b(View view, int i);
    }

    /* loaded from: classes2.dex */
    public class h implements Runnable {
        public final View a;
        public boolean b;
        public int c;

        public h(View view, int i) {
            this.a = view;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            os8 os8Var = BottomSheetBehavior.this.H;
            if (os8Var != null && os8Var.n(true)) {
                ViewCompat.postOnAnimation(this.a, this);
            } else {
                BottomSheetBehavior.this.B0(this.c);
            }
            this.b = false;
        }
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.c = false;
        this.k = -1;
        this.v = null;
        this.A = 0.5f;
        this.C = -1.0f;
        this.F = true;
        this.G = 4;
        this.Q = new ArrayList();
        this.W = -1;
        this.X = new e();
    }

    public static BottomSheetBehavior c0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.e) {
            CoordinatorLayout.c f2 = ((CoordinatorLayout.e) layoutParams).f();
            if (f2 instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) f2;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    private void m0() {
        this.S = -1;
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.R = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        this.J = 0;
        this.K = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    public void A0(int i) {
        if (i == this.G) {
            return;
        }
        if (this.O == null) {
            if (i == 4 || i == 3 || i == 6 || (this.D && i == 5)) {
                this.G = i;
                return;
            }
            return;
        }
        E0(i);
    }

    public void B0(int i) {
        View view;
        if (this.G == i) {
            return;
        }
        this.G = i;
        WeakReference weakReference = this.O;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            J0(true);
        } else if (i == 6 || i == 5 || i == 4) {
            J0(false);
        }
        I0(i);
        for (int i2 = 0; i2 < this.Q.size(); i2++) {
            ((g) this.Q.get(i2)).b(view, i);
        }
        H0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        int i2;
        int i3 = 3;
        if (view.getTop() == d0()) {
            B0(3);
            return;
        }
        WeakReference weakReference = this.P;
        if (weakReference != null && view2 == weakReference.get() && this.K) {
            if (this.J > 0) {
                if (this.b) {
                    i2 = this.y;
                } else {
                    int top = view.getTop();
                    int i4 = this.z;
                    if (top > i4) {
                        i2 = i4;
                        i3 = 6;
                    } else {
                        i2 = d0();
                    }
                }
            } else if (this.D && F0(view, h0())) {
                i2 = this.N;
                i3 = 5;
            } else if (this.J == 0) {
                int top2 = view.getTop();
                if (this.b) {
                    if (Math.abs(top2 - this.y) < Math.abs(top2 - this.B)) {
                        i2 = this.y;
                    } else {
                        i2 = this.B;
                        i3 = 4;
                    }
                } else {
                    int i5 = this.z;
                    if (top2 < i5) {
                        if (top2 < Math.abs(top2 - this.B)) {
                            i2 = d0();
                        } else {
                            i2 = this.z;
                        }
                    } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.B)) {
                        i2 = this.z;
                    } else {
                        i2 = this.B;
                        i3 = 4;
                    }
                    i3 = 6;
                }
            } else {
                if (this.b) {
                    i2 = this.B;
                } else {
                    int top3 = view.getTop();
                    if (Math.abs(top3 - this.z) < Math.abs(top3 - this.B)) {
                        i2 = this.z;
                        i3 = 6;
                    } else {
                        i2 = this.B;
                    }
                }
                i3 = 4;
            }
            G0(view, i3, i2, false);
            this.K = false;
        }
    }

    public final void C0(View view) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 29 && !i0() && !this.f) {
            z = true;
        } else {
            z = false;
        }
        if (!this.n && !this.f238o && !this.p && !z) {
            return;
        }
        cv8.b(view, new d(z));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.G == 1 && actionMasked == 0) {
            return true;
        }
        os8 os8Var = this.H;
        if (os8Var != null) {
            os8Var.I(motionEvent);
        }
        if (actionMasked == 0) {
            m0();
        }
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        this.R.addMovement(motionEvent);
        if (this.H != null && actionMasked == 2 && !this.I && Math.abs(this.T - motionEvent.getY()) > this.H.A()) {
            this.H.c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.I;
    }

    public void D0(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.B;
        } else if (i == 6) {
            i2 = this.z;
            if (this.b && i2 <= (i3 = this.y)) {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = d0();
        } else if (this.D && i == 5) {
            i2 = this.N;
        } else {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        }
        G0(view, i, i2, false);
    }

    public final void E0(int i) {
        View view = (View) this.O.get();
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
            view.post(new b(view, i));
        } else {
            D0(view, i);
        }
    }

    public boolean F0(View view, float f2) {
        if (this.E) {
            return true;
        }
        if (view.getTop() < this.B) {
            return false;
        }
        if (Math.abs((view.getTop() + (f2 * 0.1f)) - this.B) / V() > 0.5f) {
            return true;
        }
        return false;
    }

    public void G0(View view, int i, int i2, boolean z) {
        os8 os8Var = this.H;
        if (os8Var != null && (!z ? os8Var.T(view, view.getLeft(), i2) : os8Var.R(view.getLeft(), i2))) {
            B0(2);
            I0(i);
            if (this.v == null) {
                this.v = new h(view, i);
            }
            if (!this.v.b) {
                h hVar = this.v;
                hVar.c = i;
                ViewCompat.postOnAnimation(view, hVar);
                this.v.b = true;
                return;
            }
            this.v.c = i;
            return;
        }
        B0(i);
    }

    public final void H0() {
        View view;
        WeakReference weakReference = this.O;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ViewCompat.removeAccessibilityAction(view, 524288);
        ViewCompat.removeAccessibilityAction(view, 262144);
        ViewCompat.removeAccessibilityAction(view, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        int i = this.W;
        if (i != -1) {
            ViewCompat.removeAccessibilityAction(view, i);
        }
        int i2 = 6;
        if (!this.b && this.G != 6) {
            this.W = R(view, R$string.bottomsheet_action_expand_halfway, 6);
        }
        if (this.D && this.G != 5) {
            l0(view, e3.a.y, 5);
        }
        int i3 = this.G;
        if (i3 != 3) {
            if (i3 != 4) {
                if (i3 == 6) {
                    l0(view, e3.a.x, 4);
                    l0(view, e3.a.w, 3);
                    return;
                }
                return;
            }
            if (this.b) {
                i2 = 3;
            }
            l0(view, e3.a.w, i2);
            return;
        }
        if (this.b) {
            i2 = 4;
        }
        l0(view, e3.a.x, i2);
    }

    public final void I0(int i) {
        boolean z;
        ValueAnimator valueAnimator;
        float f2;
        if (i == 2) {
            return;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        if (this.u != z) {
            this.u = z;
            if (this.j != null && (valueAnimator = this.w) != null) {
                if (valueAnimator.isRunning()) {
                    this.w.reverse();
                    return;
                }
                if (z) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                this.w.setFloatValues(1.0f - f2, f2);
                this.w.start();
            }
        }
    }

    public final void J0(boolean z) {
        Map map;
        WeakReference weakReference = this.O;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (z) {
            if (this.V == null) {
                this.V = new HashMap(childCount);
            } else {
                return;
            }
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (childAt != this.O.get()) {
                if (z) {
                    this.V.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    if (this.c) {
                        ViewCompat.setImportantForAccessibility(childAt, 4);
                    }
                } else if (this.c && (map = this.V) != null && map.containsKey(childAt)) {
                    ViewCompat.setImportantForAccessibility(childAt, ((Integer) this.V.get(childAt)).intValue());
                }
            }
        }
        if (!z) {
            this.V = null;
        } else if (this.c) {
            ((View) this.O.get()).sendAccessibilityEvent(8);
        }
    }

    public final void K0(boolean z) {
        View view;
        if (this.O != null) {
            T();
            if (this.G == 4 && (view = (View) this.O.get()) != null) {
                if (z) {
                    E0(this.G);
                } else {
                    view.requestLayout();
                }
            }
        }
    }

    public final int R(View view, int i, int i2) {
        return ViewCompat.addAccessibilityAction(view, view.getResources().getString(i), W(i2));
    }

    public void S(g gVar) {
        if (!this.Q.contains(gVar)) {
            this.Q.add(gVar);
        }
    }

    public final void T() {
        int V = V();
        if (this.b) {
            this.B = Math.max(this.N - V, this.y);
        } else {
            this.B = this.N - V;
        }
    }

    public final void U() {
        this.z = (int) (this.N * (1.0f - this.A));
    }

    public final int V() {
        int i;
        if (this.f) {
            return Math.min(Math.max(this.g, this.N - ((this.M * 9) / 16)), this.L) + this.r;
        }
        if (!this.m && !this.n && (i = this.l) > 0) {
            return Math.max(this.e, i + this.h);
        }
        return this.e + this.r;
    }

    public final h3 W(int i) {
        return new f(i);
    }

    public final void X(Context context, AttributeSet attributeSet, boolean z) {
        Y(context, attributeSet, z, null);
    }

    public final void Y(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.i) {
            this.t = com.google.android.material.shape.a.e(context, attributeSet, R$attr.bottomSheetStyle, Y).m();
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.t);
            this.j = materialShapeDrawable;
            materialShapeDrawable.P(context);
            if (z && colorStateList != null) {
                this.j.a0(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(16842801, typedValue, true);
            this.j.setTint(typedValue.data);
        }
    }

    public final void Z() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.w = ofFloat;
        ofFloat.setDuration(500L);
        this.w.addUpdateListener(new c());
    }

    public void a0(int i) {
        float f2;
        float f3;
        View view = (View) this.O.get();
        if (view != null && !this.Q.isEmpty()) {
            int i2 = this.B;
            if (i <= i2 && i2 != d0()) {
                int i3 = this.B;
                f2 = i3 - i;
                f3 = i3 - d0();
            } else {
                int i4 = this.B;
                f2 = i4 - i;
                f3 = this.N - i4;
            }
            float f4 = f2 / f3;
            for (int i5 = 0; i5 < this.Q.size(); i5++) {
                ((g) this.Q.get(i5)).a(view, f4);
            }
        }
    }

    public View b0(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View b0 = b0(viewGroup.getChildAt(i));
                if (b0 != null) {
                    return b0;
                }
            }
            return null;
        }
        return null;
    }

    public int d0() {
        int i;
        if (this.b) {
            return this.y;
        }
        int i2 = this.x;
        if (this.q) {
            i = 0;
        } else {
            i = this.s;
        }
        return Math.max(i2, i);
    }

    public MaterialShapeDrawable e0() {
        return this.j;
    }

    public int f0() {
        if (this.f) {
            return -1;
        }
        return this.e;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.e eVar) {
        super.g(eVar);
        this.O = null;
        this.H = null;
    }

    public int g0() {
        return this.G;
    }

    public final float h0() {
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.d);
        return this.R.getYVelocity(this.S);
    }

    public boolean i0() {
        return this.m;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.O = null;
        this.H = null;
    }

    public boolean j0() {
        return this.D;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        View view2;
        os8 os8Var;
        if (view.isShown() && this.F) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                m0();
            }
            if (this.R == null) {
                this.R = VelocityTracker.obtain();
            }
            this.R.addMovement(motionEvent);
            View view3 = null;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.U = false;
                    this.S = -1;
                    if (this.I) {
                        this.I = false;
                        return false;
                    }
                }
            } else {
                int x = (int) motionEvent.getX();
                this.T = (int) motionEvent.getY();
                if (this.G != 2) {
                    WeakReference weakReference = this.P;
                    if (weakReference != null) {
                        view2 = (View) weakReference.get();
                    } else {
                        view2 = null;
                    }
                    if (view2 != null && coordinatorLayout.F(view2, x, this.T)) {
                        this.S = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.U = true;
                    }
                }
                if (this.S == -1 && !coordinatorLayout.F(view, x, this.T)) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
            }
            if (!this.I && (os8Var = this.H) != null && os8Var.S(motionEvent)) {
                return true;
            }
            WeakReference weakReference2 = this.P;
            if (weakReference2 != null) {
                view3 = (View) weakReference2.get();
            }
            if (actionMasked != 2 || view3 == null || this.I || this.G == 1 || coordinatorLayout.F(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.H == null || Math.abs(this.T - motionEvent.getY()) <= this.H.A()) {
                return false;
            }
            return true;
        }
        this.I = true;
        return false;
    }

    public void k0(g gVar) {
        this.Q.remove(gVar);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        boolean z;
        float f2;
        MaterialShapeDrawable materialShapeDrawable;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.O == null) {
            this.g = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            C0(view);
            this.O = new WeakReference(view);
            if (this.i && (materialShapeDrawable = this.j) != null) {
                ViewCompat.setBackground(view, materialShapeDrawable);
            }
            MaterialShapeDrawable materialShapeDrawable2 = this.j;
            if (materialShapeDrawable2 != null) {
                float f3 = this.C;
                if (f3 == -1.0f) {
                    f3 = ViewCompat.getElevation(view);
                }
                materialShapeDrawable2.Z(f3);
                if (this.G == 3) {
                    z = true;
                } else {
                    z = false;
                }
                this.u = z;
                MaterialShapeDrawable materialShapeDrawable3 = this.j;
                if (z) {
                    f2 = 0.0f;
                } else {
                    f2 = 1.0f;
                }
                materialShapeDrawable3.b0(f2);
            }
            H0();
            if (ViewCompat.getImportantForAccessibility(view) == 0) {
                ViewCompat.setImportantForAccessibility(view, 1);
            }
            int measuredWidth = view.getMeasuredWidth();
            int i2 = this.k;
            if (measuredWidth > i2 && i2 != -1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = this.k;
                view.post(new a(view, layoutParams));
            }
        }
        if (this.H == null) {
            this.H = os8.p(coordinatorLayout, this.X);
        }
        int top = view.getTop();
        coordinatorLayout.M(view, i);
        this.M = coordinatorLayout.getWidth();
        this.N = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.L = height;
        int i3 = this.N;
        int i4 = i3 - height;
        int i5 = this.s;
        if (i4 < i5) {
            if (this.q) {
                this.L = i3;
            } else {
                this.L = i3 - i5;
            }
        }
        this.y = Math.max(0, i3 - this.L);
        U();
        T();
        int i6 = this.G;
        if (i6 == 3) {
            ViewCompat.offsetTopAndBottom(view, d0());
        } else if (i6 == 6) {
            ViewCompat.offsetTopAndBottom(view, this.z);
        } else if (this.D && i6 == 5) {
            ViewCompat.offsetTopAndBottom(view, this.N);
        } else if (i6 == 4) {
            ViewCompat.offsetTopAndBottom(view, this.B);
        } else if (i6 == 1 || i6 == 2) {
            ViewCompat.offsetTopAndBottom(view, top - view.getTop());
        }
        this.P = new WeakReference(b0(view));
        return true;
    }

    public final void l0(View view, e3.a aVar, int i) {
        ViewCompat.replaceAccessibilityAction(view, aVar, null, W(i));
    }

    public final void n0(SavedState savedState) {
        int i = this.a;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.e = savedState.d;
        }
        if (i == -1 || (i & 2) == 2) {
            this.b = savedState.e;
        }
        if (i == -1 || (i & 4) == 4) {
            this.D = savedState.f;
        }
        if (i == -1 || (i & 8) == 8) {
            this.E = savedState.g;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f2, float f3) {
        WeakReference weakReference = this.P;
        if (weakReference == null || view2 != weakReference.get()) {
            return false;
        }
        if (this.G == 3 && !super.o(coordinatorLayout, view, view2, f2, f3)) {
            return false;
        }
        return true;
    }

    public void o0(g gVar) {
        Log.w("BottomSheetBehavior", "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        this.Q.clear();
        if (gVar != null) {
            this.Q.add(gVar);
        }
    }

    public void p0(boolean z) {
        this.F = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        View view3;
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.P;
        if (weakReference != null) {
            view3 = (View) weakReference.get();
        } else {
            view3 = null;
        }
        if (view2 != view3) {
            return;
        }
        int top = view.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < d0()) {
                int d0 = top - d0();
                iArr[1] = d0;
                ViewCompat.offsetTopAndBottom(view, -d0);
                B0(3);
            } else if (!this.F) {
                return;
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(view, -i2);
                B0(1);
            }
        } else if (i2 < 0 && !view2.canScrollVertically(-1)) {
            int i5 = this.B;
            if (i4 > i5 && !this.D) {
                int i6 = top - i5;
                iArr[1] = i6;
                ViewCompat.offsetTopAndBottom(view, -i6);
                B0(4);
            } else if (!this.F) {
                return;
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(view, -i2);
                B0(1);
            }
        }
        a0(view.getTop());
        this.J = i2;
        this.K = true;
    }

    public void q0(int i) {
        if (i >= 0) {
            this.x = i;
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    public void r0(boolean z) {
        int i;
        if (this.b == z) {
            return;
        }
        this.b = z;
        if (this.O != null) {
            T();
        }
        if (this.b && this.G == 6) {
            i = 3;
        } else {
            i = this.G;
        }
        B0(i);
        H0();
    }

    public void s0(boolean z) {
        this.m = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    public void t0(float f2) {
        if (f2 > 0.0f && f2 < 1.0f) {
            this.A = f2;
            if (this.O != null) {
                U();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    public void u0(boolean z) {
        if (this.D != z) {
            this.D = z;
            if (!z && this.G == 5) {
                A0(4);
            }
            H0();
        }
    }

    public void v0(int i) {
        this.k = i;
    }

    public void w0(int i) {
        x0(i, false);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.x(coordinatorLayout, view, savedState.a());
        n0(savedState);
        int i = savedState.c;
        if (i != 1 && i != 2) {
            this.G = i;
        } else {
            this.G = 4;
        }
    }

    public final void x0(int i, boolean z) {
        if (i == -1) {
            if (!this.f) {
                this.f = true;
            } else {
                return;
            }
        } else if (this.f || this.e != i) {
            this.f = false;
            this.e = Math.max(0, i);
        } else {
            return;
        }
        K0(z);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.y(coordinatorLayout, view), this);
    }

    public void y0(int i) {
        this.a = i;
    }

    public void z0(boolean z) {
        this.E = z;
    }

    /* loaded from: classes2.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final int c;
        public int d;
        public boolean e;
        public boolean f;
        public boolean g;

        /* loaded from: classes2.dex */
        public static class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            this.e = parcel.readInt() == 1;
            this.f = parcel.readInt() == 1;
            this.g = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e ? 1 : 0);
            parcel.writeInt(this.f ? 1 : 0);
            parcel.writeInt(this.g ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.c = bottomSheetBehavior.G;
            this.d = bottomSheetBehavior.e;
            this.e = bottomSheetBehavior.b;
            this.f = bottomSheetBehavior.D;
            this.g = bottomSheetBehavior.E;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        this.a = 0;
        this.b = true;
        this.c = false;
        this.k = -1;
        this.v = null;
        this.A = 0.5f;
        this.C = -1.0f;
        this.F = true;
        this.G = 4;
        this.Q = new ArrayList();
        this.W = -1;
        this.X = new e();
        this.h = context.getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        this.i = obtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance);
        int i2 = R$styleable.BottomSheetBehavior_Layout_backgroundTint;
        boolean hasValue = obtainStyledAttributes.hasValue(i2);
        if (hasValue) {
            Y(context, attributeSet, hasValue, xi4.a(context, obtainStyledAttributes, i2));
        } else {
            X(context, attributeSet, hasValue);
        }
        Z();
        this.C = obtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i3 = R$styleable.BottomSheetBehavior_Layout_android_maxWidth;
        if (obtainStyledAttributes.hasValue(i3)) {
            v0(obtainStyledAttributes.getDimensionPixelSize(i3, -1));
        }
        int i4 = R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i4);
        if (peekValue != null && (i = peekValue.data) == -1) {
            w0(i);
        } else {
            w0(obtainStyledAttributes.getDimensionPixelSize(i4, -1));
        }
        u0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        s0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        r0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        z0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        p0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        y0(obtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        t0(obtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        int i5 = R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i5);
        if (peekValue2 != null && peekValue2.type == 16) {
            q0(peekValue2.data);
        } else {
            q0(obtainStyledAttributes.getDimensionPixelOffset(i5, 0));
        }
        this.n = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f238o = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.p = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.q = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        obtainStyledAttributes.recycle();
        this.d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
